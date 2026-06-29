package inheritance;
/**
 *  Box
 */
public class Box {

        double w;
        double l;
        double h;

    Box(){
        this.w = w;
        this.l = l;
        this.h = h;
    }

    Box(double side){
        this.w= side;
        this.l=side;
        this.h=side;
    }

    public Box(Box box1) {
        this.w = box1.w;
        this.l = box1.l;
    }
}