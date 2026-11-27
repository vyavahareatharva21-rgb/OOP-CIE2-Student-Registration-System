public class Student {

    private String studentId;
    private String name;
    private String email;
    private String phone;
    private String course;
    private String gender;

    public Student(String studentId, String name, String email,
                   String phone, String course, String gender) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.course = course;
        this.gender = gender;
    }

    public String getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getCourse() { return course; }
    public String getGender() { return gender; }
}
