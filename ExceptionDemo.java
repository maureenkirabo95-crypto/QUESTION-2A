import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ExceptionDemo {

    public static void main(String[] args) {
        System.out.println("---- mystery() output ----");
        System.out.println(mystery());
        System.out.println("\n---- risky(0) output ----");
        System.out.println(risky(0));
        System.out.println("\n---- risky(2) output ----");
        System.out.println("\n---- file reading demo ----");

        try (BufferedReader br =
                new BufferedReader(new FileReader("data.txt"))) {

            String line = br.readLine();
            System.out.println("File content: " + line);

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
    public static int mystery() {
        try {
            System.out.println("A");
            return 1;

        } catch (Exception e) {
            System.out.println("B");
            return 2;

        } finally {
            System.out.println("C");
            return 3; // overrides everything
        }
    }
    public static int risky(int x) {
        try {
            if (x == 0) {
                throw new ArithmeticException();
            }

            return 10 / x;

        } catch (ArithmeticException e) {
            System.out.println("caught");
            return -1;

        } finally {
            System.out.println("done");
        }
    }
}