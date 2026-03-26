async function sendAuthRequest(path, payload) {
  const response = await fetch(`/api/auth/${path}`, {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify(payload),
  })

  const responseBody = await response.json().catch(() => ({}))

  if (!response.ok) {
    throw new Error(responseBody.message || 'Authentication request failed')
  }

  return responseBody
}

export function login(credentials) {
  return sendAuthRequest('login', credentials)
}

export function register(payload) {
  return sendAuthRequest('register', payload)
}