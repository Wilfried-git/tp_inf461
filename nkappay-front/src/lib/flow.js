const ID_KEY = 'auth.identifier'
const METHOD_KEY = 'auth.method'

export const saveIdentifier = (v) => sessionStorage.setItem(ID_KEY, v)
export const getIdentifier = () => sessionStorage.getItem(ID_KEY) || ''
export const saveMethod = (v) => sessionStorage.setItem(METHOD_KEY, v)
export const getMethod = () => sessionStorage.getItem(METHOD_KEY) || ''

export const clearFlow = () => {
  sessionStorage.removeItem(ID_KEY)
  sessionStorage.removeItem(METHOD_KEY)
}

export const clearAll = () => {
  clearFlow()
  sessionStorage.removeItem('auth.result')
}