import { useEffect, useState } from 'react'
import { useNavigate, Link } from 'react-router-dom'
import AuthLayout from '../components/AuthLayout'
import { METHOD_META } from '../components/MethodGrid'
import { PasswordForm, FingerprintForm, FaceForm, OtpForm, ArForm } from '../components/methodForms'
import { authenticate } from '../api/auth'
import { getIdentifier, getMethod, clearFlow } from '../lib/flow'

const FORMS = {
  'mot-de-passe': PasswordForm,
  'empreinte': FingerprintForm,
  'faciale': FaceForm,
  'otp': OtpForm,
  'realite-augmentee': ArForm,
}

export default function MethodLogin() {
  const navigate = useNavigate()
  const identifier = getIdentifier()
  const methodKey = getMethod()
  const [busy, setBusy] = useState(false)
  const [error, setError] = useState('')

  useEffect(() => {
    if (!identifier || !methodKey || !FORMS[methodKey]) {
      navigate('/', { replace: true })
    }
  }, [identifier, methodKey, navigate])

  const meta = METHOD_META[methodKey]
  const Form = FORMS[methodKey]
  if (!meta || !Form) return null

  const handleSubmit = async (credentials) => {
    setBusy(true)
    setError('')
    try {
      const value = Object.values(credentials)[0]
      const res = await authenticate({ identifier, credentials: { value } })
      if (!res.success) throw new Error(res.errorMessage || 'Échec de la connexion.')
      sessionStorage.setItem('auth.result', JSON.stringify(res))
      clearFlow()
      navigate('/espace', { replace: true })
    } catch (e) {
      setError(e.message || 'Échec de la connexion.')
    } finally {
      setBusy(false)
    }
  }

  return (
    <AuthLayout headline={meta.headline} subheadline={meta.subheadline}>
      <Link to="/" className="back">← Changer d'identifiant</Link>
      <h2 className="panel-title">{meta.title}</h2>
      <p className="muted">
        Compte : <strong>{identifier}</strong>
      </p>

      <Form onSubmit={handleSubmit} busy={busy} />

      {error && <p className="error">{error}</p>}

      <p className="muted small">
        Méthode imposée par votre opérateur ou vos préférences.
      </p>
    </AuthLayout>
  )
}