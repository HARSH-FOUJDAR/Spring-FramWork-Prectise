package Tight;
class UserServices {
    NotificationServices notificationservices = new NotificationServices();

    public void notifyUser(String message) {
        notificationservices.send("Notification Hello " + message);
    }
}
