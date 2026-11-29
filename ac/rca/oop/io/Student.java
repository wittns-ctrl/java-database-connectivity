package ac.rca.oop.io;

import java.io.Serializable;

public class Student implements Serializable {
    public int code;
    public String firstName;
    public String lasName;
    public int age;
    public Student(){}

    public Student(int code, String firstName, String lasName, int age) {
        this.code = code;
        this.firstName = firstName;
        this.lasName = lasName;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student{" +
                "code=" + code +
                ", firstName='" + firstName + '\'' +
                ", lasName='" + lasName + '\'' +
                ", age=" + age +
                '}';
    }
}
