package ss7_06;

public class Main {
    @Override
    public String toString() {
        return "Main{}";
    }

   public static void main(String[] args) {
        User user1=new User(1,"a","123");
        User user2=new User(2,"b","456");
        User user3=new User(3,"c","789");

        UserManager.addUser(user1);
        UserManager.addUser(user2);
        UserManager.addUser(user3);
        for (User u:UserManager.users){
            System.out.printf("%d:%s%n",u.getId(),u.getUsername());

        }
//        UserManager.displayAllUsers();
        System.out.println(UserManager.checkLogin("a","123"));

    }
}
