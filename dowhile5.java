public class dowhile5 {
    public static void main(String[] args) {

        int i = 1;
        int sum = 0;

        do {
            sum = sum + i;
            i++;
        } while (i <= 100);

        System.out.println("Sum from 1 to 100 is: " + sum);
    }
}