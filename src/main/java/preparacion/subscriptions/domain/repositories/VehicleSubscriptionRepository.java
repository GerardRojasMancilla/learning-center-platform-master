package preparacion.subscriptions.domain.repositories;

import preparacion.subscriptions.domain.model.aggregates.VehicleSubscription;
import preparacion.subscriptions.domain.model.valueobjects.SubscriptionCode;
import preparacion.subscriptions.domain.model.valueobjects.VehicleVin;

import java.util.List;
import java.util.Optional;

/**
 * VehicleSubscription repository port.
 */
public interface VehicleSubscriptionRepository {
    Optional<VehicleSubscription> findById(Long id);

    // CORRIGE AQUÍ: Asegúrate que usen SubscriptionCode y NO String
    Optional<VehicleSubscription> findBySubscriptionCode(SubscriptionCode subscriptionCode);

    // CORRIGE AQUÍ: Asegúrate que usen VehicleVin y NO String
    Optional<VehicleSubscription> findByVehicleVin(VehicleVin vehicleVin);

    VehicleSubscription save(VehicleSubscription vehicleSubscription);

    // CORRIGE AQUÍ: Asegúrate que use SubscriptionCode y NO String
    boolean existsBySubscriptionCode(SubscriptionCode subscriptionCode);
}