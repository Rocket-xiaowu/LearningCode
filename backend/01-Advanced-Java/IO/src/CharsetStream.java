import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CharsetStream {
    public static void main(String[] args) throws IOException {
        FileReader fr=new FileReader("Advanced-Java\\IO\\Charset.txt");
        int i;
//        read()方法返回一个int，如果返回-1则表示文件末尾
//        若是英文只读一个字节，若是中文则读取多个字节（编码方式而异）
//        空参方法读取，解码，转换成十进制返回
/*        while ((i=fr.read())!=-1){
            System.out.print((char)i);
        }*/
        char[] chs=new char[2];
//        有参方法读取，解码，转换成十进制并强转成char放入数组，返回读取的字符个数
        while ((i=fr.read(chs))!=-1){
            System.out.print(new String(chs,0,i));
        }

//        write
        FileWriter fw=new FileWriter("Advanced-Java\\IO\\Charset.txt",true);
        fw.write("\nphp是世界上最好的语言");
        fr.close();
        fw.close();
    }
}
