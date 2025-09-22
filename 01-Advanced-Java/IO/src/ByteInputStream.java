import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public class ByteInputStream {
    public static void main(String[] args) throws IOException {
//        文件不存在时报错
        InputStream fis = new FileInputStream("Advanced-Java\\IO\\a.txt");
        int b1;
        while((b1=fis.read())!=-1){
            System.out.print((char)b1);
        }
        fis.close();
    }
}
