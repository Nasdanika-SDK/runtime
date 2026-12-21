package org.nasdanika.sdk.runtime.emf.json;

import java.io.IOException;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emfcloud.jackson.databind.EMFContext;
import org.nasdanika.sdk.runtime.common.Util;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.BeanDeserializerModifier;
import com.fasterxml.jackson.databind.deser.std.DelegatingDeserializer;
import com.fasterxml.jackson.databind.module.SimpleModule;

/**
 * Reads a text where an object is expected, if the metamodel says how to make the object of a text:
 * {@code documentation: Lets customers view their accounts}. See
 * {@link Util#setText(EObject, EReference, String)}.
 */
class TextModule extends SimpleModule {

	private static final long serialVersionUID = 1L;

	TextModule() {
		setDeserializerModifier(new BeanDeserializerModifier() {

			private static final long serialVersionUID = 1L;

			@Override
			public JsonDeserializer<?> modifyDeserializer(DeserializationConfig config, BeanDescription description, JsonDeserializer<?> deserializer) {
				return EObject.class.isAssignableFrom(description.getBeanClass()) ? new TextDeserializer(deserializer) : deserializer;
			}

		});
	}

	private static class TextDeserializer extends DelegatingDeserializer {

		private static final long serialVersionUID = 1L;

		TextDeserializer(JsonDeserializer<?> delegate) {
			super(delegate);
		}

		@Override
		protected JsonDeserializer<?> newDelegatingInstance(JsonDeserializer<?> delegate) {
			return new TextDeserializer(delegate);
		}

		@Override
		public Object deserialize(JsonParser parser, DeserializationContext context) throws IOException {
			if (parser.currentToken() == JsonToken.VALUE_STRING
					&& EMFContext.getParent(context) instanceof EObject parent
					&& EMFContext.getFeature(context) instanceof EReference reference
					&& Util.setText(parent, reference, parser.getText())) {
				return null; // It is set, and null is not
			}
			return super.deserialize(parser, context);
		}

	}

}
