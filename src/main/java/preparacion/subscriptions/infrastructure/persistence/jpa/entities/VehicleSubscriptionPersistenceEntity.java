package preparacion.subscriptions.infrastructure.persistence.jpa.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import preparacion.shared.domain.model.valueobjects.Period;
import preparacion.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import preparacion.subscriptions.domain.model.valueobjects.SubscriptionCode;
import preparacion.subscriptions.domain.model.valueobjects.VehicleVin;
import preparacion.subscriptions.infrastructure.persistence.jpa.converters.SubscriptionCodePersistenceConverter;
import preparacion.subscriptions.infrastructure.persistence.jpa.converters.VehicleVinPersistenceConverter;

/**
 * JPA persistence entity for vehicle subscriptions.
 */
@Entity
@Table(name = "vehicle_subscriptions")
@Getter
@Setter
@NoArgsConstructor
public class VehicleSubscriptionPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Convert(converter = SubscriptionCodePersistenceConverter.class)
    @Column(name = "subscription_code", nullable = false, unique = true)
    private SubscriptionCode subscriptionCode;

    @Convert(converter = VehicleVinPersistenceConverter.class)
    @Column(name = "vehicle_vin", nullable = false, unique = true)
    private VehicleVin vehicleVin;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "startDate", column = @Column(name = "start_date", nullable = false)),
            @AttributeOverride(name = "endDate", column = @Column(name = "end_date", nullable = false))
    })
    private Period servicePeriod;

    @Column(name = "last_assistance_request_id")
    private Long lastAssistanceRequestId;
}