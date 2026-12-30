import { useState } from 'react'
import { useNavigate, Link } from 'react-router-dom'
import AuthLayout from '../components/AuthLayout'
import MethodGrid, { METHOD_KEYS } from '../components/MethodGrid'
import { saveIdentifier } from '../lib/flow'
import { ArrowRight } from '../components/icons'

export default function LoginIdentify() {
  const navigate = useNavigate()
  const [identifier, setIdentifier] = useState('')
  const [method, setMethod] = useState('')
  const [error, setError] = useState('')

  const onSubmit = (e) => {
    e.preventDefault()
    if (!identifier.trim()) return setError('Saisissez votre identifiant (email ou téléphone).')
    if (!METHOD_KEYS.includes(method)) return setError('Choisissez un moyen de connexion.')
    setError('')
    saveIdentifier(identifier.trim())
    navigate(`/login/${method}`)
  }

  return (
    <AuthLayout
      headline="Pilotez vos banques et portefeuilles mobiles en un seul espace."
      subheadline="Une connexion unique, plusieurs méthodes d'authentification."
    >
      <h2 className="panel-title">Connexion sécurisée</h2>

      <form onSubmit={onSubmit} className="stack">
        <label className="field">
          <span>Identifiant</span>
          <input
            type="text"
            value={identifier}
            onChange={(e) => setIdentifier(e.target.value)}
            placeholder="email@exemple.cm ou +237 6 XX XX XX XX"
            autoFocus
          />
        </label>

        <div className="field">
          <span>Moyen de connexion</span>
          <MethodGrid value={method} onChange={setMethod} />
        </div>

        {error && <p className="error">{error}</p>}

        <button type="submit" className="btn btn--primary btn--block">
          Continuer <ArrowRight width={18} height={18} />
        </button>

        <p className="muted">
          Pas encore de compte ?{' '}
          <Link className="link" to="/inscription">Créer un compte</Link>
        </p>
      </form>
    </AuthLayout>
  )
}