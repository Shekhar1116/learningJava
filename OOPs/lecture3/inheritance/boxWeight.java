package OOPs.lecture3;

public class boxWeight extends Box {
    double weight;


    // creating a constructor
    public boxWeight(){
        this.weight = -1;
    }

    public boxWeight(double w){
        this.weight = w;
    }
    public boxWeight( double l , double w, double h,  double x){
        super(l , w, h); // it is just calling the parent class constructor
        this.weight = x;

    }
    public boxWeight(double side , double x){
        super(side);
        this.weight = x;

    }
}
