import { useState } from 'react'
import { Link, useParams, useNavigate } from 'react-router-dom'
import VisitorHeader from '../components/VisitorHeader'
import { findBank } from '../lib/catalog'

export default function BankDetail() {
  const { code } = useParams()
  const navigate = useNavigate()
  const bank = findBank(code)
  const [showUnavailable, setShowUnavailable] = useState(false)

  if (!bank) {
    return (
      <div className="visitor-shell">
        <VisitorHeader />
        <main className="visitor-main">
          <div className="visitor-empty">
            <h2>Opérateur introuvable</h2>
            <p>Ce code ne correspond à aucun opérateur du catalogue.</p>
            <Link to="/catalogue" className="btn btn--primary">Retour au catalogue</Link>
          </div>
        </main>
      </div>
    )
  }

  return (
    <div className="visitor-shell">
      <VisitorHeader />

      <main className="visitor-main">
        <Link to="/catalogue" className="back">← Retour au catalogue</Link>

        <article className="bank-detail">
          <header className="bank-detail__head">
            <div
              className="bank-logo bank-logo--lg"
              style={{ backgroundColor: bank.color }}
              aria-hidden
            >
              {bank.initials}
            </div>
            <div>
              <span className={`bank-type bank-type--${bank.type === 'Banque' ? 'bank' : 'momo'}`}>
                {bank.type}
              </span>
              <h1>{bank.name}</h1>
              <p className="bank-detail__tagline">{bank.tagline}</p>
            </div>
          </header>

          <p className="bank-detail__desc">{bank.description}</p>

          <div className="bank-detail__grid">
            <div>
              <h2>Services proposés</h2>
              <ul className="bank-services">
                {bank.services.map((s) => (
                  <li key={s}>{s}</li>
                ))}
              </ul>
            </div>
            <div>
              <h2>En chiffres</h2>
              <div className="bank-stats">
                <div><strong>{bank.stats.clients}</strong><span>clients</span></div>
                <div><strong>{bank.stats.agences}</strong><span>points de service</span></div>
              </div>
            </div>
          </div>

          <div className="bank-detail__cta">
            <button
              className="btn btn--primary btn--block"
              onClick={() => setShowUnavailable(true)}
            >
              S’abonner à {bank.short}
            </button>
            <p className="muted small">
              Vous êtes en mode visiteur. Connectez-vous pour finaliser votre abonnement.
            </p>
          </div>
        </article>
      </main>

      {showUnavailable && (
        <div className="unavailable-overlay" role="dialog" aria-modal="true">
          <div className="unavailable-card">
            <div className="unavailable-icon" aria-hidden>!</div>
            <h2>Abonnement indisponible pour le moment</h2>
            <p>
              Vous devez d’abord vous connecter à votre compte NkapPay pour vous
              abonner à <strong>{bank.name}</strong>.
            </p>
            <div className="unavailable-actions">
              <button
                className="btn btn--primary"
                onClick={() => {
                  setShowUnavailable(false)
                  navigate('/')
                }}
              >
                Se connecter
              </button>
              <button
                className="btn btn--ghost"
                onClick={() => setShowUnavailable(false)}
              >
                Retour
              </button>
            </div>
          </div>
        </div>
      )}
    </div>
  )
}