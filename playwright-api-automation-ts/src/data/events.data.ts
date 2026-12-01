import { CreateEventRequest } from '../models/types';
import { futureDate } from '../utils/dateUtils';

/**
 * A single data-driven event case. `daysFromNow` is turned into a real future
 * `eventDate` at build time, so cases never go stale.
 */
export interface EventCase {
  name: string;
  daysFromNow: number;
  event: Omit<CreateEventRequest, 'eventDate'>;
}

/**
 * Event test cases. Add a new object here to add a new data-driven test — no
 * code changes needed. This list scales to hundreds of cases.
 */
export const eventCases: EventCase[] = [
  {
    name: 'conference in Bangalore',
    daysFromNow: 60,
    event: {
      title: 'Tech Summit 2026',
      description: 'A premier technology conference',
      category: 'Conference',
      venue: 'Bangalore International Centre',
      city: 'Bangalore',
      price: 1500,
      totalSeats: 500,
      imageUrl: 'https://example.com/banner.jpg',
    },
  },
  {
    name: 'concert in Mumbai',
    daysFromNow: 30,
    event: {
      title: 'Monsoon Music Night',
      description: 'Live music under the open sky',
      category: 'Concert',
      venue: 'NSCI Dome',
      city: 'Mumbai',
      price: 2500,
      totalSeats: 3000,
      imageUrl: 'https://example.com/concert.jpg',
    },
  },
  {
    name: 'festival in Delhi',
    daysFromNow: 90,
    event: {
      title: 'Diwali Mela',
      description: 'Celebrate the festival of lights',
      category: 'Festival',
      venue: 'Pragati Maidan',
      city: 'Delhi',
      price: 300,
      totalSeats: 10000,
      imageUrl: 'https://example.com/festival.jpg',
    },
  },
];

/** Builds a full CreateEventRequest (with a computed eventDate) from a case. */
export function toCreateRequest(testCase: EventCase): CreateEventRequest {
  return { ...testCase.event, eventDate: futureDate(testCase.daysFromNow) };
}
