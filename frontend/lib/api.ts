/**
 * Frontend API adapter.
 *
 * The UI calls same-origin /api routes. next.config.ts proxies them to Spring Boot.
 * Adjust endpoint paths here if your controllers use different mappings.
 */
export async function apiRequest<T>(path: string, init: RequestInit = {}): Promise<T> {
  const response = await fetch(`/api${path}`, {
    ...init,
    headers: {
      ...(init.body ? { "Content-Type": "application/json" } : {}),
      ...init.headers,
    },
    credentials: "include",
    cache: "no-store",
  });

  const contentType = response.headers.get("content-type") || "";
  const payload = contentType.includes("application/json")
    ? await response.json().catch(() => null)
    : await response.text().catch(() => "");

  if (!response.ok) {
    const message =
      (payload && typeof payload === "object" && ("message" in payload || "error" in payload)
        ? (payload.message || payload.error)
        : null) || `Request failed (${response.status})`;
    throw new Error(String(message));
  }

  return payload as T;
}

export const api = {
  register: (data: { username: string; email: string; password: string }) =>
    apiRequest("/auth/register", { method: "POST", body: JSON.stringify(data) }),
  login: (data: { email: string; password: string }) =>
    apiRequest("/auth/login", { method: "POST", body: JSON.stringify(data) }),
  games: () => apiRequest<unknown[]>("/games"),
  game: (id: string) => apiRequest<unknown>(`/games/${id}`),
  competitions: () => apiRequest<unknown[]>("/competitions"),
  competition: (id: string) => apiRequest<unknown>(`/competitions/${id}`),
  teams: () => apiRequest<unknown[]>("/teams"),
  notifications: () => apiRequest<unknown[]>("/notifications"),
};
