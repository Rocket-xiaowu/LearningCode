import java.lang.reflect.Proxy;

public class ProxyUtil {
    public static Star getProxy(Star star){
        return (Star) Proxy.newProxyInstance(
                star.getClass().getClassLoader(),
                star.getClass().getInterfaces(),
                (proxy, method, args) -> {
                    if ("sing".equals(method.getName())) System.out.println("开始代理");
                    else if ("dance".equals(method.getName())) System.out.println("开始代理");
                    return method.invoke(star, args);
                });
    }
}
