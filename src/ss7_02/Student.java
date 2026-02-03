package ss7_02;

public class Student {
   private String name;
    public static void main(String[] args) {
        // ====== BIẾN NGUYÊN THỦY ======
        int a = 10;
        int b = a;      // sao chép giá trị

        b = 20;

        System.out.println("Primitive:");
        System.out.println("a = " + a); // 10
        System.out.println("b = " + b); // 20

        // ====== BIẾN THAM CHIẾU ======
        Student s1 = new Student();
        s1.name = "Nam";

        Student s2 = s1; // sao chép địa chỉ

        s2.name = "Hung";

        System.out.println("\nReference:");
        System.out.println("s1.name = " + s1.name); // Hung
        System.out.println("s2.name = " + s2.name); // Hung

//        Đối với biến nguyên thủy
//
//        Khi gán một biến nguyên thủy cho biến khác, giá trị được sao chép
//
//        Mỗi biến có vùng nhớ riêng trong Stack
//
//        Khi thay đổi giá trị của biến này thì biến kia không bị ảnh hưởng



//        Đối với biến tham chiếu
//
//        Khi gán biến tham chiếu cho biến khác, địa chỉ của object được sao chép
//
//        Các biến cùng trỏ đến một object trong Heap
//
//        Khi thay đổi dữ liệu của object thông qua một biến, tất cả các biến tham chiếu đến object đó đều bị ảnh hưởng
    }
}
