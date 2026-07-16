package preparacion.subscriptions.interfaces.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid; // Importante para validar el DTO
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody; // ESTE ES EL CORRECTO DE SPRING
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import preparacion.shared.Interfaces.rest.transform.ResponseEntityAssembler;
import preparacion.subscriptions.application.commandservices.VehicleSubscriptionCommandService;
import preparacion.subscriptions.interfaces.rest.resources.CreateVehicleSubscriptionResource;
import preparacion.subscriptions.interfaces.rest.resources.VehicleSubscriptionResource;
import preparacion.subscriptions.interfaces.rest.transform.CreateVehicleSubscriptionCommandFromResourceAssembler;
import preparacion.subscriptions.interfaces.rest.transform.VehicleSubscriptionResourceFromEntityAssembler;

import static org.springframework.util.MimeTypeUtils.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping(value = "/api/v1/vehicle-subscriptions", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Vehicle Subscriptions", description = "Endpoints de gestión de suscripciones de vehículos")
public class VehicleSubscriptionsController {

    private final VehicleSubscriptionCommandService commandService;

    public VehicleSubscriptionsController(VehicleSubscriptionCommandService commandService) {
        this.commandService = commandService;
    }

    @PostMapping
    @Operation(summary = "Crear una nueva suscripción", description = "Crea una suscripción para un vehículo con código, VIN y periodo.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Suscripción creada exitosamente",
                    content = @Content(schema = @Schema(implementation = VehicleSubscriptionResource.class))),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    // Aquí usamos @Valid para que Spring verifique las anotaciones dentro de tu record/clase resource
    // Usamos @RequestBody de org.springframework.web.bind.annotation
    public ResponseEntity<?> createVehicleSubscription(@Valid @RequestBody CreateVehicleSubscriptionResource resource) {

        var command = CreateVehicleSubscriptionCommandFromResourceAssembler.toCommandFromResource(resource);

        var result = commandService.handle(command);

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                VehicleSubscriptionResourceFromEntityAssembler::toResourceFromEntity,
                HttpStatus.CREATED
        );
    }
}