package UDP;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

public class ReceiveMessage {
    public static void main(String[] args) throws IOException {
//        接收一定要绑定端口，且是发送的端口
        DatagramSocket ds=new DatagramSocket(10086);

//        接收
        byte[] buf=new byte[1024];
        DatagramPacket dp=new DatagramPacket(buf,buf.length);
        ds.receive(dp);

//        解析数据
        byte[] bytes=dp.getData();
        int length=dp.getLength();
        InetAddress address=dp.getAddress();
        int port=dp.getPort();

        System.out.println(new String(bytes,0,length));
        System.out.println(address);
        System.out.println(port);
    }
}
