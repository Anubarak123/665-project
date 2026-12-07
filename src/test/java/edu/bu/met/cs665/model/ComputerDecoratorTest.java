/**
 * Name: Jiankai Wang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: ComputerDecoratorTest.java
 * Description: Tests for decorator price, power, and the power budget rule.
 */

package edu.bu.met.cs665.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import edu.bu.met.cs665.builder.ComputerBuilder;
import edu.bu.met.cs665.model.parts.Cpu;
import edu.bu.met.cs665.model.parts.Motherboard;
import edu.bu.met.cs665.model.parts.Ram;
import edu.bu.met.cs665.model.parts.Storage;
import edu.bu.met.cs665.observer.PriceCatalog;
import org.junit.Before;
import org.junit.Test;

/**
 * Covers the overclock decorator and the PSU power limit.
 */
public class ComputerDecoratorTest {

  private PriceCatalog priceCatalog;

  /**
   * Creates a price catalog with the parts used in these tests.
   */
  @Before
  public void setUp() {
    priceCatalog = new PriceCatalog();
    priceCatalog.registerPart("cpu-i3", 120.0);
    priceCatalog.registerPart("mb-b660", 90.0);
    priceCatalog.registerPart("ram-8gb", 35.0);
    priceCatalog.registerPart("ssd-256gb", 30.0);
  }

  private Computer buildComputer(int psuWattage) {
    return new ComputerBuilder(priceCatalog)
        .withCpu(new Cpu("cpu-i3", "LGA1700", 60))
        .withMotherboard(new Motherboard("mb-b660", "LGA1700", 25))
        .withRam(new Ram("ram-8gb", 8, 6))
        .withStorage(new Storage("ssd-256gb", 256, 5))
        .withPsu(psuWattage)
        .build();
  }

  /**
   * Verifies that the decorator adds its price and power while keeping the
   * wrapped PSU rating.
   */
  @Test
  public void testOverclockUpgradeAddsPriceAndPower() {
    Computer base = buildComputer(650);
    OverclockUpgrade upgraded = new OverclockUpgrade(base);

    assertEquals(base.getPrice() + OverclockUpgrade.UPGRADE_PRICE, upgraded.getPrice(), 0.001);
    assertEquals(base.getPowerDraw() + OverclockUpgrade.EXTRA_POWER, upgraded.getPowerDraw());
    assertEquals(base.getPsuWattage(), upgraded.getPsuWattage());
    assertTrue(upgraded.getDescription().contains("Overclock Kit"));
  }

  /**
   * Verifies that an upgrade pushing the total draw above the PSU rating is
   * rejected.
   */
  @Test
  public void testPowerLimitExceededThrows() {
    Computer lowPower = buildComputer(150);

    assertThrows(IllegalStateException.class, () -> new OverclockUpgrade(lowPower));
  }
}
