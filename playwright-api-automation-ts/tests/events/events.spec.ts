import { test, expect } from '../../src/fixtures/apiFixtures';
import { eventCases, toCreateRequest } from '../../src/data/events.data';
import { EventListResponse, EventResponse } from '../../src/models/types';

test.describe('Events', () => {
  // Data-driven: one test per case in events.data.ts.
  for (const testCase of eventCases) {
    test(`creates an event - ${testCase.name}`, async ({ events }) => {
      const payload = toCreateRequest(testCase);

      const response = await events.create(payload);

      expect(response.status()).toBe(201);
      const body = (await response.json()) as EventResponse;
      expect(body.success).toBe(true);
      expect(body.data.id).toBeGreaterThan(0);
      expect(body.data.title).toBe(payload.title);
      expect(body.data.city).toBe(payload.city);
    });
  }

  test('lists events successfully', async ({ events }) => {
    const response = await events.list();

    expect(response.ok()).toBeTruthy();
    const body = (await response.json()) as EventListResponse;
    expect(body.success).toBe(true);
    expect(Array.isArray(body.data)).toBe(true);
    expect(body.pagination.total).toBeGreaterThanOrEqual(0);
  });

  test('creates, fetches, updates and deletes an event (full lifecycle)', async ({ events }) => {
    const payload = toCreateRequest(eventCases[0]);

    const createResponse = await events.create(payload);
    expect(createResponse.status()).toBe(201);
    const created = (await createResponse.json()) as EventResponse;
    const id = created.data.id;

    const getResponse = await events.getById(id);
    expect(getResponse.ok()).toBeTruthy();
    expect(((await getResponse.json()) as EventResponse).data.id).toBe(id);

    const updateResponse = await events.update(id, { ...payload, title: `${payload.title} (Updated)` });
    expect(updateResponse.ok()).toBeTruthy();
    expect(((await updateResponse.json()) as EventResponse).data.title).toBe(`${payload.title} (Updated)`);

    const deleteResponse = await events.delete(id);
    expect(deleteResponse.ok()).toBeTruthy();
  });
});
