import java.util.Scanner;

class Count{
    static int count=2;
    int instancenum = 0;

    Count(){
        instancenum++;
        count++;
    }
    void display(){
        System.out.println("Instance is "+instancenum);
        System.out.println("Count is "+count);
    }
}

public class Counter {
    public static void main(String[] args) {
        Count c1 = new Count();
        Count c2 = new Count();
        c1.display();
        c2.display();
    }
}
