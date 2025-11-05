public class Warden extends PrisonEntity {
    private int experienceYears;
    private int staffSupervised;

    public Warden(int id, String name, int age, int experienceYears, int staffSupervised) {
        super(id, name, age);
        this.experienceYears = experienceYears;
        this.staffSupervised = staffSupervised;
    }

    @Override
    public void displayDetails() {
        System.out.println("=== Warden Details ===");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Experience (years): " + experienceYears);
        System.out.println("Staff Supervised: " + staffSupervised);
    }

    @Override
    public double computeValue(double parameter) {
        return parameter * (experienceYears + (staffSupervised * 0.5));
    }
}


