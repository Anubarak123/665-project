/**
 * Name: Jiankai Wang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: ComputerBuilder.java
 * Description: Step-by-step builder with compatibility and power validation.
 */

package edu.bu.met.cs665.builder;

import edu.bu.met.cs665.model.Computer;
import edu.bu.met.cs665.model.parts.Cpu;
import edu.bu.met.cs665.model.parts.Gpu;
import edu.bu.met.cs665.model.parts.Motherboard;
import edu.bu.met.cs665.model.parts.Ram;
import edu.bu.met.cs665.model.parts.Storage;
import edu.bu.met.cs665.observer.PriceCatalog;
import java.util.HashMap;
import java.util.Map;

/**
 * Assembles a computer one part at a time. Prices are read from the catalog
 * when a part is added, and build() validates required parts, socket
 * compatibility, and the total power budget.
 */
public class ComputerBuilder {

  private final PriceCatalog priceCatalog;
  private final Map<String, Double> lockedPrices = new HashMap<>();

  private Cpu cpu;
  private Motherboard motherboard;
  private Ram ram;
  private Storage storage;
  private Gpu gpu;
  private int psuWattage;

  /**
   * Creates a builder that reads prices from the given catalog.
   *
   * @param priceCatalog part price source
   */
  public ComputerBuilder(PriceCatalog priceCatalog) {
    if (priceCatalog == null) {
      throw new IllegalArgumentException("Price catalog must not be null");
    }
    this.priceCatalog = priceCatalog;
  }

  /**
   * Adds the processor and locks its current price.
   *
   * @param cpu the processor
   * @return this builder
   */
  public ComputerBuilder withCpu(Cpu cpu) {
    this.cpu = requirePart(cpu, "CPU");
    lockedPrices.put(cpu.id(), priceCatalog.getPrice(cpu.id()));
    return this;
  }

  /**
   * Adds the motherboard and locks its current price.
   *
   * @param motherboard the motherboard
   * @return this builder
   */
  public ComputerBuilder withMotherboard(Motherboard motherboard) {
    this.motherboard = requirePart(motherboard, "Motherboard");
    lockedPrices.put(motherboard.id(), priceCatalog.getPrice(motherboard.id()));
    return this;
  }

  /**
   * Adds the memory module and locks its current price.
   *
   * @param ram the memory module
   * @return this builder
   */
  public ComputerBuilder withRam(Ram ram) {
    this.ram = requirePart(ram, "RAM");
    lockedPrices.put(ram.id(), priceCatalog.getPrice(ram.id()));
    return this;
  }

  /**
   * Adds the storage drive and locks its current price.
   *
   * @param storage the storage drive
   * @return this builder
   */
  public ComputerBuilder withStorage(Storage storage) {
    this.storage = requirePart(storage, "Storage");
    lockedPrices.put(storage.id(), priceCatalog.getPrice(storage.id()));
    return this;
  }

  /**
   * Adds the graphics card and locks its current price.
   *
   * @param gpu the graphics card
   * @return this builder
   */
  public ComputerBuilder withGpu(Gpu gpu) {
    this.gpu = requirePart(gpu, "GPU");
    lockedPrices.put(gpu.id(), priceCatalog.getPrice(gpu.id()));
    return this;
  }

  /**
   * Sets the power supply rating.
   *
   * @param wattage rated power in watts
   * @return this builder
   */
  public ComputerBuilder withPsu(int wattage) {
    if (wattage <= 0) {
      throw new IllegalArgumentException("PSU wattage must be positive");
    }
    this.psuWattage = wattage;
    return this;
  }

  /**
   * Validates the configuration and creates the computer.
   *
   * @return a complete computer with locked prices
   */
  public Computer build() {
    requireState(cpu, "CPU");
    requireState(motherboard, "Motherboard");
    requireState(ram, "RAM");
    requireState(storage, "Storage");
    if (psuWattage <= 0) {
      throw new IllegalStateException("PSU wattage is required before build()");
    }
    if (!cpu.socket().equals(motherboard.socket())) {
      throw new IllegalStateException(
          "CPU socket " + cpu.socket() + " does not match motherboard socket "
              + motherboard.socket());
    }
    Computer candidate =
        new Computer(cpu, motherboard, ram, storage, gpu, psuWattage, lockedPrices);
    if (candidate.getPowerDraw() > candidate.getPsuWattage()) {
      throw new IllegalStateException(
          "Total power draw " + candidate.getPowerDraw() + "W exceeds the PSU rating "
              + candidate.getPsuWattage() + "W");
    }
    return candidate;
  }

  private static <T> T requirePart(T part, String name) {
    if (part == null) {
      throw new IllegalArgumentException(name + " must not be null");
    }
    return part;
  }

  private static void requireState(Object part, String name) {
    if (part == null) {
      throw new IllegalStateException(name + " is required before build()");
    }
  }
}
