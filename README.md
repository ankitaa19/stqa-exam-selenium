# Final Selenium Workspace

This workspace contains the FitForge web app and Selenium automation projects used to test it.

## Folders

- `fitforge/` - main FitForge application
  - `backend/` - Node/Express API
  - `frontend/` - Vite React frontend
- `selenium_fit_forge/` - primary Selenium TestNG test suite
- `Selenium copy/` - alternate Selenium project copy

## Common Commands

### Frontend

```bash
cd fitforge/frontend
npm install
npm run dev -- --host 127.0.0.1 --port 5173
```

### Backend

```bash
cd fitforge/backend
npm install
npm start
```

### Selenium Tests

```bash
cd selenium_fit_forge
mvn clean test
```

## Notes

- The Selenium suite expects the FitForge frontend to be reachable at `http://localhost:5173` by default.
- If needed, you can override the frontend URL with `-DbaseUrl=http://localhost:<port>` when running Maven.