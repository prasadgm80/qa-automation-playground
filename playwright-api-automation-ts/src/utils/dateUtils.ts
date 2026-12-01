/** Date helpers for building event payloads with valid, future dates. */

/**
 * Returns an ISO-8601 UTC date-time `daysFromNow` days in the future.
 * Keeps test data valid over time instead of hard-coding a date that goes stale.
 */
export function futureDate(daysFromNow: number): string {
  const date = new Date();
  date.setUTCDate(date.getUTCDate() + daysFromNow);
  // Drop milliseconds for a clean "YYYY-MM-DDTHH:mm:ssZ" value.
  return date.toISOString().replace(/\.\d{3}Z$/, 'Z');
}
