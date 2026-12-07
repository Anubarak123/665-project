/**
 * Name: Jiankai Wang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: GamingComputerFactory.java
 * Description: Factory that creates a gaming configuration.
 */

package edu.bu.met.cs665.factory;

import edu.bu.met.cs665.builder.ComputerBuilder;
import edu.bu.met.cs665.model.Computer;
import edu.bu.met.cs665.model.parts.Cpu;
import edu.bu.met.cs665.model.parts.Gpu;
import edu.bu.met.cs665.model.parts.Motherboard;
import edu.bu.met.cs665.model.parts.Ram;
import edu.bu.met.cs665.model.parts.Storage;
import edu.bu.met.cs665.observer.PriceCatalog;

/**
 * Creates a gaming configuration with a dedicated graphics card.
 */
public class GamingComputerFactory extends ComputerFactory {

  /**
   * Creates the factory.
   *
   * @param priceCatalog part price source
   */
  public GamingComputerFactory(PriceCatalog priceCatalog) {
    super(priceCatalog);
  }

  /**
   * Creates the gaming configuration.
   *
   * @return a complete computer
   */
  @Override
  public Computer createComputer() {
    return new ComputerBuilder(priceCatalog)
        .withCpu(new Cpu("cpu-i7-13700", "LGA1700", 125))
        .withMotherboard(new Motherboard("mb-z790", "LGA1700", 30))
        .withRam(new Ram("ram-16gb-ddr5", 16, 12))
        .withStorage(new Storage("ssd-1tb", 1024, 8))
        .withGpu(new Gpu("gpu-rtx4060", 115))
        .withPsu(750)
        .build();
  }
}
