import org.junit.jupiter.api.Test;

import javax.xml.namespace.QName;

import static org.junit.jupiter.api.Assertions.*;

public class StudentTest {

    @Test
    public void testSetAlterMaturaJung() {
        Student s = new Student( "Max", 17, true);
        System.out.println(s);
        assertEquals(19, s.getAlter());
    }

    @Test
    public void testSetAlterMaturaAlt() {
        Student s = new Student("Max", 61, true);
        System.out.println(s);
        assertEquals(19, s.getAlter());
    }

    @Test
    public void testSetAlterMaturaOk() {
        Student s = new Student("Max", 22, true);
        System.out.println(s);
        assertEquals(22, s.getAlter());
    }

    @Test
    public void testSetkeineMaturaJung() {
        Student s = new Student( "Max", 11, false);
        System.out.println(s);
        assertEquals(14, s.getAlter());
    }

    @Test
    public void testSetAlterkeineAlt() {
        Student s = new Student("Max", 61, false);
        System.out.println(s);
        assertEquals(14, s.getAlter());
    }

    @Test
    public void testSetAlterkeineOk() {
        Student s = new Student("Max", 13, false);
        System.out.println(s);
        assertEquals(13, s.getAlter());
    }
}
