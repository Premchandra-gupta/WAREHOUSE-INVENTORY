# Quick Start Guide - React Frontend

## 🚀 Get Started in 3 Minutes

### Step 1: Install Dependencies (1 minute)
```bash
cd warehouse-frontend
npm install
```

### Step 2: Start Development Server (30 seconds)
```bash
npm start
```

Application opens at: **http://localhost:3000**

### Step 3: Login (30 seconds)
```
Email: admin@warehouse.com
Password: admin123
```

**That's it! You're ready to go! 🎉**

---

## 📋 Features Checklist

### ✅ Implemented Features

**Dashboard:**
- [x] Total products count
- [x] Low stock alerts
- [x] Inventory value calculation
- [x] Best sellers pie chart
- [x] Stock levels bar chart
- [x] Recent products table

**Inventory Management:**
- [x] Add new products
- [x] Edit existing products
- [x] Delete products
- [x] Real-time search (debounced)
- [x] Stock status badges
- [x] Responsive table

**Orders:**
- [x] Create multi-item orders
- [x] Order history
- [x] Order statistics
- [x] Status tracking
- [x] Stock validation

**Optimization:**
- [x] Shortest path finder (Dijkstra)
- [x] Range stock query (Segment Tree)
- [x] Storage optimization (Greedy)
- [x] Algorithm complexity display

**UI/UX:**
- [x] Dark/Light theme toggle
- [x] Responsive design (mobile + desktop)
- [x] Smooth animations
- [x] Toast notifications
- [x] Loading states
- [x] Error handling
- [x] Amazon-style theme

**Authentication:**
- [x] Login page
- [x] Register page
- [x] Protected routes
- [x] JWT token management
- [x] Auto-logout on token expiry

---

## 🎨 UI Preview

### Color Scheme
```
Primary:    #FF9900 (Amazon Orange)
Secondary:  #232F3E (Dark Blue)
Success:    #10B981 (Green)
Danger:     #EF4444 (Red)
Warning:    #F59E0B (Yellow)
```

### Pages
1. **Login** - Clean authentication form
2. **Dashboard** - 4 stat cards + 2 charts + table
3. **Inventory** - Search bar + CRUD operations
4. **Orders** - Order form + history table
5. **Optimization** - 3 algorithm tools

---

## 🔌 API Configuration

### Default Configuration
```env
REACT_APP_API_URL=http://localhost:8080/api
```

### Change Backend URL
Edit `.env` file:
```env
REACT_APP_API_URL=https://your-backend-url.com/api
```

Restart the app after changing `.env`

---

## 📦 Project Structure

```
warehouse-frontend/
├── src/
│   ├── components/       # Reusable components
│   │   ├── Sidebar.js
│   │   └── Loading.js
│   ├── pages/           # Page components
│   │   ├── Dashboard.js
│   │   ├── Inventory.js
│   │   ├── Orders.js
│   │   ├── Optimization.js
│   │   └── Login.js
│   ├── services/        # API calls
│   │   └── api.js
│   ├── context/         # Global state
│   │   └── AppContext.js
│   ├── utils/           # Helper functions
│   │   └── helpers.js
│   ├── App.js           # Main component
│   ├── index.js         # Entry point
│   └── index.css        # Global styles
├── public/
│   └── index.html
├── .env                 # Environment variables
├── package.json         # Dependencies
└── README.md           # Documentation
```

---

## 🛠️ Common Commands

```bash
# Install dependencies
npm install

# Start development server
npm start

# Build for production
npm run build

# Run tests
npm test

# Check for updates
npm outdated

# Update dependencies
npm update
```

---

## 🔍 Key Technologies

| Technology | Version | Purpose |
|-----------|---------|---------|
| React | 18.2.0 | UI Framework |
| React Router | 6.20.0 | Navigation |
| Axios | 1.6.2 | HTTP Client |
| Recharts | 2.10.3 | Charts |
| Lucide React | 0.294.0 | Icons |
| React Hot Toast | 2.4.1 | Notifications |

---

## 🎯 Usage Examples

