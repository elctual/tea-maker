package StatePat;

import MVC.TeaMakerModel;

public class IdleState implements State {
    @Override
    public void fill(TeaMakerModel context, int cups) {}

    @Override
    public void start(TeaMakerModel context) {
        context.setState(new TeaState());
        context.startTimer(2000);
    }

    @Override
    public void boil(TeaMakerModel context) {
        context.setState(new BoilingWaterState());
        context.startTimer(2000);
    }

    @Override
    public void reset(TeaMakerModel context) {
        context.setState(new EmptyState());
    }

    @Override
    public void timeout(TeaMakerModel context) {}

    @Override
    public String getStateName() {
        return "IDLE";
    }
}