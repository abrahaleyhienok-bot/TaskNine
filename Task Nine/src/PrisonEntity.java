public abstract class PrisonEntity {
    protected int id;
    protected String name;
    protected int age;

    public PrisonEntity(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public abstract void displayDetails();

    public double computeValue(double parameter) {
        return parameter * 1.5;
    }
}

