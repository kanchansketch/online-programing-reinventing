package in.reinventing.main.service;

public interface CompileInterface {
    public String compileCode(Runtime rt);
    public String runCode(Runtime rt,String inputs);
    public void deleteFile();
}
