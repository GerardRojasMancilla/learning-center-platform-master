package preparacion.subscriptions.interfaces.rest.resources;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Resource para la creación de una suscripción de vehículo.
 */
@Schema(
        name = "CreateVehicleSubscriptionRequest",
        description = "Request payload para crear una nueva suscripción de vehículo",
        example = "{\"subscriptionCode\": \"TCS-10001\", \"vehicleVin\": \"JTDBR32E720123456\", \"startDate\": \"2026-01-01\", \"endDate\": \"2027-12-31\"}"
)
public record CreateVehicleSubscriptionResource(
        @Schema(description = "Código único de la suscripción (formato TCS-XXXXX)", example = "TCS-10001")
        String subscriptionCode,

        @Schema(description = "VIN del vehículo (17 caracteres)", example = "JTDBR32E720123456")
        String vehicleVin,

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd") // <--- AGREGA ESTO
        @Schema(description = "Fecha de inicio del servicio", example = "2026-01-01")
        java.time.LocalDate startDate,

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd") // <--- AGREGA ESTO
        @Schema(description = "Fecha de fin del servicio", example = "2027-12-31")
        java.time.LocalDate endDate
) {
    public CreateVehicleSubscriptionResource {
        /*
        if (subscriptionCode == null || subscriptionCode.isBlank()) {
            throw new IllegalArgumentException("subscriptionCode is required");
        }
        if (vehicleVin == null || vehicleVin.isBlank() || vehicleVin.length() != 17) {
            throw new IllegalArgumentException("vehicleVin must be 17 characters long");
        }
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Start date and end date are required");
        }
        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("End date cannot be before start date");
        }
        */

    }
}