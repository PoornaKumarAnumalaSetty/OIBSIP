// ── SVG icon map for sidebar ──────────────────────────────────
const SIDEBAR_ICONS = {
  dashboard: '<svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><rect x="3" y="3" width="7" height="7" rx="1"/><rect x="14" y="3" width="7" height="7" rx="1"/><rect x="3" y="14" width="7" height="7" rx="1"/><rect x="14" y="14" width="7" height="7" rx="1"/></svg>',
  books: '<svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M4 19.5A2.5 2.5 0 0 1 6.5 17H20"/><path d="M6.5 2H20v20H6.5A2.5 2.5 0 0 1 4 19.5v-15A2.5 2.5 0 0 1 6.5 2z"/></svg>',
  users: '<svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M17 21v-2a4 4 0 0 0-4-4H5a4 4 0 0 0-4 4v2"/><circle cx="9" cy="7" r="4"/><path d="M23 21v-2a4 4 0 0 0-3-3.87"/><path d="M16 3.13a4 4 0 0 1 0 7.75"/></svg>',
  issued: '<svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M14 2H6a2 2 0 0 0-2 2v16a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2V8z"/><polyline points="14 2 14 8 20 8"/><line x1="16" y1="13" x2="8" y2="13"/><line x1="16" y1="17" x2="8" y2="17"/><polyline points="10 9 9 9 8 9"/></svg>',
  reservations: '<svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><rect x="3" y="4" width="18" height="18" rx="2" ry="2"/><line x1="16" y1="2" x2="16" y2="6"/><line x1="8" y1="2" x2="8" y2="6"/><line x1="3" y1="10" x2="21" y2="10"/></svg>',
  fines: '<svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><circle cx="12" cy="12" r="10"/><line x1="12" y1="8" x2="12" y2="16"/><line x1="8" y1="12" x2="16" y2="12"/></svg>',
  messages: '<svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M21 15a2 2 0 0 1-2 2H7l-4 4V5a2 2 0 0 1 2-2h14a2 2 0 0 1 2 2z"/></svg>',
  profile: '<svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M20 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2"/><circle cx="12" cy="7" r="4"/></svg>',
  logout: '<svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M9 21H5a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2h4"/><polyline points="16 17 21 12 16 7"/><line x1="21" y1="12" x2="9" y2="12"/></svg>',
  chevron: '<svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5" stroke-linecap="round" stroke-linejoin="round"><polyline points="15 18 9 12 15 6"/></svg>'
};

function sidebarIcon(key) {
  return SIDEBAR_ICONS[key] || '';
}

