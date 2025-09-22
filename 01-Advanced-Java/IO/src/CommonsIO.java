import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;

public class CommonsIO {
    public static void main(String[] args) throws IOException {
        FileUtils.copyFile(new File("Advanced-Java\\IO\\a.txt"),new File("Advanced-Java\\IO\\copy.txt"));
    }
}
