package org.nasdanika.sdk.runtime.cdo.server;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

import org.eclipse.net4j.util.security.IAuthenticator2;
import org.eclipse.net4j.util.security.NotAuthenticatedException;

/**
 * Users of a server in a text file, one in a line, with what is computed from their passwords and not the
 * passwords. The file is read at every login, so a change of it needs no restart.
 */
// tag::users[]
public final class UsersFile implements IAuthenticator2 {

	private static final int ITERATIONS = 600_000;
	private static final String ADMINISTRATOR = "administrator";

	private record User(byte[] salt, int iterations, byte[] hash, boolean administrator) {
		// end::users[]

		static User of(char[] password, boolean administrator) {
			byte[] salt = new byte[16];
			new SecureRandom().nextBytes(salt);
			return new User(salt, ITERATIONS, compute(password, salt, ITERATIONS), administrator);
		}

		boolean accepts(char[] password) {
			return password != null && MessageDigest.isEqual(hash, compute(password, salt, iterations));
		}

		private static byte[] compute(char[] password, byte[] salt, int iterations) {
			try {
				return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
						.generateSecret(new PBEKeySpec(password, salt, iterations, 256))
						.getEncoded();
			} catch (GeneralSecurityException e) {
				throw new SecurityException(e);
			}
		}

		String format(String name) {
			Base64.Encoder encoder = Base64.getEncoder();
			return String.join(":",
					name,
					String.valueOf(iterations),
					encoder.encodeToString(salt),
					encoder.encodeToString(hash),
					administrator ? ADMINISTRATOR : "");
		}

		static User parse(String[] fields) {
			Base64.Decoder decoder = Base64.getDecoder();
			return new User(
					decoder.decode(fields[2]),
					Integer.parseInt(fields[1]),
					decoder.decode(fields[3]),
					ADMINISTRATOR.equals(fields[4]));
		}

	}

	/** Compared with when there is no such user, so that the answer takes as long as for one that there is. */
	private static final User NOBODY = User.of(new char[] { 'x' }, false);

	private final Path file;

	/**
	 * @param file Created when the first user is added
	 */
	public UsersFile(Path file) {
		this.file = Objects.requireNonNull(file, "file");
	}

	public synchronized Set<String> getNames() {
		return Set.copyOf(read().keySet());
	}

	/**
	 * Adds a user, or gives an existing one another password.
	 *
	 * @param administrator May set the passwords of others
	 */
	public synchronized void put(String name, char[] password, boolean administrator) {
		if (!name.matches("[^:\\s]+")) {
			throw new IllegalArgumentException("A name of a user has no colons and no white space: " + name);
		}
		if (password == null || password.length == 0) {
			throw new IllegalArgumentException("An empty password");
		}
		Map<String, User> users = read();
		users.put(name, User.of(password, administrator));
		write(users);
	}

	/**
	 * @return False if there was no such user
	 */
	public synchronized boolean remove(String name) {
		Map<String, User> users = read();
		if (users.remove(name) == null) {
			return false;
		}
		write(users);
		return true;
	}

	@Override
	public synchronized void authenticate(String name, char[] password) {
		User user = read().get(name);
		boolean accepted = (user == null ? NOBODY : user).accepts(password);
		if (user == null || !accepted) {
			throw new NotAuthenticatedException("Access denied"); // Does not say which of the two was wrong
		}
	}

	@Override
	public synchronized void updatePassword(String name, char[] oldPassword, char[] newPassword) {
		authenticate(name, oldPassword);
		put(name, newPassword, isAdministrator(name));
	}

	@Override
	public synchronized void resetPassword(String administrator, char[] password, String name, char[] newPassword) {
		authenticate(administrator, password);
		if (!isAdministrator(administrator)) {
			throw new SecurityException("Only an administrator can reset a password");
		}
		put(name, newPassword, isAdministrator(name));
	}

	@Override
	public synchronized boolean isAdministrator(String name) {
		User user = read().get(name);
		return user != null && user.administrator();
	}

	private Map<String, User> read() {
		Map<String, User> users = new LinkedHashMap<>();
		if (Files.exists(file)) {
			try {
				for (String line: Files.readAllLines(file, StandardCharsets.UTF_8)) {
					if (!line.isBlank() && !line.startsWith("#")) {
						String[] fields = line.split(":", -1);
						users.put(fields[0], User.parse(fields));
					}
				}
			} catch (IOException e) {
				throw new UncheckedIOException(e);
			}
		}
		return users;
	}

	private void write(Map<String, User> users) {
		List<String> lines = users.entrySet().stream().map(e -> e.getValue().format(e.getKey())).toList();
		try {
			Path parent = file.toAbsolutePath().getParent();
			Files.createDirectories(parent);
			Path newFile = Files.createTempFile(parent, "users", ".tmp"); // Readable by its owner only where the system can do that
			Files.write(newFile, lines, StandardCharsets.UTF_8);
			Files.move(newFile, file, StandardCopyOption.REPLACE_EXISTING);
		} catch (IOException e) {
			throw new UncheckedIOException(e);
		}
	}

}
