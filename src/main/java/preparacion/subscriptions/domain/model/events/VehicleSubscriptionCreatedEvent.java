package preparacion.subscriptions.domain.model.events;

import preparacion.subscriptions.domain.model.aggregates.VehicleSubscription;

/**
 * Domain event published when a new {@link VehicleSubscription} is successfully created and persisted.
 */
public record VehicleSubscriptionCreatedEvent(
        Long subscriptionId,
        String subscriptionCode,
        String vehicleVin,
        String startDate,
        String endDate) {

    /**
     * Convenience factory that extracts all needed fields from a saved {@link VehicleSubscription}.
     */
    public static VehicleSubscriptionCreatedEvent from(VehicleSubscription subscription) {
        var period = subscription.getServicePeriod();
        return new VehicleSubscriptionCreatedEvent(
                subscription.getId(),
                subscription.getSubscriptionCode(),
                subscription.getVehicleVin(),
                period.startDate().toString(),
                period.endDate().toString());
    }
}