package petshop.model;

import java.time.LocalDate;

// Vaccination record. Pet has-a list of vaccinations. Dates are written as yyyy-MM-dd.
public class Vaccination {

    private String vaccineName;
    private String dateGiven;
    private String nextDueDate;

    // Creates a vaccination record.
    // The dates are not checked here; a wrong format causes an error
    // later in isDue().
    // Note: nextDueDate can be before dateGiven; this is not checked.
    public Vaccination(String vaccineName, String dateGiven, String nextDueDate) {
        this.vaccineName = vaccineName;
        this.dateGiven = dateGiven;
        this.nextDueDate = nextDueDate;
    }

    // Returns the vaccine name.
    public String getVaccineName() {
        return vaccineName;
    }

    // Returns the date the vaccine was given.
    public String getDateGiven() {
        return dateGiven;
    }

    // Returns the date of the next dose.
    public String getNextDueDate() {
        return nextDueDate;
    }

    // Checks if the next dose must be given now: the due date is today or in the past.
    // Error: if the date is not in yyyy-MM-dd format, it gives an error.
    // Note: a due date of today returns true. The result changes from day to day.
    public boolean isDue() {
        return !LocalDate.parse(nextDueDate).isAfter(LocalDate.now());
    }

    // Returns the vaccination as text.
    @Override
    public String toString() {
        return vaccineName + " (given: " + dateGiven + ", next: " + nextDueDate + ")";
    }
}
