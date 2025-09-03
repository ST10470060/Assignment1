package com.mycompany.assignment1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

/**
 * JUnit test class for SeriesModel
 * @author jeanl
 */
public class SeriesModelTest {
    
    private SeriesModel seriesModel;
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    
    @BeforeEach
    public void setUp() {
        seriesModel = new SeriesModel();
        System.setOut(new PrintStream(outContent));
    }
    
    @AfterEach
    public void tearDown() {
        System.setOut(originalOut);
    }
    
    /**
     * The test will determine that the correct series data has been returned.
     */
    @Test
    public void testSearchSeries() {
        seriesModel.getIdList().add("S001");
        seriesModel.getNameList().add("Breaking Bad");
        seriesModel.getAgeList().add(18);
        seriesModel.getEpisodeList().add("62");
        
        System.setIn(new ByteArrayInputStream("S001\n".getBytes()));
        seriesModel.setInput(new Scanner(System.in));
        
        seriesModel.searchSeries();
        
        String output = outContent.toString();
        assertTrue(output.contains("ID: S001"));
        assertTrue(output.contains("Name: Breaking Bad"));
    }
    
    /**
     * The test will determine that no series was found.
     */
    @Test
    public void testSearchSeries_SeriesNotFound() {
        seriesModel.getIdList().add("S001");
        seriesModel.getNameList().add("Breaking Bad");
        
        System.setIn(new ByteArrayInputStream("S999\n".getBytes()));
        seriesModel.setInput(new Scanner(System.in));
        
        seriesModel.searchSeries();
        
        assertTrue(outContent.toString().contains("Sorry, I couldn't find a series with ID: S999"));
    }
    
    /**
     * The test will determine that the series has been successfully updated.
     */
    @Test
    public void testUpdateSeries() {
        seriesModel.getIdList().add("S001");
        seriesModel.getNameList().add("Breaking Bad");
        seriesModel.getAgeList().add(18);
        seriesModel.getEpisodeList().add("62");
        
        System.setIn(new ByteArrayInputStream("S001\nBetter Call Saul\n16\n63\n".getBytes()));
        seriesModel.setInput(new Scanner(System.in));
        
        seriesModel.updateSeries();
        
        assertEquals("Better Call Saul", seriesModel.getNameList().get(0));
        assertTrue(outContent.toString().contains("Series updated successfully!"));
    }
    
    /**
     * The test will determine that the series has been successfully deleted.
     */
    @Test
    public void testDeleteSeries() {
        seriesModel.getIdList().add("S001");
        seriesModel.getNameList().add("Breaking Bad");
        
        System.setIn(new ByteArrayInputStream("S001\ny\n".getBytes()));
        seriesModel.setInput(new Scanner(System.in));
        
        seriesModel.deleteSeries();
        
        assertEquals(0, seriesModel.getIdList().size());
    }
    
    /** 
     * The test will determine that the series has not been deleted.
     */
    @Test
    public void testDeleteSeries_SeriesNotFound() {
        seriesModel.getIdList().add("S001");
        seriesModel.getNameList().add("Breaking Bad");
        
        System.setIn(new ByteArrayInputStream("S999\n".getBytes()));
        seriesModel.setInput(new Scanner(System.in));
        
        seriesModel.deleteSeries();
        
        assertEquals(1, seriesModel.getIdList().size());
        assertTrue(outContent.toString().contains("Sorry, I couldn't find a series with ID: S999"));
    }
    
    /**
     * The test will determine that the series age restriction is valid.
     */
    @Test
    public void testSeriesAgeRestriction_AgeValid() {
        System.setIn(new ByteArrayInputStream("S001\n12\nStranger Things\n25\n".getBytes()));
        seriesModel.setInput(new Scanner(System.in));
        
        String result = seriesModel.captureSeries();
        
        assertEquals("S001", result);
        assertEquals(Integer.valueOf(12), seriesModel.getAgeList().get(0));
        assertTrue(outContent.toString().contains("Good! Age restriction saved."));
    }
    
    @Test
    public void testSeriesAgeRestriction_SeriesAgeInvalid() {
        System.setIn(new ByteArrayInputStream("S001\n25\n12\nStranger Things\n25\n".getBytes()));
        seriesModel.setInput(new Scanner(System.in));
        
        seriesModel.captureSeries();
        
        String output = outContent.toString();
        assertTrue(output.contains("That age is not valid! Try again."));
        assertEquals(Integer.valueOf(12), seriesModel.getAgeList().get(0));
    }
}