/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Model;

import java.time.Instant;
import javax.swing.ImageIcon;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author oilca
 */
public class EntryTest {
    
    public EntryTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of getDescription method, of class Entry.
     */
    @Test
    public void testGetDescription() {
        Entry entry = new Entry("Holiday Photo", "test.jpg");
        assertEquals("Holiday Photo", entry.getDescription());
    }

    /**
     * Test of setDescription method, of class Entry.
     */
    @Test
    public void testSetDescription() {
        Entry entry = new Entry("Old Description", "test.jpg");
        entry.setDescription("New Description");
        assertEquals("New Description", entry.getDescription());
    }

    /**
     * Test of getFileLocation method, of class Entry.
     */
 
    /**
     * Test of getDisplayLabel method, of class Entry.
     */
    @Test
    public void testGetDisplayLabel() {
        Entry entry = new Entry("This is a test description", "test.jpg");
        assertEquals("This is...", entry.getDisplayLabel(10));
    }


    @Test
public void testLikedStatus() {
    Entry entry = new Entry("Test", "test.jpg");

    assertFalse(entry.isLiked());

    entry.setLiked(true);
    assertTrue(entry.isLiked());

    entry.setLiked(false);
    assertFalse(entry.isLiked());
}
}