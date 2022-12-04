package in.reinventing.main.service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class OuputService {
    public static String getOutput(Process proc) throws IOException, InterruptedException {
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
