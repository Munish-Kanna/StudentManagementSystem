public class Student { // 1st class declaration - Blueprint to store "Student Data"
    // Student data should not be accessed by other classes so encapsulating it with private keyword
    private int id;
    private String name;
    private int age;
    private String course;

    // Parameterized Constructor
    public Student(int id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    // Getters - Indha method other classes la irunthu students details ah "Read-only" ku permission kudukum
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getCourse() {
        return course;
    }

    // Setters - Indha method other classes la irunthu students details ah "Edit" pandrathuku permission kudukum
    // Inga id ku setter create panna koodathu because - id eppome "Unique" ah thaan irukanum
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    // students.txt file la save pandrathuku indha format use pandrom
    public String toFileFormat() {
        return String.join(",", String.valueOf(id), name, String.valueOf(age), course);
    }

    // students.txt file la save panna details ah thirumba eduthu (Read/Load) panna indha format use pandrom
    public static Student fromFileFormat(String line) {
        String[] parts = line.split(",");
        int id = Integer.parseInt(parts[0]);
        String name = parts[1];
        int age = Integer.parseInt(parts[2]);
        String course = parts[3];
        return new Student(id, name, age, course);
    }

    // terminal la student details ah clean print panna indha format ah use pandrom illena student@12345 nu some memory address oda print aagum
    @Override
    public String toString() {
        return ("ID: " + id + " | Name: " + name + " | Age: " + age + " | Course: " + course);
    }
}