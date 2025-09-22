import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

public class GetConstructor {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        Class<?> student = Class.forName("Student");

//        只能获取公有的
//        Constructor[] constructors = student.getConstructors();

//        获取所有的
//        Constructor[] constructors = student.getDeclaredConstructors();

//        for (Constructor constructor : constructors) {
//            System.out.println(constructor);
//        }

//        获取单个的(根据参数区分)
        Constructor constructor = student.getConstructor(String.class, int.class);
        System.out.println(constructor);

//        获取权限修饰符
        System.out.println(constructor.getModifiers());
//        获取参数
        System.out.println(Arrays.toString(constructor.getParameterTypes()));
//        创建对象
//        私有的构造方法，可以通过反射创建
//        暂时设置权限
        constructor.setAccessible(true);
        System.out.println(constructor.newInstance("张三", 18));
    }
}
