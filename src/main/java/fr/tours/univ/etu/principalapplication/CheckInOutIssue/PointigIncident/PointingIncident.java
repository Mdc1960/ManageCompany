package fr.tours.univ.etu.principalapplication.CheckInOutIssue.PointigIncident;
import java.time.LocalTime;

/***/
public class PointingIncident {
    private final LocalTime expectedStartTime;
    private final LocalTime expectedEndTime;
    private final int lateToleranceMinute;
    private final int earlyLeaveToleranceMinutes;

    public PointingIncident(LocalTime expectedStartTime, LocalTime expectedEndTime, int lateToleranceMinute, int earlyLeaveToleranceMinutes){
        this.expectedStartTime = expectedStartTime;
        this.expectedEndTime = expectedEndTime;
        this.lateToleranceMinute = lateToleranceMinute;
        this.earlyLeaveToleranceMinutes = earlyLeaveToleranceMinutes;
    }

    public boolean isLate(LocalTime arrivalTime){
        LocalTime latestAllowed = expectedStartTime.plusMinutes(lateToleranceMinute);
        return arrivalTime.isAfter(latestAllowed);
    }

    public boolean isEarlyLeave(LocalTime leaveTime){
        LocalTime earliestAllowed = expectedEndTime.minusMinutes(earlyLeaveToleranceMinutes);
        return leaveTime.isBefore(earliestAllowed);
    }

}
