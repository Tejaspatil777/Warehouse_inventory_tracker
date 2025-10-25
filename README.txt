Warehouse Inventory Tracker (Maven backend + React frontend)
===============================================================

This package contains:
- backend/  -> Spring Boot (Maven) backend (port 8080)
- frontend/ -> React (Vite) frontend (dev server default port 5173)

How to run (desktop)
--------------------
Requirements:
- Java 17+ and Maven
- Node.js 18+ and npm

1) Run backend
   cd backend
   mvn spring-boot:run
   -> Backend will start on http://localhost:8080

2) Run frontend
   cd frontend
   npm install
   npm run dev
   -> Open the Vite URL (usually http://localhost:5173)

Notes:
- Frontend expects backend at http://localhost:8080 by default.
- To build production frontend: npm run build (then serve build folder).
