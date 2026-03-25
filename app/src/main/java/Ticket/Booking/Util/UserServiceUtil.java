package Ticket.Booking.Util;

import org.mindrot.jbcrypt.BCrypt;

public class UserServiceUtil {
   public static String HashPassword(String plainPassword){
       return BCrypt.hashpw(plainPassword,BCrypt.gensalt());
   }
   public static boolean checkPassword(String HashPassword,String plainPassword){
       return BCrypt.checkpw(plainPassword,HashPassword);
   }

}
