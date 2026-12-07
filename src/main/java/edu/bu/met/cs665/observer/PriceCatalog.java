/**
 * Name: Jiankai Wang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: PriceCatalog.java
 * Description: Part price source and subject in the Observer pattern.
 */

package edu.bu.met.cs665.observer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Stores current part prices and notifies subscribed customers when a
 * watched part reaches the target price. It also acts as the single price
 * source used by the builder.
 */
public class PriceCatalog {

  private final Map<String, Double> partPrices = new HashMap<>();
  private final List<Subscription> subscriptions = new ArrayList<>();

  /**
   * Registers an initial price for a part.
   *
   * @param partId catalog identifier
   * @param price initial price in dollars
   */
  public void registerPart(String partId, double price) {
    if (partId == null || partId.isBlank()) {
      throw new IllegalArgumentException("Part id must not be blank");
    }
    if (price <= 0) {
      throw new IllegalArgumentException("Price must be positive");
    }
    partPrices.put(partId, price);
  }

  /**
   * Returns the current price of a part.
   *
   * @param partId catalog identifier
   * @return price in dollars
   */
  public double getPrice(String partId) {
    Double price = partPrices.get(partId);
    if (price == null) {
      throw new IllegalArgumentException("Unknown part: " + partId);
    }
    return price;
  }

  /**
   * Updates a part price and notifies matching subscribers.
   *
   * @param partId catalog identifier
   * @param newPrice updated price in dollars
   */
  public void updatePrice(String partId, double newPrice) {
    if (newPrice <= 0) {
      throw new IllegalArgumentException("Price must be positive");
    }
    if (!partPrices.containsKey(partId)) {
      throw new IllegalArgumentException("Unknown part: " + partId);
    }
    partPrices.put(partId, newPrice);
    notifyObservers(partId, newPrice);
  }

  /**
   * Subscribes an observer to a part price with a target price.
   *
   * @param observer the customer to notify
   * @param partId the watched part
   * @param targetPrice notify only when the price is at or below this value
   */
  public void subscribe(PriceObserver observer, String partId, double targetPrice) {
    subscriptions.add(new Subscription(observer, partId, targetPrice));
  }

  /**
   * Removes all subscriptions of an observer.
   *
   * @param observer the customer to remove
   */
  public void unsubscribe(PriceObserver observer) {
    subscriptions.removeIf(subscription -> subscription.observer().equals(observer));
  }

  private void notifyObservers(String partId, double newPrice) {
    for (Subscription subscription : subscriptions) {
      boolean samePart = subscription.partId().equals(partId);
      boolean reachedTarget = newPrice <= subscription.targetPrice();
      if (samePart && reachedTarget) {
        subscription.observer().update(partId, newPrice);
      }
    }
  }
}
