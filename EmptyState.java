package StatePat;

import MVC.TeaMakerModel;

public class EmptyState implements State {
    @Override
    public void fill(TeaMakerModel context, int cups) {
        if (cups > 0) {
            context.setCups(cups);
            context.setState(new IdleState());
        }
    }

    @Override
    public void start(TeaMakerModel context) {
        context.updateViewMessage("Warning: Machine is empty!");
    }

    @Override
    public void boil(TeaMakerModel context) {}

    @Override
    public void reset(TeaMakerModel context) {}

    @Override
    public void timeout(TeaMakerModel context) {}

    @Override
    public String getStateName() {
        return "EMPTY";
    }
}