import { Navigate } from 'react-router-dom'
import { clearFlow } from '../lib/flow'

export default function LoggedIn() {
  const raw = sessionStorage.getItem('auth.result')
  if (!raw) return <Navigate to="/" replace />
  const res = JSON.parse(raw)

  return (
    <div className="done">
      <div className="done__card">
        <div className="done__check" aria-hidden>✓</div>
        <h1>Connexion réussie</h1>
        <p>Bienvenue, <strong>{res.profile.identifier}</strong>.</p>
        <p>
          Vous allez être redirigé vers le tableau de bord{' '}
          <strong>{res.dashboard === 'admin' ? 'administrateur' : 'client'}</strong>.
        </p>
        <p className="muted small">Méthode utilisée : <strong>{res.method}</strong></p>
        <button
          className="btn btn--primary btn--block"
          onClick={() => { clearFlow(); window.location.href = '/' }}
        >
          Se déconnecter
        </button>
      </div>
    </div>
  )
}