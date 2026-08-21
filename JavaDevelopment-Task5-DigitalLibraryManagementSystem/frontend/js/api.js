const API_BASE = window.DIGITAL_LIBRARY_API || 'http://localhost:8080/api';

function getToken() { return sessionStorage.getItem('library_token'); }
function getStoredUser() { try { return JSON.parse(sessionStorage.getItem('library_user')); } catch { return null; } }
function setSession(payload) { sessionStorage.setItem('library_token', payload.token); sessionStorage.setItem('library_user', JSON.stringify(payload.user)); }
function clearSession() { sessionStorage.removeItem('library_token'); sessionStorage.removeItem('library_user'); localStorage.removeItem('library_token'); localStorage.removeItem('library_user'); }
function isLoggedIn() { return Boolean(getToken()); }
function isAdmin() { return getStoredUser()?.role === 'ADMIN'; }

async function apiRequest(path, options = {}) {
  const headers = { 'Content-Type': 'application/json', ...(options.headers || {}) };
  if (getToken()) headers.Authorization = `Bearer ${getToken()}`;
  let response;
  try {
    response = await fetch(`${API_BASE}${path}`, { ...options, headers });
  } catch {
    throw new Error('Unable to connect to the library server.');
  }
  const body = await response.json().catch(() => ({}));
  if (response.status === 401 && getToken() && !options.skipAuthRedirect) {
    clearSession();
    sessionStorage.setItem('library_auth_message', 'Your session has expired. Please login again.');
    window.location.href = window.location.pathname.includes('/admin/') ? '../login.html' : 'login.html';
  }
  if (response.status === 403) throw new Error('You do not have permission to perform this action.');
  if (!response.ok) throw new Error(body.message || 'Unable to complete the request.');
  return body.data ?? body;
}
async function getBooks(query = '', category = '') {
  if (query) return apiRequest(`/books/search?query=${encodeURIComponent(query)}`);
  if (category) return apiRequest(`/books/category/${encodeURIComponent(category)}`);
  return apiRequest('/books');
}
async function getBookById(id) { return apiRequest(`/books/${id}`); }
async function loginUser(credentials) { const payload = await apiRequest('/auth/login', { method: 'POST', body: JSON.stringify(credentials), skipAuthRedirect: true }); setSession(payload); return payload; }
async function registerUser(data) { return apiRequest('/auth/register', { method: 'POST', body: JSON.stringify(data), skipAuthRedirect: true }); }
async function issueBook(id) { return apiRequest(`/issues/${id}`, { method: 'POST' }); }
async function returnBook(id) { return apiRequest(`/issues/${id}/return`, { method: 'PUT' }); }
async function reserveBook(id) { return apiRequest(`/reservations/${id}`, { method: 'POST' }); }
async function cancelReservation(id) { return apiRequest(`/reservations/${id}`, { method: 'DELETE' }); }
async function getMyBooks() { return apiRequest('/users/my-issues'); }
async function getMyReservations() { return apiRequest('/users/my-reservations'); }
async function getMyFines() { return apiRequest('/users/my-fines'); }
async function getProfile() { const profile = await apiRequest('/users/me'); sessionStorage.setItem('library_user', JSON.stringify(profile)); return profile; }
async function sendContact(data) { return apiRequest('/contact', { method: 'POST', body: JSON.stringify(data) }); }
async function getAdminBooks() { return getBooks(); }
async function saveBook(data, id) { return apiRequest(id ? `/books/${id}` : '/books', { method: id ? 'PUT' : 'POST', body: JSON.stringify(data) }); }
async function deleteBook(id) { return apiRequest(`/books/${id}`, { method: 'DELETE' }); }
async function getAdminUsers() { return apiRequest('/users'); }
async function updateUserStatus(id, active) { return apiRequest(`/users/${id}/status?active=${active}`, { method: 'PUT' }); }
async function getAdminIssues() { return apiRequest('/admin/issues'); }
async function getAdminFines() { return apiRequest('/fines'); }
async function payFine(id) { return apiRequest(`/fines/${id}/pay`, { method: 'PUT' }); }
async function getAdminReservations() { return apiRequest('/reservations'); }
async function getMessages() { return apiRequest('/contact'); }
async function markMessageRead(id) { return apiRequest(`/contact/${id}/read`, { method: 'PUT' }); }
