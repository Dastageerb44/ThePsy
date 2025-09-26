/**
 * JavaScript utility functions for date/time operations
 * Used by WASM-JS TimeProvider implementation
 */

/**
 * Returns the current timestamp in milliseconds since epoch
 * @returns {number} Current timestamp in milliseconds
 */
export function getCurrentTimeMillis() {
    return Date.now();
}