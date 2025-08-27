/**
 * @description CourseManagement
 * @author Pham Hai Yen
 * @version 1.0
 * @since 8/27/2025
 */


package iuh.fit.is;

public class Course {
    private String id;
    private String title;
    private int credit;
    private String department;

    public Course () {
    }

    public Course (String id, String title, int credit,String department ){
//        this.id=id;
//        this.title=title;
//        this.credit=credit;
//        this.department=department;
          setId(id);   // kiểm tra ở setter
          setTitle(title);
          setCredit(credit);
          setDepartment(department);

    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getCredit() {
        return credit;
    }

    public String getDepartment() {
        return department;
    }

    public void setId(String id) {
        if (id == null || id.length() < 3 || !id.matches("^[a-zA-Z0-9]*$")) {
            throw new IllegalArgumentException("Mã khóa học không hợp lệ.");
        }
        this.id = id;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên khóa học không được để rỗng.");
        }
        this.title = title;
    }

    public void setCredit(int credit) {
        if (credit < 0) {
            throw new IllegalArgumentException("Width value is not negative");
        }
        this.credit = credit;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Course{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", credit=" + credit +
                ", department='" + department + '\'' +
                '}';
    }
}


