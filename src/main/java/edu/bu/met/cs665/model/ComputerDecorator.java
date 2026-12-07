/**
 * Name: Jiankai Wang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: ComputerDecorator.java
 * Description: Base decorator that holds a wrapped computer and checks the power budget.
 */

package edu.bu.met.cs665.model;

/**
 * Base class for upgrades. A decorator extends {@link Computer} (is-a) and
 * holds the decorated computer (has-a). The constructor rejects an upgrade
 * that would exceed the power supply rating.
 */
public abstract class ComputerDecorator extends Computer {

  protected final Computer wrapped;

  /**
   * Wraps a computer and validates the power budget.
   *
   * @param wrapped the computer being decorated
   * @param extraPower additional power required by the upgrade, in watts
   */
  protected ComputerDecorator(Computer wrapped, int extraPower) {
    super();
    if (wrapped == null) {
      throw new IllegalArgumentException("Wrapped computer must not be null");
    }
    if (extraPower < 0) {
      throw new IllegalArgumentException("Extra power must not be negative");
    }
    int requiredPower = wrapped.getPowerDraw() + extraPower;
    if (requiredPower > wrapped.getPsuWattage()) {
      throw new IllegalStateException(
          "Upgrade requires " + requiredPower + "W but the PSU is rated for "
              + wrapped.getPsuWattage() + "W");
    }
    this.wrapped = wrapped;
  }

  /**
   * Delegates the price to the wrapped computer.
   *
   * @return price in dollars
   */
  @Override
  public double getPrice() {
    return wrapped.getPrice();
  }

  /**
   * Delegates the description to the wrapped computer.
   *
   * @return part description
   */
  @Override
  public String getDescription() {
    return wrapped.getDescription();
  }

  /**
   * Delegates the power draw to the wrapped computer.
   *
   * @return power draw in watts
   */
  @Override
  public int getPowerDraw() {
    return wrapped.getPowerDraw();
  }

  /**
   * Delegates the PSU rating to the wrapped computer.
   *
   * @return PSU wattage
   */
  @Override
  public int getPsuWattage() {
    return wrapped.getPsuWattage();
  }
}
