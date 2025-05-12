package fr.tours.univ.etu.principalapplication.ModelsPrincipal.Durations;

import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Emp.Employee;
import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class EmployeeWorkDuration {

    private Employee employee;
    private LocalTime startTime;
    private LocalTime endTime;
    private LocalDate startDate;
    private LocalDate endDate;
    private int totalDays;
    private long expectedWorkDuration;
    private long actualWorkDuration;

    public EmployeeWorkDuration(Employee employee) {
        this.employee = employee;

        startTime = LocalTime.parse(employee.getArrivalTime(), PrincipalUtil.timeFormatter);
        endTime = LocalTime.parse(employee.getDepartureTime(), PrincipalUtil.timeFormatter);
        startDate = null;
        endDate = null;
        totalDays = 0;
        expectedWorkDuration = 0;
        actualWorkDuration = 0;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }
    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public int getTotalDays(){
        return totalDays;
    }

    public long getExpectedWorkDuration(){
        return expectedWorkDuration;
    }

    public long getActualWorkDuration(){
        return actualWorkDuration;
    }

    public void determineTotalDays() {
        if (startDate != null && endDate != null) {
            totalDays = (endDate.getDayOfYear() - startDate.getDayOfYear() != 0) ? endDate.getDayOfYear() - startDate.getDayOfYear() : 1;
        }
    }

    public void determineExpectedWorkDuration() {
        expectedWorkDuration = totalDays * (
                (Duration.between(endTime,startTime).toMinutes() > 0) ?
                        Duration.between(endTime,startTime).toMinutes():
                        Duration.between(startTime,endTime).toMinutes()
        );
    }


    public void setActualWorkDuration(long actualWorkDuration) {
        this.actualWorkDuration = totalDays * actualWorkDuration;
    }



}
