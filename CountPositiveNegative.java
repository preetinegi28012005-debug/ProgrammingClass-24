public class CountPositiveNegative {

    public static void main(String[] args) {

        int[] arr = {3, -2, 5, -7, 0, 8, -1};

        int positive = 0;
        int negative = 0;

        for(int i = 0; i < arr.length; i++) {

            if(arr[i] > 0) {
                positive++;
            }
            else if(arr[i] < 0) {
                negative++;
            }
        }

        System.out.println("Positive count: " + positive);
        System.out.println("Negative count: " + negative);
    }
}