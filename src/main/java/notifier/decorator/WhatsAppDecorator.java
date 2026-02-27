package notifier.decorator;

import notifier.core.Notifier;

public class WhatsAppDecorator extends NotifierDecorator {

    public WhatsAppDecorator(Notifier notifier) {
        super(notifier);
    }

    @Override
    public void send(String message) {
        super.send(message);
        System.out.println("Enviado também por WhatsApp: " + message);
    }
}