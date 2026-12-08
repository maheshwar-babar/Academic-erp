const BASE_URL = import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080';

export class ApiError extends Error {
  constructor(status, message) {
    super(message);
    this.status = status;
  }
}

async function request(token, path, options = {}) {
  let response;
  try {
    response = await fetch(BASE_URL + path, {
      ...options,
      headers: { Authorization: `Bearer ${token}`, 'Content-Type': 'application/json' },
    });
  } catch {
    throw new ApiError(0, 'Cannot reach the server. Check that the backend is running.');
  }
  const body = await response.json().catch(() => null);
  if (!response.ok) {
    throw new ApiError(response.status, body?.message || `Request failed (${response.status}).`);
  }
  if (body === null) {
    throw new ApiError(response.status, 'The server sent an unreadable response.');
  }
  return body;
}

export const getCurrentUser = (token) => request(token, '/api/me');
export const getDueBills = (token) => request(token, '/api/student/bills');
export const getBill = (token, id) => request(token, `/api/student/bills/${id}`);
export const payBill = (token, id, amount) =>
  request(token, `/api/student/bills/${id}/payments`, {
    method: 'POST',
    body: JSON.stringify({ amount }),
  });
export const getAllBills = (token) => request(token, '/api/admin/bills');
