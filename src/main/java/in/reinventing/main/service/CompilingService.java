package in.reinventing.main.service;

import org.springframework.stereotype.Service;

import java.io.*;
import java.util.UUID;

@Service
public class CompilingService {
    public String compile(String codeJava){
        String result = "";
        File myObj = null;
        String code = "";
        try {
            String fileName = UUID.randomUUID() + ".java";
            code =codeJava;
            myObj = new File(fileName);
            if (myObj.createNewFile()) {
                System.out.println("File created: " + myObj.getName());
            }
            FileWriter myWriter = new FileWriter(fileName);
            myWriter.write(code);
            myWriter.close();

            String[] command_c = { "java", fileName };
            Runtime rt = Runtime.getRuntime();
            Process proc = rt.exec(command_c);
            result = getOutput(proc);
            if (myObj != null) {
                System.out.println("file deleted = " + myObj.getAbsolutePath());
                myObj.delete();
            }
        } catch (Exception e) {
            e.printStackTrace();
            if (myObj != null) {
                myObj.delete();
            }
            return "Problem occur.";
        }
       return result;
    }

    protected String getOutput(Process proc) throws IOException {
        InputStream stdIn = proc.getInputStream();
        InputStreamReader isr = new InputStreamReader(stdIn);
        BufferedReader br = new BufferedReader(isr);
        BufferedReader errinput = new BufferedReader(new InputStreamReader(proc.getErrorStream()));
        String line = null;
        String responseLine = "";
        if ((line = br.readLine()) != null) {
            responseLine += "\n" + line;
            System.out.println(line);
            while ((line = br.readLine()) != null) {
                responseLine += "\n" + line;
                System.out.println(line);
            }
        }

        if ((line = errinput.readLine()) != null) {
            responseLine += "\n" + line;
            System.err.println(line);
            while ((line = errinput.readLine()) != null) {
                System.err.println(line);
                responseLine += "\n" + line;
            }
        }

        return responseLine;
    }

}
