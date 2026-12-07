/**
 * Name: Jiankai Wang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: ComputerBuilderTest.java
 * Description: Tests for step-by-step assembly and builder validation.
 */

package edu.bu.met.cs665.builder;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import edu.bu.met.cs665.model.Computer;
import edu.bu.met.cs665.model.parts.Cpu;
import edu.bu.met.cs665.model.parts.Motherboard;
import edu.bu.met.cs665.model.parts.Ram;
import edu.bu.met.cs665.model.parts.Storage;
import edu.bu.met.cs665.observer.PriceCatalog;
import org.junit.Before;
import org.junit.Test;

/**
 * Covers the builder's success path, socket validation, and missing parts.
 */
public class ComputerBuilderTest {

  private PriceCatalog priceCatalog;

  /**
   * Creates a price catalog with the parts used in these tests.
   */
  @Before
  public void setUp() {
    priceCatalog = new PriceCatalog();
    priceCatalog.registerPart("cpu-i5", 190.0);
    priceCatalog.registerPart("mb-b760", 130.0);
    priceCatalog.registerPart("ram-16gb", 70.0);
    priceCatalog.registerPart("ssd-512gb", 45.0);
    priceCatalog.registerPart("mb-am5", 150.0);
  }

  private Computer buildValidComputer() {
    return new ComputerBuilder(priceCatalog)
        .withCpu(new Cpu("cpu-i5", "LGA1700", 65))
        .withMotherboard(new Motherboard("mb-b760", "LGA1700", 28))
        .withRam(new Ram("ram-16gb", 16, 12))
        .withStorage(new Storage("ssd-512gb", 512, 6))
        .withPsu(650)
        .build();
  }

  /**
   * Verifies that a compatible configuration is assembled with the
   * expected price and power values.
   */
  @Test
  public void testBuildWithMatchingSocket() {
    Computer computer = buildValidComputer();

    assertEquals(650, computer.getPsuWattage());
    assertEquals(151, computer.getPowerDraw());
    assertEquals(565.0, computer.getPrice(), 0.001);
  }

  /**
   * Verifies that a CPU socket that does not match the motherboard is rejected.
   */
  @Test
  public void testMismatchedSocketThrows() {
    assertThrows(IllegalStateException.class,
        () -> new ComputerBuilder(priceCatalog)
            .withCpu(new Cpu("cpu-i5", "LGA1700", 65))
            .withMotherboard(new Motherboard("mb-am5", "AM5", 30))
            .withRam(new Ram("ram-16gb", 16, 12))
            .withStorage(new Storage("ssd-512gb", 512, 6))
            .withPsu(650)
            .build());
  }

  /**
   * Verifies that a configuration missing a required part is rejected.
   */
  @Test
  public void testMissingRequiredPartThrows() {
    assertThrows(IllegalStateException.class,
        () -> new ComputerBuilder(priceCatalog)
            .withCpu(new Cpu("cpu-i5", "LGA1700", 65))
            .withMotherboard(new Motherboard("mb-b760", "LGA1700", 28))
            .withRam(new Ram("ram-16gb", 16, 12))
            .withPsu(650)
            .build());
  }
}
