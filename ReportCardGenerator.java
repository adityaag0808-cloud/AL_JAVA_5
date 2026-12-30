import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

class Student {
    private final String rollNo;
    private final String name;
    private final int[] marks;

    Student(String rollNo, String name, int[] marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    public String getRollNo() { return rollNo; }
    public String getName() { return name; }

    public int getTotal() {
        int sum = 0;
        for (int m : marks) sum += m;
        return sum;
    }

    public double getPercentage() {
        return marks.length == 0 ? 0.0 : (getTotal() * 100.0) / (marks.length * 100.0);
    }

    public String getGrade() {
        double pct = getPercentage();
        if (pct >= 90) return "A+";
        if (pct >= 80) return "A";
        if (pct >= 70) return "B";
        if (pct >= 60) return "C";
        if (pct >= 40) return "D";
        return "F";
    }
}

public class ReportCardGenerator {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("01", "Rohan", new int[]{88, 92, 85, 90, 84}));
        students.add(new Student("02", "Neha", new int[]{78, 82, 75, 80, 79}));
        students.add(new Student("03", "Kabir", new int[]{65, 70, 68, 62, 66}));

        StringBuilder report = new StringBuilder();
        report.append("=== Student Report Card ===\n");
        report.append(String.format("%-6s %-10s %-7s %-10s %-6s%n", "Roll", "Name", "Total", "Percent", "Grade"));
        report.append("----------------------------------------------\n");

        for (Student s : students) {
            report.append(String.format(
                "%-6s %-10s %-7d %-9.2f%% %-6s%n",
                s.getRollNo(), s.getName(), s.getTotal(), s.getPercentage(), s.getGrade()
            ));
        }

        String output = report.toString();
        System.out.print(output);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("report_card.txt"))) {
            writer.write(output);
        } catch (IOException e) {
            System.out.println("File write failed: " + e.getMessage());
        }
    }
}
