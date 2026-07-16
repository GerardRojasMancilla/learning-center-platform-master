package preparacion.subscriptions.infrastructure.persistence.jpa.converters;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import preparacion.subscriptions.domain.model.valueobjects.SubscriptionCode;

// Esta anotación le dice a Spring/JPA: "Esta clase es un traductor"
@Converter(autoApply = false)
public class SubscriptionCodePersistenceConverter implements AttributeConverter<SubscriptionCode, String> {

    /**
     * MODO: GUARDAR EN BASE DE DATOS
     * JPA llama a este método cuando intentas salvar un objeto en la BD.
     *
     * @param attribute El objeto de tu dominio (ej: new SubscriptionCode("TCS-12345"))
     * @return El valor simple (String) que se guardará realmente en la columna de MySQL
     */
    @Override
    public String convertToDatabaseColumn(SubscriptionCode attribute) {
        // Si el objeto es nulo, guardamos null en la base de datos.
        // Si tiene valor, usamos .getCode() para extraer solo el texto ("TCS-12345").
        return (attribute != null) ? attribute.getCode() : null;
    }

    /**
     * MODO: LEER DE LA BASE DE DATOS
     * JPA llama a este método cuando haces un "find" o "get" y trae datos de la tabla.
     *
     * @param dbData El texto que viene de la columna de MySQL (ej: "TCS-12345")
     * @return El objeto de tu dominio reconstruido.
     */
    @Override
    public SubscriptionCode convertToEntityAttribute(String dbData) {
        // Si la columna está vacía (null), retornamos null.
        // Si tiene un texto, llamamos al constructor de tu 'record' (new SubscriptionCode("TCS-12345")).
        // Esto es genial porque, al llamar al constructor, ¡tus validaciones (regex) se ejecutan automáticamente!
        return (dbData != null) ? new SubscriptionCode(dbData) : null;
    }
}