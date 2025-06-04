package fr.tours.univ.etu.principalapplication.Model.CheckInOutIssue;
import fr.tours.univ.etu.principalapplication.Model.Issues.TypeIssue;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalTime;

/***/
public class PointingIncident extends TypeIssue implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Comfort constructor.
     *
     * @param id : Issue ID.
     */
    public PointingIncident(int id) {
        super(id);
    }



    /*private final LocalTime expectedStartTime;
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
    }*/

}
