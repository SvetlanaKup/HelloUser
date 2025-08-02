package DZ5;

/*Задача 2. Задана последовательность, состоящая только из символов ‘>’,‘<’ и ‘-‘. Требуется найти количество стрел,
которые спрятаны в этой последовательности. Стрелы – это подстроки вида ‘>>-->’ и ‘<--<<’.
Входные данные: в первой строке входного потока записана строка, состоящая из символов ‘>’, ‘<’ и ‘-‘ (без пробелов). Строка может содержать до
106 символов.
Выходные данные: в единственную строку выходного потока нужно вывести искомое количество стрелок*/

import java.util.Scanner;

class CountArrows {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Введите строку из символов: ‘>’,‘<’ и ‘-‘");
        String s= scanner.next();
        System.out.println("Введенная строка: "+s);
        int n=s.length();
        System.out.println("Длина строки: "+n);
        int count=0;

        for (int i=0; i<=n-5; i++) {
            String sub=s.substring(i,i+5);
            System.out.println("Проверяем позицию "+i+": " +sub);
            if (sub.equals(">>-->")||sub.equals("<--<<")) {
                count++;
                System.out.println("Найдена стрелка! Текущий счет: "+count);
            }
        }
        System.out.println("Всего стрелок: "+count);
        scanner.close();

    }
}
