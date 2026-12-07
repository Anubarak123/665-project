/**
 * Name: Jiankai Wang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: PriceCatalogTest.java
 * Description: Tests for target-price filtering in the Observer pattern.
 */

package edu.bu.met.cs665.observer;

import static org.junit.Assert.assertEquals;

import java.util.concurrent.atomic.AtomicInteger;
import org.junit.Before;
import org.junit.Test;

/**
 * Covers notification when the target price is reached and silence above it.
 */
public class PriceCatalogTest {

  private PriceCatalog priceCatalog;

  /**
   * Creates a catalog with one GPU price.
   */
  @Before
  public void setUp() {
    priceCatalog = new PriceCatalog();
    priceCatalog.registerPart("gpu-rtx4060", 310.0);
  }

  /**
   * Verifies that a drop at or below the target price notifies the observer.
   */
  @Test
  public void testNotifiesWhenPriceReachesTarget() {
    AtomicInteger alerts = new AtomicInteger();
    PriceObserver observer = (partId, newPrice) -> alerts.incrementAndGet();

    priceCatalog.subscribe(observer, "gpu-rtx4060", 300.0);
    priceCatalog.updatePrice("gpu-rtx4060", 280.0);

    assertEquals(1, alerts.get());
  }

  /**
   * Verifies that a price above the target does not notify the observer.
   */
  @Test
  public void testDoesNotNotifyAboveTarget() {
    AtomicInteger alerts = new AtomicInteger();
    PriceObserver observer = (partId, newPrice) -> alerts.incrementAndGet();

    priceCatalog.subscribe(observer, "gpu-rtx4060", 300.0);
    priceCatalog.updatePrice("gpu-rtx4060", 305.0);

    assertEquals(0, alerts.get());
  }
}
