package theater;

import junit.framework.TestCase;

public class PlayTest extends TestCase {
    public void testPlayStoresNameAndType() {
        Play play = new Play("Hamlet", "tragedy");
        assertEquals("Hamlet", play.getName());
        assertEquals("tragedy", play.getType());
    }

}