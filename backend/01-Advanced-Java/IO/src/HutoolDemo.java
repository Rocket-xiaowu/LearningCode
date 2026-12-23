import cn.hutool.core.io.FileUtil;

import java.io.File;
import java.util.ArrayList;

public class HutoolDemo {
    public static void main(String[] args) throws Exception
    {
        ArrayList<String> list = new ArrayList<>();
        list.add("1");
        list.add("2");
        list.add("3");

        File file = FileUtil.writeLines(list, "C:\\Users\\Lenovo\\Desktop\\backend\\Advanced-Java\\IO\\Hutool.txt", "utf-8", true);
        System.out.println( file);
    }
}
