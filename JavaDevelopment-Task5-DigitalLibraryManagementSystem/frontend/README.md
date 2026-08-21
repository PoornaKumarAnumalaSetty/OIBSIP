# Digital Library Frontend

Static HTML/CSS/JavaScript frontend integrated with the Spring Boot backend. No framework.

## Tech Stack

- **HTML5** — Page structure
- **CSS3** — Styling with CSS custom properties, responsive design
- **JavaScript** — Vanilla JS with Fetch API, no dependencies
- **Fetch API** — All backend communication via `js/api.js`

## Running the Frontend

From the `frontend/` directory:

```powershell
# Option 1 — Node.js (recommended)
npx serve -l 5500

# Option 2 — Node.js alternative
npx http-server -p 5500 -c-1

# Option 3 — Python (if available)
python -m http.server 5500

# Option 4 — PHP (if available)
php -S localhost:5500
```

Open `http://localhost:5500/index.html`. The Spring Boot backend must be running at `http://localhost:8080`.

## Pages

### User Pages

| Page | File | Description |
|------|------|-------------|
| Landing | `index.html` | Hero, features, call-to-action |
| Login | `login.html` | Email/password login with JWT |
| Register | `register.html` | Account creation with validation |
| Dashboard | `dashboard.html` | Personal statistics |
| Catalogue | `catalogue.html` | Book grid with search, filter, issue/reserve |
| Profile | `profile.html` | Account details |
| My Books | `my-books.html` | Borrowed books with return action |
| My Reservations | `my-reservations.html` | Reservation queue with cancel |
| My Fines | `my-fines.html` | Overdue charges |
| Contact | `contact.html` | Library contact form |

### Admin Pages

| Page | File | Description |
|------|------|-------------|
| Dashboard | `admin/dashboard.html` | Library statistics |
| Books | `admin/books.html` | Full book CRUD |
| Members | `admin/users.html` | User management |
| Issued Books | `admin/issued-books.html` | All issue records |
| Fines | `admin/fines.html` | Fine management |
| Reservations | `admin/reservations.html` | Reservation monitoring |
| Messages | `admin/messages.html` | Contact messages |

## JavaScript Modules

| Module | Purpose |
|--------|---------|
| `js/api.js` | Central API config, all API functions, auth handling |
| `js/auth.js` | Login and registration form handlers |
| `js/ui.js` | Toasts, modals, loading states, date formatting |
| `js/navigation.js` | Dynamic header/sidebar, auth guards, logout |
| `js/catalogue.js` | Book grid, search, filter, issue/reserve modals |
| `js/books.js` | My Books table with return action |
| `js/fines.js` | My Fines table |
| `js/reservations.js` | Reservations table with cancel |
| `js/profile.js` | Profile display |
| `js/contact.js` | Contact form submission |
| `js/user-dashboard.js` | User dashboard statistics |
| `js/admin/dashboard.js` | Admin dashboard statistics |
| `js/admin/books.js` | Admin book CRUD modals |
| `js/admin/users.js` | Admin member management |
| `js/admin/issued-books.js` | Admin issued books view |
| `js/admin/fines.js` | Admin fine management |
| `js/admin/reservations.js` | Admin reservation view |
| `js/admin/messages.js` | Admin message management |

## API Configuration

All API calls go through `js/api.js`:

```javascript
const API_BASE = window.DIGITAL_LIBRARY_API || 'http://localhost:8080/api';
```

Override before loading any page if needed:

```html
<script>window.DIGITAL_LIBRARY_API = "http://localhost:8080/api";</script>
<script src="js/api.js"></script>
```

## Authentication

- JWT token stored in `sessionStorage` as `library_token`
- User object stored in `sessionStorage` as `library_user`
- Token automatically added to all requests via `Authorization: Bearer <token>`
- 401 responses redirect to login page
- Session clears on logout or browser close
- Passwords are never stored in the frontend
