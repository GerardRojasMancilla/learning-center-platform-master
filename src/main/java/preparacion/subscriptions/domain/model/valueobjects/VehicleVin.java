package preparacion.subscriptions.domain.model.valueobjects;

/*
* vehicleVin (String, único, obligatorio y de 17 caracteres)
*
* */
public record VehicleVin(String vin) {
    public VehicleVin{
        if(vin== null || vin.length() != 17 ){
            throw new IllegalArgumentException("Invalid format");
        }


    }

    public String getVin(){
        return vin;
    }
}
