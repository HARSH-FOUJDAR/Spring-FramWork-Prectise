package Loose;


import java.awt.*;

@Component
public class EmailNotification implements NotificationServices {
    public void  send(String message){
        System.out.print("Email: " + message);
    }
}
