package in.reinventing.main.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SecondCompilingService {
    public String execute(String code,String inputs,String language){
        if(language.equalsIgnoreCase("java")){
            String fileName;
           try {
               Runtime rt = Runtime.getRuntime();
               fileName=CreateLanguageFileService.getFileName(code,language);
               CompileInterface execute=new CompileJavaImpl(fileName);
               String compiled=execute.compileCode(rt);
               if(!compiled.equalsIgnoreCase("")){
                   return compiled;
               }
               return execute.runCode(rt,inputs);
           }catch(Exception e){
               return e.getLocalizedMessage();
           }
        }else if(language.equalsIgnoreCase("python")){
            String fileName;
            try {
                Runtime rt = Runtime.getRuntime();
                fileName=CreateLanguageFileService.getFileName(code,"py");
                CompileInterface execute=new CompilePythonImpl(fileName);
                String compiled=execute.compileCode(rt);
                if(!compiled.equalsIgnoreCase("")){
                    return compiled;
                }
                return execute.runCode(rt,inputs);
            }catch(Exception e){
                return e.getLocalizedMessage();
            }
        }else if(language.equalsIgnoreCase("c")){
            String fileName;
            try {
                Runtime rt = Runtime.getRuntime();
                fileName=CreateLanguageFileService.getFileName(code,language);
                CompileInterface execute=new CompileCImpl(fileName);
                String compiled=execute.compileCode(rt);
                if(!compiled.equalsIgnoreCase("")){
                    return compiled;
                }
                return execute.runCode(rt,inputs);
            }catch(Exception e){
                return e.getLocalizedMessage();
            }
        }

        return "PLEASE SELECT LANGUAGE!";
    }
}