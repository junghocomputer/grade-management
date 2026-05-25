public class Student {
    public String studentId; //학번
    public String name; //학생 이름
    public int javaScore; //자바 점수
    public int pythonScore; //파이썬 점수
    public double average; //각 학생의 점수 평균
    public String grade; //평균에 따른 등급

    public Student (String studentId, String name, int javaScore, int pythonScore) {
        this.studentId = studentId;
        this.name = name;
        this.javaScore = javaScore;
        this.pythonScore = pythonScore;

        this.average = (javaScore + pythonScore) / 2.0;
        this.grade = calculateGrade(this.average);
    }

    private String calculateGrade (double avg) {
        if (avg >= 95.0) return "A+";
        else if (avg >= 90.0) return "A";
        else if (avg >= 85.0) return "B+";
        else if (avg >= 80.0) return "B";
        else if (avg >= 75.0) return "C+";
        else if (avg >= 70.0) return "C";
        else if (avg >= 65.0) return "D+";
        else if (avg >= 60.0) return "D";
        else return "F";
    }
}
