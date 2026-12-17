package org.db.students;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class StudentStorage {

    private final Map<Long, Student> studentStorageMap = new HashMap<>();
    private final TreeMap<String, List<Student>> surnameStorage = new TreeMap<>();
    private Long currentId = 0L;

    public Long getNextId() {
        currentId = currentId + 1;
        return currentId;
    }

    public void addStudent(Student student) {
        studentStorageMap.put(student.getId(), student);
        surnameStorage.computeIfAbsent(student.getSurname(), k -> new ArrayList<>()).add(student);
    }

    public boolean updateStudent(Long id, Student updatedStudent) {
        Student old = studentStorageMap.get(id);
        if (old == null) return false;
        removeFromSurnameIndex(old);
        studentStorageMap.put(id, updatedStudent);
        surnameStorage.computeIfAbsent(updatedStudent.getSurname(), k -> new ArrayList<>()).add(updatedStudent);
        return true;
    }

    public boolean deleteStudent(Long id) {
        Student removed = studentStorageMap.remove(id);
        if (removed == null) return false;
        removeFromSurnameIndex(removed);
        return true;
    }

    private void removeFromSurnameIndex(Student student) {
        List<Student> list = surnameStorage.get(student.getSurname());
        if (list != null) {
            list.remove(student);
            if (list.isEmpty()) surnameStorage.remove(student.getSurname());
        }
    }

    public void printMap(Map<String, Long> data) {
        data.entrySet().forEach(e -> System.out.println(e.getKey() + " - " + e.getValue()));
    }

    public Map<String, Long> getCountByCourse() {
        return studentStorageMap.values().stream()
                .collect(Collectors.toMap(
                        Student::getCourse,
                        student -> 1L,
                        (count1, count2) -> count1 + count2
                ));
    }

    public Map<String, Long> getCountByCity() {
        return studentStorageMap.values().stream()
                .collect(Collectors.toMap(
                        Student::getCity,
                        student -> 1L,
                        (count1, count2) -> count1 + count2
                ));
    }

    public List<Student> searchBySurname(String query) {
        List<Student> result = new ArrayList<>();
        if (query == null || query.trim().isEmpty()) {
            result.addAll(studentStorageMap.values());
            return result;
        }

        String trimmed = query.trim();
        if (!trimmed.contains(",")) {
            List<Student> found = surnameStorage.get(trimmed);
            if (found != null) result.addAll(found);
            return result;
        }

        String[] parts = trimmed.split(",");
        if (parts.length != 2 || parts[0].trim().isEmpty() || parts[1].trim().isEmpty()) {
            throw new IllegalArgumentException("Некорректный формат диапазона фамилий");
        }

        String from = parts[0].trim();
        String to = parts[1].trim();
        Map<String, List<Student>> range = surnameStorage.subMap(from, true, to, true);
        for (List<Student> list : range.values()) {
            result.addAll(list);
        }
        return result;
    }
}
