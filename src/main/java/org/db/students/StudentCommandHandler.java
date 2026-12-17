package org.db.students;

import java.util.List;
import java.util.Map;

public class StudentCommandHandler {

    private final StudentStorage studentStorage = new StudentStorage();

    public void processCommand(Command command) {
        Action action = command.getAction();
        switch (action) {
            case CREATE -> processCreateCommand(command);
            case UPDATE -> processUpdateCommand(command);
            case DELETE -> processDeleteCommand(command);
            case STATS_BY_COURSE -> processStatsByCourseCommand(command);
            case STATS_BY_CITY -> processStatsByCityCommand(command);
            case SEARCH -> processSearchCommand(command);
            default -> System.out.println("Действие " + action + " не поддерживается");
        }
        System.out.println("Обработка команды. Действие: " + command.getAction().name()
                + ", данные: " + command.getData());
    }

    private void processCreateCommand(Command command) {
        String data = command.getData();
        String[] dataArray = data.split(",");
        if (dataArray.length != 5) {
            System.out.println("Ошибка: для создания студента нужно 5 полей через запятую.");
            return;
        }

        String surname = dataArray[0].trim();
        String name = dataArray[1].trim();
        String course = dataArray[2].trim();
        String city = dataArray[3].trim();
        Integer age;

        try {
            age = Integer.valueOf(dataArray[4].trim());
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: возраст должен быть целым числом.");
            return;
        }

        if (surname.isEmpty() || name.isEmpty() || course.isEmpty() || city.isEmpty() || age <= 0) {
            System.out.println("Ошибка валидации: пустые поля или некорректный возраст.");
            return;
        }

        Long id = studentStorage.getNextId();
        Student student = new Student(id, surname, name, course, city, age);
        studentStorage.addStudent(student);

        System.out.println("Данные студента добавлены с новым идентификатором " + id + ". "
                + "Данные получают следующие значения: фамилия — " + surname
                + ", имя — " + name + ", курс — " + course
                + ", город — " + city + ", возраст — " + age);
    }

    private void processUpdateCommand(Command command) {
        String data = command.getData();
        String[] dataArray = data.split(",");
        if (dataArray.length != 6) {
            System.out.println("Ошибка: для обновления нужно 6 полей через запятую.");
            return;
        }

        Long id;
        Integer age;
        try {
            id = Long.valueOf(dataArray[0].trim());
            age = Integer.valueOf(dataArray[5].trim());
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID и возраст должны быть целыми числами.");
            return;
        }

        String surname = dataArray[1].trim();
        String name = dataArray[2].trim();
        String course = dataArray[3].trim();
        String city = dataArray[4].trim();

        if (surname.isEmpty() || name.isEmpty() || course.isEmpty() || city.isEmpty() || age <= 0) {
            System.out.println("Ошибка валидации: пустые поля или некорректный возраст.");
            return;
        }

        Student updated = new Student(id, surname, name, course, city, age);
        if (studentStorage.updateStudent(id, updated)) {
            System.out.println("Данные студента с идентификатором " + id + " получают следующие значения: "
                    + "фамилия — " + surname + ", имя — " + name
                    + ", курс — " + course + ", город — " + city + ", возраст — " + age);
        } else {
            System.out.println("Студент с идентификатором " + id + " не найден.");
        }
    }

    private void processDeleteCommand(Command command) {
        String data = command.getData();
        try {
            Long id = Long.valueOf(data.trim());
            if (studentStorage.deleteStudent(id)) {
                System.out.println("Студент с идентификатором " + id + " удален.");
            } else {
                System.out.println("Студент с идентификатором " + id + " не найден.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID должен быть целым числом.");
        }
    }

    private void processStatsByCourseCommand(Command command) {
        Map<String, Long> data = studentStorage.getCountByCourse();
        if (data.isEmpty()) {
            System.out.println("Список студентов пуст.");
            return;
        }
        studentStorage.printMap(data);
    }

    private void processStatsByCityCommand(Command command) {
        Map<String, Long> data = studentStorage.getCountByCity();
        if (data.isEmpty()) {
            System.out.println("Список студентов пуст.");
            return;
        }
        studentStorage.printMap(data);
    }

    private void processSearchCommand(Command command) {
        try {
            List<Student> students = studentStorage.searchBySurname(command.getData());
            if (students.isEmpty()) {
                System.out.println("Студенты не найдены.");
            } else {
                students.forEach(System.out::println);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
