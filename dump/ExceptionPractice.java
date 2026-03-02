class WaterFinishedException extends Exception {
    private static int counter = 0;
    
    private static String buildMessage(String msg) {
        counter += 1;
        msg += " this exception is thrown " + Integer.toString(counter) + "times.";
        return msg;
    }

    public WaterFinishedException(String msg) {
        super(buildMessage(msg));
    }
}
    
class ExceptionPractice {
    public void method1() throws WaterFinishedException {
        throw new WaterFinishedException("water finished");
    }
    
    public void method2() throws WaterFinishedException {
        try {
            method1();
        } catch (WaterFinishedException e) {
            System.out.println(e);
            throw new WaterFinishedException ("water finished again");
        }
    }
    
    public void method3() {
        try {
            method2();
        } catch (WaterFinishedException e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        ExceptionPractice ep = new ExceptionPractice();
        ep.method3();
    }
}
