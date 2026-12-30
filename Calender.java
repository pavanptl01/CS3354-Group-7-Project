public class Calender {

    // Event Class to hold times as integers (ex. 900 for 9:00am, etc)
    public static class Event {
        int startTime;
        int endTime;

        public Event(int startTime, int endTime) {
            this.startTime = startTime;
            this.endTime = endTime;
        }
    }

    // Method to check if two events overlap
    public boolean isOverlapping( Event existingEvent, Event newEvent) {
        if (newEvent.startTime < existingEvent.endTime && newEvent.endTime > existingEvent.startTime) {
            return true; // overlap detected
        }
        return false; // does not overlap
    }
}
