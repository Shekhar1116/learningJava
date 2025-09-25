package OOPs.lecture3;

public class Box {
    double l;
    double w;
    double h;

    Box(){
       this.h = -1;
       this.w = -1;
       this.l = -1;
    }
    // creating a cube
    // now calling the constructor

    Box(double side){
        this.w = side;
        this.l = side;
        this.h = side;
    }

    Box(double l, double w, double h) {
        this.l = l;
        this.w = w;
        this.h = h;
    }
    Box(Box old){
        this.h = old.h;
        this.w = old.w;
        this.l = old.l;
    }
    public void information(){
        System.out.println("running the box");
    }
}
