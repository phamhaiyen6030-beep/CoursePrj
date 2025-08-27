/**
 * @description CourseManagement
 * @author Pham Hai Yen
 * @version 1.0
 * @since 8/27/2025
 */

package iuh.fit.is;

import java.util.Scanner;

public class TestCourse {
    private static CourseList courseList;
    private static Scanner scanner;

    public static void main(String[] args) {
        scanner = new Scanner(System.in);
        System.out.print("Nhap so luong khoa hoc toi da: ");
        int capacity = scanner.nextInt();
        scanner.nextLine(); // Consume newline left-over

        courseList = new CourseList(capacity);
        int choice;

        do {
            showMenu();
            System.out.print("Nhap lua chon cua ban: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    addCourse();
                    break;
                case 2:
                    printCourses();
                    break;
                case 3:
                    removeCourse();
                    break;
                case 4:
                    searchCourseById();
                    break;
                case 5:
                    searchCoursesByTitle();
                    break;
                case 6:
                    searchCoursesByDepartment();
                    break;
                case 7:
                    sortCourses();
                    break;
                case 8:
                    findMaxCreditCourses();
                    break;
                case 9:
                    findDepartmentWithMostCourses();
                    break;
                case 0:
                    System.out.println("Thoat chuong trinh.");
                    break;
                default:
                    System.out.println("Lua chon khong hop le. Vui long thu lai.");
            }
        } while (choice != 0);

        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n--- MENU QUAN LY KHOA HOC ---");
        System.out.println("1. Them mot khoa hoc");
        System.out.println("2. Hien thi danh sach khoa hoc");
        System.out.println("3. Xoa mot khoa hoc theo ma");
        System.out.println("4. Tim kiem khoa hoc theo ma");
        System.out.println("5. Tim kiem khoa hoc theo ten");
        System.out.println("6. Tim kiem khoa hoc theo khoa");
        System.out.println("7. Sap xep danh sach theo ten");
        System.out.println("8. Tim khoa hoc co so tin chi lon nhat");
        System.out.println("9. Tim khoa co nhieu khoa hoc nhat");
        System.out.println("0. Thoat");
        System.out.println("-----------------------------");
    }

    private static void printCourses() {
        Course[] courses = courseList.getCourses();
        if (courses.length == 0) {
            System.out.println("Danh sach khoa hoc rong.");
            return;
        }

        System.out.println("--------------------------------------------------------------------------------------------------");
        System.out.printf("| %-10s | %-30s | %-10s | %-20s |\n", "ID", "TEN KHOA HOC", "TIN CHI", "KHOA PHU TRACH");
        System.out.println("--------------------------------------------------------------------------------------------------");
        for (Course c : courses) {
            System.out.printf("| %-10s | %-30s | %-10d | %-20s |\n", c.getId(), c.getTitle(), c.getCredit(), c.getDepartment());
        }
        System.out.println("--------------------------------------------------------------------------------------------------");
    }

    // Các phương thức khác để xử lý menu...

    private static void addCourse() {
        System.out.print("Nhap ma khoa hoc: ");
        String id = scanner.nextLine();
        System.out.print("Nhap ten khoa hoc: ");
        String title = scanner.nextLine();
        System.out.print("Nhap so tin chi: ");
        int credit = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Nhap khoa phu trach: ");
        String department = scanner.nextLine();

        try {
            Course newCourse = new Course(id, title, credit, department);
            if (courseList.addCourse(newCourse)) {
                System.out.println("Them khoa hoc thanh cong!");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    private static void removeCourse() {
        System.out.print("Nhap ma khoa hoc can xoa: ");
        String id = scanner.nextLine();
        if (courseList.removeCourse(id)) {
            System.out.println("Xoa khoa hoc thanh cong!");
        }
    }

    private static void searchCourseById() {
        System.out.print("Nhap ma khoa hoc can tim: ");
        String id = scanner.nextLine();
        Course course = courseList.searchCourseById(id);
        if (course != null) {
            System.out.println("Tim thay khoa hoc:");
            System.out.println(course); // Sử dụng toString() của lớp Course
        } else {
            System.out.println("Khong tim thay khoa hoc voi ma da nhap.");
        }
    }

    // Các phương thức khác tương tự...

    private static void searchCoursesByTitle() {
        System.out.print("Nhap ten khoa hoc can tim: ");
        String title = scanner.nextLine();
        Course[] foundCourses = courseList.searchCoursesByTitle(title);
        if (foundCourses != null) {
            System.out.println("Tim thay cac khoa hoc sau:");
            printCourses(foundCourses); // Sử dụng một phương thức in khác cho mảng kết quả
        } else {
            System.out.println("Khong tim thay ten khoa hoc voi chuoi da nhap.");
        }
    }

    private static void searchCoursesByDepartment() {
        System.out.print("Nhap ten khoa  can tim: ");
        String department = scanner.nextLine();
        Course[] foundCourses = courseList.searchCoursesByDepartment(department);
        if (foundCourses != null) {
            System.out.println("Tim thay cac khoa hoc sau:");
            printCourses(foundCourses);
        } else {
            System.out.println("Khong tim thay khoa hoc nao thuoc khoa da nhap.");
        }
    }

    private static void sortCourses() {
        Course[] sortedCourses = courseList.sortCourses();
        if (sortedCourses.length > 0) {
            System.out.println("Danh sach khoa hoc sau khi sap xep theo ten:");
            printCourses(sortedCourses);
        } else {
            System.out.println("Danh sach rong khong the sap xep.");
        }
    }

    private static void findMaxCreditCourses() {
        Course[] maxCreditCourses = courseList.findMaxCreditCourses();
        if (maxCreditCourses != null) {
            System.out.println("Cac khoa hoc co so tin chi lon nhat:");
            printCourses(maxCreditCourses);
        } else {
            System.out.println("Khong co khoa hoc nao trong danh sach.");
        }
    }

    private static void findDepartmentWithMostCourses() {
        String department = courseList.findDepartmentWithMostCourses();
        if (department != null) {
            System.out.println("Khoa co nhieu khoa hoc nhat: " + department);
        } else {
            System.out.println("Khong co khoa hoc nao trong danh sach.");
        }
    }

    // Phương thức trợ giúp để in mảng khóa học bất kỳ
    private static void printCourses(Course[] coursesToPrint) {
        if (coursesToPrint.length == 0) {
            System.out.println("Danh sach rong.");
            return;
        }
        System.out.println("--------------------------------------------------------------------------------------------------");
        System.out.printf("| %-10s | %-30s | %-10s | %-20s |\n", "ID", "TEN KHOA HOC", "TIN CHI", "KHOA PHU TRACH");
        System.out.println("--------------------------------------------------------------------------------------------------");
        for (Course c : coursesToPrint) {
            System.out.printf("| %-10s | %-30s | %-10d | %-20s |\n", c.getId(), c.getTitle(), c.getCredit(), c.getDepartment());
        }
        System.out.println("--------------------------------------------------------------------------------------------------");
    }
}
