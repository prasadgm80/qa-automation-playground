import { APIRequestContext, APIResponse } from '@playwright/test';
import { CreateEventRequest } from '../models/types';

/**
 * Thin wrapper over the EventHub `/events` endpoints. Every call carries the
 * bearer token and returns the raw APIResponse so tests own the assertions.
 */
export class EventService {
  constructor(
    private readonly request: APIRequestContext,
    private readonly token: string,
  ) {}

  private authHeader(): Record<string, string> {
    return { Authorization: `Bearer ${this.token}` };
  }

  /** POST /events — create a new event. */
  create(event: CreateEventRequest): Promise<APIResponse> {
    return this.request.post('events', { headers: this.authHeader(), data: event });
  }

  /** GET /events — list events. */
  list(): Promise<APIResponse> {
    return this.request.get('events', { headers: this.authHeader() });
  }

  /** GET /events/{id} — fetch a single event. */
  getById(id: number): Promise<APIResponse> {
    return this.request.get(`events/${id}`, { headers: this.authHeader() });
  }

  /** PUT /events/{id} — update an event. */
  update(id: number, event: CreateEventRequest): Promise<APIResponse> {
    return this.request.put(`events/${id}`, { headers: this.authHeader(), data: event });
  }

  /** DELETE /events/{id} — delete an event. */
  delete(id: number): Promise<APIResponse> {
    return this.request.delete(`events/${id}`, { headers: this.authHeader() });
  }
}
