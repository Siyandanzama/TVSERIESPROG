/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */

import com.mycompany.tvseriesprog.SeriesModel;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Siyanda
 */
public class SeriesTest {
    Series series = new Series();
    public SeriesTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
   //  Setup test data
        SeriesModel s = new SeriesModel();
        s.SeriesId = "101";
        s.SeriesName = "Extreme Sports";
        s.SeriesAge = "12";
        s.SeriesNumberOfEpisodes = "10";

        series.SeriesList.add(s);
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test of main method, of class SeriesModel.
     */
    @Test
    public void testSearchSeries() {
         setup();

        SeriesModel result = series.findSeriesById("101");

        assertNotNull(result);
        assertEquals("Extreme Sports", result.SeriesName);
    }

    // TestSearchSeries_SeriesNotFound
    @Test
    public void TestSearchSeries_SeriesNotFound() {
        setup();

        SeriesModel result = series.findSeriesById("999");

        assertNull(result);
    }

    // TestUpdateSeries
    @Test
    public void TestUpdateSeries() {
        setup();

        boolean updated = series.updateSeriesById("101", "Extreme Sports 2025", "10", "12");

        assertTrue(updated);

        SeriesModel s = series.findSeriesById("101");
        assertEquals("Extreme Sports 2025", s.SeriesName);
        assertEquals("10", s.SeriesAge);
    }

    // TestDeleteSeries
    @Test
    public void TestDeleteSeries() {
        setup();

        boolean deleted = series.deleteSeriesById("101");

        assertTrue(deleted);
        assertNull(series.findSeriesById("101"));
    }

    // TestDeleteSeries_SeriesNotFound
    @Test
    public void TestDeleteSeries_SeriesNotFound() {
        setup();

        boolean deleted = series.deleteSeriesById("999");

        assertFalse(deleted);
    }

    // TestSeriesAgeRestriction_AgeValid
    @Test
    public void TestSeriesAgeRestriction_AgeValid() {
        boolean valid = series.isValidAge("12");

        assertTrue(valid);
    }

    // TestSeriesAgeRestriction_SeriesAgeInValid
    @Test
    public void TestSeriesAgeRestriction_SeriesAgeInValid() {
        boolean invalid1 = series.isValidAge("30");
        boolean invalid2 = series.isValidAge("Ten");

        assertFalse(invalid1);
        assertFalse(invalid2);
    }

    private void setup() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
        
        
    
    

