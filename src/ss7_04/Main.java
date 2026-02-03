package ss7_04;

public class Main {
   public static void main(String[] args) {
      ClassRoom a=new ClassRoom("a");
      ClassRoom b=new ClassRoom("b");
      ClassRoom c=new ClassRoom("c");
      ClassRoom d=new ClassRoom("d");

      a.payIntoFund(200);
      b.payIntoFund(300);
      c.payIntoFund(400);
      d.payIntoFund(500);
      b.payIntoFund(600);
      ClassRoom.display();
   }


}
