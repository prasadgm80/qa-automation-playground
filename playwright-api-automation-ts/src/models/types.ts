/** Payload for POST /auth/login. */
export interface LoginRequest {
  email: string;
  password: string;
}

/** Response from POST /auth/login and /auth/register. */
export interface AuthResponse {
  success: boolean;
  token: string;
  user: {
    id: number;
    email: string;
  };
}

/** Payload for POST /events and PUT /events/{id}. */
export interface CreateEventRequest {
  title: string;
  description: string;
  category: string;
  venue: string;
  city: string;
  eventDate: string;
  price: number;
  totalSeats: number;
  imageUrl: string;
}

/** An event as returned by the API (note: price is returned as a string). */
export interface Event {
  id: number;
  title: string;
  description: string;
  category: string;
  venue: string;
  city: string;
  eventDate: string;
  price: string;
  totalSeats: number;
  availableSeats: number;
  imageUrl: string;
  isStatic: boolean;
  userId: number | null;
  createdAt: string;
  updatedAt: string;
}

/** Response wrapper for a single event (POST/GET/PUT /events/{id}). */
export interface EventResponse {
  success: boolean;
  data: Event;
  message?: string;
}

/** Response wrapper for the event list (GET /events). */
export interface EventListResponse {
  success: boolean;
  data: Event[];
  pagination: {
    total: number;
    page: number;
    limit: number;
    totalPages: number;
  };
}
