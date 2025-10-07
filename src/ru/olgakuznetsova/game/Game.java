package ru.olgakuznetsova.game;

import java.util.Random;
import java.util.Scanner;

public class Game {

    static Random random = new Random();
    static int count = 0;
    static boolean isRun = true;
    static int randomNumber = random.nextInt(100) + 1;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int bestResult = Integer.MAX_VALUE;
        boolean playAgain = true;

        Thread gameAI = new Thread(new Runnable() {
            @Override
            public void run() {
                while (isRun){
                    count++;
                    int numberAI = random.nextInt(1, 100 + 1);

                    if (numberAI == randomNumber){
                        isRun = false;
                    }
                }
            }
        });

        gameAI.start();

        System.out.println("Компьютер загадал число от 1 до 100. Попробуй угадать!");

        while (playAgain){

            int attempts = 0;
            boolean guessed = false;

            while (!guessed){

                String input = scanner.nextLine().trim();

                if (input.equalsIgnoreCase("RESULT")){
                    System.out.printf("Количество попыток: %d %n", attempts);

                    if (bestResult == Integer.MAX_VALUE){
                        System.out.println("Лучшая игра: еще не завершена. ");
                    }else {
                        System.out.printf("Лучшая игра: %d попыток.%n", bestResult);
                    }
                    continue;
                }

                try {
                    int guess = Integer.parseInt(input);
                    attempts++;

                    if ( guess == randomNumber){
                        guessed = true;
                        System.out.printf("Количество попыток: %d. %nЗагаданное число: %d.%nКомпьютер угадал за %d попыток.%n", attempts, randomNumber, count);

                        if (attempts < bestResult){
                            bestResult = attempts;
                        }

                    } else if (guess < randomNumber) {
                        System.out.println("Я сам в шоке, но, загаданное число больше, брат");
                    }else {
                        System.out.println("Не ожидал от тебя такого. Загаданное число меньше, брат");
                    }
                }

                catch (NumberFormatException e) {
                    System.out.println("Пожалуйста, введите число или команду RESULT");
                }
            }

            System.out.println("Хочешь сыграть еще? (да/нет)");
            String response = scanner.nextLine().trim();
            playAgain = response.equalsIgnoreCase("да");
        }

        scanner.close();
        System.out.println("Спасибо за игру! До свидания!");
    }
}