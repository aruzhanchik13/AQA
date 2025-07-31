package org.parallelismus;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

public class ParallelClass2 {
    @Test
    public void parallel6() throws InterruptedException {
        Thread.sleep(2000);
        assertTrue(true);
    }
    @Test
    public void parallel7() throws InterruptedException {
        Thread.sleep(2000);
        assertTrue(true);
    }
    @Test
    public void parallel8() throws InterruptedException {
        Thread.sleep(2000);
        assertTrue(true);
    }
    @Test
    public void parallel9() throws InterruptedException {
        Thread.sleep(2000);
        assertTrue(true);
    }
    @Test
    public void parallel10() throws InterruptedException {
        Thread.sleep(2000);
        assertTrue(true);
    }
    // parallel7 through parallel10 with same structure
}
