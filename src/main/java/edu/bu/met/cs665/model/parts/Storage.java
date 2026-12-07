/**
 * Name: Jiankai Wang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: Storage.java
 * Description: Immutable storage data used by the builder.
 */

package edu.bu.met.cs665.model.parts;

/**
 * Storage specification.
 *
 * @param id catalog identifier used to look up the current price
 * @param capacityGb capacity in gigabytes
 * @param powerDraw rated power in watts
 */
public record Storage(String id, int capacityGb, int powerDraw) {

  /**
   * Validates the part data.
   */
  public Storage {
    if (id == null || id.isBlank()) {
      throw new IllegalArgumentException("Storage id must not be blank");
    }
    if (capacityGb <= 0) {
      throw new IllegalArgumentException("Storage capacity must be positive");
    }
    if (powerDraw <= 0) {
      throw new IllegalArgumentException("Storage power draw must be positive");
    }
  }
}
