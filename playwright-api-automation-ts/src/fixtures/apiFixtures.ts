import { test as base } from '@playwright/test';
import { env } from '../config/env';
import { AuthService } from '../clients/authService';
import { EventService } from '../clients/eventService';

interface WorkerFixtures {
  /** JWT obtained once per worker and reused across all its tests. */
  authToken: string;
}

interface TestFixtures {
  /** Auth client bound to the test-scoped request context (for login tests). */
  authService: AuthService;
  /** Event client pre-authenticated with the worker token. */
  events: EventService;
}

/**
 * Shared test object with custom fixtures. Token management is worker-scoped:
 * each worker logs in a single time, so a large suite performs only one login
 * per parallel worker rather than one per test.
 */
export const test = base.extend<TestFixtures, WorkerFixtures>({
  authToken: [
    async ({ playwright }, use) => {
      const context = await playwright.request.newContext({
        baseURL: env.baseURL,
        extraHTTPHeaders: { Accept: 'application/json', 'Content-Type': 'application/json' },
      });
      const token = await new AuthService(context).login();
      await use(token);
      await context.dispose();
    },
    { scope: 'worker' },
  ],

  authService: async ({ request }, use) => {
    await use(new AuthService(request));
  },

  events: async ({ request, authToken }, use) => {
    await use(new EventService(request, authToken));
  },
});

export { expect } from '@playwright/test';
