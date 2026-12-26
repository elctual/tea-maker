package Decorator;

public class HealthWarningDecorator extends MessageDecorator {
    public HealthWarningDecorator(MessageDisplay tempMessage) {
        super(tempMessage);
    }

    @Override
    public String getMessage() {
        return tempMessage.getMessage() + " | WARNING: The total number of cups today has reached 10!";
    }
}