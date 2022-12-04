package in.reinventing.main.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.*;
import java.util.UUID;

@Service
public class CompilingService {

    public String compileJava(String codeJava,String inputs,String extention1){
        String result = "";
        File myObj = null;
        String code = "";
        String extention ="java";
        String command="java";
        String randomUUID=UUID.randomUUID().toString();
        if(extention1.equalsIgnoreCase("python")){
            extention="py";
            command="python";
        }else if(extention1.equalsIgnoreCase("c")){
           if(inputs.trim()==""){
               inputs="0";
           }
            extention="c";
            command="gcc";
        }
        try {
            String fileName = randomUUID + "."+extention;
            code =codeJava;
            myObj = new File(fileName);
            if (myObj.createNewFile()) {
                System.out.println("File created: " + myObj.getName());
            }
            FileWriter myWriter = new FileWriter(fileName);
            myWriter.write(code);
            myWriter.close();

            String[] command_c = { command, fileName };
            if(extention1.equalsIgnoreCase("c")){
                String[] command_c1 = new String[]{command, fileName};
                Runtime rt = Runtime.getRuntime();
                Process proc = rt.exec(command_c1);
                result = getOutput(proc);
                if(result.trim().equalsIgnoreCase("")){
                    command_c = new String[]{"./a"};
                }else{
                    int re=proc.waitFor();
                    System.out.println("Exit with status code "+re);
                    if (myObj != null) {
                        System.out.println("file deleted = " + myObj.getAbsolutePath());
                        myObj.delete();
                    }
                    return result;
                }
            }
            Runtime rt = Runtime.getRuntime();
            Process proc = rt.exec(command_c);
            OutputStream os = proc.getOutputStream();
            os.write(inputs.getBytes());
            os.close();
            result = getOutput(proc);
            proc.waitFor();
            if (myObj != null) {
                System.out.println("file deleted = " + myObj.getAbsolutePath());
                myObj.delete();
            }
            int re=proc.waitFor();
            System.out.println("Exit with status code "+re);
        } catch (Exception e) {
            e.printStackTrace();
            if (myObj != null) {
                myObj.delete();
            }
            return "Problem occur.";
        }
       return result;
    }

    protected String getOutput(Process proc) throws IOException, InterruptedException {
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
