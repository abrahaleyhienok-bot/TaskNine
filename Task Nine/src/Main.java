public class Main {
    public static void main(String[] args) {
        Prisoner prisoner = new Prisoner(1, "John Smith", 35, "Violent", 10);
        Guard guard = new Guard(2, "Haile Samuel", 40, "Night", 12);
        Warden warden = new Warden(3, "Dwayne Nelson", 50, 20, 15);

        System.out.println("=== PRISON MANAGEMENT SYSTEM ===\n");

        prisoner.displayDetails();
        System.out.println("Computed Risk Level: " + prisoner.computeValue(5));
        System.out.println();

        guard.displayDetails();
        System.out.println("Computed Workload Score: " + guard.computeValue(10));
        System.out.println();

        warden.displayDetails();
        System.out.println("Computed Leadership Score: " + warden.computeValue(8));
    }
}


