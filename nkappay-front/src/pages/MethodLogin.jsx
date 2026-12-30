import { useEffect, useState } from 'react'
import { useParams, useNavigate, Link } from 'react-router-dom'
import AuthLayout from '../components/AuthLayout'
import { METHOD_META } from '../components/MethodGrid'
import { PasswordForm, FingerprintForm, FaceForm, OtpForm, ArForm } from '../components/methodForms'
import { authenticate } from '../api/auth'
import { getIdentifier } from '../lib/flow'

const FORMS = {
  'mot-de-passe': PasswordForm,
  'empreinte': FingerprintForm,
  'faciale': FaceForm,
  'otp': OtpForm,
  'realite-augmentee': ArForm,
}

export default function MethodLogin() {
  const { method } = useParams()
  const navigate = useNavigate()
  const identifier = getIdentifier()
  const [busy, setBusy] = useState(false)
  const [error, setError] = useState('')

  useEffect(() => {
    if (!identifier || !FORMS[method]) navigate('/', { replace: true })
  }, [identifier, method, navigate])

  const meta = METHOD_META[method]
  const Form = FORMS[method]
  if (!meta || !Form) return null

  const handleSubmit = async (credentials) => {
    setBusy(true)
    setError('')
    try {
      const res = await authenticate({ identifier, method, credentials })
      sessionStorage.setItem('auth.result', JSON.stringify(res))
      navigate('/espace', { replace: true })
    } catch (e) {
      setError(e.message || 'Échec de la connexion.')
    } finally {
      setBusy(false)
    }
  }

  return (
    <AuthLayout headline={meta.headline} subheadline={meta.subheadline}>
      <Link to="/" className="back">← Changer de méthode</Link>
      <h2 className="panel-title">{meta.title}</h2>
      <p className="muted">
        Compte : <strong>{identifier}</strong>
      </p>

      <Form onSubmit={handleSubmit} busy={busy} />

      {error && <p className="error">{error}</p>}

      <p className="muted small">
        Vos données sont transmises au service d'authentification de votre opérateur.
      </p>
    </AuthLayout>
  )
}