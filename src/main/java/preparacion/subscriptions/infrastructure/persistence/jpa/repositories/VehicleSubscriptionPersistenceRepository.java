package preparacion.subscriptions.infrastructure.persistence.jpa.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import preparacion.subscriptions.domain.model.valueobjects.SubscriptionCode;
import preparacion.subscriptions.domain.model.valueobjects.VehicleVin;
import preparacion.subscriptions.infrastructure.persistence.jpa.entities.VehicleSubscriptionPersistenceEntity;

import java.util.Optional;

/**
 * Spring Data repository for vehicle subscription persistence entities.
 */
@Repository
public interface VehicleSubscriptionPersistenceRepository extends JpaRepository<VehicleSubscriptionPersistenceEntity, Long> {

    // Método para buscar por el código de suscripción único
    Optional<VehicleSubscriptionPersistenceEntity> findBySubscriptionCode(SubscriptionCode subscriptionCode);

    // Método para buscar por el VIN del vehículo único
    Optional<VehicleSubscriptionPersistenceEntity> findByVehicleVin(VehicleVin vehicleVin);

    // Método para verificar si existe una suscripción por su código
    boolean existsBySubscriptionCode(SubscriptionCode subscriptionCode);
}