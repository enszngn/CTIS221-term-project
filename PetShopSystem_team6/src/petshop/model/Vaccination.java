package petshop.model;

import java.time.LocalDate;

// TODO: Auto-generated Javadoc
/**
 * The Class Vaccination.
 */
public class Vaccination {

    /** The vaccine name. */
    private String vaccineName;
    
    /** The date given. */
    private String dateGiven;
    
    /** The next due date. */
    private String nextDueDate;

    /**
     * Instantiates a new vaccination.
     *
     * @param vaccineName the vaccine name
     * @param dateGiven the date given
     * @param nextDueDate the next due date
     */
    public Vaccination(String vaccineName, String dateGiven, String nextDueDate) {
        this.vaccineName = vaccineName;
        this.dateGiven = dateGiven;
        this.nextDueDate = nextDueDate;
    }

    /**
     * Gets the vaccine name.
     *
     * @return the vaccine name
     */
    public String getVaccineName() {
        return vaccineName;
    }

    /**
     * Gets the date given.
     *
     * @return the date given
     */
    public String getDateGiven() {
        return dateGiven;
    }

    /**
     * Gets the next due date.
     *
     * @return the next due date
     */
    public String getNextDueDate() {
        return nextDueDate;
    }

    /**
     * Checks if is due.
     *
     * @return true, if is due
     */
    public boolean isDue() {
        return !LocalDate.parse(nextDueDate).isAfter(LocalDate.now());
    }

    /**
     * To string.
     *
     * @return the string
     */
    @Override
    public String toString() {
        return "Vaccine= " + vaccineName
                + "\nGiven= " + dateGiven
                + "\nNext Due= " + nextDueDate;
    }
}
