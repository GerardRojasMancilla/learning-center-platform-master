package preparacion.shared.domain.model.valueobjects;

import jakarta.persistence.Embeddable;

import java.time.LocalDate;


/*
* Annotation JPA(Jakarta Persistence API)
* it telling to SQL that it is not a new table.
* */
@Embeddable
public record Period(LocalDate startDate, LocalDate endDate) {

    public Period{
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Start date and end date can't be null");
        }
        if(endDate.isBefore(startDate)){
            throw new IllegalArgumentException("End date can't be before start date");
        }
    }

    /**

    @return The value of the state of Period
    */

    public boolean isActive(){
        LocalDate now = LocalDate.now();
        return !now.isBefore(startDate) && !now.isAfter(endDate);
    }

}
