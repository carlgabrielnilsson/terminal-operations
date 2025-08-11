package org.example;

import org.example.Engagement.Course;
import org.example.Engagement.Student;

import java.util.List;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        Course c1 = new Course("JMC", "Java Masterclass", 50);
        Course c2 = new Course("PML", "Python Mastery", 45);

        List<Student> students = Stream
                .generate(() -> Student.getRandomStudent(c1, c2))
                .limit(1000)
                .toList();

        long males = students.stream().filter(s -> s.getGender().equals("M")).count();
        long females = students.stream().filter(s -> s.getGender().equals("F")).count();
        System.out.printf("Males: %d, Females: %d%n", males, females);

        var ageStats = students.stream().mapToInt(Student::getAge).summaryStatistics();
        long under30 = students.stream().filter(s -> s.getAge() < 30).count();
        long between30And60 = students.stream().filter(s -> s.getAge() >= 30 && s.getAge() <= 60).count();
        long over60 = students.stream().filter(s -> s.getAge() > 60).count();

        System.out.printf("Under 30: %d, 30-60: %d, Over 60: %d%n", under30, between30And60, over60);
        System.out.printf("Age Stats -> Min: %d, Max: %d, Avg: %.2f%n",
                ageStats.getMin(), ageStats.getMax(), ageStats.getAverage());

        System.out.println("Countries:");
        students.stream()
                .map(Student::getCountryCode)
                .distinct()
                .forEach(System.out::println);

        boolean hasActive7YearsPlus = students.stream()
                .anyMatch(s -> s.getYearsSinceEnrolled() > 7 && s.getMonthsSinceActive() == 0);
        System.out.println("Active & Enrolled > 7 years? " + hasActive7YearsPlus);

        System.out.println("Sample students:");
        students.stream()
                .filter(s -> s.getYearsSinceEnrolled() > 7 && s.getMonthsSinceActive() == 0)
                .limit(5)
                .forEach(System.out::println);
    }
}
