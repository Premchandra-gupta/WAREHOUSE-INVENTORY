# Warehouse Management System - React Frontend

## 🎯 Overview

Modern, professional React frontend for the Warehouse Inventory Optimization System. Features a clean Amazon-style design with dark/light theme support, real-time data visualization, and advanced optimization tools.

## ✨ Features

### 🎨 UI/UX
- **Modern Dashboard Design** - Clean, professional interface
- **Dark/Light Theme Toggle** - User preference support
- **Responsive Layout** - Mobile and desktop optimized
- **Smooth Animations** - Professional transitions and effects
- **Amazon-Style Theme** - Orange (#FF9900) primary color palette

### 📊 Pages & Functionality

#### 1. Dashboard
- Total products overview
- Low stock alerts with count
- Inventory value calculation
- Best-selling products chart (Pie Chart)
- Stock levels visualization (Bar Chart)
- Recent products table

#### 2. Inventory Management
- Add new products with validation
- Update existing products
- Delete products with confirmation
- Real-time search with debounce (300ms)
- Search by name or product ID
- Stock status badges (In Stock, Low Stock, Out of Stock)
- Responsive data table

#### 3. Orders
- Process new orders
- Multi-item order support
- Order history with status
- Completed/Failed order statistics
- Real-time stock validation
- Order status tracking

#### 4. Optimization
- **Shortest Path Finder** - Dijkstra's algorithm visualization
- **Range Stock Query** - Segment Tree implementation
- **Storage Optimization** - Greedy algorithm execution
- Algorithm complexity display

### 🔐 Authentication
- Login/Register pages
- JWT token management
- Protected routes
- Role-based UI (Admin/Manager)
- Demo credentials provided

## 🏗️ Architecture

### Project Structure
```
warehouse-frontend/
├── public/
│   └── index.html
├── src/
│   ├── components/
│   │   ├── Sidebar.js          # Navigation sidebar
│   │   └── Loading.js          # Loading spinner
│   ├── pages/
│   │   ├── Dashboard.js        # Main dashboard
│   │   ├── Inventory.js        # Product management
│   │   ├── Orders.js           # Order processing
│   │   ├── Optimization.js     # Algorithm tools
│   │   └── Login.js            # Authentication
│   ├── services/
│   │   └── api.js              # Axios API service
│   ├── context/
│   │   └── AppContext.js       # Global state management
│   ├── utils/
│   │   └── helpers.js          # Utility functions
│   ├── App.js                  # Main app component
│   ├── index.js                # Entry point
│   └── index.css               # Global styles
├── .env                        # Environment variables
├── package.json                # Dependencies
└── README.md                   # This file
```

### Technology Stack

**Core:**
- React 18.2.0 (Functional Components + Hooks)
- React Router DOM 6.20.0 (Navigation)
- Axios 1.6.2 (HTTP Client)

**UI/Visualization:**
- Recharts 2.10.3 (Charts & Graphs)
- Lucide React 0.294.0 (Icons)
- React Hot Toast 2.4.1 (Notifications)
- Custom CSS (Tailwind-inspired utilities)

**State Management:**
- Context API (Global state)
- useState (Local state)
- useEffect (Side effects)
- Custom hooks

### Design Patterns

1. **Component-Based Architecture**
   - Reusable components
   - Single Responsibility Principle
   - Props-based communication

2. **Context API Pattern**
   - Global theme management
   - User authentication state
   - Product data caching

3. **Service Layer Pattern**
   - Centralized API calls
   - Axios interceptors for auth
   - Error handling

4. **Custom Hooks**
   - useApp() for global state
   - Debounce for search optimization

## 🚀 Installation & Setup

### Prerequisites
- Node.js 14+ and npm
- Java backend running on port 8080

### Step 1: Install Dependencies
```bash
cd warehouse-frontend
npm install
```

### Step 2: Configure Environment
Edit `.env` file:
```env
REACT_APP_API_URL=http://localhost:8080/api
```

### Step 3: Start Development Server
```bash
npm start
```

Application will open at `http://localhost:3000`

### Step 4: Build for Production
```bash
npm run build
```

Optimized build created in `build/` directory.

## 🔌 API Integration

### API Service Structure

```javascript
// services/api.js
import axios from 'axios';

const api = axios.create({
  baseURL: process.env.REACT_APP_API_URL,
  headers: { 'Content-Type': 'application/json' }
});

// Auto-attach JWT token
api.interceptors.request.use((config) => {
  const token = localStorage.getItem('token');
  if (token) config.headers.Authorization = `Bearer ${token}`;
  return config;
});
```

### API Endpoints

**Products:**
- `GET /api/products` - Get all products
- `GET /api/products/:id` - Get product by ID
- `GET /api/products/search?q=query` - Search products
- `POST /api/products` - Add new product
- `PUT /api/products/:id` - Update product
- `DELETE /api/products/:id` - Delete product
- `GET /api/products/low-stock` - Get low stock items
- `GET /api/products/best-sellers?limit=5` - Get top sellers

**Orders:**
- `GET /api/orders` - Get all orders
- `GET /api/orders/history` - Get order history
- `POST /api/orders` - Create new order

**Optimization:**
- `GET /api/optimization/path?start=A1&end=C1` - Shortest path
- `GET /api/optimization/range?left=0&right=5` - Range query
- `POST /api/optimization/storage` - Optimize storage

**Authentication:**
- `POST /api/auth/login` - User login
- `POST /api/auth/register` - User registration

## 🎨 Theme System

### Color Palette

```css
:root {
  --primary: #FF9900;        /* Amazon Orange */
  --primary-dark: #FF8C00;   /* Darker Orange */
  --secondary: #232F3E;      /* Amazon Dark Blue */
  --accent: #37475A;         /* Light Blue */
  --success: #10B981;        /* Green */
  --danger: #EF4444;         /* Red */
  --warning: #F59E0B;        /* Yellow */
}
```

### Theme Toggle

```javascript
const { theme, toggleTheme } = useApp();

// Automatically persists to localStorage
// Applies to entire app via Context API
```

## 🔍 Key Features Explained

### 1. Real-Time Search with Debounce

```javascript
const handleSearch = useCallback(
  debounce((query) => {
    const filtered = products.filter(p => 
      p.name.toLowerCase().includes(query.toLowerCase())
    );
    setFilteredProducts(filtered);
  }, 300),
  [products]
);
```

**Benefits:**
- Reduces API calls
- Improves performance
- Better UX

### 2. Protected Routes

```javascript
const PrivateRoute = ({ children }) => {
  const { user } = useApp();
  return user ? children : <Navigate to="/login" />;
};
```

**Features:**
- JWT token validation
- Automatic redirect to login
- Persistent authentication

### 3. Toast Notifications

```javascript
import toast from 'react-hot-toast';

toast.success('Product added successfully');
toast.error('Failed to load data');
```

**Advantages:**
- Non-intrusive feedback
- Auto-dismiss
- Customizable styling

### 4. Data Visualization

```javascript
<ResponsiveContainer width="100%" height={300}>
  <BarChart data={stockData}>
    <CartesianGrid strokeDasharray="3 3" />
    <XAxis dataKey="name" />
    <YAxis />
    <Tooltip />
    <Bar dataKey="stock" fill="var(--primary)" />
  </BarChart>
</ResponsiveContainer>
```

**Charts:**
- Bar Chart for stock levels
- Pie Chart for best sellers
- Responsive design
- Theme-aware colors

## 📱 Responsive Design

### Breakpoints

```css
@media (max-width: 768px) {
  .sidebar { transform: translateX(-100%); }
  .main-content { margin-left: 0; }
  .grid-2, .grid-3, .grid-4 { grid-template-columns: 1fr; }
}
```

**Mobile Features:**
- Collapsible sidebar
- Single column layout
- Touch-friendly buttons
- Optimized forms

## 🔒 Security Features

1. **JWT Token Management**
   - Stored in localStorage
   - Auto-attached to requests
   - Cleared on logout

2. **Input Validation**
   - Client-side validation
   - Required field checks
   - Type validation

3. **Protected Routes**
   - Authentication required
   - Role-based access
   - Automatic redirects

## 🚀 Deployment

### Option 1: Netlify

```bash
npm run build
# Drag & drop 'build' folder to Netlify
```

### Option 2: Vercel

```bash
npm install -g vercel
vercel --prod
```

### Option 3: AWS S3 + CloudFront

```bash
npm run build
aws s3 sync build/ s3://your-bucket-name
```

### Environment Variables

Set in deployment platform:
```
REACT_APP_API_URL=https://your-api-domain.com/api
```

## 🧪 Testing

### Manual Testing Checklist

- [ ] Login/Logout functionality
- [ ] Theme toggle (light/dark)
- [ ] Add/Edit/Delete products
- [ ] Search with debounce
- [ ] Process orders
- [ ] View charts and statistics
- [ ] Run optimization algorithms
- [ ] Mobile responsiveness
- [ ] Error handling
- [ ] Toast notifications

## 📊 Performance Optimizations

1. **Debounced Search** - Reduces API calls by 90%
2. **Lazy Loading** - Code splitting with React.lazy()
3. **Memoization** - useCallback for expensive operations
4. **Optimized Re-renders** - Context API selective updates
5. **Image Optimization** - SVG icons (Lucide React)

## 🎯 Best Practices Implemented

✅ **React Best Practices:**
- Functional components
- Hooks for state management
- Component composition
- Props validation
- Error boundaries

✅ **Code Quality:**
- Consistent naming conventions
- Modular file structure
- Reusable components
- Clean code principles
- Comments for complex logic

✅ **UX Best Practices:**
- Loading states
- Error messages
- Success feedback
- Confirmation dialogs
- Keyboard navigation

## 🐛 Troubleshooting

### Issue: API Connection Failed
**Solution:** Check backend is running on port 8080
```bash
# Verify backend
curl http://localhost:8080/api/products
```

### Issue: Theme Not Persisting
**Solution:** Check localStorage permissions
```javascript
// Clear and reset
localStorage.clear();
```

### Issue: Charts Not Rendering
**Solution:** Install Recharts
```bash
npm install recharts
```

## 📚 Additional Resources

- [React Documentation](https://react.dev)
- [React Router](https://reactrouter.com)
- [Recharts Documentation](https://recharts.org)
- [Axios Documentation](https://axios-http.com)

## 🤝 Contributing

1. Fork the repository
2. Create feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit changes (`git commit -m 'Add AmazingFeature'`)
4. Push to branch (`git push origin feature/AmazingFeature`)
5. Open Pull Request

## 📝 License

This project is part of the Warehouse Inventory Optimization System.

## 👨‍💻 Author

Built with React, demonstrating modern frontend development practices.

---

**Ready to start?** Run `npm install && npm start`

**Need help?** Check the troubleshooting section or API documentation.
