package preparacion.subscriptions.application.queries;

/**
 * Query para obtener una suscripción por su identificador único.
 * @param id El ID interno de la suscripción.
 */
public record GetVehicleSubscriptionByIdQuery(Long id) {
    public GetVehicleSubscriptionByIdQuery {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("id cannot be null or less than 1");
        }
    }
}