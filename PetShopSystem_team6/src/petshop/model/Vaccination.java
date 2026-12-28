package petshop.model;

import java.time.LocalDate;

public class Vaccination {

    private String vaccineName;
    private String dateGiven;
    private String nextDueDate;

    public Vaccination(String vaccineName, String dateGiven, String nextDueDate) {
        this.vaccineName = vaccineName;
        this.dateGiven = dateGiven;
        this.nextDueDate = nextDueDate;
    }

    public String getVaccineName() {
        return vaccineName;
    }

    public String getDateGiven() {
        return dateGiven;
    }

    public String getNextDueDate() {
        return nextDueDate;
    }

    public boolean isDue() {
        return !LocalDate.parse(nextDueDate).isAfter(LocalDate.now());
    }

    @Override
    public String toString() {
        return vaccineName + " (given: " + dateGiven + ", next: " + nextDueDate + ")";
    }
}
