
import java.io.File;

public class Ex5 {
    public static void main(String[] args) {
        String dirPath = "./";
        File file = new File(dirPath);
        File[] dirs = file.listFiles(File::isDirectory);
        System.out.println("dirs: ");
        for(File dir : dirs){
            System.out.println(dir);
        }

        File[] files = file.listFiles(File::isFile);
        System.err.println("files: ");
        for(File fileFind : files){
            System.out.println(fileFind);
        }
    }
}