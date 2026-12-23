import java.lang.reflect.Field;
import java.util.Arrays;

public class GetFiled {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchFieldException, IllegalAccessException {
        Class<?> student = Class.forName("Student");
        Field[] declaredFields = student.getDeclaredFields();
        System.out.println(Arrays.toString(declaredFields));

        Field name = student.getDeclaredField("name");
        Student s = new Student("张三", 18);
        name.setAccessible(true);
        System.out.println(name.get(s));
    }
}
