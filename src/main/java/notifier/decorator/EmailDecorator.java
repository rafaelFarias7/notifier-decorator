package notifier.decorator;

import notifier.core.Notifier;

public class EmailDecorator extends NotifierDecorator {

    public EmailDecorator(Notifier notifier) {
        super(notifier);
    }

    @Override
    public void send(String message) {
        super.send(message);
        System.out.println("Enviado também por Email: " + message);
    }
}