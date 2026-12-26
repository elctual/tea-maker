package StatePat;

import MVC.TeaMakerModel;

public class BoilingWaterState implements State {
    @Override
    public void fill(TeaMakerModel context, int cups) {}

    @Override
    public void start(TeaMakerModel context) {}

    @Override
    public void boil(TeaMakerModel context) {}

    @Override
    public void reset(TeaMakerModel context) {}

    @Override
    public void timeout(TeaMakerModel context) {
        context.saveToDatabase();
        context.setState(new DoneState());
    }

    @Override
    public String getStateName() {
        return "BOILING WATER";
    }
}