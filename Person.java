public class Person {

    private String firstName;
    private String lastName;
    private String gender;

    public Person() {
    }

    public Person(String firstName, String lastName, String gender) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    @Override
    public String toString() {
        return "Person [firstName=" + firstName +
               ", lastName=" + lastName +
               ", gender=" + gender + "]";
    }

    public boolean equals(Person p) {
        if (p == null) {
            return false;
        }
        return firstName.equals(p.firstName)
            && lastName.equals(p.lastName)
            && gender.equals(p.gender);
    }

    public static void main(String[] args) {
        Person p1 = new Person("Elvin", "Aliyev", "male");
        Person p2 = new Person("Aysel", "Mammadova", "famale");

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p1.equals(p2));
    }
}