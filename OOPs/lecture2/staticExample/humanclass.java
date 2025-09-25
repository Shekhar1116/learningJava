package OOPs.lecture2.staticExample;

public class humanclass {
    int age;
    String name;
    int salary;
    boolean married;
    static long population;

    public humanclass(int age, String name, int salary, boolean married) {
        this.age = age;
        this.name = name;
        this.salary = salary;
        this.married = married;
        humanclass.population += 1;
    }
}
