/**
 * Name: Jiankai Wang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: ComputerFactoryTest.java
 * Description: Tests that factory subclasses produce different configurations.
 */

package edu.bu.met.cs665.factory;

import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

import edu.bu.met.cs665.model.Computer;
import edu.bu.met.cs665.observer.PriceCatalog;
import org.junit.Before;
import org.junit.Test;

/**
 * Covers the factory method polymorphism across price tiers.
 */
public class ComputerFactoryTest {

  private PriceCatalog priceCatalog;

  /**
   * Creates a catalog with all parts used by both factories.
   */
  @Before
  public void setUp() {
    priceCatalog = new PriceCatalog();
    priceCatalog.registerPart("cpu-i3-12100", 120.0);
    priceCatalog.registerPart("cpu-i7-13700", 320.0);
    priceCatalog.registerPart("mb-b660", 90.0);
    priceCatalog.registerPart("mb-z790", 220.0);
    priceCatalog.registerPart("ram-8gb-ddr4", 35.0);
    priceCatalog.registerPart("ram-16gb-ddr5", 70.0);
    priceCatalog.registerPart("ssd-256gb", 30.0);
    priceCatalog.registerPart("ssd-1tb", 80.0);
    priceCatalog.registerPart("gpu-rtx4060", 310.0);
  }

  /**
   * Verifies that the budget and gaming tiers return different parts, prices,
   * and power draws.
   */
  @Test
  public void testDifferentTiersProduceDifferentComputers() {
    Computer budget = new BudgetComputerFactory(priceCatalog).createComputer();
    Computer gaming = new GamingComputerFactory(priceCatalog).createComputer();

    assertNotEquals(budget.getDescription(), gaming.getDescription());
    assertNotEquals(budget.getPrice(), gaming.getPrice(), 0.001);
    assertTrue(gaming.getPrice() > budget.getPrice());
    assertTrue(gaming.getPowerDraw() > budget.getPowerDraw());
  }
}
