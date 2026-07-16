package preparacion.subscriptions.interfaces.rest.transform;

import preparacion.subscriptions.application.commands.CreateVehicleSubscriptionCommand;
import preparacion.subscriptions.interfaces.rest.resources.CreateVehicleSubscriptionResource;

/**
 * Assembler to convert a CreateVehicleSubscriptionResource to a CreateVehicleSubscriptionCommand.
 */
public class CreateVehicleSubscriptionCommandFromResourceAssembler {

    public static CreateVehicleSubscriptionCommand toCommandFromResource(CreateVehicleSubscriptionResource resource) {
        return new CreateVehicleSubscriptionCommand(
                resource.subscriptionCode(),
                resource.vehicleVin(),
                resource.startDate(),
                resource.endDate()
        );
    }
}