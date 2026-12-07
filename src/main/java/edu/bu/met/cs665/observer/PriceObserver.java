/**
 * Name: Jiankai Wang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: PriceObserver.java
 * Description: Observer interface for part price notifications.
 */

package edu.bu.met.cs665.observer;

/**
 * Receives notifications when a watched part reaches its target price.
 */
public interface PriceObserver {

  /**
   * Called when the watched part price is at or below the target price.
   *
   * @param partId the part whose price changed
   * @param newPrice the updated price in dollars
   */
  void update(String partId, double newPrice);
}
