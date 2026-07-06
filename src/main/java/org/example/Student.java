package org.example;
import java.util.*;


public class Student {
    private final String name;
    private final String group;
    private int course;
    private final List<Integer> grades;

    public Student(String name, String group, int course, List<Integer> grades) {
        this.name = name;
        this.group = group;
        this.course = course;
        this.grades = new ArrayList<>(grades);
    }

    public double getAverageGrade() {
        if (grades.isEmpty()) return 0.0;
        return grades.stream().mapToInt(Integer::intValue).average().orElse(0.0);
    }

    public void nextCourse() {
        this.course++;
    }

    public int getCourse() {
        return course;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(name, student.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", group='" + group + '\'' +
                ", course=" + course +
                ", averageGrade=" + String.format("%.2f", getAverageGrade()) +
                '}';
    }

    public static void removeLowPerformers(Set<Student> students) {
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            Student s = iterator.next();
            if (s.getAverageGrade() < 3.0) {
                System.out.println("Удален студент за неуспеваемость: " + s.getName());
                iterator.remove();
            }
        }
    }

    public static void promoteIfEligible(Student student) {
        if (student.getAverageGrade() >= 3.0) {
            student.nextCourse();
            System.out.println("Студент переведен на следующий курс: " + student.getName());
        } else {
            System.out.println("Перевод не выполнен (средний балл < 3.0): " + student.getName());
        }
    }

    public static void printStudents(Set<Student> students, int targetCourse) {
        System.out.println("\nСтуденты " + targetTargetCourse(targetCourse) + ":");
        boolean found = false;
        for (Student s : students) {
            if (s.getCourse() == targetCourse) {
                System.out.println("- " + s.getName());
                found = true;
            }
        }
        if (!found) {
            System.out.println("На данном курсе студенты отсутствуют.");
        }
    }

    private static String targetTargetCourse(int num) {
        if (num % 10 == 1 && num % 100 != 11) return num + "-й курс";
        if ((num % 10 >= 2 && num % 10 <= 4) && !(num % 100 >= 12 && num % 100 <= 14)) return num + "-й курс";
        return num + "-й курс";
    }

    public static void main(String[] args) {
        Set<Student> students = new HashSet<>();

        students.add(new Student("Иван Иванов", "И-41", 2, Arrays.asList(5, 4, 5)));
        students.add(new Student("Петр Петров", "Э-22", 1, Arrays.asList(3, 3, 4)));
        students.add(new Student("Алексей Сидоров", "М-11", 3, Arrays.asList(2, 2, 3)));
        students.add(new Student("Мария Кузнецова", "Т-41", 2, Arrays.asList(4, 5, 4)));
        students.add(new Student("Анна Новикова", "Ю-33", 4, Arrays.asList(3, 3, 3)));

        System.out.println("Исходный список:");
        students.forEach(System.out::println);

        removeLowPerformers(students);

        System.out.println("\nПроцесс перевода на следующий курс:");
        for (Student s : new ArrayList<>(students)) {
            promoteIfEligible(s);
        }

        printStudents(students, 2);
        printStudents(students, 3);
    }
}
