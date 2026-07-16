package preparacion.subscriptions.infrastructure.persistence.jpa.assemblers;

import preparacion.subscriptions.domain.model.aggregates.VehicleSubscription;
import preparacion.subscriptions.infrastructure.persistence.jpa.entities.VehicleSubscriptionPersistenceEntity;

/**
 * Static assembler between vehicle subscription domain and persistence representations.
 */
public final class VehicleSubscriptionPersistenceAssembler {

    private VehicleSubscriptionPersistenceAssembler() {
    }

    public static VehicleSubscription toDomainFromPersistence(VehicleSubscriptionPersistenceEntity entity) {
        if (entity == null) return null;

        // Usamos el constructor que acepta el ID para reconstruir desde la BD
        var vehicleSubscription = new VehicleSubscription(
                entity.getId(),
                entity.getSubscriptionCode(),
                entity.getVehicleVin(),
                entity.getServicePeriod()
        );

        if (entity.getLastAssistanceRequestId() != null) {
            vehicleSubscription.setLastAssistanceRequestId(entity.getLastAssistanceRequestId());
        }

        return vehicleSubscription;
    }

    public static VehicleSubscriptionPersistenceEntity toPersistenceFromDomain(VehicleSubscription domain) {
        if (domain == null) return null;

        var entity = new VehicleSubscriptionPersistenceEntity();

        if (domain.getId() != null) {
            entity.setId(domain.getId());
        }

        // Usamos los nuevos métodos para pasar los objetos, no los Strings
        entity.setSubscriptionCode(domain.getSubscriptionCodeObject());
        entity.setVehicleVin(domain.getVehicleVinObject());
        entity.setServicePeriod(domain.getServicePeriod());
        entity.setLastAssistanceRequestId(domain.getLastAssistanceRequestId());

        return entity;
    }
}