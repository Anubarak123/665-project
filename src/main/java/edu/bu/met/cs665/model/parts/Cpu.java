/**
 * Name: Jiankai Wang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: Cpu.java
 * Description: Immutable CPU data used by the builder.
 */

package edu.bu.met.cs665.model.parts;

/**
 * CPU specification.
 *
 * @param id catalog identifier used to look up the current price
 * @param socket motherboard socket type, for example LGA1700
 * @param powerDraw rated power in watts
 */
public record Cpu(String id, String socket, int powerDraw) {

  /**
   * Validates the part data.
   */
  public Cpu {
    if (id == null || id.isBlank()) {
      throw new IllegalArgumentException("CPU id must not be blank");
    }
    if (socket == null || socket.isBlank()) {
      throw new IllegalArgumentException("CPU socket must not be blank");
    }
    if (powerDraw <= 0) {
      throw new IllegalArgumentException("CPU power draw must be positive");
    }
  }
}
