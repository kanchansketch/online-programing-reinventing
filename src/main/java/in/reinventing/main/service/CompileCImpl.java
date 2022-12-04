package in.reinventing.main.service;

import java.io.File;
import java.io.OutputStream;

import static in.reinventing.main.service.OuputService.getOutput;

public class CompileCImpl implements CompileInterface {
    private String[] command_c;
    private String[] command_r;
    private String fileName;
    public static final String extension = ".c";

    public CompileCImpl(String fileName) {
        this.fileName = fileName;
        this.command_c = new String[]{"gcc ",this.fileName + extension/*, " -o ", this.fileName*/};
        this.command_r = new String[]{"./a"/* + this.fileName*/};
    }

    @Override
    public String compileCode(Runtime rt) {
        String result = "";
        try {
            Process process = rt.exec(command_c);
            result = getOutput(process);
            process.waitFor();
            int re = process.waitFor();
            System.out.println("Compilation Exit with status code " + re);
        } catch (Exception e) {
            result = e.getLocalizedMessage();
        }finally{if(!result.trim().equalsIgnoreCase("")){deleteFile(); return result;}}
        System.out.println("compilation success ");
        return result;
    }

    @Override
    public String runCode(Runtime rt, String inputs) {
        String result = "";
        try {
            Process process = rt.exec(command_r);
            if(inputs!=""){
                OutputStream os = process.getOutputStream();
                os.write(inputs.getBytes());
                os.close();
            }
            result = getOutput(process);
            process.waitFor();
            int re = process.waitFor();
            System.out.println("Running Program Exit with status code " + re);
        } catch (Exception e) {
            result = e.getLocalizedMessage();
        }finally{deleteFile(); }
        return result;
    }

    @Override
    public void deleteFile() {
        try {
            File myObj = new File(this.fileName + extension);
            if(myObj.delete()){
                System.out.println("Deleted file "+this.fileName+extension);
            }
            myObj = new File(/*this.fileName +*/"a.exe");
            if(myObj.delete()){
                System.out.println("Deleted file "+/*this.fileName+*/"a.exe");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
