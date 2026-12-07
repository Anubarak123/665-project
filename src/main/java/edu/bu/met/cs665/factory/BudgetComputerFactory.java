/**
 * Name: Jiankai Wang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: BudgetComputerFactory.java
 * Description: Factory that creates a low-cost office configuration.
 */

package edu.bu.met.cs665.factory;

import edu.bu.met.cs665.builder.ComputerBuilder;
import edu.bu.met.cs665.model.Computer;
import edu.bu.met.cs665.model.parts.Cpu;
import edu.bu.met.cs665.model.parts.Motherboard;
import edu.bu.met.cs665.model.parts.Ram;
import edu.bu.met.cs665.model.parts.Storage;
import edu.bu.met.cs665.observer.PriceCatalog;

/**
 * Creates a low-cost configuration with integrated graphics.
 */
public class BudgetComputerFactory extends ComputerFactory {

  /**
   * Creates the factory.
   *
   * @param priceCatalog part price source
   */
  public BudgetComputerFactory(PriceCatalog priceCatalog) {
    super(priceCatalog);
  }

  /**
   * Creates the budget configuration.
   *
   * @return a complete computer
   */
  @Override
  public Computer createComputer() {
    return new ComputerBuilder(priceCatalog)
        .withCpu(new Cpu("cpu-i3-12100", "LGA1700", 60))
        .withMotherboard(new Motherboard("mb-b660", "LGA1700", 25))
        .withRam(new Ram("ram-8gb-ddr4", 8, 6))
        .withStorage(new Storage("ssd-256gb", 256, 5))
        .withPsu(450)
        .build();
  }
}
