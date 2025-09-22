import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;

public class GetMethod {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Class<?> student = Class.forName("Student");
        Method setName = student.getDeclaredMethod("setName", String.class);
        System.out.println(setName);

//        获取方法抛出的异常
        Class<?>[] exceptionTypes = setName.getExceptionTypes();
        System.out.println(Arrays.toString(exceptionTypes));

//        方法的返回值
        Student s = new Student();
        Object o = setName.invoke(s, "张三");
        System.out.println(o);
    }
}
