/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Model;

import java.beans.PropertyChangeListener;
import java.util.List;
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
public class HistoryTest {
    
    public HistoryTest() {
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
     * Test of addEntry method, of class History.
     */
    @Test
    public void testAddEntry() {
        System.out.println("addEntry");
        Entry entry = null;
        History instance = new History();
        instance.addEntry(entry);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getEntry method, of class History.
     */
    @Test
    public void testGetEntry() {
        System.out.println("getEntry");
        int index = 0;
        History instance = new History();
        Entry expResult = null;
        Entry result = instance.getEntry(index);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of size method, of class History.
     */
    @Test
    public void testSize() {
        System.out.println("size");
        History instance = new History();
        int expResult = 0;
        int result = instance.size();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getEntries method, of class History.
     */
    @Test
    public void testGetEntries() {
        System.out.println("getEntries");
        History instance = new History();
        List<Entry> expResult = null;
        List<Entry> result = instance.getEntries();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getCurrentlyShowing method, of class History.
     */
    @Test
    public void testGetCurrentlyShowing() {
        System.out.println("getCurrentlyShowing");
        History instance = new History();
        Entry expResult = null;
        Entry result = instance.getCurrentlyShowing();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setCurrentlyShowingIndex method, of class History.
     */
    @Test
    public void testSetCurrentlyShowingIndex() {
        System.out.println("setCurrentlyShowingIndex");
        int index = 0;
        History instance = new History();
        instance.setCurrentlyShowingIndex(index);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of addPropertyChangeListener method, of class History.
     */
    @Test
    public void testAddPropertyChangeListener() {
        System.out.println("addPropertyChangeListener");
        PropertyChangeListener listener = null;
        History instance = new History();
        instance.addPropertyChangeListener(listener);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of removePropertyChangeListener method, of class History.
     */
    @Test
    public void testRemovePropertyChangeListener() {
        System.out.println("removePropertyChangeListener");
        PropertyChangeListener listener = null;
        History instance = new History();
        instance.removePropertyChangeListener(listener);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
@Test
public void testItemCount() {
    History history = new History();

    assertEquals(0, history.size());

    history.addEntry(new Entry("One", "a.jpg"));
    assertEquals(1, history.size());

    history.addEntry(new Entry("Two", "b.jpg"));
    assertEquals(2, history.size());
}

}
