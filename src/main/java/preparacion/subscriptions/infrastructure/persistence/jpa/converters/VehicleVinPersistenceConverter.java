package preparacion.subscriptions.infrastructure.persistence.jpa.converters;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import preparacion.subscriptions.domain.model.valueobjects.VehicleVin;

@Converter(autoApply = false)
public class VehicleVinPersistenceConverter implements AttributeConverter<VehicleVin, String> {

    @Override
    public String convertToDatabaseColumn(VehicleVin attribute) {
        return (attribute != null) ? attribute.getVin() : null;
    }

    @Override
    public VehicleVin convertToEntityAttribute(String dbData) {
        return (dbData != null) ? new VehicleVin(dbData) : null;
    }
}