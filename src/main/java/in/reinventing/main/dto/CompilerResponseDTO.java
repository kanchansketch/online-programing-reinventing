package in.reinventing.main.dto;

public class CompilerResponseDTO {
    private String code ;
    private String result;

    public CompilerResponseDTO(String code, String result) {
        this.code = code;
        this.result = result;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    @Override
    public String toString() {
        return "CompilerResponseDTO{" +
                "code='" + code + '\'' +
                ", result='" + result + '\'' +
                '}';
    }
}
