public class GetClassDemo {
    public static void main(String[] args) throws ClassNotFoundException {
//        1.Class.forName(包名+类名)
        System.out.println(Class.forName("Student"));
//        2.类名.class
        System.out.println(Student.class);
//        3.对象.getClass()
        System.out.println(new Student("张三",18).getClass());
    }
}
