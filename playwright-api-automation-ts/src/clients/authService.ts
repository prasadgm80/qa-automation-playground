import { APIRequestContext, APIResponse, expect } from '@playwright/test';
import { env } from '../config/env';
import { AuthResponse } from '../models/types';

/** Handles authentication against the EventHub API. */
export class AuthService {
  constructor(private readonly request: APIRequestContext) {}

  /** Logs in and returns the JWT bearer token. Fails the test if login is unsuccessful. */
  async login(email: string = env.username, password: string = env.password): Promise<string> {
    const response = await this.loginRaw(email, password);
    expect(
      response.ok(),
      `Login failed: ${response.status()} ${await response.text()}`,
    ).toBeTruthy();
    const body = (await response.json()) as AuthResponse;
    return body.token;
  }

  /** Performs a raw login request (no assertions) for negative/validation tests. */
  loginRaw(email: string, password: string): Promise<APIResponse> {
    return this.request.post('auth/login', { data: { email, password } });
  }
}
