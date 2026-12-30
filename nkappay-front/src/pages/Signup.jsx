import { useState } from 'react'
import { useNavigate, Link } from 'react-router-dom'
import AuthLayout from '../components/AuthLayout'
import { signup } from '../api/auth'
import { METHOD_META, METHOD_KEYS } from '../components/MethodGrid'

const OPERATORS = [
  { id: 'sawa-bank', label: 'Sawa Bank' },
  { id: 'bantu-bank', label: 'Bantu Bank' },
  { id: 'mboa-money', label: 'Mboa Money' },
  { id: 'kribi-cash', label: 'Kribi Cash' },
]

export default function Signup() {
  const navigate = useNavigate()
  const [form, setForm] = useState({
    name: '', email: '', phone: '',
    operator: OPERATORS[0].id, method: 'mot-de-passe',
    password: '', confirm: '',
  })
  const [busy, setBusy] = useState(false)
  const [error, setError] = useState('')
  const [done, setDone] = useState(false)

  const set = (k) => (e) => setForm({ ...form, [k]: e.target.value })

  const onSubmit = async (e) => {
    e.preventDefault()
    if (!form.name || !form.email || !form.phone) return setError('Champs obligatoires manquants.')
    if (form.password.length < 6) return setError('Mot de passe : 6 caractères minimum.')
    if (form.password !== form.confirm) return setError('Les mots de passe ne correspondent pas.')
    setError('')
    setBusy(true)
    try {
      await signup(form)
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
        subheadline="Connectez-vous avec le moyen de votre choix."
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
      subheadline="Renseignez vos informations et choisissez votre moyen de connexion préféré."
    >
      <Link to="/" className="back">← Retour à la connexion</Link>
      <h2 className="panel-title">Créer un compte</h2>

      <form onSubmit={onSubmit} className="stack">
        <div className="grid-2">
          <label className="field">
            <span>Nom complet</span>
            <input value={form.name} onChange={set('name')} placeholder="Jean Mballa" />
          </label>
          <label className="field">
            <span>Téléphone</span>
            <input value={form.phone} onChange={set('phone')} placeholder="+237 6 XX XX XX XX" />
          </label>
        </div>

        <label className="field">
          <span>Email</span>
          <input type="email" value={form.email} onChange={set('email')} placeholder="vous@exemple.cm" />
        </label>

        <div className="grid-2">
          <label className="field">
            <span>Opérateur</span>
            <select value={form.operator} onChange={set('operator')}>
              {OPERATORS.map((o) => (
                <option key={o.id} value={o.id}>{o.label}</option>
              ))}
            </select>
          </label>
          <label className="field">
            <span>Moyen de connexion préféré</span>
            <select value={form.method} onChange={set('method')}>
              {METHOD_KEYS.map((k) => (
                <option key={k} value={k}>{METHOD_META[k].label}</option>
              ))}
            </select>
          </label>
        </div>

        <div className="grid-2">
          <label className="field">
            <span>Mot de passe</span>
            <input type="password" value={form.password} onChange={set('password')} placeholder="••••••••" />
          </label>
          <label className="field">
            <span>Confirmation</span>
            <input type="password" value={form.confirm} onChange={set('confirm')} placeholder="••••••••" />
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