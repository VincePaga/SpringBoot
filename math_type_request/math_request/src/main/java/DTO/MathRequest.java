package DTO;

public class MathRequest {
    private int a;
    private int b;

    public MathRequest() {}

    public MathRequest(int a, int b) {
        this.a = a;
        this.b = b;
    }

    // Getter e Setter
    public int getA() {
        return a;
    }

    public void setA(int a) {
        this.a = a;
    }

    public int getB() {
        return b;
    }

    public void setB(int b) {
        this.b = b;
    }
}

