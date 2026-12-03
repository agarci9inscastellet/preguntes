package dam.m6.uf2;




public class Pregunta {


    private int id;

    private String pregunta;

    private String op1;

    private String op2;

    private String op3;

    private String op4;

    private int resposta;

    // Constructor buit (obligatori per a Hibernate)
    public Pregunta() {
    }

    public Pregunta(String pregunta, String op1, String op2, String op3, String op4, int resposta) {
        this.pregunta = pregunta;
        this.op1 = op1;
        this.op2 = op2;
        this.op3 = op3;
        this.op4 = op4;
        this.resposta = resposta;
    }

    public Pregunta(int id, String pregunta, String op1, String op2, String op3, String op4, int resposta) {
        this(pregunta, op1, op2, op3, op4, resposta);
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPregunta() {
        return pregunta;
    }

    public void setPregunta(String pregunta) {
        this.pregunta = pregunta;
    }

    public String getOp1() {
        return op1;
    }

    public void setOp1(String op1) {
        this.op1 = op1;
    }

    public String getOp2() {
        return op2;
    }

    public void setOp2(String op2) {
        this.op2 = op2;
    }

    public String getOp3() {
        return op3;
    }

    public void setOp3(String op3) {
        this.op3 = op3;
    }

    public String getOp4() {
        return op4;
    }

    public void setOp4(String op4) {
        this.op4 = op4;
    }

    public int getResposta() {
        return resposta;
    }

    public void setResposta(int resposta) {
        this.resposta = resposta;
    }

    @Override
    public String toString() {
        return "Pregunta [id=" + id + ", pregunta=" + pregunta
                + ", op1=" + op1 + ", op2=" + op2 + ", op3=" + op3 + ", op4=" + op4
                + ", resposta=" + resposta + "]";
    }
}