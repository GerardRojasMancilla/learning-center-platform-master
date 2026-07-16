package preparacion.subscriptions.infrastructure.persistence.jpa.configurations;


import jakarta.transaction.Transactional;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import preparacion.shared.domain.model.valueobjects.Period;
import preparacion.subscriptions.domain.model.aggregates.VehicleSubscription;
import preparacion.subscriptions.domain.model.valueobjects.SubscriptionCode;
import preparacion.subscriptions.domain.model.valueobjects.VehicleVin;
import preparacion.subscriptions.domain.repositories.VehicleSubscriptionRepository;
import preparacion.subscriptions.infrastructure.persistence.jpa.assemblers.VehicleSubscriptionPersistenceAssembler;
import preparacion.subscriptions.infrastructure.persistence.jpa.repositories.VehicleSubscriptionPersistenceRepository;

import java.time.LocalDate;
import java.util.List;

@Component
public class DataSeeder {

    private final VehicleSubscriptionPersistenceRepository repository;

    public DataSeeder(VehicleSubscriptionPersistenceRepository repository) {
        this.repository = repository;
    }

    @EventListener(ApplicationReadyEvent.class)
    @Transactional
    public void seedData() {
        // Usamos count() == 0, pero aseguramos que la transacción sea limpia
        if (repository.count() == 0) {

            // PASO CLAVE: Usamos 'null' para el ID, dejando que la BD lo genere automáticamente
            List<VehicleSubscription> domainSubscriptions = List.of(
                    new VehicleSubscription(null, new SubscriptionCode("TCS-10001"), new VehicleVin("JTDBR32E720123456"), new Period(LocalDate.of(2026, 1, 1), LocalDate.of(2027, 12, 31))),
                    new VehicleSubscription(null, new SubscriptionCode("TCS-10002"), new VehicleVin("2T1BURHE5JC654321"), new Period(LocalDate.of(2026, 1, 1), LocalDate.of(2028, 6, 15))),
                    new VehicleSubscription(null, new SubscriptionCode("TCS-10003"), new VehicleVin("JTDKN3DU8A0123456"), new Period(LocalDate.of(2024, 1, 1), LocalDate.of(2025, 1, 1))),
                    new VehicleSubscription(null, new SubscriptionCode("TCS-10004"), new VehicleVin("5YFBURHE6JP987654"), new Period(LocalDate.of(2026, 1, 1), LocalDate.of(2029, 1, 20)))
            );

            var persistenceEntities = domainSubscriptions.stream()
                    .map(VehicleSubscriptionPersistenceAssembler::toPersistenceFromDomain)
                    .toList();

            repository.saveAll(persistenceEntities);
            System.out.println(">>> Data Seeding completado exitosamente con IDs autogenerados.");
        } else {
            System.out.println(">>> La tabla ya tiene datos. El seeding fue omitido.");
        }
    }
}