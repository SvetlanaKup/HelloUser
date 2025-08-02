package DZ5;

import java.util.Scanner;

/*Задача 1. Для введенной с клавиатуры буквы английского алфавита нужно вывести слева стоящую букву на
стандартной клавиатуре. При этом клавиатура замкнута, т.е. справа от буквы «p» стоит буква
«a», а слева от "а" буква "р", также соседними считаются буквы «l» и буква «z», а буква «m»
с буквой «q».
Входные данные: строка входного потока содержит один символ — маленькую букву английского
алфавита.
Выходные данные: следует вывести букву стоящую слева от заданной буквы, с учетом замкнутости
клавиатуры*/
class KeyboardLeftNeighbor {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        System.out.println("Введите маленькую букву английского алфавита");
        String input= scanner.next();
        char letter= input.charAt(0);
        System.out.println("Введеная буква: "+letter);
        String keyboardRing="qwertyuiopasdfghjklzxcvbnm";
        System.out.println("Модель кольцевой клавиатуры (QWERTY)"+keyboardRing);
        int index=keyboardRing.indexOf(letter);
        System.out.println("Индекс введено буквы в кольце: "+index);

        if (index==-1) {
            System.out.println("Ошибка! Неподдерживаемый символ");
        } else {
            int leftindex=(index-1+keyboardRing.length()) % keyboardRing.length();
            System.out.println("Индекс левой буквы: "+leftindex);
            char leftNeighbor=keyboardRing.charAt(leftindex);
            System.out.println("Буква слева на клавиатуре:"+leftNeighbor);
        }
        scanner.next();

    }
}
