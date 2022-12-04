package in.reinventing.main.dto;

public class CompilerResponseDTO {
    private String code;
    private String result;
    private String language;
    private String inputs;
    public CompilerResponseDTO(String code, String result, String language, String inputs) {
        this.code = code;
        this.result = result;
        this.language = language;
        this.inputs = inputs;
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

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getInputs() {
        return inputs;
    }

    public void setInputs(String inputs) {
        this.inputs = inputs;
    }

    @Override
    public String toString() {
        return "CompilerResponseDTO{" +
                "code='" + code + '\'' +
                ", result='" + result + '\'' +
                ", language='" + language + '\'' +
                ", inputs='" + inputs + '\'' +
                '}';
    }
}
