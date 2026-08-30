public class TryCatch {
    public static void main(String[] args) {
        int num = 5;
        int[] arr = new int[5];

        try {
            System.out.println(num / 0);
        } 
        catch (ArithmeticException e) {
            System.out.println("Cannot " + e.getMessage());
        }

        try {
            System.out.println(arr[8]);
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Program End");
    }
}