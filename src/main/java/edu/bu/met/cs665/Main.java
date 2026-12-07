/**
 * Name: Jiankai Wang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: Main.java
 * Description: Demonstrates the four patterns and the three business rules.
 */

package edu.bu.met.cs665;

import edu.bu.met.cs665.builder.ComputerBuilder;
import edu.bu.met.cs665.factory.BudgetComputerFactory;
import edu.bu.met.cs665.factory.GamingComputerFactory;
import edu.bu.met.cs665.model.Computer;
import edu.bu.met.cs665.model.OverclockUpgrade;
import edu.bu.met.cs665.model.parts.Cpu;
import edu.bu.met.cs665.model.parts.Gpu;
import edu.bu.met.cs665.model.parts.Motherboard;
import edu.bu.met.cs665.model.parts.Ram;
import edu.bu.met.cs665.model.parts.Storage;
import edu.bu.met.cs665.observer.Customer;
import edu.bu.met.cs665.observer.PriceCatalog;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Runs a console demonstration of the computer configuration shop.
 */
public class Main {

  private static final Logger LOGGER = LogManager.getLogger(Main.class);

  /**
   * Starts the demonstration.
   *
   * @param args command-line arguments, not used
   */
  public static void main(String[] args) {
    PriceCatalog priceCatalog = createPriceCatalog();

    Customer customer = new Customer("Jiankai Wang");
    priceCatalog.subscribe(customer, "gpu-rtx4060", 300.0);

    Computer budget = new BudgetComputerFactory(priceCatalog).createComputer();
    printComputer("Budget factory", budget);

    Computer gaming = new GamingComputerFactory(priceCatalog).createComputer();
    printComputer("Gaming factory", gaming);

    Computer custom = new ComputerBuilder(priceCatalog)
        .withCpu(new Cpu("cpu-i5-13400", "LGA1700", 65))
        .withMotherboard(new Motherboard("mb-b760", "LGA1700", 28))
        .withRam(new Ram("ram-16gb-ddr5", 16, 12))
        .withStorage(new Storage("ssd-512gb", 512, 6))
        .withGpu(new Gpu("gpu-rtx4060", 115))
        .withPsu(650)
        .build();
    printComputer("Builder custom", custom);

    Computer upgraded = new OverclockUpgrade(custom);
    printComputer("Decorator overclock", upgraded);

    demonstrateSocketMismatch(priceCatalog);
    demonstratePowerLimit(priceCatalog);
    demonstratePriceAlert(priceCatalog);
  }

  private static PriceCatalog createPriceCatalog() {
    PriceCatalog priceCatalog = new PriceCatalog();
    priceCatalog.registerPart("cpu-i3-12100", 120.0);
    priceCatalog.registerPart("cpu-i5-13400", 190.0);
    priceCatalog.registerPart("cpu-i7-13700", 320.0);
    priceCatalog.registerPart("mb-b660", 90.0);
    priceCatalog.registerPart("mb-b760", 130.0);
    priceCatalog.registerPart("mb-z790", 220.0);
    priceCatalog.registerPart("mb-b650", 150.0);
    priceCatalog.registerPart("ram-8gb-ddr4", 35.0);
    priceCatalog.registerPart("ram-16gb-ddr5", 70.0);
    priceCatalog.registerPart("ssd-256gb", 30.0);
    priceCatalog.registerPart("ssd-512gb", 45.0);
    priceCatalog.registerPart("ssd-1tb", 80.0);
    priceCatalog.registerPart("gpu-rtx4060", 310.0);
    return priceCatalog;
  }

  private static void printComputer(String label, Computer computer) {
    LOGGER.info("{}: {}", label, computer.getDescription());
    LOGGER.info("{}: price=${}, power={}W, PSU={}W", label,
        String.format("%.2f", computer.getPrice()), computer.getPowerDraw(),
        computer.getPsuWattage());
  }

  private static void demonstrateSocketMismatch(PriceCatalog priceCatalog) {
    try {
      new ComputerBuilder(priceCatalog)
          .withCpu(new Cpu("cpu-i7-13700", "LGA1700", 125))
          .withMotherboard(new Motherboard("mb-b650", "AM5", 30))
          .withRam(new Ram("ram-16gb-ddr5", 16, 12))
          .withStorage(new Storage("ssd-1tb", 1024, 8))
          .withPsu(750)
          .build();
      LOGGER.error("Socket mismatch was not rejected");
    } catch (IllegalStateException exception) {
      LOGGER.info("Builder rejected the build: {}", exception.getMessage());
    }
  }

  private static void demonstratePowerLimit(PriceCatalog priceCatalog) {
    try {
      Computer lowPower = new ComputerBuilder(priceCatalog)
          .withCpu(new Cpu("cpu-i3-12100", "LGA1700", 60))
          .withMotherboard(new Motherboard("mb-b660", "LGA1700", 25))
          .withRam(new Ram("ram-8gb-ddr4", 8, 6))
          .withStorage(new Storage("ssd-256gb", 256, 5))
          .withPsu(150)
          .build();
      new OverclockUpgrade(lowPower);
      LOGGER.error("Power limit was not enforced");
    } catch (IllegalStateException exception) {
      LOGGER.info("Decorator rejected the upgrade: {}", exception.getMessage());
    }
  }

  private static void demonstratePriceAlert(PriceCatalog priceCatalog) {
    LOGGER.info("GPU price 310 -> 305, target 300: no alert expected");
    priceCatalog.updatePrice("gpu-rtx4060", 305.0);
    LOGGER.info("GPU price 305 -> 280, target 300: alert expected");
    priceCatalog.updatePrice("gpu-rtx4060", 280.0);
  }
}
