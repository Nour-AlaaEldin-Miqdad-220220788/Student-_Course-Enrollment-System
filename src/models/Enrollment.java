
package Models;
import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "enrollment")
@IdClass(EnrollmentId.class)
public class Enrollment {
    @Id
    private String studentId;
    @Id
    private String courseId;
    private LocalDate enrollmentDate;

    public Enrollment() {}
    public Enrollment(String studentId, String courseId, LocalDate enrollmentDate) {
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = enrollmentDate;
    }
    // Getters & Setters
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getCourseId() { return courseId; }
    public void setCourseId(String courseId) { this.courseId = courseId; }
    public LocalDate getEnrollmentDate() { return enrollmentDate; }
    public void setEnrollmentDate(LocalDate enrollmentDate) { this.enrollmentDate = enrollmentDate; }
}