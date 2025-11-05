public class Guard extends PrisonEntity {
    private String shift;
    private int yearsOfService;

    public Guard(int id, String name, int age, String shift, int yearsOfService) {
        super(id, name, age);
        this.shift = shift;
        this.yearsOfService = yearsOfService;
    }

    @Override
    public void displayDetails() {
        System.out.println("=== Guard Details ===");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Shift: " + shift);
        System.out.println("Years of Service: " + yearsOfService);
    }

    @Override
    public double computeValue(double parameter) {
        return parameter / (1 + yearsOfService * 0.5);
    }
}

