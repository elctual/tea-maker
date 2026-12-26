package StatePat;

import MVC.TeaMakerModel;

public interface State {
    void fill(TeaMakerModel context, int cups);
    void start(TeaMakerModel context);
    void boil(TeaMakerModel context);
    void reset(TeaMakerModel context);
    void timeout(TeaMakerModel context);
    String getStateName();
}