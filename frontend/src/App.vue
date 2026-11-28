<script setup lang="ts">
import { computed, ref, watch } from 'vue'
import { usePosStore } from './stores/pos'
import { useAuthStore } from './stores/auth'
import { useI18n } from './i18n'
import { theme, toggleTheme } from './theme'
import LoginView from './components/LoginView.vue'
import SelectBox from './components/SelectBox.vue'

const store = usePosStore()
const auth = useAuthStore()
const { t, locale, setLocale } = useI18n()

// load register data once authenticated (reads require a valid JWT)
watch(() => auth.isAuthed, (v) => { if (v) store.load() }, { immediate: true })

const money = (n: number) => '€' + Number(n).toFixed(2)
const time = (s: string) => new Date(s).toLocaleTimeString([], { hour: '2-digit', minute: '2-digit', second: '2-digit' })

const now = ref(new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' }))
setInterval(() => { now.value = new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' }) }, 1000)

const paymentOptions = computed(() => [
  { value: 'CARD', label: t('pay.card') },
  { value: 'CASH', label: t('pay.cash') },
  { value: 'MOBILE', label: t('pay.mobile') }
])
</script>

<template>
  <LoginView v-if="!auth.isAuthed" />

  <div class="app" v-else>
    <!-- header -->
    <header class="topbar">
      <div class="brand">
        <div class="mark">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.9" stroke-linecap="round" stroke-linejoin="round">
            <rect x="2" y="3" width="20" height="14" rx="2"/><path d="M2 10h20M6 21h12M9 17v4M15 17v4"/>
          </svg>
        </div>
        <div>
          <h1>{{ t('app.title') }}</h1>
          <span class="tag">{{ t('app.subtitle') }}</span>
        </div>
      </div>
      <div class="userbar">
        <span class="clock">◉ {{ now }}</span>
        <button class="ghost ticon" @click="toggleTheme()" :title="theme === 'dark' ? 'Light mode' : 'Dark mode'">
          {{ theme === 'dark' ? '☀' : '☾' }}
        </button>
        <div class="langsw">
          <button class="ghost" :class="{ active: locale === 'en' }" @click="setLocale('en')">EN</button>
          <button class="ghost" :class="{ active: locale === 'de' }" @click="setLocale('de')">DE</button>
        </div>
        <span class="userchip">{{ auth.username }} · {{ auth.role }}</span>
        <button class="ghost" @click="auth.logout()">{{ t('header.logout') }}</button>
      </div>
    </header>

    <!-- stat chips -->
    <section class="chips" v-if="store.stats">
      <div class="chip"><div class="k">{{ t('stats.transactions') }}</div><div class="v">{{ store.stats.transactions }}</div></div>
      <div class="chip c"><div class="k">{{ t('stats.revenue') }}</div><div class="v">{{ money(store.stats.revenue) }}</div></div>
      <div class="chip m"><div class="k">{{ t('stats.itemsSold') }}</div><div class="v">{{ store.stats.itemsSold }}</div></div>
      <div class="chip"><div class="k">{{ t('stats.avgTicket') }}</div><div class="v">{{ money(store.stats.avgTicket) }}</div></div>
    </section>

    <!-- register -->
    <div class="register">
      <!-- catalog -->
      <div class="card">
        <h3>{{ t('catalog.title') }}</h3>
        <div class="catalog">
          <button class="tile" v-for="p in store.products" :key="p.id" @click="store.add(p)">
            <span class="nm">{{ p.name }}</span>
            <span class="ct">{{ p.category }}</span>
            <span class="pr">{{ money(p.price) }}</span>
          </button>
        </div>
      </div>

      <!-- receipt cart -->
      <div class="receipt">
        <div class="rhead">
          <h3 style="margin:0">{{ t('cart.title') }}</h3>
          <span class="n">{{ store.cartCount }} {{ t('cart.items') }}</span>
        </div>
        <div class="rbody">
          <div v-if="!store.cart.length" class="empty">{{ t('cart.empty') }}</div>
          <div v-else>
            <div class="line" v-for="l in store.cart" :key="l.product.id">
              <span class="lname">{{ l.product.name }}</span>
              <span class="qty">
                <button class="qbtn" @click="store.changeQty(l.product.id, -1)">−</button>
                <span class="qn">{{ l.quantity }}</span>
                <button class="qbtn" @click="store.changeQty(l.product.id, 1)">+</button>
              </span>
              <span class="lt">{{ money(l.product.price * l.quantity) }}</span>
            </div>
          </div>
        </div>
        <div class="rfoot">
          <div class="total">
            <span class="tl">{{ t('cart.total') }}</span>
            <span class="tv">{{ money(store.cartTotal) }}</span>
          </div>
          <div class="pay">
            <SelectBox v-model="store.payment" :options="paymentOptions" />
            <button class="charge" :disabled="!store.cart.length" @click="store.checkout()">{{ t('cart.charge') }}</button>
          </div>
        </div>
      </div>
    </div>

    <!-- recent sales -->
    <div class="card" style="margin-top:18px;padding:18px 18px 8px">
      <h3>{{ t('sales.title') }}</h3>
      <table>
        <thead><tr><th>{{ t('sales.num') }}</th><th>{{ t('sales.time') }}</th><th>{{ t('sales.items') }}</th><th>{{ t('sales.payment') }}</th><th style="text-align:right">{{ t('sales.total') }}</th></tr></thead>
        <tbody>
          <tr v-for="s in store.sales.slice(0, 8)" :key="s.id">
            <td class="mono muted">{{ s.id }}</td>
            <td class="mono">{{ time(s.createdAt) }}</td>
            <td>{{ s.items.reduce((t, i) => t + i.quantity, 0) }}</td>
            <td><span class="badge ok">{{ s.paymentMethod }}</span></td>
            <td class="mono" style="text-align:right">{{ money(s.total) }}</td>
          </tr>
          <tr v-if="!store.sales.length"><td colspan="5"><div class="empty">{{ t('sales.empty') }}</div></td></tr>
        </tbody>
      </table>
    </div>
  </div>
</template>

<style scoped>
.userbar { display: flex; align-items: center; gap: 8px; flex-wrap: wrap; justify-content: flex-end; }
.userchip { font-size: 12px; font-weight: 600; color: var(--muted); background: var(--panel-2); border: 1px solid var(--line); padding: 5px 10px; border-radius: 999px; }
.ticon { padding: 7px 10px; font-size: 14px; line-height: 1; }
.langsw { display: flex; gap: 4px; }
.langsw .ghost { padding: 6px 9px; font-size: 11px; font-weight: 700; }
@media (max-width: 640px) { .topbar { flex-direction: column; align-items: flex-start; } .userbar { justify-content: flex-start; } }
</style>
