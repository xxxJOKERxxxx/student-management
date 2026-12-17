package org.db.students;

import java.util.Scanner;

public class Main {

    private static final StudentCommandHandler STUDENT_COMMAND_HANDLER = new StudentCommandHandler();
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            printMessage();
            Command command = readCommand();
            if (command.getAction() == Action.EXIT) {
                System.out.println("Выход");
                break;
            } else if (command.getAction() == Action.ERROR) {
                continue;
            } else {
                STUDENT_COMMAND_HANDLER.processCommand(command);
            }

        }
    }

    private static Command readCommand() {
        try {
            String code = SCANNER.nextLine();
            Integer actionCode = Integer.valueOf(code.trim());
            Action action = Action.fromCode(actionCode);
            if (action.isRequireAdditionalData()) {
                String data = SCANNER.nextLine();
                return new Command(action, data);
            } else {
                return new Command(action, null);
            }
        } catch (Exception ex) {
            System.out.println("Проблема обработки ввода. " + ex.getMessage());
            return new Command(Action.ERROR, null);
        }
    }

    private static void printMessage() {
        System.out.println("------------------------------");
        System.out.println("0. Выход");
        System.out.println("1. Создание данных");
        System.out.println("2. Обновление данных");
        System.out.println("3. Удаление данных");
        System.out.println("4. Вывод статистика по курсам");
        System.out.println("5. Вывод статистика по городам");
        System.out.println("6. Поиск по фамилии");
        System.out.println("------------------------------");
    }
}
