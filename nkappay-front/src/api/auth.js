// Couche d'accès au backend Java.
// Le front envoie { identifier, method, credentials } ;
// le backend résout l'opérateur, choisit la Strategy via son Registre,
// et renvoie le dashboard cible (client | admin). Le front ne décide rien.

const METHODS = ['mot-de-passe', 'empreinte', 'faciale', 'otp', 'realite-augmentee']

export async function authenticate({ identifier, method, credentials }) {
  // POST /api/auth/login
  await new Promise((r) => setTimeout(r, 500))

  if (!identifier) throw new Error('Identifiant requis.')
  if (!METHODS.includes(method)) throw new Error('Moyen de connexion inconnu.')

  // Démo : tout passe, sauf si une valeur contient __invalid__
  if (JSON.stringify(credentials).includes('__invalid__')) {
    throw new Error('Identifiants invalides. Veuillez réessayer.')
  }

  return {
    token: 'demo-jwt',
    method,
    // Le backend décide du dashboard cible — le front ne le déduit jamais.
    dashboard: identifier.startsWith('admin') ? 'admin' : 'client',
    profile: { identifier, displayName: 'Utilisateur démo' },
  }
}

export async function signup(payload) {
  // POST /api/auth/signup
  await new Promise((r) => setTimeout(r, 500))
  if (!payload.email || !payload.password) throw new Error('Champs obligatoires manquants.')
  return { ok: true }
}