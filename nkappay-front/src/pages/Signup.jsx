import { useState } from 'react'
import { useNavigate, Link } from 'react-router-dom'
import AuthLayout from '../components/AuthLayout'
import { signup } from '../api/auth'

export default function Signup() {
  const navigate = useNavigate()
  const [form, setForm] = useState({
    name: '', identifier: '', password: '', confirm: '',
  })
  const [busy, setBusy] = useState(false)
  const [error, setError] = useState('')
  const [done, setDone] = useState(false)

  const set = (k) => (e) => setForm({ ...form, [k]: e.target.value })

  const onSubmit = async (e) => {
    e.preventDefault()
    const id = form.identifier.trim()
    if (!id) return setError('Email ou téléphone requis.')
    if (form.password.length < 6) return setError('Mot de passe : 6 caractères minimum.')
    if (form.password !== form.confirm) return setError('Les mots de passe ne correspondent pas.')

    setError('')
    setBusy(true)
    try {
      await signup({ name: form.name, identifier: id, password: form.password })
      setDone(true)
    } catch (err) {
      setError(err.message)
    } finally {
      setBusy(false)
    }
  }

  if (done) {
    return (
      <AuthLayout
        headline="Votre compte est prêt."
        subheadline="Connectez-vous avec votre identifiant."
      >
        <h2 className="panel-title">Compte créé</h2>
        <p className="muted">
          Votre compte a été créé avec succès. Vous pouvez maintenant vous connecter.
        </p>
        <button className="btn btn--primary btn--block" onClick={() => navigate('/')}>
          Aller à la connexion
        </button>
      </AuthLayout>
    )
  }

  return (
    <AuthLayout
      headline="Créez votre compte en quelques secondes."
      subheadline="Un identifiant, un mot de passe — et c'est parti."
    >
      <Link to="/" className="back">← Retour à la connexion</Link>
      <h2 className="panel-title">Créer un compte</h2>

      <form onSubmit={onSubmit} className="stack">
        <label className="field">
          <span>Nom complet (optionnel)</span>
          <input
            value={form.name}
            onChange={set('name')}
            placeholder="Jean Mballa"
          />
        </label>

        <label className="field">
          <span>Email ou téléphone</span>
          <input
            value={form.identifier}
            onChange={set('identifier')}
            placeholder="vous@exemple.cm ou +237 6 XX XX XX XX"
          />
        </label>

        <div className="grid-2">
          <label className="field">
            <span>Mot de passe</span>
            <input
              type="password"
              value={form.password}
              onChange={set('password')}
              placeholder="••••••••"
            />
          </label>
          <label className="field">
            <span>Confirmation</span>
            <input
              type="password"
              value={form.confirm}
              onChange={set('confirm')}
              placeholder="••••••••"
            />
          </label>
        </div>

        {error && <p className="error">{error}</p>}

        <button type="submit" className="btn btn--primary btn--block" disabled={busy}>
          {busy ? 'Création…' : 'Créer mon compte'}
        </button>

        <p className="muted">
          Déjà inscrit ? <Link className="link" to="/">Se connecter</Link>
        </p>
      </form>
    </AuthLayout>
  )
}