package fr.tours.univ.etu.principalapplication.Model.Durations;

import fr.tours.univ.etu.principalapplication.Model.Employee.Employee;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * EmployeeWorkDuration class representing a model for employee work duration.
 *
 * @author SUPER CODEURS
 * @author Mamadou Djiguissemin COULIBALY
 * @author El hatri Ayoub
 * @author Hachelef Mohamed
 * @author Atouf Yahya
 * @author Guenang Nkinndi Yvan Junior
 *
 * @version 1.0
 * */
public class EmployeeWorkDuration {

    /**
     * An instance of <i>Employee</i>.
     * */
    private Employee employee;

    /**
     * LocalTime representing employee work start time.
     * */
    private LocalTime startTime;

    /**
     * LocalTime representing employee work end time.
     * */
    private LocalTime endTime;

    /**
     * LocalDate start date for employee check in/out.
     * */
    private LocalDate startDate;

    /**
     * LocalDate end date for employee check in/out.
     * */
    private LocalDate endDate;

    /**
     * Total employee work day.
     * */
    private int totalDays;

    /**
     * Expected work duration.
     * */
    private long expectedWorkDuration;

    /**
     * Real work duration.
     * */
    private long actualWorkDuration;

    /**
     * Comfort constructor.
     * @param employee : Employee
     * */
    public EmployeeWorkDuration(Employee employee) {
        this.employee = employee;

        startTime = LocalTime.parse(employee.getArrivalTime(), PrincipalViewUtil.timeFormatter);
        endTime = LocalTime.parse(employee.getDepartureTime(), PrincipalViewUtil.timeFormatter);
        startDate = null;
        endDate = null;
        totalDays = PrincipalViewUtil.ZERO;
        expectedWorkDuration = PrincipalViewUtil.ZERO;
        actualWorkDuration = PrincipalViewUtil.ZERO;
    }

    /**
     * Setter for startDate.
     * @param startDate : LocalDate
     * */
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    /**
     * Setter for endDate.
     * @param endDate : LocalDate
     * */
    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    /**
     * Getter for totalDays.
     * @return {@code totalDays} : int
     * */
    public int getTotalDays(){
        return totalDays;
    }

    /**
     * Getter for expectedWorkDuration.
     * @return {@code expectedWorkDuration} : long
     * */
    public long getExpectedWorkDuration(){
        return expectedWorkDuration;
    }

    /**
     * Getter for actualWorkDuration.
     * @return {@code actualWorkDuration} : long
     * */
    public long getActualWorkDuration(){
        return actualWorkDuration;
    }

    /**
     * Method used to determine total work day.
     * */
    public void determineTotalDays() {
        if (startDate != null && endDate != null) {
            totalDays = (endDate.getDayOfYear() - startDate.getDayOfYear() != PrincipalViewUtil.ZERO) ? endDate.getDayOfYear() - startDate.getDayOfYear() : PrincipalViewUtil.ONE;
        }
    }

    /**
     * Method used to determine expected work duration.
     * */
    public void determineExpectedWorkDuration() {
        expectedWorkDuration = totalDays * (
                (Duration.between(endTime,startTime).toMinutes() > PrincipalViewUtil.ZERO) ?
                        Duration.between(endTime,startTime).toMinutes():
                        Duration.between(startTime,endTime).toMinutes()
        );
    }

    /**
     * Setter for actualWorkDuration.
     * @param actualWorkDuration : long
     * */
    public void setActualWorkDuration(long actualWorkDuration) {
        this.actualWorkDuration = totalDays * actualWorkDuration;
    }



}
