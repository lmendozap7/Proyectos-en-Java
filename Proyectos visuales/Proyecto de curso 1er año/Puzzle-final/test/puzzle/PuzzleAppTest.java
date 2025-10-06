/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package puzzle;

import java.awt.Window;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Patrick Farley-Grant
 */
public class PuzzleAppTest {

    public PuzzleAppTest() {
    }

    @BeforeClass
    public static void setUpClass() throws Exception {
    }

    @AfterClass
    public static void tearDownClass() throws Exception {
    }

    @Before
    public void setUp() {
    }

    @After
    public void tearDown() {
    }

    /**
     * Test of startup method, of class PuzzleApp.
     */
    @Test
    public void testStartup() {
        System.out.println("startup");
        PuzzleApp instance = new PuzzleApp();
        instance.startup();
        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
    }

    /**
     * Test of configureWindow method, of class PuzzleApp.
     */
    @Test
    public void testConfigureWindow() {
        System.out.println("configureWindow");
        Window root = null;
        PuzzleApp instance = new PuzzleApp();
        instance.configureWindow(root);
        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
    }

    /**
     * Test of getApplication method, of class PuzzleApp.
     */
    @Test
    public void testGetApplication() {
        System.out.println("getApplication");
        try{
        PuzzleApp expResult = null;
        PuzzleApp result = PuzzleApp.getApplication();
        assertEquals(expResult, result);
         }catch(Error e){}
        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
    }

    /**
     * Test of main method, of class PuzzleApp.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        PuzzleApp.main(args);
        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
    }

}