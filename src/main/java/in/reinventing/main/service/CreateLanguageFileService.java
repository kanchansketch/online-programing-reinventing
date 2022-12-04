package in.reinventing.main.service;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.UUID;

public class CreateLanguageFileService {
    public static String getFileName(String code, String extension) throws IOException {
        String fileFilename =UUID.randomUUID().toString();
        String fileName = fileFilename + "." + extension;
        File myObj =null;
       try {
           myObj = new File(fileName);
           if (myObj.createNewFile()) {
               System.out.println("File created: " + myObj.getName());
           }
           FileWriter myWriter = new FileWriter(fileName);
           myWriter.write(code);
           myWriter.close();
       }catch (IOException e) {
           if (myObj != null) {
               System.out.println("file deleted = " + myObj.getAbsolutePath());
               myObj.delete();
           }
           throw e;
       }
        return fileFilename;
    }
}
