const KEY = 'auth.identifier'

export const saveIdentifier = (v) => sessionStorage.setItem(KEY, v)
export const getIdentifier = () => sessionStorage.getItem(KEY) || ''
export const clearFlow = () => sessionStorage.clear()