package javaapplication7;

interface MessageService {
    void sendMessage(String message);
}

class EmailService implements MessageService {
    @Override
    public void sendMessage(String message) {
        System.out.println("Sending Email: " + message);
    }
}

class SMSService implements MessageService {
    @Override
    public void sendMessage(String message) {
        System.out.println("Sending SMS: " + message);
    }
}

class Notification {
    private MessageService messageService;
    
    public void setMessageService(MessageService messageService) {
        this.messageService = messageService;
    }
    
    public void notify(String message) {
        if (messageService != null) {
            messageService.sendMessage(message);
        } else {
            System.out.println("No message service configured!");
        }
    }
}

public class Bai2 {
    public static void main(String[] args) {
        Notification notification = new Notification();
            
        MessageService emailService = new EmailService();
        notification.setMessageService(emailService);
        notification.notify("Your order has been confirmed!");
        
        MessageService smsService = new SMSService();
        notification.setMessageService(smsService);
        notification.notify("Your OTP code is 123456");
        
        Notification notification2 = new Notification();
        notification2.notify("This won't be sent");
    }
}