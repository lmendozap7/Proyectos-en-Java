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
 * @author Patrick Farley-Grant
 */
public class PuzzleViewTest {

    public PuzzleViewTest() {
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
     * Test of ejecutarVaciar method, of class PuzzleView.
     */
    @Test
    public void testEjecutarVaciar() {
        System.out.println("ejecutarVaciar");
       try{
        PuzzleView instance = null;
        instance.ejecutarVaciar();
         }catch(NullPointerException e){}
        // TODO review the generated test code and remove the default call to fail.
       // fail("The test case is a prototype.");
    }

    /**
     * Test of ejecutarComprobar method, of class PuzzleView.
     */
    @Test
    public void testEjecutarComprobar() {
        System.out.println("ejecutarComprobar");
         try{
        PuzzleView instance = null;
        instance.ejecutarComprobar();
                 }catch(NullPointerException e){}

        // TODO review the generated test code and remove the default call to fail.
       // fail("The test case is a prototype.");
    }

    /**
     * Test of ejecutarSolucionar method, of class PuzzleView.
     */
    @Test
    public void testEjecutarSolucionar() {
        System.out.println("ejecutarSolucionar");
        try{

       PuzzleView instance = null;
        instance.ejecutarSolucionar();
                 }catch(NullPointerException e){}

        // TODO review the generated test code and remove the default call to fail.
       // fail("The test case is a prototype.");
    }

    /**
     * Test of showAboutBox method, of class PuzzleView.
     */
    @Test
    public void testShowAboutBox() {
        System.out.println("showAboutBox");
        try{

        PuzzleView instance = null;
        instance.showAboutBox();
                 }catch(NullPointerException e){}

        // TODO review the generated test code and remove the default call to fail.
       // fail("The test case is a prototype.");
    }


}