package org.nasdanika.sdk.runtime.models.core.book;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Arrays;
import java.util.Base64;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.example.policy.Policy;
import org.example.policy.Rule;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.models.core.base.TextDocument;
import org.nasdanika.sdk.runtime.models.core.iam.Principal;
import org.nasdanika.sdk.runtime.models.core.seal.Author;
import org.nasdanika.sdk.runtime.models.core.seal.EncryptedFeature;
import org.nasdanika.sdk.runtime.models.core.seal.EncryptedValue;
import org.nasdanika.sdk.runtime.models.core.seal.Key;
import org.nasdanika.sdk.runtime.models.core.seal.SealFactory;
import org.nasdanika.sdk.runtime.models.core.seal.Signature;
import org.nasdanika.sdk.runtime.models.core.seal.WrappedKey;

/**
 * Records of the seal model filled in with the cryptography of the JDK. A demonstration of what the
 * records hold, not a protocol to use.
 */
class SealTests {

	private static final Base64.Encoder BASE64 = Base64.getEncoder();

	static Key key(Principal subject, String algorithm, PublicKey publicKey) {
		Key key = SealFactory.eINSTANCE.createKey();
		key.setSubject(subject);
		key.setAlgorithm(algorithm);
		key.setMaterial(BASE64.encodeToString(publicKey.getEncoded()));
		return key;
	}

	// tag::canonical[]
	/** What is signed: the named features, one to a line, in the order of their names. */
	static byte[] canonical(EObject element, List<String> features) {
		return features.stream().sorted()
				.map(name -> name + "=" + text(element.eGet(
						element.eClass().getEStructuralFeature(name))))
				.collect(Collectors.joining("\n"))
				.getBytes(StandardCharsets.UTF_8);
	}

	static Object text(Object value) {
		return value instanceof TextDocument document ? document.getText() : value; // <1>
	}
	// end::canonical[]

	@Test
	void anApprovalIsSigned() throws GeneralSecurityException {
		KeyPair pair = KeyPairGenerator.getInstance("Ed25519").generateKeyPair();
		Principal nadia = IamTests.principal("nadia");
		// tag::sign[]
		Policy policy = Retention.policy();
		Key key = key(nadia, "Ed25519", pair.getPublic()); // <1>

		Signature approval = SealFactory.eINSTANCE.createSignature();
		approval.setKey(key);
		approval.setAlgorithm("Ed25519");
		approval.setCanonicalization("features-by-name");
		approval.getFeatures().addAll(List.of("name", "documentation")); // <2>
		approval.setTimestamp(Date.from(Instant.parse("2026-12-18T15:00:00Z")));
		approval.setComment("Approved for the pilot in Canada");
		Author tom = SealFactory.eINSTANCE.createAuthor(); // <3>
		tom.setName("Tom");
		approval.getAuthors().add(tom);

		java.security.Signature signer = java.security.Signature.getInstance("Ed25519"); // <4>
		signer.initSign(pair.getPrivate());
		signer.update(canonical(policy, approval.getFeatures()));
		approval.setValue(BASE64.encodeToString(signer.sign()));
		policy.getSignatures().add(approval);
		// end::sign[]

		assertThat(holds(approval, policy, pair.getPublic())).isTrue();
		assertThat(holds(approval, EcoreUtil.copy(policy), pair.getPublic())).isTrue();
		policy.setReviewMonths(36); // Not signed
		assertThat(holds(approval, policy, pair.getPublic())).isTrue();
		policy.setDocumentation("How long we keep things.");
		assertThat(holds(approval, policy, pair.getPublic())).isFalse();
	}

	// tag::verify[]
	static boolean holds(Signature signature, EObject element, PublicKey key)
			throws GeneralSecurityException {
		var verifier = java.security.Signature.getInstance(signature.getAlgorithm());
		verifier.initVerify(key);
		verifier.update(canonical(element, signature.getFeatures()));
		return verifier.verify(Base64.getDecoder().decode(signature.getValue()));
	}
	// end::verify[]

	@Test
	void aValueIsSealedForSomeReaders() throws GeneralSecurityException {
		KeyPairGenerator rsa = KeyPairGenerator.getInstance("RSA");
		rsa.initialize(2048);
		KeyPair pair = rsa.generateKeyPair();
		Principal nadia = IamTests.principal("nadia");
		// tag::encrypt[]
		Policy policy = Retention.policy();
		Rule applications = policy.getRules().get(1);
		String plaintext = applications.getName();

		KeyGenerator aes = KeyGenerator.getInstance("AES");
		aes.init(256);
		SecretKey contentKey = aes.generateKey(); // <1>
		byte[] nonce = new byte[12];
		new SecureRandom().nextBytes(nonce);
		Cipher gcm = Cipher.getInstance("AES/GCM/NoPadding");
		gcm.init(Cipher.ENCRYPT_MODE, contentKey, new GCMParameterSpec(128, nonce));
		EncryptedValue sealed = SealFactory.eINSTANCE.createEncryptedValue();
		sealed.setAlgorithm("aes-256-gcm");
		sealed.setCiphertext(BASE64.encodeToString(
				concatenate(nonce, gcm.doFinal(plaintext.getBytes(StandardCharsets.UTF_8))))); // <2>

		Cipher wrap = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
		wrap.init(Cipher.WRAP_MODE, pair.getPublic());
		WrappedKey forNadia = SealFactory.eINSTANCE.createWrappedKey(); // <3>
		forNadia.setKey(key(nadia, "RSA", pair.getPublic()));
		forNadia.setValue(BASE64.encodeToString(wrap.wrap(contentKey)));
		sealed.getRecipients().add(forNadia);
		// end::encrypt[]

		EncryptedFeature feature = SealFactory.eINSTANCE.createEncryptedFeature();
		feature.setFeature("name");
		feature.setValue(sealed);

		wrap.init(Cipher.UNWRAP_MODE, pair.getPrivate());
		SecretKey unwrapped = (SecretKey) wrap.unwrap(Base64.getDecoder().decode(forNadia.getValue()), "AES", Cipher.SECRET_KEY);
		byte[] bytes = Base64.getDecoder().decode(feature.getValue().getCiphertext());
		gcm.init(Cipher.DECRYPT_MODE, unwrapped, new GCMParameterSpec(128, bytes, 0, 12));
		assertThat(new String(gcm.doFinal(bytes, 12, bytes.length - 12), StandardCharsets.UTF_8)).isEqualTo(plaintext);
	}

	private static byte[] concatenate(byte[] first, byte[] second) {
		byte[] both = Arrays.copyOf(first, first.length + second.length);
		System.arraycopy(second, 0, both, first.length, second.length);
		return both;
	}

}
