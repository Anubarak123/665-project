/**
 * Name: Jiankai Wang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: Motherboard.java
 * Description: Immutable motherboard data used by the builder.
 */

package edu.bu.met.cs665.model.parts;

/**
 * Motherboard specification.
 *
 * @param id catalog identifier used to look up the current price
 * @param socket CPU socket type supported by the board
 * @param powerDraw rated power in watts
 */
public record Motherboard(String id, String socket, int powerDraw) {

  /**
   * Validates the part data.
   */
  public Motherboard {
    if (id == null || id.isBlank()) {
      throw new IllegalArgumentException("Motherboard id must not be blank");
    }
    if (socket == null || socket.isBlank()) {
      throw new IllegalArgumentException("Motherboard socket must not be blank");
    }
    if (powerDraw <= 0) {
      throw new IllegalArgumentException("Motherboard power draw must be positive");
    }
  }
}
