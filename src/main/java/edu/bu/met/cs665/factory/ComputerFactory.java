/**
 * Name: Jiankai Wang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: ComputerFactory.java
 * Description: Abstract creator in the Factory Method pattern.
 */

package edu.bu.met.cs665.factory;

import edu.bu.met.cs665.model.Computer;
import edu.bu.met.cs665.observer.PriceCatalog;

/**
 * Defines the factory method for creating a complete computer. Subclasses
 * decide which parts are used for a price tier.
 */
public abstract class ComputerFactory {

  protected final PriceCatalog priceCatalog;

  /**
   * Creates a factory that passes the price catalog to the builder.
   *
   * @param priceCatalog part price source
   */
  protected ComputerFactory(PriceCatalog priceCatalog) {
    if (priceCatalog == null) {
      throw new IllegalArgumentException("Price catalog must not be null");
    }
    this.priceCatalog = priceCatalog;
  }

  /**
   * Creates a complete computer for this price tier.
   *
   * @return a complete computer
   */
  public abstract Computer createComputer();
}
