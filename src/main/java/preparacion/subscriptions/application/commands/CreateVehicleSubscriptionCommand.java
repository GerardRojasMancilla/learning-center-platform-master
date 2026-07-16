package preparacion.subscriptions.application.commands;

/**
 * Command para crear una nueva suscripción de vehículo.
 *
 * @param subscriptionCode El código único de la suscripción. No puede ser null o blanco.
 * @param vin El número de identificación vehicular (VIN). No puede ser null o blanco.
 * @param startDate La fecha de inicio del servicio.
 * @param endDate La fecha de fin del servicio.
 */
public record CreateVehicleSubscriptionCommand(String subscriptionCode, String vehicleVin,
                                               java.time.LocalDate startDate,
                                               java.time.LocalDate endDate) {

    /**
     * Constructor compacto: Valida la integridad de los datos antes de procesar.
     */
    public CreateVehicleSubscriptionCommand {
        if (subscriptionCode == null || subscriptionCode.isBlank()) {
            throw new IllegalArgumentException("subscriptionCode cannot be null or blank");
        }
        if (vehicleVin == null || vehicleVin.isBlank()) {
            throw new IllegalArgumentException("vin cannot be null or blank");
        }
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Start date and end date are required");
        }
        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("End date cannot be before start date");
        }
    }
}