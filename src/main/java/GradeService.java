import java.util.Scanner;

public class GradeService {
    private Student[] students = new Student[100]; //크기가 100인 빈 배열 생성
    private int studentCount = 0; //현재 저장된 학생 수

    // 1. 학생 데이터 입력 가능
    public void inputData(Scanner scanner) {
        System.out.println("[ 1. 학생 데이터 입력 ]");
        System.out.print("▶ 학번을 입력 하세요 : ");
        String id = scanner.next();

        System.out.print("▶ 이름을 입력 하세요 : ");
        String name = scanner.next();

        System.out.print("▶ 자바 언어 점수 : ");
        int java = scanner.nextInt();

        System.out.print("▶ 파이썬 언어 점수 : ");
        int python = scanner.nextInt();

        //입력 받은 정보로 학생 객체 생성하여 학생 배열에 저장
        students[studentCount] = new Student(id, name, java, python);
        studentCount++; //학생 한 명씩 저장할 때 마다 배열 인덱스 한 칸씩 이동

        System.out.println("[안내] 학생의 정보가 성공적으로 저장 되었습니다!!");
    }

    // 2. 전체 성적 보기 기능
    public void printALlScores () {

        double totalSum = 0.0;
        for (int i = 0; i < studentCount; i++) {
            totalSum += students[i].average;
        }
        double totalAverage = totalSum / studentCount;

        System.out.println(" [ 2. 전체 성적 보기 ] ");

        if (studentCount == 0) {
            System.out.println("등록된 학생이 없습니다. \'학생 등록\' 먼저 진행하여 주시기 바랍니다!!");
        }

        System.out.printf("%-10s %-10s %-10s %-10s %-10s %-10s %n", "학번", "이름", "자바", "파이썬", "평균", "학점");
        for (int i = 0; i < studentCount; i++) {
            Student s = students[i];
            System.out.printf("%-10s %-10s %-10d %-10d %-10.1f %-10s %n",
                    s.studentId, s.name, s.javaScore, s.pythonScore, s.average, s.grade);
        }

        System.out.println(" [ 통계 ] 전체 학생 수 : " + studentCount + " / 학급 전체 평균 : " + totalAverage + " 점");
    }

    // 3. 학생 검색 (학번) 기능
    public void searchStudent(Scanner scanner) {

        System.out.println(" [ 3. 학생 정보 상세 검색 ] ");
        System.out.print(" ▶ 검색할 학번을 입력하세요 : ");
        String id = scanner.next();

        //배열 돌면서 일치하는 학생 찾기
        for (int i = 0; i < studentCount; i++) {
            if (id.equals(students[i].studentId)) {
                System.out.println(" [ 검색 결과 ] ");
                System.out.println("이름 : " + students[i].name);
                System.out.println("학번 : " + students[i].studentId);
                System.out.print("자바 : " + students[i].javaScore + "\t");
                System.out.println("파이썬 : " + students[i].pythonScore);
                System.out.println("평균 : " + students[i].average + "(" + students[i].grade + "학점)");
                return;
            }
        }
        System.out.println(" [ 오류 ] 입력하신 학번" + id + "는 저희 시스템에 존재하지 않습니다");
    }

    // 4. 학급 평균 및 통계 기능
    public void printStatics () {

        if (studentCount == 0) {
            System.out.println("\'학생 등록\' 먼저 진행 해 주시기 바랍니다!!");
            return;
        }

        double javaSum = 0.0;
        for (int i = 0; i < studentCount; i++) {
            javaSum += students[i].javaScore;
        }
        double javaAverage = javaSum / studentCount;

        double pythonSum = 0.0;
        for (int i = 0; i < studentCount; i++) {
            pythonSum += students[i].pythonScore;
        }
        double pythonAverage = pythonSum / studentCount;

        double max = students[0].average;
        Student highStudent = students[0];
        for (int i = 0; i < studentCount; i++) {
            if (max < students[i].average) {
                max = students[i].average;
                highStudent = students[i];
            }
        }

        int javaBadScore = 0;
        for (int i = 0; i < studentCount; i++) {
            if (students[i].javaScore < 60) {
                javaBadScore++;
            }
        }

        int pythonScore = 0;
        for (int i = 0; i < studentCount; i++) {
            if (students[i].pythonScore < 60) {
                pythonScore++;
            }
        }

        System.out.println(" [ 4. 학급 평균 및 통계 ] ");

        System.out.println(" ★ 1. 과목별 평균 점수");
        System.out.println("\t -자바 언어 점수 : " + javaAverage + " 점");
        System.out.println("\t -파이썬 언어 점수 : " + pythonAverage + "점");

        System.out.println(" ★ 2. 영광의 얼굴 (최고 득점자)");
        System.out.println("\t -이름 : " + highStudent.name + " (평균 " + max + " 점)");

        System.out.println("★ 3. 과목별 낙제자 (F학점) 수");
        System.out.println("\t -자바 언어 : " + javaBadScore + " 명");
        System.out.println("\t -파이썬 언어 : " + pythonScore + " 명");

        System.out.println(" [ 통계 ] 레포트 생성이 완료 되었습니다 ");
    }
}
