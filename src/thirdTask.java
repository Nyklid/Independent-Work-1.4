public class thirdTask {
    public static void main(String[] args) {
        double grade [][] ={
            {3, 4, 5, 3},
            {2, 5, 3, 4},
            {4, 5, 5, 4}
        } ;
        for(int i = 0; i < 3; i++){
            double sum = 0;
            for(int j = 0; j < 4; j++){
                sum = sum + grade[i][j];
            }
            sum = sum / grade[i].length;
            System.out.println(sum);
        }
    }
}
