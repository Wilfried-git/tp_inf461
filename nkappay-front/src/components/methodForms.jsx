import { useRef, useState } from 'react'
import { FingerprintIcon, FaceIcon, ArIcon } from './icons'

/* ---------- Mot de passe ---------- */
export function PasswordForm({ onSubmit, busy }) {
  const [password, setPassword] = useState('')
  return (
    <form className="stack" onSubmit={(e) => { e.preventDefault(); onSubmit({ password }) }}>
      <label className="field">
        <span>Mot de passe</span>
        <input
          type="password"
          autoFocus
          value={password}
          onChange={(e) => setPassword(e.target.value)}
          placeholder="••••••••"
        />
      </label>
      <div className="field-row">
        <a className="link" href="#">Mot de passe oublié ?</a>
      </div>
      <button className="btn btn--primary btn--block" disabled={busy || password.length === 0}>
        {busy ? 'Vérification…' : 'Se connecter'}
      </button>
    </form>
  )
}

/* ---------- Empreinte ---------- */
export function FingerprintForm({ onSubmit, busy }) {
  return (
    <div className="stack">
      <div className="sensor">
        <FingerprintIcon width={56} height={56} />
        <p>Posez votre doigt sur le capteur</p>
      </div>
      <button
        className="btn btn--primary btn--block"
        disabled={busy}
        onClick={() => onSubmit({ fingerprint: 'FP-' + crypto.randomUUID() })}
      >
        {busy ? 'Lecture…' : 'Simuler le capteur'}
      </button>
    </div>
  )
}

/* ---------- Reconnaissance faciale ---------- */
export function FaceForm({ onSubmit, busy }) {
  return (
    <div className="stack">
      <div className="camera">
        <FaceIcon width={56} height={56} />
        <p>Placez votre visage dans le cadre</p>
      </div>
      <button
        className="btn btn--primary btn--block"
        disabled={busy}
        onClick={() => onSubmit({ face: 'FACE-' + crypto.randomUUID() })}
      >
        {busy ? 'Analyse…' : 'Capturer'}
      </button>
    </div>
  )
}

/* ---------- OTP SMS ---------- */
export function OtpForm({ onSubmit, busy }) {
  const [code, setCode] = useState('')
  const valid = /^\d{6}$/.test(code)
  return (
    <form className="stack" onSubmit={(e) => { e.preventDefault(); onSubmit({ otp: code }) }}>
      <div className="field">
        <span>Code à 6 chiffres</span>
        <OtpInput value={code} onChange={setCode} />
      </div>
      <div className="field-row">
        <button type="button" className="link" onClick={() => setCode('')}>
          Renvoyer le code
        </button>
      </div>
      <button className="btn btn--primary btn--block" disabled={busy || !valid}>
        {busy ? 'Vérification…' : 'Valider le code'}
      </button>
    </form>
  )
}

function OtpInput({ value, onChange }) {
  const refs = useRef([])
  const chars = value.padEnd(6, ' ').slice(0, 6).split('')
  return (
    <div className="otp">
      {chars.map((c, i) => (
        <input
          key={i}
          ref={(el) => (refs.current[i] = el)}
          inputMode="numeric"
          maxLength={1}
          aria-label={`Chiffre ${i + 1}`}
          value={c.trim()}
          onChange={(e) => {
            const d = e.target.value.replace(/\D/g, '')
            const next = chars.slice()
            next[i] = d || ' '
            onChange(next.join('').replace(/\s/g, ''))
            if (d && i < 5) refs.current[i + 1]?.focus()
          }}
          onKeyDown={(e) => {
            if (e.key === 'Backspace' && !c.trim() && i > 0) refs.current[i - 1]?.focus()
          }}
        />
      ))}
    </div>
  )
}

/* ---------- Réalité augmentée ---------- */
export function ArForm({ onSubmit, busy }) {
  return (
    <div className="stack">
      <div className="camera">
        <ArIcon width={56} height={56} />
        <p>Effectuez le geste demandé dans le cadre</p>
      </div>
      <button
        className="btn btn--primary btn--block"
        disabled={busy}
        onClick={() => onSubmit({ gesture: 'AR-' + crypto.randomUUID() })}
      >
        {busy ? 'Analyse…' : 'Simuler le geste'}
      </button>
    </div>
  )
}