const base = {
  width: 22, height: 22, viewBox: '0 0 24 24', fill: 'none',
  stroke: 'currentColor', strokeWidth: 1.8,
  strokeLinecap: 'round', strokeLinejoin: 'round',
}

export function LockIcon(p) {
  return (<svg {...base} {...p}><rect x="4" y="10" width="16" height="10" rx="2"/><path d="M8 10V7a4 4 0 0 1 8 0v3"/></svg>)
}
export function FingerprintIcon(p) {
  return (<svg {...base} {...p}><path d="M12 11a3 3 0 0 0-3 3v3"/><path d="M15 11a6 6 0 0 0-6 6"/><path d="M18 11a9 9 0 0 0-9 9"/><path d="M9 8a4 4 0 0 1 7 2"/><path d="M12 5a7 7 0 0 1 7 7"/></svg>)
}
export function FaceIcon(p) {
  return (<svg {...base} {...p}><path d="M4 8V6a2 2 0 0 1 2-2h2"/><path d="M20 8V6a2 2 0 0 0-2-2h-2"/><path d="M4 16v2a2 2 0 0 0 2 2h2"/><path d="M20 16v2a2 2 0 0 1-2 2h-2"/><circle cx="9" cy="10" r="1"/><circle cx="15" cy="10" r="1"/><path d="M9 15c1.5 1 4.5 1 6 0"/></svg>)
}
export function SmsIcon(p) {
  return (<svg {...base} {...p}><path d="M21 12a8 8 0 0 1-11.5 7.2L4 20l1-4.5A8 8 0 1 1 21 12Z"/><path d="M8 11h8M8 14h5"/></svg>)
}
export function ArIcon(p) {
  return (<svg {...base} {...p}><path d="M12 3 3 8l9 5 9-5-9-5Z"/><path d="M3 13l9 5 9-5"/><path d="M3 18l9 5 9-5"/></svg>)
}
export function ArrowRight(p) {
  return (<svg {...base} {...p}><path d="M5 12h14M13 6l6 6-6 6"/></svg>)
}