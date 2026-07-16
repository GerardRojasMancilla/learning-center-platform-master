package preparacion.subscriptions.infrastructure.persistence.jpa.adapter;

import org.springframework.stereotype.Repository;
import preparacion.subscriptions.domain.model.aggregates.VehicleSubscription;
import preparacion.subscriptions.domain.model.valueobjects.SubscriptionCode;
import preparacion.subscriptions.domain.model.valueobjects.VehicleVin;
import preparacion.subscriptions.domain.repositories.VehicleSubscriptionRepository;
import preparacion.subscriptions.infrastructure.persistence.jpa.assemblers.VehicleSubscriptionPersistenceAssembler;
import preparacion.subscriptions.infrastructure.persistence.jpa.repositories.VehicleSubscriptionPersistenceRepository;

import java.util.Optional;

/**
 * Repository adapter that bridges the vehicle subscription domain repository port with Spring Data JPA.
 */
@Repository
public class VehicleSubscriptionRepositoryImpl implements VehicleSubscriptionRepository {

    private final VehicleSubscriptionPersistenceRepository vehicleSubscriptionPersistenceRepository;

    public VehicleSubscriptionRepositoryImpl(VehicleSubscriptionPersistenceRepository vehicleSubscriptionPersistenceRepository) {
        this.vehicleSubscriptionPersistenceRepository = vehicleSubscriptionPersistenceRepository;
    }

    @Override
    public Optional<VehicleSubscription> findById(Long id) {
        return vehicleSubscriptionPersistenceRepository.findById(id)
                .map(VehicleSubscriptionPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public Optional<VehicleSubscription> findBySubscriptionCode(SubscriptionCode subscriptionCode) {
        return vehicleSubscriptionPersistenceRepository.findBySubscriptionCode(subscriptionCode)
                .map(VehicleSubscriptionPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public Optional<VehicleSubscription> findByVehicleVin(VehicleVin vehicleVin) {
        return vehicleSubscriptionPersistenceRepository.findByVehicleVin(vehicleVin)
                .map(VehicleSubscriptionPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public VehicleSubscription save(VehicleSubscription vehicleSubscription) {
        // Convertimos el dominio a entidad, guardamos, y convertimos el resultado de vuelta a dominio
        var entity = VehicleSubscriptionPersistenceAssembler.toPersistenceFromDomain(vehicleSubscription);
        var savedEntity = vehicleSubscriptionPersistenceRepository.save(entity);
        return VehicleSubscriptionPersistenceAssembler.toDomainFromPersistence(savedEntity);
    }

    @Override
    public boolean existsBySubscriptionCode(SubscriptionCode subscriptionCode) {
        return vehicleSubscriptionPersistenceRepository.existsBySubscriptionCode(subscriptionCode);
    }
}