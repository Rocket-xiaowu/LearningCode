import java.io.*;

record Student(String name, int age, double score) implements Serializable {
}
public class SerializeStream {
    public static void main(String[] args) throws Exception {
        Student s = new Student("张三", 18,90);
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("Advanced-Java\\IO\\Serialize.txt"));
        oos.writeObject(s);
        oos.close();

//        读取（反序列化）
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("Advanced-Java\\IO\\Serialize.txt"));
        Object obj = ois.readObject();
        Student s1 = (Student) obj;
        System.out.println(s1.name() + " " + s1.age() + " " + s1.score());
    }
}
