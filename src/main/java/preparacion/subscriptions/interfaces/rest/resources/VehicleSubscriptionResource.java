package preparacion.subscriptions.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Resource para la respuesta de suscripción de vehículo.
 */
@Schema(
        name = "VehicleSubscriptionResponse",
        description = "Información de la suscripción de vehículo",
        example = "{\"id\": 1, \"subscriptionCode\": \"TCS-10001\", \"vehicleVin\": \"JTDBR32E720123456\", \"startDate\": \"2026-01-01\", \"endDate\": \"2027-12-31\"}"
)
public record VehicleSubscriptionResource(
        @Schema(description = "Identificador único de la suscripción", example = "1")
        Long id,

        @Schema(description = "Código de la suscripción", example = "TCS-10001")
        String subscriptionCode,

        @Schema(description = "VIN del vehículo", example = "JTDBR32E720123456")
        String vehicleVin,

        @Schema(description = "Fecha de inicio del servicio", example = "2026-01-01")
        java.time.LocalDate startDate,

        @Schema(description = "Fecha de fin del servicio", example = "2027-12-31")
        java.time.LocalDate endDate,

        @Schema(description = "Estado de la suscripción (calculado)", example = "ACTIVE")
                String subscriptionStatus
) {
}