/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;

/**
 *
 * @author Siyanda
 */
public class MainAppTest {
    
    public MainAppTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test of main method, of class MainApp.
     */
    @Test
    public void testMain() {
         MainApp.SeriesManager manager = new MainApp.SeriesManager();

        MainApp.Series series = new MainApp.Series("S1", "Breaking Bad", 18, 62);
        manager.addSeries(series);

        List<MainApp.Series> list = manager.getAllSeries();

        assertEquals(1, list.size());
        assertEquals("Breaking Bad", list.get(0).getName());
        
   
        
        manager.addSeries(new MainApp.Series("S1", "Stranger Things", 16, 34));

        MainApp.Series found = manager.findById("S1");

        assertNotNull(found);
        assertEquals("Stranger Things", found.getName());
    }

    @Test
    public void testUpdateSeries() {
        MainApp.SeriesManager manager = new MainApp.SeriesManager();
        manager.addSeries(new MainApp.Series("S1", "Old Name", 15, 10));

        boolean updated = manager.updateSeries("S1", "New Name", 18, 20);

        assertTrue(updated);
        assertEquals("New Name", manager.findById("S1").getName());
    }

    @Test
    public void testDeleteSeries() {
        MainApp.SeriesManager manager = new MainApp.SeriesManager();
        manager.addSeries(new MainApp.Series("S1", "Test", 15, 10));

        boolean deleted = manager.deleteSeries("S1");

        assertTrue(deleted);
        assertNull(manager.findById("S1"));
    }

    @Test
    public void testAgeValidation_Valid() {
        MainApp.SeriesManager manager = new MainApp.SeriesManager();

        assertTrue(manager.isAgeValid(15));
        assertTrue(manager.isAgeValid(13));
        assertTrue(manager.isAgeValid(21));
    }

    @Test
    public void testAgeValidation_Invalid() {
        MainApp.SeriesManager manager = new MainApp.SeriesManager();

        assertFalse(manager.isAgeValid(10));
        assertFalse(manager.isAgeValid(25));
    }
}
    
       
    
    

