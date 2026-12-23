package TCP;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ReceiveMessage {
    public static void main(String[] args) throws IOException {
//        1.创建对象
        ServerSocket ss=new ServerSocket(10086);
//        2.监听客户端链接
        Socket s=ss.accept();
//        获取输入流
        byte[] b=new byte[1024];
        int len=s.getInputStream().read(b);
//        释放源
        s.close();//断开与服务器的连接
        ss.close();//释放服务器
        System.out.println(new String(b,0,len));
    }
}
