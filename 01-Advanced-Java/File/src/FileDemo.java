import java.io.File;
import java.io.IOException;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class FileDemo {
    public static void main(String[] args) throws IOException {
        File file=new File("C:\\Users\\Lenovo\\Desktop\\backend\\Advanced-Java\\File\\demo.txt");
//        判断文件和文件夹
/*        System.out.println(file.isFile());
        System.out.println(file.isDirectory());
        System.out.println(file.exists());*/

//        判断路径
        System.out.println(file.isAbsolute());
//        获取绝对路径
        System.out.println(file.getAbsolutePath());
//        获取定义文件时使用的路径
        System.out.println(file.getPath());
//        获取名字
        System.out.println(file.getName());
//        获取长度
        System.out.println(file.length());
//        获取最后修改的时间
        long l = file.lastModified();
        System.out.println(l);
//        标准化时间
        LocalDateTime localDateTime = Instant.ofEpochMilli(l).atZone(ZoneId.of("Asia/Shanghai")).toLocalDateTime();
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String format = dateTimeFormatter.format(localDateTime);
        System.out.println(format);

//        创建文件
//        若已存在则返回false
        File file1=new File("C:\\Users\\Lenovo\\Desktop\\backend\\Advanced-Java\\File\\demo1.txt");
        System.out.println(file1.createNewFile());
//        创建文件夹
//        mkdir()只能创建一级文件夹
//        mkdirs()可以创建多级文件夹
        File file2=new File("C:\\Users\\Lenovo\\Desktop\\backend\\Advanced-Java\\File\\demo2");
        System.out.println(file2.mkdir());

//        删除
//        文件直接删除，文件夹只能删除空文件夹
        System.out.println(file2.delete());

//        遍历
        File file3=new File("C:\\Users\\Lenovo\\Desktop\\backend\\Advanced-Java\\File");
        for (File s : Objects.requireNonNull(file3.listFiles())){
            System.out.println(s);
        }
    }

}
