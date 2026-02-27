# Decorator - Notifier (Java)

Projeto simples para demonstrar o padrão de projeto estrutural **Decorator**.

## Ideia do exemplo
Existe um notificador básico que envia uma mensagem.
Depois, eu consigo "incrementar" o envio com novos canais (Email, SMS, WhatsApp) sem criar várias subclasses, apenas "encapando" o objeto.

## Como executar (terminal)
Dentro da pasta do projeto:

javac -d out src/main/java/notifier/core/*.java src/main/java/notifier/decorator/*.java src/main/java/notifier/Main.java
java -cp out notifier.Main

## Saída esperada (exemplo)
- Mensagem enviada (base)
- Enviado também por Email
- Enviado também por SMS
- Enviado também por WhatsApp