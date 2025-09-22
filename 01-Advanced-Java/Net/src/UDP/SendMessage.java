package UDP;

import java.io.IOException;
import java.net.*;

public class SendMessage {
    public static void main(String[] args) throws IOException {
//        创建对象
//        参数是发送的端口，可以指定，不指定则随机
        DatagramSocket ds=new DatagramSocket();

//        打包数据
        String str="hello";
        byte[] bytes=str.getBytes();
        InetAddress address=InetAddress.getByName("127.0.0.1");
        int port=10086;
        DatagramPacket dp=new DatagramPacket(bytes,bytes.length,address,port);

//        发送数据
        ds.send(dp);

        ds.close();
    }
}
