package OOPs.lecture2.staticExample;

public class main {
    public static void main(String[] args) {
        humanclass shashank = new humanclass(21, "shashank", 1000, false);
        humanclass adi = new humanclass(21, "aditya", 100000, false);
        humanclass somil = new humanclass(20, "somil", 20000, true);

        System.out.println(humanclass.population);
        System.out.println(humanclass.population);
        System.out.println(humanclass.population);
    }
}
