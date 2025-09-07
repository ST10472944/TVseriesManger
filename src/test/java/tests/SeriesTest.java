/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tests;

import com.mycompany.tvseriesmanager.Series;
import org.junit.Before;
import org.junit.After;
import static org.junit.Assert.*;
import org.junit.Test;

/**
 *
 * @author 27788
 */
public class SeriesTest {
    
    private Series series;
    
    @Before
    public void setUp() {
        series = new Series();
        // Add test data
        series.CaptureSeriesTestHelper("S001", "Test Series 1", "12", "24");
        series.CaptureSeriesTestHelper("S002", "Test Series 2", "16", "36");
    }
    
    @Test
    public void TestSearchSeries() {
        String result = series.SearchSeriesTestHelper("S001");
        assertTrue(result.contains("SERIES ID: S001"));
        assertTrue(result.contains("SERIES NAME: Test Series 1"));
    }
    
    @Test
    public void TestSearchSeries_SeriesNotFound() {
        String result = series.SearchSeriesTestHelper("S999");
        assertTrue(result.contains("Series with Series Id: S999 was not found!"));
    }
    
    @Test
    public void TestUpdateSeries() {
        boolean result = series.UpdateSeriesTestHelper("S001", "Updated Series", "14", "30");
        assertTrue("Series should be updated successfully", result);
    }
    
    @Test
    public void TestDeleteSeries() {
        boolean result = series.DeleteSeriesTestHelper("S001", "y");
        assertTrue("Series should be deleted successfully", result);
    }
    
    @Test
    public void TestDeleteSeries_SeriesNotFound() {
        boolean result = series.DeleteSeriesTestHelper("S999", "y");
        assertFalse("Series should not be found for deletion", result);
    }
    
    @Test
    public void TestSeriesAgeRestriction_AgeValid() {
        assertTrue("Age 2 should be valid", series.isAgeValid("2"));
        assertTrue("Age 10 should be valid", series.isAgeValid("10"));
        assertTrue("Age 18 should be valid", series.isAgeValid("18"));
    }
    
    @Test
    public void TestSeriesAgeRestriction_SeriesAgeInValid() {
        assertFalse("Age 1 should be invalid", series.isAgeValid("1"));
        assertFalse("Age 19 should be invalid", series.isAgeValid("19"));
        assertFalse("Non-numeric value should be invalid", series.isAgeValid("abc"));
    }
}