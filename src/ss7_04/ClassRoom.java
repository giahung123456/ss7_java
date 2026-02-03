package ss7_04;

public class ClassRoom {
    private static float classFund;
    private String name;
    public ClassRoom(String name) {
        this.name = name;
    }
    public void payIntoFund(float money){
        classFund+=money;
    }
    public static void display(){
        System.out.println("tổng quỹ lớp: " + classFund);
    }

}
