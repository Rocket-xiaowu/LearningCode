import java.net.InetAddress;
import java.net.UnknownHostException;

public class NetAddress {
    public static void main(String[] args) throws UnknownHostException {
        InetAddress address=InetAddress.getByName("LAPTOP-GM2SPRF5");
        System.out.println(address);
    }
}
