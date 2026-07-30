public class firstTask {
    public static void main(String[] args) {
        int [] randomArray = {5, 10, 15, 20, 56, 78};
        int sum = 0;
        for(int i = 0; i < randomArray.length; i++){
            sum += randomArray[i];
        }
        float result = (float) sum / randomArray.length;
        System.out.println(result);
    }
}
