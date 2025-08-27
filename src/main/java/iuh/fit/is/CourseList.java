/**
 * @description CourseManagement
 * @author Pham Hai Yen
 * @version 1.0
 * @since 8/27/2025
 */

package iuh.fit.is;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class CourseList {

    private Course[] courses;
    private int count;

    public CourseList(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Dung lượng danh sách phải lớn hơn 0.");
        }
        this.courses = new Course[capacity];
        this.count = 0;
    }

    public boolean addCourse(Course course) {
        // Kiểm tra danh sách đã đầy chưa
        if (count >= courses.length) {
            System.out.println("Loi: Danh sach khoa hoc đa đay.");
            return false;
        }

        // Kiểm tra mã khóa học đã tồn tại chưa
        if (existCourse(course.getId())) {
            System.out.println("Loi: Ma khoa hoc đa ton tai.");
            return false;
        }

        // Thêm khóa học và tăng số lượng
        courses[count] = course;
        count++;
        return true;
    }
    public boolean existCourse(String id) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId().equals(id)) {
                return true;
            }
        }
        return false;
    }

    public Course[] getCourses() {
        return Arrays.copyOf(courses, count);
    }

    public boolean removeCourse(String id) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId().equals(id)) {
                for (int j = i; j < count - 1; j++) {
                    courses[j] = courses[j + 1];
                }
                courses[count - 1] = null;
                count--;
                return true;
            }
        }
        System.out.println("Loi: Khong tim thay ma khoa hoc đe xoa.");
        return false;
    }

    public Course searchCourseById(String id) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId().equals(id)) {
                return courses[i];
            }
        }
        return null;
    }

    public Course[] searchCoursesByTitle(String title) {
        Course[] foundCourses = new Course[count];
        int foundCount = 0;
        for (int i = 0; i < count; i++) {
            if (courses[i].getTitle().toLowerCase().contains(title.toLowerCase())) {
                foundCourses[foundCount] = courses[i];
                foundCount++;
            }
        }
        if (foundCount == 0) {
            return null;
        }
        return Arrays.copyOf(foundCourses, foundCount);
    }

    public Course[] searchCoursesByDepartment(String department) {
        Course[] foundCourses = new Course[count];
        int foundCount = 0;
        for (int i = 0; i < count; i++) {
            if (courses[i].getDepartment().equalsIgnoreCase(department)) {
                foundCourses[foundCount] = courses[i];
                foundCount++;
            }
        }
        if (foundCount == 0) {
            return null;
        }
        return Arrays.copyOf(foundCourses, foundCount);
    }

    public Course[] sortCourses() {
        Course[] sortedList = Arrays.copyOf(courses, count);
        Arrays.sort(sortedList, Comparator.comparing(Course::getTitle));
        return sortedList;
    }

    public Course[] findMaxCreditCourses() {
        if (count == 0) {
            return null;
        }
        int maxCredit = courses[0].getCredit();
        for (int i = 1; i < count; i++) {
            if (courses[i].getCredit() > maxCredit) {
                maxCredit = courses[i].getCredit();
            }
        }
        Course[] maxCreditCourses = new Course[count];
        int foundCount = 0;
        for (int i = 0; i < count; i++) {
            if (courses[i].getCredit() == maxCredit) {
                maxCreditCourses[foundCount] = courses[i];
                foundCount++;
            }
        }
        return Arrays.copyOf(maxCreditCourses, foundCount);
    }

    public String findDepartmentWithMostCourses() {
        if (count == 0) {
            return null;
        }
        Map<String, Integer> departmentCount = new HashMap<>();
        for (int i = 0; i < count; i++) {
            String department = courses[i].getDepartment();
            departmentCount.put(department, departmentCount.getOrDefault(department, 0) + 1);
        }
        String mostCoursesDepartment = null;
        int maxCount = 0;
        for (Map.Entry<String, Integer> entry : departmentCount.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                mostCoursesDepartment = entry.getKey();
            }
        }
        return mostCoursesDepartment;
    }


}

