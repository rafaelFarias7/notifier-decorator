package notifier.core;

public class BasicNotifier implements Notifier {

    @Override
    public void send(String message) {
        System.out.println("Mensagem enviada (base): " + message);
    }
}