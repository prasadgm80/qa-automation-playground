import { test, expect } from '../../src/fixtures/apiFixtures';
import { env } from '../../src/config/env';
import { AuthResponse } from '../../src/models/types';

test.describe('Authentication', () => {
  test('logs in with valid credentials and returns a token', async ({ authService }) => {
    const response = await authService.loginRaw(env.username, env.password);

    expect(response.ok()).toBeTruthy();
    const body = (await response.json()) as AuthResponse;
    expect(body.success).toBe(true);
    expect(body.token).toBeTruthy();
    expect(body.user.email).toBe(env.username);
  });

  test('rejects login with invalid credentials', async ({ authService }) => {
    const response = await authService.loginRaw(env.username, 'wrong-password');

    expect(response.ok()).toBeFalsy();
    expect(response.status()).toBeGreaterThanOrEqual(400);
  });
});
