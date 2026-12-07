/**
 * Name: Jiankai Wang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: Computer.java
 * Description: Complete computer configuration; component in the Decorator pattern.
 */

package edu.bu.met.cs665.model;

import edu.bu.met.cs665.model.parts.Cpu;
import edu.bu.met.cs665.model.parts.Gpu;
import edu.bu.met.cs665.model.parts.Motherboard;
import edu.bu.met.cs665.model.parts.Ram;
import edu.bu.met.cs665.model.parts.Storage;
import java.util.Map;

/**
 * A complete computer configuration. It is the product created by the
 * builder and the component decorated by {@link ComputerDecorator}.
 */
public class Computer {

  private static final int BASE_SYSTEM_POWER = 40;
  private static final double ASSEMBLY_FEE = 80.0;
  private static final double PSU_PRICE = 50.0;

  private final Cpu cpu;
  private final Motherboard motherboard;
  private final Ram ram;
  private final Storage storage;
  private final Gpu gpu;
  private final int psuWattage;
  private final Map<String, Double> lockedPrices;

  /**
   * Creates a base configuration with prices locked at build time.
   *
   * @param cpu the processor
   * @param motherboard the motherboard
   * @param ram the memory module
   * @param storage the storage drive
   * @param gpu the graphics card, or null when the build uses integrated graphics
   * @param psuWattage the rated power of the power supply
   * @param lockedPrices part prices captured from the price catalog
   */
  public Computer(
      Cpu cpu,
      Motherboard motherboard,
      Ram ram,
      Storage storage,
      Gpu gpu,
      int psuWattage,
      Map<String, Double> lockedPrices) {
    if (cpu == null || motherboard == null || ram == null || storage == null) {
      throw new IllegalArgumentException("Base parts must not be null");
    }
    if (psuWattage <= 0) {
      throw new IllegalArgumentException("PSU wattage must be positive");
    }
    this.cpu = cpu;
    this.motherboard = motherboard;
    this.ram = ram;
    this.storage = storage;
    this.gpu = gpu;
    this.psuWattage = psuWattage;
    this.lockedPrices = Map.copyOf(lockedPrices);
  }

  /**
   * Creates an empty shell for decorators. Decorators override every public
   * method, so the parent fields are never read.
   */
  protected Computer() {
    this.cpu = null;
    this.motherboard = null;
    this.ram = null;
    this.storage = null;
    this.gpu = null;
    this.psuWattage = 0;
    this.lockedPrices = Map.of();
  }

  /**
   * Returns the total price including the assembly fee and the power supply.
   *
   * @return total price in dollars
   */
  public double getPrice() {
    double total = ASSEMBLY_FEE + PSU_PRICE;
    total += lockedPrices.getOrDefault(cpu.id(), 0.0);
    total += lockedPrices.getOrDefault(motherboard.id(), 0.0);
    total += lockedPrices.getOrDefault(ram.id(), 0.0);
    total += lockedPrices.getOrDefault(storage.id(), 0.0);
    if (gpu != null) {
      total += lockedPrices.getOrDefault(gpu.id(), 0.0);
    }
    return total;
  }

  /**
   * Returns a short description of the installed parts.
   *
   * @return part list followed by the power supply rating
   */
  public String getDescription() {
    StringBuilder description = new StringBuilder();
    description.append(cpu.id())
        .append(" / ").append(motherboard.id())
        .append(" / ").append(ram.id())
        .append(" / ").append(storage.id());
    if (gpu != null) {
      description.append(" / ").append(gpu.id());
    }
    description.append(" / ").append(psuWattage).append("W PSU");
    return description.toString();
  }

  /**
   * Returns the total power draw of all installed parts.
   *
   * @return power draw in watts
   */
  public int getPowerDraw() {
    int total = BASE_SYSTEM_POWER + cpu.powerDraw() + motherboard.powerDraw()
        + ram.powerDraw() + storage.powerDraw();
    if (gpu != null) {
      total += gpu.powerDraw();
    }
    return total;
  }

  /**
   * Returns the rated power of the power supply.
   *
   * @return PSU wattage
   */
  public int getPsuWattage() {
    return psuWattage;
  }
}
