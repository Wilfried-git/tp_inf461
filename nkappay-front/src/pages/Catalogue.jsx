import { useState } from 'react'
import { Link } from 'react-router-dom'
import VisitorHeader from '../components/VisitorHeader'
import { CATALOG } from '../lib/catalog'

const TABS = [
  { id: 'catalogue', label: 'Catalogue' },
  { id: 'apropos', label: 'À propos' },
  { id: 'aide', label: 'Aide' },
]

export default function Catalogue() {
  const [tab, setTab] = useState('catalogue')

  return (
    <div className="visitor-shell">
      <VisitorHeader />

      <div className="visitor-tabs" role="tablist">
        {TABS.map((t) => (
          <button
            key={t.id}
            role="tab"
            aria-selected={tab === t.id}
            className={`visitor-tab ${tab === t.id ? 'visitor-tab--active' : ''}`}
            onClick={() => setTab(t.id)}
          >
            {t.label}
          </button>
        ))}
      </div>

      <main className="visitor-main">
        {tab === 'catalogue' && <CatalogueTab />}
        {tab === 'apropos' && <AProposTab />}
        {tab === 'aide' && <AideTab />}
      </main>
    </div>
  )
}

function CatalogueTab() {
  return (
    <section>
      <div className="visitor-hero">
        <h1>Découvrez les banques et opérateurs disponibles</h1>
        <p>
          Explorez les établissements financiers partenaires de NkapPay. Connectez-vous
          pour vous abonner à l’un d’eux et accéder à votre espace.
        </p>
      </div>

      <div className="catalog-grid">
        {CATALOG.map((bank) => (
          <Link
            key={bank.code}
            to={`/catalogue/banque/${bank.code}`}
            className="bank-card"
          >
            <div
              className="bank-logo"
              style={{ backgroundColor: bank.color }}
              aria-hidden
            >
              {bank.initials}
            </div>
            <div className="bank-card__body">
              <div className="bank-card__head">
                <h3>{bank.name}</h3>
                <span className={`bank-type bank-type--${bank.type === 'Banque' ? 'bank' : 'momo'}`}>
                  {bank.type}
                </span>
              </div>
              <p className="bank-card__tagline">{bank.tagline}</p>
              <div className="bank-card__meta">
                <span>{bank.stats.clients} clients</span>
                <span>{bank.stats.agences} points</span>
              </div>
            </div>
          </Link>
        ))}
      </div>
    </section>
  )
}

function AProposTab() {
  return (
    <section className="visitor-panel">
      <h1>À propos de NkapPay</h1>
      <p>
        NkapPay est une plateforme multi-opérateurs qui rassemble banques et
        portefeuilles mobiles dans un espace unique. Un seul compte, plusieurs
        méthodes d’authentification forte, des transferts intra- et
        inter-opérateurs sécurisés.
      </p>
      <div className="visitor-stats">
        <div><strong>9</strong><span>opérateurs partenaires</span></div>
        <div><strong>4</strong><span>méthodes d’authentification</span></div>
        <div><strong>100%</strong><span>des transferts tracés</span></div>
      </div>
    </section>
  )
}

function AideTab() {
  return (
    <section className="visitor-panel">
      <h1>Besoin d’aide ?</h1>
      <p>
        Vous êtes en mode visiteur. Pour souscrire à un opérateur, vous devez
        d’abord vous connecter ou créer un compte.
      </p>
      <ul className="visitor-faq">
        <li>
          <strong>Comment m’abonner à une banque ?</strong>
          <span>Connectez-vous, rendez-vous dans le catalogue et cliquez sur « S’abonner ».</span>
        </li>
        <li>
          <strong>Comment fonctionne l’authentification ?</strong>
          <span>Vous choisissez une méthode, le backend vérifie et redirige vers votre espace.</span>
        </li>
        <li>
          <strong>Mes données sont-elles protégées ?</strong>
          <span>Oui, chaque opérateur applique ses propres règles de conformité.</span>
        </li>
      </ul>
    </section>
  )
}