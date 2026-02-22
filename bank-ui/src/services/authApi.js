const API_BASE = "http://localhost:8080/auth-account/auth";

/**
 * Login API
 * POST /auth-account/auth/login
 * Request: { email, password }
 * Response: { token }
 */
export async function loginApi(payload) {
  const res = await fetch(`${API_BASE}/login`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(payload),
  });

  if (!res.ok) {
    const err = await res.text();
    throw new Error(err || "Login failed");
  }

  const data = await res.json();
  // Extract role from JWT token (you may need to decode it)
  return {
    token: data.token,
    role: "USER", // Default role, should be extracted from token claims
  };
}

/**
 * Register API
 * POST /auth-account/auth/register
 * Request: { 
 *   email, password, fullName, phone, dob, 
 *   addressLine1, addressLine2, city, state, postalCode, country,
 *   agreeToTerms, recaptchaToken 
 * }
 * Response: { token }
 */
export async function registerApi(payload) {
  try {
    // Convert dob to YYYY-MM-DD format if it's a Date object
    if (payload.dob instanceof Date) {
      payload.dob = payload.dob.toISOString().split('T')[0];
    }

    const res = await fetch(`${API_BASE}/register`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(payload),
    });

    if (!res.ok) {
      const err = await res.text();
      throw new Error(err || "Registration failed");
    }

    const data = await res.json();
    return {
      token: data.token,
      role: "USER",
    };
  } catch (error) {
    console.error("Registration error:", error);
    throw error;
  }
}
