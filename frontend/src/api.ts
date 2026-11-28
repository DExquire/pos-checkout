export interface Product { id: number; name: string; category: string; price: number }
export interface SaleItem { productId: number; name: string; unitPrice: number; quantity: number; lineTotal: number }
export interface Sale { id: number; createdAt: string; total: number; paymentMethod: string; items: SaleItem[] }
export interface Stats { transactions: number; revenue: number; itemsSold: number; avgTicket: number }

export interface AuthResult {
  token: string
  username: string
  role: string
}

const API_BASE = import.meta.env.VITE_API_BASE || '/api'

/* ---- JWT token handling ---- */
let token: string | null = localStorage.getItem('token')
export function setToken(t: string | null) {
  token = t
  if (t) localStorage.setItem('token', t)
  else localStorage.removeItem('token')
}
export function getToken() { return token }

function headers(withBody = false): Record<string, string> {
  const h: Record<string, string> = {}
  if (withBody) h['Content-Type'] = 'application/json'
  if (token) h['Authorization'] = `Bearer ${token}`
  return h
}

async function json<T>(r: Response): Promise<T> {
  if (!r.ok) {
    let msg = `${r.status} ${r.statusText}`
    try {
      const body = await r.json()
      if (body?.message) msg = body.message
    } catch {
      /* ignore non-JSON error bodies */
    }
    throw new Error(msg)
  }
  return r.status === 204 ? (undefined as T) : r.json()
}

export const auth = {
  login: (username: string, password: string) =>
    fetch(`${API_BASE}/auth/login`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ username, password })
    }).then(json<AuthResult>)
}

export const api = {
  products: () => fetch(`${API_BASE}/products`, { headers: headers() }).then(json<Product[]>),
  sales: () => fetch(`${API_BASE}/sales`, { headers: headers() }).then(json<Sale[]>),
  stats: () => fetch(`${API_BASE}/sales/stats`, { headers: headers() }).then(json<Stats>),
  checkout: (paymentMethod: string, items: { productId: number; quantity: number }[]) =>
    fetch(`${API_BASE}/sales/checkout`, {
      method: 'POST',
      headers: headers(true),
      body: JSON.stringify({ paymentMethod, items })
    }).then(json<Sale>)
}
