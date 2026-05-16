
package dao;
import Models.Enrollment;
import Models.EnrollmentId;
import javax.persistence.*;
import java.util.List;

public class EnrollmentDAO {
    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("Student_Course_Enrollment_SystemPU");

    public List<Enrollment> getAllEnrollments() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT e FROM Enrollment e", Enrollment.class).getResultList();
        } finally { em.close(); }
    }

    public boolean addEnrollment(Enrollment en) {
        EntityManager em = emf.createEntityManager();
        try {

            if (em.find(Enrollment.class, new EnrollmentId(en.getStudentId(), en.getCourseId())) != null) 
                return false;
            
            em.getTransaction().begin();
            em.persist(en); 
            em.getTransaction().commit();
            return true;
        } catch (Exception e) { 
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            return false; 
        } finally { em.close(); }
    }

    public boolean updateEnrollment(Enrollment en) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(en); 
            em.getTransaction().commit();
            return true;
        } catch (Exception e) { return false; } 
        finally { em.close(); }
    }

    public boolean deleteEnrollment(Enrollment en) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Enrollment managedEn = em.merge(en);
            em.remove(managedEn); 
            em.getTransaction().commit();
            return true;
        } catch (Exception e) { return false; } 
        finally { em.close(); }
    }
}