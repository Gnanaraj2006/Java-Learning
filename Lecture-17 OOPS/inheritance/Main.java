package inheritance;

public class Main {
    public static void main(String[] args) {
        Box box1=new Box();
        Box box2=new Box(box1);

        System.out.println(box1.w +"\n"+box2.w);

    }
}
