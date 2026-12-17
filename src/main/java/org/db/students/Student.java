package org.db.students;

public class Student {
    private final Long id;
    private final String surname;
    private final String name;
    private final String course;
    private final String city;
    private final Integer age;

    public Student(Long id, String surname, String name, String course, String city, Integer age) {
        this.id = id;
        this.surname = surname;
        this.name = name;
        this.course = course;
        this.city = city;
        this.age = age;
    }

    public Long getId() { return id; }
    public String getSurname() { return surname; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public String getCity() { return city; }
    public Integer getAge() { return age; }

    @Override
    public String toString() {
        return "Student{surname='" + surname + "', name='" + name +
                "', course='" + course + "', city='" + city + "', age=" + age + "}";
    }
}