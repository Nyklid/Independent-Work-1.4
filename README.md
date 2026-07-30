Для удобства проверки ДЗ добавлю его в файл readme, сами файлы с заданием лежат в папке src Самостоятельная работа выполнена в виде проекта, в котором классы выступают первым, вторым и третьим заданием соответственно

Задание 1
Создайте массив целых чисел, заполните его случайными значениями и найдите среднее значение всех элементов в массиве. Выведите результат на экран.

Решение:
```public class firstTask {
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
```

Задание 2
Создайте массив целых чисел и переверните его (первый элемент становится последним, второй - предпоследним и так далее). Выведите полученный массив на экран.

Решение:
```public class secondTask {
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
```

Задание 3
Вам нужно создать двумерный массив с 3 строками и 4 столбцами, в котором в каждой строке оценки типа double трех студентов по 4 предметам. Затем найдите средний балл для каждого студента и выведите результат на экран.

Решение:
```public class thirdTask {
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
```