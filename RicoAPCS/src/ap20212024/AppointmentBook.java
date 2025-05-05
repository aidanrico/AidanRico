package ap20212024;

public class AppointmentBook {
    
    private boolean isMinuteFree(int period, int minute) { return false; }
    private void reserveBlock(int period, int startMinute, int duration) { }

    
    public int findFreeBlock(int period, int duration) {
        for (int start = 0; start <= 60 - duration; start++) {
            boolean allFree = true;
            for (int i = 0; i < duration; i++) {
                if (!isMinuteFree(period, start + i)) {
                    allFree = false;
                    break;
                }
            }
            if (allFree) {
                return start;
            }
        }
        return -1;
    }

    
    public boolean makeAppointment(int startPeriod, int endPeriod, int duration) {
        for (int period = startPeriod; period <= endPeriod; period++) {
            int startMinute = findFreeBlock(period, duration);
            if (startMinute != -1) {
                reserveBlock(period, startMinute, duration);
                return true;
            }
        }
        return false;
    }
}