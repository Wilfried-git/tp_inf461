// Mapping méthode backend → clé front
const BACKEND_TO_FRONT = {
  PASSWORD: 'mot-de-passe',
  FINGERPRINT: 'empreinte',
  FACE: 'faciale',
  OTP: 'otp',
  AR: 'realite-augmentee',
  'REALITE-AUGMENTEE': 'realite-augmentee',
}

export const toFrontMethod = (m) =>
  BACKEND_TO_FRONT[String(m || '').toUpperCase()] || null

/**
 * POST /api/auth/discover
 * body: { userId }
 * résp: { method: 'PASSWORD' | 'OTP' | 'FACE' | 'FINGERPRINT' | 'AR' }
 *
 * Mock temporaire : déduit la méthode du mot-clé dans l'identifiant.
 */
export async function discoverMethod(identifier) {
  await new Promise((r) => setTimeout(r, 400))
  if (!identifier) throw new Error('Identifiant requis.')

  const id = identifier.toLowerCase()
  let method = 'PASSWORD'
  if (id.includes('otp')) method = 'OTP'
  else if (id.includes('face')) method = 'FACE'
  else if (id.includes('finger')) method = 'FINGERPRINT'
  else if (id.includes('ar')) method = 'AR'

  return { method }
}

/**
 * POST /api/auth/login
 * body: { userId, credentials: { value } }
 * résp: AuthResult
 */
export async function authenticate({ identifier, credentials }) {
  await new Promise((r) => setTimeout(r, 500))
  if (!identifier) throw new Error('Identifiant requis.')
  if (!credentials?.value) throw new Error('Credentials requis.')

  if (String(credentials.value).includes('__invalid__')) {
    throw new Error('Identifiants invalides. Veuillez réessayer.')
  }

  return {
    success: true,
    token: 'demo-jwt-' + Math.random().toString(36).slice(2),
    methodUsed: 'PASSWORD',
    identifier,
  }
}

/**
 * POST /api/auth/register
 * body: { identifier, name?, password }
 */
export async function signup({ identifier, name, password }) {
  await new Promise((r) => setTimeout(r, 500))
  if (!identifier) throw new Error('Email ou téléphone requis.')
  if (!password) throw new Error('Mot de passe requis.')
  if (password.length < 6) throw new Error('Mot de passe : 6 caractères minimum.')
  return {
    userId: 'u-' + Math.random().toString(36).slice(2, 10),
    method: 'PASSWORD',
  }
}