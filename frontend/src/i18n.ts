import { ref } from 'vue'

export type Locale = 'en' | 'de'

const stored = localStorage.getItem('locale') as Locale | null
export const locale = ref<Locale>(stored ?? 'en')

type Dict = Record<string, string>

const messages: Record<Locale, Dict> = {
  en: {
    'app.title': 'POS Checkout',
    'app.subtitle': 'Vue 3 · TypeScript · Pinia · Spring Boot · JWT · PostgreSQL',

    'header.logout': 'Log out',

    'stats.transactions': 'Transactions',
    'stats.revenue': 'Revenue',
    'stats.itemsSold': 'Items sold',
    'stats.avgTicket': 'Avg ticket',

    'catalog.title': 'Catalog',

    'cart.title': 'Cart',
    'cart.items': 'ITEMS',
    'cart.empty': '— tap products to add —',
    'cart.total': 'Total',
    'cart.charge': 'Charge →',

    'pay.card': 'CARD',
    'pay.cash': 'CASH',
    'pay.mobile': 'MOBILE',

    'sales.title': 'Recent sales',
    'sales.num': '#',
    'sales.time': 'Time',
    'sales.items': 'Items',
    'sales.payment': 'Payment',
    'sales.total': 'Total',
    'sales.empty': 'no sales yet',

    'login.subtitle': 'Sign in to the register',
    'login.username': 'Username',
    'login.password': 'Password',
    'login.signIn': 'Sign in',
    'login.signingIn': 'Signing in…',
    'login.demo': 'Demo: admin / admin123 (admin) · cashier / cashier123 (cashier)'
  },
  de: {
    'app.title': 'POS Kasse',
    'app.subtitle': 'Vue 3 · TypeScript · Pinia · Spring Boot · JWT · PostgreSQL',

    'header.logout': 'Abmelden',

    'stats.transactions': 'Transaktionen',
    'stats.revenue': 'Umsatz',
    'stats.itemsSold': 'Verkaufte Artikel',
    'stats.avgTicket': 'Ø Bon',

    'catalog.title': 'Katalog',

    'cart.title': 'Warenkorb',
    'cart.items': 'ARTIKEL',
    'cart.empty': '— Produkte antippen zum Hinzufügen —',
    'cart.total': 'Summe',
    'cart.charge': 'Kassieren →',

    'pay.card': 'KARTE',
    'pay.cash': 'BAR',
    'pay.mobile': 'MOBIL',

    'sales.title': 'Letzte Verkäufe',
    'sales.num': '#',
    'sales.time': 'Zeit',
    'sales.items': 'Artikel',
    'sales.payment': 'Zahlung',
    'sales.total': 'Summe',
    'sales.empty': 'noch keine Verkäufe',

    'login.subtitle': 'An der Kasse anmelden',
    'login.username': 'Benutzername',
    'login.password': 'Passwort',
    'login.signIn': 'Anmelden',
    'login.signingIn': 'Anmeldung…',
    'login.demo': 'Demo: admin / admin123 (Admin) · cashier / cashier123 (Kassierer)'
  }
}

export function setLocale(l: Locale) {
  locale.value = l
  localStorage.setItem('locale', l)
}

// Reading locale.value here makes any template calling t() reactive to language changes.
export function t(key: string): string {
  return messages[locale.value][key] ?? messages.en[key] ?? key
}

export function useI18n() {
  return { t, locale, setLocale }
}
