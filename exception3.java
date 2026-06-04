public class exception3 {
    public static void main(String[] args) {
        int[] array = { 1, 2, 3, 4, 5 };
        try {
            System.out.println(array[0]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(e);
        } catch (Exception e) {
            System.out.println("modification not possible");
        }
    }

}