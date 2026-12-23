package TCP;

import java.io.IOException;
import java.net.Socket;

public class SendMessage {
    public static void main(String[] args) throws IOException {
//        1.创建对象
        Socket s=new Socket("127.0.0.1",10086);

//        2.获取输出流，发送数据
        s.getOutputStream().write("hello".getBytes());

//        释放源
        s.close();
    }
}
