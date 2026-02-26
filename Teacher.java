// Teacher.java
public class Teacher extends Person {

    private String department;
    private String courses;

    public Teacher() {
        super();
    }

    public Teacher(String firstName, String lastName, String gender,
                   String department, String courses) {
        super(firstName, lastName, gender);
        this.department = department;
        this.courses = courses;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getCourses() {
        return courses;
    }

    public void setCourses(String courses) {
        this.courses = courses;
    }

    @Override
    public String toString() {
        return super.toString() +
               ", Teacher [department=" + department +
               ", courses=" + courses + "]";
    }

    public boolean equals(Teacher t) {
        if (t == null) return false;
        return super.equals(t)
            && department.equals(t.department)
            && courses.equals(t.courses);
    }

    public static void main(String[] args) {
        Teacher t1 = new Teacher("Elvin", "Aliyev", "Kisi", "Math", "Algebra, Geometry");
        Teacher t2 = new Teacher("Leyla", "Mammadova", "Qadin", "Physics", "Mechanics");

        System.out.println(t1);
        System.out.println(t2);
        System.out.println("t1 equals t2? " + t1.equals(t2));

        Teacher t3 = new Teacher("Elvin", "Aliyev", "Kisi", "Math", "Algebra, Geometry");
        System.out.println("t1 equals t3? " + t1.equals(t3));
    }
}