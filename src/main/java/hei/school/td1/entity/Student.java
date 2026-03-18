package hei.school.td1.entity;  // ou .model

public class Student {
    private String reference;
    private String firstName;
    private String lastName;
    private int age;

    // Constructeurs (par défaut et avec paramètres)
    public Student() {}

    public Student(String reference, String firstName, String lastName, int age) {
        this.reference = reference;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    // Getters et setters (obligatoires pour la désérialisation JSON)
    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
}