public class Test {
    public static void main(String[] args) {
        BigStar bigStar=new BigStar("坤坤");
        Star proxy=ProxyUtil.getProxy(bigStar);

//        通过代理调用方法
        System.out.println(proxy.sing("kkk"));
        proxy.dance();
    }
}