document.addEventListener('DOMContentLoaded', () => {
  const page = document.body.dataset.page || '';
  const adminPage = document.body.dataset.admin === 'true';
  const publicPage = page === 'home';

  if (!publicPage && !isLoggedIn()) {
    window.location.href = adminPage ? '../login.html' : 'login.html';
    return;
  }
  if (adminPage && !isAdmin()) {
    window.location.href = '../catalogue.html';
    return;
  }

  // ── Header ──────────────────────────────────────────────────
  const header = document.querySelector('[data-shell="header"]');
  const sessionActions = isLoggedIn()
    ? `<a class="btn btn-quiet" href="${adminPage ? '../profile.html' : 'profile.html'}">Profile</a><button class="btn btn-primary" data-action="logout">Logout</button>`
    : `<a class="btn btn-quiet" href="${adminPage ? '../login.html' : 'login.html'}">Login</a>`;

  const userNavLinks = adminPage
    ? `<a href="dashboard.html" data-nav="dashboard">${sidebarIcon('dashboard')}<span>Dashboard</span></a>
       <a href="books.html" data-nav="books">${sidebarIcon('books')}<span>Books</span></a>
       <a href="users.html" data-nav="users">${sidebarIcon('users')}<span>Members</span></a>
       <a href="issued-books.html" data-nav="issued">${sidebarIcon('issued')}<span>Issued Books</span></a>
       <a href="fines.html" data-nav="fines">${sidebarIcon('fines')}<span>Fines</span></a>
       <a href="reservations.html" data-nav="reservations">${sidebarIcon('reservations')}<span>Reservations</span></a>
       <a href="messages.html" data-nav="messages">${sidebarIcon('messages')}<span>Messages</span></a>`
    : `<a href="dashboard.html" data-nav="dashboard">Dashboard</a>
       <a href="catalogue.html" data-nav="catalogue">Books</a>
       <a href="my-books.html" data-nav="my-books">My Books</a>
       <a href="my-reservations.html" data-nav="reservations">Reservations</a>
       <a href="my-fines.html" data-nav="fines">Fines</a>
       <a href="contact.html" data-nav="contact">Contact</a>`;

  const headerHtml = `
      <header class="site-header">
        <nav class="navbar">
          <a class="brand" href="${adminPage ? 'dashboard.html' : 'index.html'}">
            <span class="brand-mark">DL</span> DIGITAL LIBRARY
          </a>
          <button class="menu-toggle" aria-label="Toggle menu" aria-expanded="false">Menu</button>
          <div class="nav-links">${userNavLinks}</div>
          <div class="nav-actions">${sessionActions}</div>
        </nav>
      </header>`;

  if (adminPage) {
    // Admin: header goes INSIDE sidebar-layout as a full-width top row
    const layout = document.querySelector('.sidebar-layout');
    if (layout) {
      layout.insertAdjacentHTML('afterbegin', headerHtml);
      if (header) header.remove();
    }
  } else if (header) {
    header.innerHTML = headerHtml;
  }

  // ── Sidebar (admin only) ────────────────────────────────────
  const sidebar = document.querySelector('[data-shell="sidebar"]');
  if (sidebar && adminPage) {
    // Check saved collapse state
    const savedState = localStorage.getItem('dl_sidebar_collapsed');
    const startsCollapsed = savedState === 'true';

    sidebar.innerHTML = `
      <div class="sidebar-head">
        <span class="sidebar-head-text">Workspace</span>
        <button class="sidebar-toggle" aria-label="Toggle sidebar" title="Collapse sidebar">
          ${sidebarIcon('chevron')}
        </button>
      </div>
      <nav class="side-links">
        <a href="dashboard.html" data-nav="dashboard" data-tooltip="Dashboard">${sidebarIcon('dashboard')}<span class="side-link-text">Dashboard</span></a>
        <a href="books.html" data-nav="books" data-tooltip="Books">${sidebarIcon('books')}<span class="side-link-text">Books</span></a>
        <a href="users.html" data-nav="users" data-tooltip="Members">${sidebarIcon('users')}<span class="side-link-text">Members</span></a>
        <a href="issued-books.html" data-nav="issued" data-tooltip="Issued Books">${sidebarIcon('issued')}<span class="side-link-text">Issued Books</span></a>
        <a href="reservations.html" data-nav="reservations" data-tooltip="Reservations">${sidebarIcon('reservations')}<span class="side-link-text">Reservations</span></a>
        <a href="fines.html" data-nav="fines" data-tooltip="Fines">${sidebarIcon('fines')}<span class="side-link-text">Fines</span></a>
        <a href="messages.html" data-nav="messages" data-tooltip="Messages">${sidebarIcon('messages')}<span class="side-link-text">Messages</span></a>
      </nav>
      <hr class="side-divider">
      <div class="sidebar-head">
        <span class="sidebar-head-text">Account</span>
      </div>
      <nav class="side-links">
        <a href="../profile.html" data-tooltip="Profile">${sidebarIcon('profile')}<span class="side-link-text">Profile</span></a>
        <a href="#" data-action="logout" data-tooltip="Logout">${sidebarIcon('logout')}<span class="side-link-text">Logout</span></a>
      </nav>`;

    // Apply saved state
    if (startsCollapsed) {
      sidebar.classList.add('collapsed');
      document.querySelector('.sidebar-layout')?.classList.add('sidebar-collapsed');
    }

    // Toggle sidebar
    sidebar.querySelector('.sidebar-toggle')?.addEventListener('click', () => {
      const layout = document.querySelector('.sidebar-layout');
      sidebar.classList.toggle('collapsed');
      layout?.classList.toggle('sidebar-collapsed');
      const isCollapsed = sidebar.classList.contains('collapsed');
      localStorage.setItem('dl_sidebar_collapsed', isCollapsed);
    });
  }

  // ── Highlight active nav ────────────────────────────────────
  document.querySelectorAll(`[data-nav="${page}"]`).forEach(link => link.classList.add('active'));

  // ── Mobile menu toggle ──────────────────────────────────────
  document.querySelector('.menu-toggle')?.addEventListener('click', e => {
    const links = document.querySelector('.nav-links');
    const sb = document.querySelector('.sidebar');
    const open = links.classList.toggle('open');
    if (sb) sb.classList.toggle('open', open);
    e.currentTarget.setAttribute('aria-expanded', open);
  });

  // ── Logout handlers ─────────────────────────────────────────
  document.querySelector('[data-action="logout"]')?.addEventListener('click', () => {
    clearSession();
    window.location.href = `${adminPage ? '../' : ''}login.html`;
  });
  document.querySelectorAll('.sidebar [data-action="logout"]').forEach(link => {
    link.addEventListener('click', event => {
      event.preventDefault();
      clearSession();
      window.location.href = '../login.html';
    });
  });

  document.querySelector('[data-action="require-auth"]')?.addEventListener('click', () => {
    if (!isLoggedIn()) window.location.href = 'login.html';
  });
});

function requireAuth() {
  if (!isLoggedIn()) {
    window.location.href = 'login.html';
    return false;
  }
  return true;
}
