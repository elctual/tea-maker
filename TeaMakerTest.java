import Decorator.BasicMessage;
import Decorator.HealthWarningDecorator;
import Decorator.MessageDisplay;
import MVC.TeaMakerModel;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Checks the state transitions and the decorator. No database is needed. */
public class TeaMakerTest {

    @Test
    public void fillingAnEmptyMachineMakesItIdle() {
        TeaMakerModel model = new TeaMakerModel();
        model.fill(3);
        assertEquals("IDLE", model.getState().getStateName());
    }

    @Test
    public void fillingWithZeroOrNegativeCupsIsIgnored() {
        TeaMakerModel model = new TeaMakerModel();
        model.fill(0);
        model.fill(-2);
        assertEquals("EMPTY", model.getState().getStateName());
    }

    @Test
    public void startingAnEmptyMachineOnlyWarnsObservers() {
        TeaMakerModel model = new TeaMakerModel();
        String[] warning = {""};
        model.attach(m -> warning[0] = m.getLastWarning());
        model.start();
        assertTrue(warning[0].contains("empty"));
        assertEquals("EMPTY", model.getState().getStateName());
    }

    @Test
    public void healthWarningIsAddedToTheBasicMessage() {
        MessageDisplay basic = new BasicMessage("MONDAY", "2025-12-22", "DONE");
        String decorated = new HealthWarningDecorator(basic).getMessage();
        assertTrue(decorated.startsWith(basic.getMessage()));
        assertTrue(decorated.contains("WARNING"));
    }
}
