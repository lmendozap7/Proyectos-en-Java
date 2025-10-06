/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package puzzle;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author KAVINDA
 */
public class InfoTest {

    public InfoTest() {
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
     * Test of insertarInformacion method, of class Info.
     */
    @Test
    public void testInsertarInformacion() {
        System.out.println("insertarInformacion");
        String infos = "";
        Info instance = new Info();
        instance.insertarInformacion(infos);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of main method, of class Info.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        Info.main(args);
        // TODO review the generated test code and remove the default call to fail.
       // fail("The test case is a prototype.");
    }

}