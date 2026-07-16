package preparacion.subscriptions.interfaces.rest.transform;

import preparacion.subscriptions.domain.model.aggregates.VehicleSubscription;
import preparacion.subscriptions.interfaces.rest.resources.VehicleSubscriptionResource;

/**
 * Assembler to convert a VehicleSubscription entity to a VehicleSubscriptionResource.
 */
public class VehicleSubscriptionResourceFromEntityAssembler {

    /**
     * Converts a VehicleSubscription entity to a VehicleSubscriptionResource.
     *
     * @param entity The {@link VehicleSubscription} entity to convert.
     * @return The {@link VehicleSubscriptionResource} resource that results from the conversion.
     */
    public static VehicleSubscriptionResource toResourceFromEntity(VehicleSubscription entity) {
        return new VehicleSubscriptionResource(
                entity.getId(),
                entity.getSubscriptionCode(), // Extrae el string del Value Object
                entity.getVehicleVin(),                     // Extrae el string del Value Object
                entity.getServicePeriod().startDate(), // Accede al Period y luego al startDate
                entity.getServicePeriod().endDate(),    // Accede al Period y luego al endDate
                entity.getSubscriptionStatus()
        );
    }
}