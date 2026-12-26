package Decorator;

public abstract class MessageDecorator implements MessageDisplay {
    protected MessageDisplay tempMessage;

    public MessageDecorator(MessageDisplay tempMessage) {
        this.tempMessage = tempMessage;
    }

    public String getMessage() {
        return tempMessage.getMessage();
    }
}