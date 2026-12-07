/**
 * Name: Jiankai Wang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: Gpu.java
 * Description: Immutable graphics card data used by the builder.
 */

package edu.bu.met.cs665.model.parts;

/**
 * Graphics card specification.
 *
 * @param id catalog identifier used to look up the current price
 * @param powerDraw rated power in watts
 */
public record Gpu(String id, int powerDraw) {

  /**
   * Validates the part data.
   */
  public Gpu {
    if (id == null || id.isBlank()) {
      throw new IllegalArgumentException("GPU id must not be blank");
    }
    if (powerDraw <= 0) {
      throw new IllegalArgumentException("GPU power draw must be positive");
    }
  }
}
