import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileCopy {
    public static void main(String[] args) throws IOException {
/*        FileInputStream fis=new FileInputStream("Advanced-Java\\IO\\a.txt");
        FileOutputStream fos=new FileOutputStream("Advanced-Java\\IO\\a-copy.txt");
*//*        int b;
        while((b=fis.read())!=-1){
            fos.write(b);
        }*//*
        int len;
        long start=System.currentTimeMillis();
        byte[] bytes=new byte[3];
        while((len=fis.read(bytes))!=-1){
            fos.write(bytes,0,len);
        }
        long end=System.currentTimeMillis();
        System.out.println("耗时："+(end-start));
        fos.close();
        fis.close();*/
        copyDir(new File("Advanced-Java\\IO\\src"),new File("Advanced-Java\\IO"));
//        deleteDir(new File("D:\\kafei\\kafei-copy"));
    }

//    文件夹拷贝函数
    public static void copyDir(File src, File dest) throws IOException{
        dest.mkdirs();
        for(File f:src.listFiles()){
            if(f.isFile()){
//                是文件拷贝
                FileInputStream fis=new FileInputStream(f);
                FileOutputStream fos=new FileOutputStream(new File(dest,f.getName()));
                int len;
                byte[] bytes=new byte[1024*1024*5];
                while((len=fis.read(bytes))!=-1){
                    fos.write(bytes,0,len);
                }
                fos.close();
                fis.close();
            }else{
//                是文件夹递归
                copyDir(f,new File(dest,f.getName()));
            }
        }
    }

//    删除文件夹函数
    public static void deleteDir(File file){
        for(File f:file.listFiles()){
            if(f.isFile()){
                f.delete();
            }else{
                deleteDir(f);
            }
        }
        file.delete();
    }
}
