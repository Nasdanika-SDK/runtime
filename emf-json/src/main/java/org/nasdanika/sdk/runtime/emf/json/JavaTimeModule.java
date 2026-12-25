package org.nasdanika.sdk.runtime.emf.json;

import java.io.IOException;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emfcloud.jackson.databind.EMFContext;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.deser.Deserializers;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.ser.Serializers;

/**
 * Reads and writes the values of attributes with {@code java.time} types, such as
 * {@code java.time.LocalDate}, which Jackson does not support by itself. A value is the text that the
 * data type of the metamodel makes of it, so it is the same in JSON, YAML and XMI.
 */
class JavaTimeModule extends SimpleModule {

	private static final long serialVersionUID = 1L;

	@Override
	public void setupModule(SetupContext context) {
		super.setupModule(context);
		context.addSerializers(new Serializers.Base() {

			@Override
			public JsonSerializer<?> findSerializer(SerializationConfig config, JavaType type, BeanDescription description) {
				return isJavaTime(type.getRawClass()) ? new ValueSerializer() : null;
			}

		});
		context.addDeserializers(new Deserializers.Base() {

			@Override
			public JsonDeserializer<?> findBeanDeserializer(JavaType type, DeserializationConfig config, BeanDescription description) {
				return isJavaTime(type.getRawClass()) ? new ValueDeserializer(type.getRawClass()) : null;
			}

			@Override
			public boolean hasDeserializerFor(DeserializationConfig config, Class<?> valueType) {
				return isJavaTime(valueType);
			}

		});
	}

	private static boolean isJavaTime(Class<?> type) {
		return "java.time".equals(type.getPackageName()) && !type.isEnum();
	}

	private static class ValueSerializer extends JsonSerializer<Object> {

		@Override
		public void serialize(Object value, JsonGenerator generator, SerializerProvider provider) throws IOException {
			generator.writeString(EMFContext.getFeature(provider) instanceof EAttribute attribute
					? EcoreUtil.convertToString(attribute.getEAttributeType(), value)
					: value.toString());
		}

	}

	private static class ValueDeserializer extends JsonDeserializer<Object> {

		private final Class<?> type;

		ValueDeserializer(Class<?> type) {
			this.type = type;
		}

		@Override
		public Object deserialize(JsonParser parser, DeserializationContext context) throws IOException {
			String text = parser.getText();
			EDataType dataType = EMFContext.getDataType(context);
			if (dataType == null) {
				return context.reportInputMismatch(type, "No data type to read '%s' with", text);
			}
			try {
				return EcoreUtil.createFromString(dataType, text);
			} catch (RuntimeException e) {
				return context.handleWeirdStringValue(type, text, "not a valid %s: %s", dataType.getName(), e.getMessage());
			}
		}

	}

}
