public class secondTask {
    public static void main(String[] args) {
        int[] randomArray = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        for(int i = 0; i < randomArray.length / 2; i++ ) {
            int result = randomArray[i];
            randomArray[i] = randomArray[randomArray.length - 1 - i];
            randomArray[randomArray.length - 1 - i] = result;
        }
        for(int i = 0; i < randomArray.length; i++) {
            System.out.print(randomArray[i] + " ");
        }
    }
}
