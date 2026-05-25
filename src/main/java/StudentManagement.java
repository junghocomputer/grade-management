import java.util.Scanner;

public class StudentManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        GradeService gradeService = new GradeService();
        int i = 0;
        while (i < 2) {
            System.out.println("[AI 컴퓨터 공학부 성적 관리 시스템]");
            System.out.println("1. 학생 데이터 입력");
            System.out.println("2. 전체 성적 보기");
            System.out.println("3. 학생 검색 (학번)");
            System.out.println("4. 학급 평균 및 통계");
            System.out.println("0. 프로그램 종료");
            System.out.print("▶ 메뉴를 선택하세요(0~4) : ");

            int menu = scanner.nextInt();

            if (menu == 0) {
                System.out.println("프로그램을 종료 합니다");
                break;
            } else if (menu == 1) {
                //System.out.println("학생 데이터 입력 하여 주세요");
                gradeService.inputData(scanner);
            } else if (menu == 2) {
                //System.out.println("전체 성적 입니다");
                gradeService.printALlScores();
            } else if (menu == 3) {
                //System.out.println("검색할 학생의 학번을 입력하여 주세요");
                gradeService.searchStudent(scanner);
            } else if (menu == 4) {
                System.out.println("학급 평균 및 통계 입니다");
                gradeService.printStatics();
            } else {
                System.out.println("잘못된 입력 입니다");
            }
            System.out.println();

            System.out.println("메인 메뉴로 돌아가면 [ 엔터 ]를 누르세요...");
            scanner.nextLine(); //이전에 남아 있는 엔터 버퍼 제거용
            scanner.nextLine(); // 실제 사용자의 입력 대기
        }

        i++;
    }
}
