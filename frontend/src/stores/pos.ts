import { defineStore } from 'pinia'
import { api, type Product, type Sale, type Stats } from '../api'

interface CartLine { product: Product; quantity: number }

export const usePosStore = defineStore('pos', {
  state: () => ({
    products: [] as Product[],
    cart: [] as CartLine[],
    sales: [] as Sale[],
    stats: null as Stats | null,
    payment: 'CARD',
    error: ''
  }),
  getters: {
    cartTotal: (s) => s.cart.reduce((t, l) => t + l.product.price * l.quantity, 0),
    cartCount: (s) => s.cart.reduce((t, l) => t + l.quantity, 0)
  },
  actions: {
    async load() {
      try {
        this.products = await api.products()
        this.sales = await api.sales()
        this.stats = await api.stats()
      } catch (e) { this.error = String(e) }
    },
    add(p: Product) {
      const line = this.cart.find((l) => l.product.id === p.id)
      if (line) line.quantity++
      else this.cart.push({ product: p, quantity: 1 })
    },
    changeQty(id: number, delta: number) {
      const line = this.cart.find((l) => l.product.id === id)
      if (!line) return
      line.quantity += delta
      if (line.quantity <= 0) this.cart = this.cart.filter((l) => l.product.id !== id)
    },
    clear() { this.cart = [] },
    async checkout() {
      if (!this.cart.length) return
      await api.checkout(this.payment, this.cart.map((l) => ({ productId: l.product.id, quantity: l.quantity })))
      this.clear()
      await this.load()
    }
  }
})
