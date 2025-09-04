package iuh.fit.se;

import java.util.ArrayList;
import java.util.Scanner;

public class TestCourse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CourseList cl = new CourseList();

        while (true) {
            System.out.println("\n===== QUẢN LÝ KHÓA HỌC =====");
            System.out.println("1. Thêm khóa học");
            System.out.println("2. Xóa khóa học");
            System.out.println("3. Hiển thị danh sách khóa học");
            System.out.println("4. Tìm khóa học theo mã");
            System.out.println("5. Tìm khóa học theo tên");
            System.out.println("6. Tìm khóa học theo khoa phụ trách");
            System.out.println("7. Sắp xếp khóa học theo tên");
            System.out.println("8. Khóa học có số tín chỉ lớn nhất");
            System.out.println("9. Khoa phụ trách nhiều khóa học nhất");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Vui lòng nhập số hợp lệ!");
                continue;
            }

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Nhập mã khóa học: ");
                        String id = sc.nextLine();
                        System.out.print("Nhập tên khóa học: ");
                        String title = sc.nextLine();
                        System.out.print("Nhập tín chỉ: ");
                        int credit = Integer.parseInt(sc.nextLine());
                        System.out.print("Nhập khoa phụ trách: ");
                        String dept = sc.nextLine();
                        cl.addCourse(new Course(id, title, credit, dept));
                    } catch (Exception e) {
                        System.out.println("Lỗi: " + e.getMessage());
                    }
                    break;

                case 2:
                    System.out.print("Nhập mã khóa học muốn xóa: ");
                    cl.removeCourse(sc.nextLine());
                    break;

                case 3:
                    printCourses(cl.getCourses());
                    break;

                case 4:
                    System.out.print("Nhập mã khóa học: ");
                    Course c1 = cl.findCourseById(sc.nextLine());
                    System.out.println(c1 != null ? c1 : "Không tìm thấy khóa học");
                    break;

                case 5:
                    System.out.print("Nhập tên khóa học: ");
                    Course c2 = cl.findCourseByTitle(sc.nextLine());
                    System.out.println(c2 != null ? c2 : "Không tìm thấy khóa học");
                    break;

                case 6:
                    System.out.print("Nhập tên khoa: ");
                    ArrayList<Course> listDept = cl.findCoursesByDepartment(sc.nextLine());
                    printCourses(listDept);
                    break;

                case 7:
                    cl.sortByTitle();
                    printCourses(cl.getCourses());
                    break;

                case 8:
                    ArrayList<Course> maxCredit = cl.findCoursesMaxCredit();
                    printCourses(maxCredit);
                    break;

                case 9:
                    ArrayList<String> depts = cl.findDepartmentsMostCourses();
                    if (depts != null)
                        System.out.println("Khoa nhiều khóa học nhất: " + String.join(", ", depts));
                    else
                        System.out.println("Không có khóa học nào.");
                    break;

                case 0:
                    System.out.println("Thoát chương trình.");
                    sc.close();
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    // In danh sách khóa học theo cột
    public static void printCourses(ArrayList<Course> list) {
        if (list == null || list.isEmpty()) {
            System.out.println("Không có khóa học nào.");
            return;
        }
        System.out.printf("%-8s %-25s %-6s %-15s\n", "ID", "Tên khóa học", "Tín chỉ", "Khoa phụ trách");
        System.out.println("--------------------------------------------------------------");
        for (Course c : list)
            System.out.println(c);
    }
}
