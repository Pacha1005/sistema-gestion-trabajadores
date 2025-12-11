// =========================
// 🔐 TOKEN FUNCTIONS
// =========================

// Guardar token al iniciar sesión (cookie de SESIÓN)
function guardarToken(token) {
    localStorage.setItem("token", token);
    // Cookie de SESIÓN (sin max-age = se borra al cerrar navegador)
    document.cookie = `token=${token}; path=/; SameSite=Lax`;
}

// Obtener token almacenado
function obtenerToken() {
    return localStorage.getItem("token");
}

// Eliminar token (logout completo)
function logout() {
    // Limpiar localStorage
    localStorage.removeItem("token");
    localStorage.removeItem("username");
    localStorage.removeItem("roles");
    
    // Limpiar cookie
    document.cookie = "token=; path=/; max-age=0; SameSite=Lax";
    
    // Limpiar sessionStorage
    sessionStorage.clear();
    
    // Redirigir al login
    window.location.href = "/login";
}

// =========================
// 🔐 INTERCEPTOR FETCH
// =========================

const originalFetch = window.fetch;

window.fetch = async (url, options = {}) => {

    const token = obtenerToken();

    if (token) {
        options.headers = {
            ...(options.headers || {}),
            "Authorization": "Bearer " + token
        };
    }

    const response = await originalFetch(url, options);

    // Si el token expiró o no es válido → logout automático
    if (response.status === 401 || response.status === 403) {
        logout();
    }

    return response;
};

// =========================
// 🔐 OBTENER ROLES DEL TOKEN
// =========================
function obtenerRoles() {
    const token = obtenerToken();
    if (!token) return [];

    try {
        const payload = JSON.parse(atob(token.split(".")[1]));
        return payload.roles || [];
    } catch (e) {
        return [];
    }
}

// =========================
// 🔐 VERIFICAR COOKIE AL CARGAR PÁGINA
// =========================
window.addEventListener("load", function() {
    const token = obtenerToken();
    const cookieToken = getCookie("token");
    
    // Si hay token en localStorage pero NO en cookie = navegador cerrado previamente
    if (token && !cookieToken) {
        console.log("⚠️ Sesión expirada (navegador cerrado). Limpiando localStorage...");
        logout();
    }
});

// Función auxiliar para leer cookies
function getCookie(name) {
    const value = `; ${document.cookie}`;
    const parts = value.split(`; ${name}=`);
    if (parts.length === 2) return parts.pop().split(';').shift();
    return null;
}
