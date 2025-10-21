# MEC030 Merchandising System Frontend

This is the React + TypeScript frontend for the MEC030 Merchandising System modernization project.

## Features
- Modern UI with Material-UI (MUI)
- Routing with React Router
- Axios for API calls
- Modular structure for Items, Lookups, and Audit Trail
- Ready for integration with the Java Spring Boot backend

## Getting Started

1. Install dependencies:
   ```bash
   npm install
   ```
2. Start the development server:
   ```bash
   npm start
   ```
   The app will run at [http://localhost:3000](http://localhost:3000).

## Backend Integration
- The frontend expects the backend REST API to be running (default: http://localhost:8080).
- Update API base URLs in the code if your backend runs on a different port.

## Project Structure
- `src/` - Main source code
  - `App.tsx` - Main app shell and routing
  - `components/` - Reusable UI components (to be created)
  - `pages/` - Page-level components for Items, Lookups, Audit (to be created)

## Next Steps
- Implement Item CRUD UI
- Implement Lookup management UI
- Implement Audit Trail viewer
- Add advanced workflows and validation as per backend

---

For questions, see the backend README or contact the project maintainer. 