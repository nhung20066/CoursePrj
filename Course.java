package iuh.fit.se;

public class Course {
    private String id;
    private String title;
    private int credit;
    private String department;

    public Course(String id, String title, int credit, String department) {
        setId(id);
        setTitle(title);
        setCredit(credit);
        setDepartment(department);
    }

    // Getter & Setter với validation
    public String getId() { return id; }
    public void setId(String id) {
        if(id == null || id.length() < 3 || !id.matches("[a-zA-Z0-9]+"))
            throw new IllegalArgumentException("ID must have at least 3 characters and must contain only letters or digits");
        this.id = id;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) {
        if(title == null || title.trim().isEmpty())
            throw new IllegalArgumentException("title must not be empty");
        this.title = title.trim();
    }

    public int getCredit() { return credit; }
    public void setCredit(int credit) {
        if(credit <= 0)
            throw new IllegalArgumentException("must be greater than 0");
        this.credit = credit;
    }

    public String getDepartment() { return department; }
    public void setDepartment(String department) {
        if(department == null || department.trim().isEmpty())
            throw new IllegalArgumentException("department must not be empty");
        this.department = department.trim();
    }

    @Override
    public String toString() {
        return String.format("%-8s %-25s %-6d %-15s", id, title, credit, department);
    }
}
