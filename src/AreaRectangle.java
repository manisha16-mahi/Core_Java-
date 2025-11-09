import java.util.Scanner;

public class AreaRectangle {

    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        System.out.print("enter length of rectangle: ");
        double length = sc.nextDouble();
        System.out.println("length is: " + length);
        System.out.print("enter Breadth of rectangle: ");
        double breadth = sc.nextDouble();
        System.out.println("breadth is: " + breadth);

        double Area = length * breadth;
        System.out.println("Area of rectangle is :" + Area);


    }
}
