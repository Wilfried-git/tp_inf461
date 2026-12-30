import Brand from './Brand'

export default function AuthLayout({ headline, subheadline, children }) {
  return (
    <div className="auth-shell">
      <aside className="auth-aside">
        <Brand />
        <div className="auth-aside__copy">
          <h1>{headline}</h1>
          <p>{subheadline}</p>
        </div>
        <footer className="auth-aside__foot">
          Université de Yaoundé I · INF461 · 2026/2027
        </footer>
      </aside>
      <main className="auth-panel">
        <div className="auth-panel__inner">{children}</div>
      </main>
    </div>
  )
}