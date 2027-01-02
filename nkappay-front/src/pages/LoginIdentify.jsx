import { useState } from 'react'
import { useNavigate, Link } from 'react-router-dom'
import AuthLayout from '../components/AuthLayout'
import { ArrowRight } from '../components/icons'
import { discoverMethod, toFrontMethod } from '../api/auth'
import { saveIdentifier, saveMethod } from '../lib/flow'

export default function LoginIdentify() {
  const navigate = useNavigate()
  const [identifier, setIdentifier] = useState('')
  const [busy, setBusy] = useState(false)
  const [error, setError] = useState('')

  const onSubmit = async (e) => {
    e.preventDefault()
    const id = identifier.trim()
    if (!id) return setError('Saisissez votre email ou votre téléphone.')

    setError('')
    setBusy(true)
    try {
      const { method } = await discoverMethod(id)
      const front = toFrontMethod(method)
      if (!front) throw new Error(`Méthode non supportée par l'application : ${method}`)
      saveIdentifier(id)
      saveMethod(front)
      navigate('/login')
    } catch (err) {
      setError(err.message || 'Impossible de déterminer la méthode de connexion.')
    } finally {
      setBusy(false)
    }
  }

  return (
    <AuthLayout
      headline="Pilotez vos banques et portefeuilles mobiles en un seul espace."
      subheadline="Une connexion unique, plusieurs méthodes d'authentification."
    >
      <h2 className="panel-title">Connexion sécurisée</h2>

      <form onSubmit={onSubmit} className="stack">
        <label className="field">
          <span>Email ou téléphone</span>
          <input
            type="text"
            value={identifier}
            onChange={(e) => setIdentifier(e.target.value)}
            placeholder="email@exemple.cm ou +237 6 XX XX XX XX"
            autoFocus
          />
        </label>

        {error && <p className="error">{error}</p>}

        <button type="submit" className="btn btn--primary btn--block" disabled={busy}>
          {busy ? 'Vérification…' : 'Continuer'}
          {!busy && <ArrowRight width={18} height={18} />}
        </button>

        <div className="or-divider"><span>ou</span></div>

        <button
          type="button"
          className="btn btn--ghost btn--block"
          onClick={() => navigate('/catalogue')}
        >
          Continuer en tant que visiteur
        </button>

        <p className="muted">
          Pas encore de compte ?{' '}
          <Link className="link" to="/inscription">Créer un compte</Link>
        </p>
      </form>
    </AuthLayout>
  )
}