### 1. Add a Product
```
1. Go to Inventory page
2. Click "Add Product" button
3. Fill in the form:
   - Product ID: P100
   - Name: Wireless Mouse
   - Stock: 150
   - Price: 49.99
   - Section: A1
4. Click "Add Product"
5. See success toast notification
```

### 2. Process an Order
```
1. Go to Orders page
2. Click "New Order" button
3. Select products and quantities
4. Click "Add Item" for multiple products
5. Click "Process Order"
6. View order in history table
```

### 3. Find Shortest Path
```
1. Go to Optimization page
2. Select start section (e.g., A1)
3. Select end section (e.g., C1)
4. Click "Find Shortest Path"
5. View path and distance
```

### 4. Toggle Theme
```
1. Click moon/sun icon in sidebar
2. Theme switches instantly
3. Preference saved to localStorage
```

---

## 🐛 Troubleshooting

### Issue: "Cannot connect to backend"
**Solution:**
```bash
# Check backend is running
curl http://localhost:8080/api/products

# If not running, start backend:
cd src
java Main
```

### Issue: "Module not found"
**Solution:**
```bash
# Reinstall dependencies
rm -rf node_modules package-lock.json
npm install
```

### Issue: "Port 3000 already in use"
**Solution:**
```bash
# Kill process on port 3000
# Windows:
netstat -ano | findstr :3000
taskkill /PID <PID> /F

# Mac/Linux:
lsof -ti:3000 | xargs kill -9

# Or use different port:
PORT=3001 npm start
```

### Issue: "Theme not working"
**Solution:**
```javascript
// Clear localStorage
localStorage.clear();
// Refresh page
```

---

## 📱 Mobile Testing

### Test on Mobile Device
```bash
# Find your local IP
ipconfig  # Windows
ifconfig  # Mac/Linux

# Access from mobile
http://YOUR_IP:3000
```

### Responsive Breakpoints
- **Desktop:** > 768px
- **Tablet:** 768px
- **Mobile:** < 768px

---

## 🚀 Production Build

### Build Optimized Version
```bash
npm run build
```

### Output
```
build/
├── static/
│   ├── css/
│   ├── js/
│   └── media/
├── index.html
└── asset-manifest.json
```

### Deploy Build Folder
- **Netlify:** Drag & drop `build/` folder
- **Vercel:** `vercel --prod`
- **AWS S3:** `aws s3 sync build/ s3://bucket-name`

---

## 📊 Performance Metrics

### Lighthouse Scores (Target)
- Performance: 90+
- Accessibility: 95+
- Best Practices: 95+
- SEO: 90+

### Bundle Size
- Main JS: ~150KB (gzipped)
- Main CSS: ~10KB (gzipped)
- Total: ~160KB

### Load Time
- First Contentful Paint: < 1.5s
- Time to Interactive: < 3s
- Largest Contentful Paint: < 2.5s

---

## 🎓 Learning Resources

### React Concepts Used
- Functional Components
- Hooks (useState, useEffect, useCallback, useContext)
- Context API
- React Router
- Custom Hooks
- Error Boundaries

### Advanced Features
- Debounced Search
- Protected Routes
- JWT Authentication
- Theme Management
- Toast Notifications
- Data Visualization

---

## 🤝 Support

### Documentation
- **README.md** - Complete guide
- **ARCHITECTURE.md** - System architecture
- **QUICKSTART.md** - This file

### Need Help?
1. Check troubleshooting section
2. Review API documentation
3. Check browser console for errors
4. Verify backend is running

---

## ✨ Next Steps

1. **Customize Theme:**
   - Edit `src/index.css`
   - Change color variables

2. **Add Features:**
   - Create new pages in `src/pages/`
   - Add routes in `src/App.js`

3. **Extend API:**
   - Add endpoints in `src/services/api.js`
   - Update backend accordingly

4. **Deploy:**
   - Build: `npm run build`
   - Deploy to hosting platform
   - Configure environment variables

---

**Ready to build amazing features? Start coding! 🚀**

**Questions?** Check README.md or ARCHITECTURE.md for detailed information.
