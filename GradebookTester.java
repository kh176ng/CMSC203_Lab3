/*
 * Class: CMSC203
 * Instructor: Ahmed Tarek
 * Description: JUnit test class for GradeBook — tests addScore, sum, minimum,
 *              finalScore, getScoreSize, and toString methods.
 * Due: MM/DD/YYYY
 * Platform/compiler: IntelliJ IDEA / JDK 17
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Khang Than
 */

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class GradebookTester {

    private GradeBook gb1;
    private GradeBook gb2;

    @Before
    public void setUp() {
        gb1 = new GradeBook(5);
        gb1.addScore(50);
        gb1.addScore(75);
        gb1.addScore(90);

        gb2 = new GradeBook(5);
        gb2.addScore(80);
        gb2.addScore(60);
    }

    @After
    public void tearDown() {
        gb1 = null;
        gb2 = null;
    }

    @Test
    public void testAddScore() {
        assertTrue(gb1.toString().equals("50.0 75.0 90.0"));
        assertEquals(3, gb1.getScoreSize());
        assertTrue(gb2.toString().equals("80.0 60.0"));
        assertEquals(2, gb2.getScoreSize());
    }

    @Test
    public void testSum() {
        assertEquals(215.0, gb1.sum(), 0.001);
        assertEquals(140.0, gb2.sum(), 0.001);
    }

    @Test
    public void testMinimum() {
        assertEquals(50.0, gb1.minimum(), 0.001);
        assertEquals(60.0, gb2.minimum(), 0.001);
    }

    @Test
    public void testFinalScore() {
        assertEquals(165.0, gb1.finalScore(), 0.001);
        assertEquals(80.0,  gb2.finalScore(), 0.001);
    }
}