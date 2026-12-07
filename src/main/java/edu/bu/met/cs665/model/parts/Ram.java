/**
 * Name: Jiankai Wang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: Ram.java
 * Description: Immutable memory data used by the builder.
 */

package edu.bu.met.cs665.model.parts;

/**
 * Memory specification.
 *
 * @param id catalog identifier used to look up the current price
 * @param capacityGb capacity in gigabytes
 * @param powerDraw rated power in watts
 */
public record Ram(String id, int capacityGb, int powerDraw) {

  /**
   * Validates the part data.
   */
  public Ram {
    if (id == null || id.isBlank()) {
      throw new IllegalArgumentException("RAM id must not be blank");
    }
    if (capacityGb <= 0) {
      throw new IllegalArgumentException("RAM capacity must be positive");
    }
    if (powerDraw <= 0) {
      throw new IllegalArgumentException("RAM power draw must be positive");
    }
  }
}
