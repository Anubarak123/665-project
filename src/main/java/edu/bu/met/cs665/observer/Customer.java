/**
 * Name: Jiankai Wang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: Customer.java
 * Description: Concrete observer that logs price notifications.
 */

package edu.bu.met.cs665.observer;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Concrete observer for a customer. It logs every notification that passes
 * the target price filter in {@link PriceCatalog}.
 */
public class Customer implements PriceObserver {

  private static final Logger LOGGER = LogManager.getLogger(Customer.class);

  private final String name;

  /**
   * Creates a customer.
   *
   * @param name display name used in log messages
   */
  public Customer(String name) {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("Customer name must not be blank");
    }
    this.name = name;
  }

  /**
   * Returns the customer name.
   *
   * @return display name
   */
  public String getName() {
    return name;
  }

  /**
   * Logs a price notification.
   *
   * @param partId the part whose price changed
   * @param newPrice the updated price in dollars
   */
  @Override
  public void update(String partId, double newPrice) {
    LOGGER.info("{} received price alert: {} is now ${}", name, partId,
        String.format("%.2f", newPrice));
  }
}
