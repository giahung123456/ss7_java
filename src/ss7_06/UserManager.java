package ss7_06;

import java.util.ArrayList;

public class UserManager {
//    public static User[] ArrayList=new User[100];
//    private static int listSize=0;
//
//    public UserManager(User[] arrayList) {
//        ArrayList = arrayList;
//    }
//    public static void addUser(User u){
//        ArrayList[listSize]=u;
//        listSize++;
//    }


// List static: Dữ liệu dùng chung cho toàn hệ thống
public static ArrayList<User> users = new ArrayList<>();

    public static void addUser(User u) {
        users.add(u);
    }
    public static void displayAllUsers()
    {
      for(User u:users){
          System.out.println(u);
      }
    }
    public static boolean checkLogin(String username, String password){
        for(User u:users){
            if(u.getUsername().equals(username) && u.getPassword().equals(password)){
                return true;
            }
        }

        return false;
    }


}
