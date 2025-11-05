public class Prisoner extends PrisonEntity {
    private String crimeType;
    private int sentenceYears;

    public Prisoner(int id, String name, int age, String crimeType, int sentenceYears) {
        super(id, name, age);
        this.crimeType = crimeType;
        this.sentenceYears = sentenceYears;
    }

    @Override
    public void displayDetails() {
        System.out.println("=== Prisoner Details ===");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Crime Type: " + crimeType);
        System.out.println("Sentence (years): " + sentenceYears);
    }

    @Override
    public double computeValue(double parameter) {
        double riskMultiplier = crimeType.equalsIgnoreCase("violent") ? 2.0 : 1.0;
        return parameter * sentenceYears * riskMultiplier;
    }
}

