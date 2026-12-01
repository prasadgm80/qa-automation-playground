import { defineConfig } from '@playwright/test';
import { env } from './src/config/env';

/**
 * Playwright configuration tuned for API testing at scale (400+ tests):
 * fully parallel, worker-driven concurrency, CI-only retries, and both an
 * HTML report (auto-opened locally) and JUnit XML (for CI).
 */
export default defineConfig({
  testDir: './tests',
  fullyParallel: true,
  forbidOnly: !!process.env.CI,
  retries: process.env.CI ? 2 : 0,
  // Default to the CPU count locally; CI sets --workers per shard.
  workers: process.env.CI ? 4 : undefined,
  timeout: 60000,
  reporter: process.env.CI
    ? [
        ['blob'],
        ['junit', { outputFile: 'test-results/junit.xml' }],
        ['list'],
      ]
    : [
        ['list'],
        ['html', { open: 'on-failure' }],
      ],
  use: {
    baseURL: env.baseURL,
    extraHTTPHeaders: {
      Accept: 'application/json',
      'Content-Type': 'application/json',
    },
    // Per-request timeout for API calls.
    actionTimeout: env.timeout,
  },
});
