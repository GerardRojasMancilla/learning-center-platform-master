package preparacion.subscriptions.application.internal.commandservices;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import preparacion.shared.application.result.ApplicationError;
import preparacion.shared.application.result.Result;
import preparacion.shared.domain.model.valueobjects.Period;
import preparacion.subscriptions.application.commands.CreateVehicleSubscriptionCommand;
import preparacion.subscriptions.application.commandservices.VehicleSubscriptionCommandService;
import preparacion.subscriptions.domain.model.aggregates.VehicleSubscription;
import preparacion.subscriptions.domain.model.valueobjects.SubscriptionCode;
import preparacion.subscriptions.domain.model.valueobjects.VehicleVin;
import preparacion.subscriptions.domain.repositories.VehicleSubscriptionRepository;

/**
 * Application service that executes vehicle subscription commands.
 * @author [Tu Nombre y Apellido]
 */
@Service
public class VehicleSubscriptionCommandServiceImpl implements VehicleSubscriptionCommandService {

    private final VehicleSubscriptionRepository vehicleSubscriptionRepository;

    public VehicleSubscriptionCommandServiceImpl(VehicleSubscriptionRepository vehicleSubscriptionRepository) {
        this.vehicleSubscriptionRepository = vehicleSubscriptionRepository;
    }

    @Override
    @Transactional
    public Result<VehicleSubscription, ApplicationError> handle(CreateVehicleSubscriptionCommand command) {

        // 1. Validar si el código de suscripción ya existe
        var subscriptionCode = new SubscriptionCode(command.subscriptionCode());
        if (vehicleSubscriptionRepository.existsBySubscriptionCode(subscriptionCode)) {
            return Result.failure(ApplicationError.conflict("VehicleSubscription",
                    "Subscription with code '%s' already exists".formatted(command.subscriptionCode())));
        }

        // 2. Crear el agregado de dominio
        // Nota: Asegúrate de tener un factory method o constructor en tu entidad VehicleSubscription
        try {
            var period = new Period(command.startDate(), command.endDate());
            var vehicleVin = new VehicleVin(command.vehicleVin());

            var subscription = new VehicleSubscription(subscriptionCode, vehicleVin, period);

            // 3. Persistir usando el repositorio
            var savedSubscription = vehicleSubscriptionRepository.save(subscription);

            return Result.success(savedSubscription);

        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("create-vehicle-subscription", e.getMessage()));
        }
    }
}