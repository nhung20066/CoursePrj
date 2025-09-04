package iuh.fit.se;

import java.util.*;

public class CourseList {
    private ArrayList<Course> courses;

    public CourseList() {
        courses = new ArrayList<>();
    }

    public boolean addCourse(Course c) {
        if(c == null) throw new IllegalArgumentException("Course cannot be null");
        if(findCourseById(c.getId()) != null) {
            System.out.println("Lỗi: Mã khóa học đã tồn tại!");
            return false;
        }
        courses.add(c);
        return true;
    }

    public boolean removeCourse(String id) {
        Course c = findCourseById(id);
        if(c == null) {
            System.out.println("Lỗi: Mã khóa học không tồn tại!");
            return false;
        }
        courses.remove(c);
        return true;
    }

    public Course findCourseById(String id) {
        for(Course c : courses)
            if(c.getId().equalsIgnoreCase(id)) return c;
        return null;
    }

    public Course findCourseByTitle(String title) {
        for(Course c : courses)
            if(c.getTitle().equalsIgnoreCase(title)) return c;
        return null;
    }

    public ArrayList<Course> findCoursesByDepartment(String dept) {
        ArrayList<Course> result = new ArrayList<>();
        for(Course c : courses)
            if(c.getDepartment().equalsIgnoreCase(dept)) result.add(c);
        return result.isEmpty() ? null : result;
    }

    public void sortByTitle() {
        courses.sort(Comparator.comparing(Course::getTitle, String.CASE_INSENSITIVE_ORDER));
    }

    public ArrayList<Course> getCourses() {
        return courses;
    }

    public ArrayList<Course> findCoursesMaxCredit() {
        if(courses.isEmpty()) return null;
        int max = courses.stream().mapToInt(Course::getCredit).max().getAsInt();
        ArrayList<Course> result = new ArrayList<>();
        for(Course c : courses)
            if(c.getCredit() == max) result.add(c);
        return result;
    }

    public ArrayList<String> findDepartmentsMostCourses() {
        if(courses.isEmpty()) return null;
        HashMap<String, Integer> map = new HashMap<>();
        for(Course c : courses)
            map.put(c.getDepartment(), map.getOrDefault(c.getDepartment(), 0) + 1);
        int max = Collections.max(map.values());
        ArrayList<String> result = new ArrayList<>();
        for(String dept : map.keySet())
            if(map.get(dept) == max) result.add(dept);
        return result;
    }
}
