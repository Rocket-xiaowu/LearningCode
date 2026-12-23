import java.io.FileOutputStream;
import java.io.IOException;

public class ByteOutputStream {
    public static void main(String[] args) {
//        参数可以是文件名，也可以是文件对象
//        若文件不存在，则创建（父级路径必须存在），若文件存在,则内容会被覆盖
//        第二个参数是追加，true表示追加，false表示覆盖
        try (FileOutputStream fos = new FileOutputStream("Advanced-Java\\IO\\a.txt",true)) {
//            存储是字符，所以数字用字符表示"97"
            fos.write(97); // 写入 'a'
//            写入多个字符,len是写入个数，off是开始位置
            fos.write(new byte[]{'a', 'b', 'c'},1,2);
            fos.write("\r\nByteStream".getBytes());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
