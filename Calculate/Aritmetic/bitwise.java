package Calculate.Aritmetic;

public class bitwise {
    public int bitwiseAnd(int a, int b) {
        return a & b;
    }

    public int bitwiseOr(int a, int b) {
        return a | b;
    }

    public int bitwiseXor(int a, int b) {
        return a ^ b;
    }

    public int bitwiseNot(int a) {
        return ~a;
    }

    public int leftShift(int a, int positions) {
        return a << positions;
    }

    public int rightShift(int a, int positions) {
        return a >> positions;
    }
}
