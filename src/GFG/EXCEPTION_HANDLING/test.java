package GFG.EXCEPTION_HANDLING;

class test {
    static void calculate() {
        int x = 20 / 0;
        System.out.println("Inside");
    }
    public static void main(String[ ] args) {
        System.out.println("Start");
        calculate();
        System.out.println("End");
    }
}
