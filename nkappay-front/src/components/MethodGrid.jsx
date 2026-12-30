import { LockIcon, FingerprintIcon, FaceIcon, SmsIcon, ArIcon } from './icons'

export const METHOD_META = {
  'mot-de-passe': {
    label: 'Mot de passe',
    Icon: LockIcon,
    title: 'Connexion par mot de passe',
    headline: 'Votre mot de passe, votre première clé.',
    subheadline: 'Saisissez votre mot de passe pour accéder à votre espace.',
  },
  'empreinte': {
    label: 'Empreinte digitale',
    Icon: FingerprintIcon,
    title: 'Empreinte digitale',
    headline: 'Un simple toucher suffit.',
    subheadline: 'Authentifiez-vous via le capteur de votre appareil.',
  },
  'faciale': {
    label: 'Reconnaissance faciale',
    Icon: FaceIcon,
    title: 'Reconnaissance faciale',
    headline: 'Votre visage est votre identité.',
    subheadline: 'Placez votre visage dans le cadre pour continuer.',
  },
  'otp': {
    label: 'OTP SMS',
    Icon: SmsIcon,
    title: 'Code par SMS',
    headline: 'Un code à usage unique, envoyé par SMS.',
    subheadline: 'Saisissez le code à 6 chiffres reçu sur votre téléphone.',
  },
  'realite-augmentee': {
    label: 'Réalité augmentée',
    Icon: ArIcon,
    title: 'Réalité augmentée',
    headline: 'Authentification par geste en réalité augmentée.',
    subheadline: 'Effectuez le geste demandé dans le cadre.',
  },
}

export const METHOD_KEYS = Object.keys(METHOD_META)

export default function MethodGrid({ value, onChange }) {
  return (
    <div className="method-grid" role="radiogroup" aria-label="Moyen de connexion">
      {METHOD_KEYS.map((key) => {
        const { label, Icon } = METHOD_META[key]
        const selected = value === key
        return (
          <button
            type="button"
            key={key}
            role="radio"
            aria-checked={selected}
            className={`method-card ${selected ? 'method-card--selected' : ''}`}
            onClick={() => onChange(key)}
          >
            <Icon />
            <span>{label}</span>
            {selected && <span className="method-card__check" aria-hidden>✓</span>}
          </button>
        )
      })}
    </div>
  )
}