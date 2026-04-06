package week1.day2;

public class Student {
    private int id;
    private String name;
    private int[] marks; // marks for 5 subjects

    public Student(int id, String name, int[] marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public double calculateAverage() {
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        return (double) sum / marks.length;
    }

    public String getGrade() {
        double avg = calculateAverage();
        if (avg >= 90) return "A+";
        else if (avg >= 80) return "A";
        else if (avg >= 70) return "B";
        else if (avg >= 60) return "C";
        else return "F";
    }

    public int getHighestMark() {
        int max = marks[0];
        for (int m : marks) {
            if (m > max) max = m;
        }
        return max;
    }

    @Override
    public String toString() {
        return "Student: " + name + " | Avg: " + calculateAverage()
                + " | Grade: " + getGrade();
    }
}
