public class MultipleCatch {
    public static void main(String[] args) {

        try {
            int[] arr = {10, 20, 30};

            int result = arr[5] / 0;

            System.out.println(result);
        }
        catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception occurred");
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Out of Bounds");
        }
        catch (Exception e) {
            System.out.println("General Exception occurred");
        }
    }
}
