/**
 * JavaScript utility functions for date/time operations
 * Used by WASM-JS TimeProvider implementation
 */

/**
 * Returns the current timestamp in milliseconds since epoch
 * @returns {number} Current timestamp in milliseconds
 */
function getCurrentTimeMillis() {
    return Date.now();
}

// Export as both named and default for maximum compatibility
export { getCurrentTimeMillis };
export default getCurrentTimeMillis;