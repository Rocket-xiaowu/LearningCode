import java.io.IOException;

public class Student {
    private String name;
    private int age;
    public Student()
    {
    }
    private Student(String name){
        this.name = name;
    }
    protected Student(int age){
        this.age = age;
    }
    public Student(String name, int age)
    {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String setName(String name) throws IOException {
        this.name = name;
        return name;
    }

    public void setAge(int age) {
        this.age = age;
    }
    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
