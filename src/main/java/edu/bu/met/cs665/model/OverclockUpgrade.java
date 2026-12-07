/**
 * Name: Jiankai Wang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: OverclockUpgrade.java
 * Description: Decorator that adds an overclock kit to a finished computer.
 */

package edu.bu.met.cs665.model;

/**
 * Adds an overclock kit to a finished computer. The kit raises the price and
 * the power draw; the power budget is checked by the decorator constructor.
 */
public class OverclockUpgrade extends ComputerDecorator {

  /** Additional power required by the kit, in watts. */
  public static final int EXTRA_POWER = 45;

  /** Fixed price of the kit, in dollars. */
  public static final double UPGRADE_PRICE = 120.0;

  /**
   * Wraps a computer with the overclock kit.
   *
   * @param wrapped the computer to upgrade
   */
  public OverclockUpgrade(Computer wrapped) {
    super(wrapped, EXTRA_POWER);
  }

  /**
   * Returns the wrapped price plus the kit price.
   *
   * @return price in dollars
   */
  @Override
  public double getPrice() {
    return wrapped.getPrice() + UPGRADE_PRICE;
  }

  /**
   * Returns the wrapped description plus the kit name.
   *
   * @return part description
   */
  @Override
  public String getDescription() {
    return wrapped.getDescription() + " + Overclock Kit";
  }

  /**
   * Returns the wrapped power draw plus the kit power.
   *
   * @return power draw in watts
   */
  @Override
  public int getPowerDraw() {
    return wrapped.getPowerDraw() + EXTRA_POWER;
  }
}
