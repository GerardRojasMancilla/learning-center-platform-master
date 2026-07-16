package preparacion.subscriptions.application.commandservices;

import preparacion.shared.application.result.ApplicationError;
import preparacion.shared.application.result.Result;
import preparacion.subscriptions.application.commands.CreateVehicleSubscriptionCommand;
import preparacion.subscriptions.domain.model.aggregates.VehicleSubscription;

/**
 * Application service contract for commands over the {@link VehicleSubscription} aggregate.
 * @author [Tu Nombre y Apellido]
 */
public interface VehicleSubscriptionCommandService {

    /**
     * Handles the creation of a vehicle subscription.
     *
     * @param command Command containing the initial subscription data (code, VIN, dates).
     * @return A Result containing the created VehicleSubscription or an ApplicationError.
     * @see CreateVehicleSubscriptionCommand
     */
    Result<VehicleSubscription, ApplicationError> handle(CreateVehicleSubscriptionCommand command);
}