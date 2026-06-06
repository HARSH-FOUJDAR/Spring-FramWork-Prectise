package Tight;
import Loose.NotificationServices;
import Loose.EmailNotification;



class Main{
    public static void main(String[] args){
        //Tight
//        UserServices userService = new UserServices();
//        userService.notifyUser("Order Placed");
         //Slow
        NotificationServices emailservice = new EmailNotification();
        Loose.UserServices  userservicess = new Loose.UserServices(emailservice);
        userservicess.emailnotfy("Order start With Loose ");
    }
}