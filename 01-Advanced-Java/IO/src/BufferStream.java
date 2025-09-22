import java.io.*;

public class BufferStream {
    public static void main(String[] args) throws IOException {
/*        BufferedInputStream bis = new BufferedInputStream(new FileInputStream("Advanced-Java\\IO\\a.txt"));
        BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream("Advanced-Java\\IO\\a-copy.txt"));

        int b;
        while((b=bis.read())!=-1){
            bos.write(b);
        }
        bos.close();
        bis.close();*/

        BufferedReader br = new BufferedReader(new FileReader("Advanced-Java\\IO\\a.txt"));
        BufferedWriter bw = new BufferedWriter(new FileWriter("Advanced-Java\\IO\\a-copy.txt"));
//        读取整行数据（遇到换行结束）,但是不会读取换行
        String line;
        while ((line= br.readLine())!=null){
            bw.write(line);
            bw.newLine();//跨平台通用换行
        }
        br.close();
        bw.close();
    }
}
