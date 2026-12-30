import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;

public class CalenderTest {

    Calender calender = new Calender();

    @Test
    @DisplayName("Check if two events do not overlap")
    public void testNoOverlap() {
        // event 1: 9am - 10am
        // event 2: 11am = 12pm
        Calender.Event event1 = new Calender.Event(900, 1000);
        Calender.Event event2 = new Calender.Event(1100, 1200);

        // should return false (no overlap)
        assertFalse(calender.isOverlapping(event1, event2));
    }

    @Test
    @DisplayName("Check if two events overlap")
    public void testHasOverlap() {
        // event 1: 9am - 11am
        // event 2: 10am - 12pm
        Calender.Event event1 = new Calender.Event(900, 1100);
        Calender.Event event2 = new Calender.Event(1000, 1200);

        // shoulder return true (overlap from 10am - 11am)
        assertTrue(calender.isOverlapping(event1, event2));
    }

    @Test
    @DisplayName("Check that back 2 back events do not overlap")
    public void testBack2BackEvents() {
        // event 1: 9am - 10am
        // event 2: 10am - 11am
        Calender.Event event1 = new Calender.Event(900, 1000);
        Calender.Event event2 = new Calender.Event(1000, 1100);

        // should return false (no overlap)
        assertFalse(calender.isOverlapping(event1, event2));
    }
}
