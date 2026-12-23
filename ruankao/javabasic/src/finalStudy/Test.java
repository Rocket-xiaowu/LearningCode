package finalStudy;
//final：最终
final class A{
//    final类无法被继承
}
class B{
//final修饰最终方法
    public final void fun(){
//        最终方法无法被子类型覆盖修改，只能使用
    }

//  final还可以用来定义常量，因为常量无法被修改，类似const
//    常量的初始化可以在构造函数中（C语言必须在声明的时候初始化）
//    初始化的位置可以是声明的时候，也可以是在构造函数中，其他地方都不行
    private final String MY_NAME="Rocket";
}
public class Test {
}
