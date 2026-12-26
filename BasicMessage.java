package Decorator;

public class BasicMessage implements MessageDisplay {
    private String day;
    private String date;
    private String state;

    public BasicMessage(String day, String date, String state) {
        this.day = day;
        this.date = date;
        this.state = state;
    }

    @Override
    public String getMessage() {
        return "Day: " + day + " | Date: " + date + " | State: " + state;
    }
}