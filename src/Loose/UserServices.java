package Loose;

public class UserServices {
    NotificationServices notificationServices;


    public UserServices(NotificationServices notificationServices){
        this.notificationServices = notificationServices;
    }

    public void emailnotfy(String message){
        notificationServices.send("Notification " + message);
    }
}
