import java.util.Scanner;

public class Main {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int myChoose = 1;
    while (myChoose != 0) {
      System.out.println("1. Приветствие\n"
          + "2. Перевод из С в F и наоборот(Пример: 12 0)(0 - Перевод в C, 1 - Перевод в F)\n" +
          "3. Проверить палиндром\n" + "4. Выход");
      myChoose = sc.nextInt();
      switch (myChoose) {
        case 1:{
          Exercises.helloWorld();
          break;
        }
        case 2:{
          int fir = sc.nextInt();
          int sec = sc.nextInt();
          System.out.println(Exercises.checkTemperature(fir, sec));
          break;
        }
        case 3:{
          String palindrome = sc.next().toLowerCase();
          boolean res = Exercises.checkPalindrome(palindrome);
          System.out.println(res);
          break;
        }
        case 4:{
          myChoose = 0;
        }
      }
    }


  }
}