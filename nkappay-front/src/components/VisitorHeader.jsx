import { Link } from 'react-router-dom'
import Brand from './Brand'

export default function VisitorHeader({ showLogin = true }) {
  return (
    <header className="visitor-header">
      <Link to="/catalogue" className="visitor-header__brand">
        <Brand />
      </Link>
      <div className="visitor-header__right">
        <span className="visitor-badge">Mode visiteur</span>
        {showLogin && (
          <Link to="/" className="btn btn--primary visitor-header__cta">
            Se connecter
          </Link>
        )}
      </div>
    </header>
  )
}