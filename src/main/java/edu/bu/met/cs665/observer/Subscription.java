/**
 * Name: Jiankai Wang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: Subscription.java
 * Description: Internal record that pairs an observer with a part and target price.
 */

package edu.bu.met.cs665.observer;

/**
 * One price subscription.
 *
 * @param observer the customer to notify
 * @param partId the watched part
 * @param targetPrice the highest price that still triggers a notification
 */
public record Subscription(PriceObserver observer, String partId, double targetPrice) {

  /**
   * Validates the subscription data.
   */
  public Subscription {
    if (observer == null) {
      throw new IllegalArgumentException("Observer must not be null");
    }
    if (partId == null || partId.isBlank()) {
      throw new IllegalArgumentException("Part id must not be blank");
    }
    if (targetPrice <= 0) {
      throw new IllegalArgumentException("Target price must be positive");
    }
  }
}
