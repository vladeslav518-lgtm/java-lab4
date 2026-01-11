import java.util.*;

/*
 * Программа содержит решения заданий 1–8
 * и двух задач с сайта Timus
 */
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        // =================================================
        // ЗАДАНИЕ 1
        // Вывод прямоугольника размером:
        // ширина — 23 символа
        // высота — 11 строк
        // =================================================
        System.out.println("Задание 1. Прямоугольник 23x11");
        for (int i = 0; i < 11; i++) {          // цикл по строкам
            for (int j = 0; j < 23; j++) {      // цикл по колонкам
                System.out.print("*");
            }
            System.out.println();               // переход на новую строку
        }
        System.out.println();

        // =================================================
        // ЗАДАНИЕ 2
        // Вывод прямоугольного треугольника
        // Количество символов в строке
        // увеличивается на 1
        // =================================================
        System.out.println("Задание 2. Прямоугольный треугольник");
        for (int i = 1; i <= 10; i++) {         // строки
            for (int j = 1; j <= i; j++) {      // символы в строке
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();

        // =================================================
        // ЗАДАНИЕ 3
        // Создание двумерного массива
        // Заполнение массива цифрой 2
        // Вывод прямоугольника из цифр 2
        // =================================================
        System.out.println("Задание 3. Прямоугольник из цифр 2");
        int[][] rect2 = new int[5][10];
        for (int i = 0; i < rect2.length; i++) {
            for (int j = 0; j < rect2[i].length; j++) {
                rect2[i][j] = 2;
                System.out.print(rect2[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();

        // =================================================
        // ЗАДАНИЕ 4
        // Создание двумерного массива
        // в виде прямоугольного треугольника
        // =================================================
        System.out.println("Задание 4. Прямоугольный треугольник (2D массив)");
        int[][] triangle = new int[5][];
        for (int i = 0; i < triangle.length; i++) {
            triangle[i] = new int[i + 1];       // каждая строка длиннее предыдущей
            Arrays.fill(triangle[i], 1);        // заполнение единицами
            for (int v : triangle[i]) {
                System.out.print(v + " ");
            }
            System.out.println();
        }
        System.out.println();

        // =================================================
        // ЗАДАНИЕ 5
        // Транспонирование двумерного массива
        // (строки становятся столбцами)
        // =================================================
        System.out.println("Задание 5. Транспонирование массива");
        int[][] matrix = new int[3][5];

        // заполнение случайными числами
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] = rnd.nextInt(10);
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        // создание нового массива
        int[][] transposed = new int[5][3];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                transposed[j][i] = matrix[i][j];
            }
        }

        System.out.println("После транспонирования:");
        for (int[] row : transposed) {
            for (int v : row) {
                System.out.print(v + " ");
            }
            System.out.println();
        }
        System.out.println();

        // =================================================
        // ЗАДАНИЕ 6
        // Удаление случайной строки и столбца
        // =================================================
        System.out.println("Задание 6. Удаление строки и столбца");
        int[][] src = new int[5][5];

        // заполнение массива
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                src[i][j] = rnd.nextInt(10);
                System.out.print(src[i][j] + " ");
            }
            System.out.println();
        }

        // случайные индексы строки и столбца
        int delRow = rnd.nextInt(5);
        int delCol = rnd.nextInt(5);
        System.out.println("Удаляем строку: " + delRow + ", столбец: " + delCol);

        // новый массив меньшего размера
        int[][] result = new int[4][4];
        for (int i = 0, r = 0; i < 5; i++) {
            if (i == delRow) continue;
            for (int j = 0, c = 0; j < 5; j++) {
                if (j == delCol) continue;
                result[r][c++] = src[i][j];
            }
            r++;
        }

        for (int[] row : result) {
            for (int v : row) {
                System.out.print(v + " ");
            }
            System.out.println();
        }
        System.out.println();

        // =================================================
        // ЗАДАНИЕ 7
        // Заполнение массива "змейкой"
        // =================================================
        System.out.println("Задание 7. Заполнение змейкой");
        int n = 5;
        int[][] snake = new int[n][n];
        int value = 1;

        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {                   // слева направо
                for (int j = 0; j < n; j++) {
                    snake[i][j] = value++;
                }
            } else {                            // справа налево
                for (int j = n - 1; j >= 0; j--) {
                    snake[i][j] = value++;
                }
            }
        }

        for (int[] row : snake) {
            for (int v : row) {
                System.out.printf("%3d", v);
            }
            System.out.println();
        }
        System.out.println();

        // =================================================
        // ЗАДАНИЕ 8
        // Шифр Цезаря (используется таблица символов)
        // =================================================
        System.out.println("Задание 8. Шифр Цезаря");
        System.out.print("Введите текст для шифрования: ");
        sc.nextLine();
        String text = sc.nextLine();

        System.out.print("Введите ключ: ");
        int key = sc.nextInt();

        // шифрование
        String encrypted = "";
        for (char ch : text.toCharArray()) {
            encrypted += (char) (ch + key);
        }

        System.out.println("Текст после преобразования: " + encrypted);
        System.out.print("Выполнить обратное преобразование? (y/n): ");
        char answer = sc.next().charAt(0);

        if (answer == 'y') {
            String decrypted = "";
            for (char ch : encrypted.toCharArray()) {
                decrypted += (char) (ch - key);
            }
            System.out.println("Результат: " + decrypted);
        } else if (answer == 'n') {
            System.out.println("До свидания!");
        } else {
            System.out.println("Введите корректный ответ");
        }
        System.out.println();

        // =================================================
        // TIMUS 1877 — Bicycle Codes
        // Проверка: есть ли хотя бы одно чётное число
        // =================================================
        System.out.println("Timus 1877. Введите два числа:");
        int a = sc.nextInt();
        int b = sc.nextInt();

        if (a % 2 == 0 || b % 2 == 0) {
            System.out.println("Ответ: yes");
        } else {
            System.out.println("Ответ: no");
        }

        // =================================================
        // TIMUS 1785 — Lost in Localization
        // Определение слова по диапазону числа
        // =================================================
        System.out.println("Timus 1785. Введите число:");
        int nTimus = sc.nextInt();

        if (nTimus <= 4)
            System.out.println("Ответ: few");
        else if (nTimus <= 9)
            System.out.println("Ответ: several");
        else if (nTimus <= 19)
            System.out.println("Ответ: pack");
        else if (nTimus <= 49)
            System.out.println("Ответ: lots");
        else if (nTimus <= 99)
            System.out.println("Ответ: horde");
        else if (nTimus <= 249)
            System.out.println("Ответ: throng");
        else if (nTimus <= 499)
            System.out.println("Ответ: swarm");
        else if (nTimus <= 999)
            System.out.println("Ответ: zounds");
        else
            System.out.println("Ответ: legion");

        sc.close();
    }
}
