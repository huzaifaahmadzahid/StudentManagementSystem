//import model.Student;
//import org.junit.jupiter.api.Test;
//import service.StudentService;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//public class StudentServiceTest {
//
//    @Test
//    public void testAddStudent() {
//
//        StudentService service = new StudentService();
//
//        service.addStudent(
//                new Student(1, "Ali", "CS", 85));
//
//        assertEquals(1,
//                service.getAllStudents().size());
//    }
//
//    @Test
//    public void testSearchStudent() {
//
//        StudentService service = new StudentService();
//
//        service.addStudent(
//                new Student(1, "Ali", "CS"));
//
//        Student student =
//                service.searchStudent(1);
//
//        assertNotNull(student);
//    }
//
//    @Test
//    public void testDeleteStudent() {
//
//        StudentService service = new StudentService();
//
//        service.addStudent(
//                new Student(1, "Ali", "CS"));
//
//        assertTrue(service.deleteStudent(1));
//    }
//}