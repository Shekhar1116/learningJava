package OOPs.lecture3;

public class BoxPrice extends boxWeight {
    double cost;

    BoxPrice(){
        super();
        this.cost = -1;
    }
    BoxPrice(BoxPrice other){
        super();
        this.cost = other.cost;
    }

    public BoxPrice(double l, double w, double h, double x, double cost) {
        super(l, w, h, x);
        this.cost = cost;
    }

    public BoxPrice(double side, double x, double cost) {
        super(side, x);
        this.cost = cost;
    }
}
