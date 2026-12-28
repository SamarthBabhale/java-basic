package org.example;

public class EmailService implements NotificationService{

    @Override
    public void send(String msg) {
        System.out.println(msg);
    }
    public static class SmsService implements NotificationService{

        @Override
        public void send(String msg) {
            System.out.println(msg);
        }
    }

    public static void main(String[] args) {
        NotificationService notificationService;
        notificationService=new EmailService();
        notificationService.send("hello guys from email");
        notificationService=new SmsService();
        notificationService.send("from SMS");
    }
}
