package notifier;

import notifier.core.BasicNotifier;
import notifier.core.Notifier;
import notifier.decorator.EmailDecorator;
import notifier.decorator.SmsDecorator;
import notifier.decorator.WhatsAppDecorator;

public class Main {
    public static void main(String[] args) {

        Notifier notifier = new BasicNotifier();

        // Você vai "encapando" o objeto com novos comportamentos
        notifier = new EmailDecorator(notifier);
        notifier = new SmsDecorator(notifier);
        notifier = new WhatsAppDecorator(notifier);

        notifier.send("Teste do padrão Decorator");
    }
}