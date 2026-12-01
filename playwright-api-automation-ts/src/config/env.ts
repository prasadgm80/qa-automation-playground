import dotenv from 'dotenv';

dotenv.config();

/**
 * Central configuration. Values come from environment variables (or a local
 * `.env` file), falling back to sensible defaults so the suite runs out of the box.
 */
export const env = {
  /** Base URL of the EventHub API (always normalized to end with a slash). */
  baseURL: (process.env.BASE_URL ?? 'https://api.eventhub.rahulshettyacademy.com/api').replace(
    /\/?$/,
    '/',
  ),
  /** Login email for the account used to obtain a JWT. */
  username: process.env.API_USERNAME ?? '',
  /** Login password for that account. */
  password: process.env.API_PASSWORD ?? '',
  /** Per-request timeout in milliseconds. */
  timeout: Number(process.env.HTTP_TIMEOUT_MS ?? 30000),
};
