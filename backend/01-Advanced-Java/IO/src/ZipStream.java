import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

public class ZipStream {
    public static void main(String[] args) throws IOException {
//        压缩文件
        File src1=new File("Advanced-Java\\IO\\a.txt");
        File dest1=new File("Advanced-Java\\IO\\");
        toZip(src1,dest1);

        File src=new File("Advanced-Java\\IO\\z.zip");
        File dest=new File("Advanced-Java\\IO");
        unzip(src,dest);
    }
    public static void unzip(File src,File dest) throws IOException {
        ZipInputStream zis=new ZipInputStream(new FileInputStream(src));
        ZipEntry entry;
        while ((entry=zis.getNextEntry())!=null){
            if (entry.isDirectory()){
                File file=new File(dest,entry.toString());
                file.mkdirs();
            }else {
                FileOutputStream fos=new FileOutputStream(new File(dest,entry.toString()));
                int b;
                while ((b=zis.read())!=-1){
                    fos.write(b);
                }
                fos.close();
                zis.closeEntry();
            }
        }
        zis.close();
    }
    public static void toZip(File src,File dest) throws IOException {
        ZipOutputStream zos=new ZipOutputStream(new FileOutputStream(new File(dest,"z.zip")));
        ZipEntry entry=new ZipEntry(src.getName());
        zos.putNextEntry(entry);
        FileInputStream fis=new FileInputStream(src);
        int b;
        while ((b=fis.read())!=-1){
            zos.write(b);
        }
        zos.closeEntry();
        zos.close();
    }
}
