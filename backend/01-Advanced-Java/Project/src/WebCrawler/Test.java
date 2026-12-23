package WebCrawler;

import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Test {
    public static void main(String[] args) throws IOException {
        String family = "https://hanyu.baidu.com/shici/detail?pid=0b2f26d4c0ddb3ee693fdb1137ee1b0d&from=kg0";
        String boy="https://www.haoming8.cn/baobao/10881.html";
        String girly = "https://www.haoming8.cn/baobao/7641.html";

        ArrayList<String> familyList = getData(webCrawler(family),"(\\W{4})(，|。)",1);
    }

    public static String webCrawler(String net) throws IOException {
        StringBuilder sb = new StringBuilder();
//        创建URL对象
        URL url = new URL(net);
//        建立连接
        URLConnection connection = url.openConnection();
//        读取数据
        InputStreamReader isr = new InputStreamReader(connection.getInputStream());
        int data;
        while ((data = isr.read()) != -1) {
            sb.append((char) data);
        }
        isr.close();
        return sb.toString();
    }
    public static ArrayList<String> getData(String data,String regex,int index) {
        ArrayList<String> list = new ArrayList<>();
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(data);
        while (matcher.find()) {
            list.add(matcher.group(index));
        }
        return list;
    }
}
