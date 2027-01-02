import { Navigate } from 'react-router-dom'
import { clearAll } from '../lib/flow'

export default function LoggedIn() {
  const raw = sessionStorage.getItem('auth.result')
  if (!raw) return <Navigate to="/" replace />
  const res = JSON.parse(raw)

  return (
    <div className="done">
      <div className="done__card">
        <div className="done__check" aria-hidden>✓</div>
        <h1>Connexion réussie</h1>
        <p>Bienvenue, <strong>{res.identifier}</strong>.</p>
        <p className="muted small">
          Méthode utilisée : <strong>{res.methodUsed}</strong>
        </p>
        <button
          className="btn btn--primary btn--block"
          onClick={() => { clearAll(); window.location.href = '/' }}
        >
          Se déconnecter
        </button>
      </div>
    </div>
  )
}