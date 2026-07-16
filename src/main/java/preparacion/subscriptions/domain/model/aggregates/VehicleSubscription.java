package preparacion.subscriptions.domain.model.aggregates;

import lombok.Getter;
import lombok.Setter;
import preparacion.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import preparacion.shared.domain.model.valueobjects.Period;
import preparacion.subscriptions.domain.model.valueobjects.SubscriptionCode;
import preparacion.subscriptions.domain.model.valueobjects.VehicleVin;

import java.util.Objects;

public class VehicleSubscription extends AbstractDomainAggregateRoot<VehicleSubscription> {

    @Getter @Setter
    private Long id;

    // Atributos obligatorios según requerimientos
    private SubscriptionCode subscriptionCode;
    private VehicleVin vehicleVin;
    private Period servicePeriod;

    // Atributo nullable para seguimiento operativo
    @Getter
    private Long lastAssistanceRequestId;

    // --- CONSTRUCTORES ---

    // Constructor para persistencia (usado por JPA)
    public VehicleSubscription(Long id, SubscriptionCode subscriptionCode, VehicleVin vehicleVin, Period servicePeriod) {
        this.id = id;
        this.subscriptionCode = Objects.requireNonNull(subscriptionCode, "subscriptionCode must not be null");
        this.vehicleVin = Objects.requireNonNull(vehicleVin, "vehicleVin must not be null");
        this.servicePeriod = Objects.requireNonNull(servicePeriod, "servicePeriod must not be null");
        this.lastAssistanceRequestId = null;
    }

    // Constructor para lógica de negocio se usa mas 90%
    public VehicleSubscription(SubscriptionCode subscriptionCode, VehicleVin vehicleVin, Period servicePeriod) {
        this(null, subscriptionCode, vehicleVin, servicePeriod);
    }

    // Constructor desde primitivos (para controladores/servicios)
    public VehicleSubscription(String code, String vin, Period servicePeriod) {
        this(new SubscriptionCode(code), new VehicleVin(vin), servicePeriod);
    }

    public static VehicleSubscription create(String code, String vin, Period servicePeriod) {
        return new VehicleSubscription(code, vin, servicePeriod);
    }

    // --- LÓGICA DE NEGOCIO (El "corazón" del enunciado) ---

    /**
     * Regla: Una suscripción es elegible si está activa y no tiene asistencia en proceso.
     */
    public boolean isEligibleForAssistance() {
        return servicePeriod.isActive() && this.lastAssistanceRequestId == null;
    }

    /**
     * Regla: Actualizar la referencia de asistencia (seguimiento operativo).
     */
    public void assignAssistance(Long assistanceRequestId) {
        if (!isEligibleForAssistance()) {
            throw new IllegalStateException("Subscription is not eligible for assistance");
        }
        this.lastAssistanceRequestId = assistanceRequestId;
    }

    // --- GETTERS DELEGADOS ---

    public String getSubscriptionCode() {
        return subscriptionCode.getCode();
    }

    public String getVehicleVin() {
        return vehicleVin.getVin();
    }

    public Period getServicePeriod() {
        return servicePeriod;
    }

    // Agrega esto en tu clase VehicleSubscription para que el Assembler pueda acceder a los objetos
    public SubscriptionCode getSubscriptionCodeObject() {
        return this.subscriptionCode;
    }

    /**
     * Calcula el estado de la suscripción dinámicamente.
     * No se persiste en base de datos.
     */
    public String getSubscriptionStatus() {
        return this.servicePeriod.isActive() ? "ACTIVE" : "EXPIRED";
    }

    public VehicleVin getVehicleVinObject() {
        return this.vehicleVin;
    }

    // Asegúrate de tener este setter, ya que la entidad lo necesita
    public void setLastAssistanceRequestId(Long lastAssistanceRequestId) {
        this.lastAssistanceRequestId = lastAssistanceRequestId;
    }
}