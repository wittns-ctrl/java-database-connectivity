package ac.rca.oop.inheritance;

import ac.rca.oop.encapsulation.Person;

public class Student extends Person {
    private String school;
    private String combination;
    private String level;

    public Student () {};

    public Student(String firstName, String lastName, String email, int age, String school, String combination, String level) {
        super(firstName, lastName, email, age);
        this.school = school;
        this.combination = combination;
        this.level = level;
    }

    public String getSchool() {
        return school;
    }

    public void setSchool(String school) {
        this.school = school;
    }

    public String getCombination() {
        return combination;
    }

    public void setCombination(String combination) {
        this.combination = combination;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    @Override
    public String getEmail() {
        return "My email";
    }

    @Override
    public String toString() {
        return "\nStudent{" +
                "\n firstName: '" + this.getFirstName() + '\'' +
                ",\n lastName: '" + this.getLastName() + '\'' +
                ",\n email: '" + this.getEmail() + '\'' +
                ",\n age = " + this.getAge() +
                ",\n school='" + school + '\'' +
                ",\n combination='" + combination + '\'' +
                ",\n level='" + level + '\'' + '\n' +
                '}' + '\n';
    }
}