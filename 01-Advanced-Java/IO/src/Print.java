import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.Charset;

public class Print {
    public static void main(String[] args) throws FileNotFoundException {
//        PrintStream
//        println();输出，换行，刷新
//        printf();格式化输出
//        print();输出，不换行，不刷新
        PrintStream ps = new PrintStream(new FileOutputStream("Advanced-Java\\IO\\Print.txt"),true, Charset.forName("utf-8"));
//        都是原样写入
        ps.println(97);
        ps.print(true);
        ps.printf("%.2f", 3.1415);
        ps.close();
    }
}
