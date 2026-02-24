# Architecture & Deployment Guide

## 🏗️ System Architecture

### High-Level Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                         CLIENT LAYER                            │
│                    (React Frontend - Port 3000)                 │
├─────────────────────────────────────────────────────────────────┤
│  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐       │
│  │Dashboard │  │Inventory │  │  Orders  │  │Optimize  │       │
│  │   Page   │  │   Page   │  │   Page   │  │   Page   │       │
│  └────┬─────┘  └────┬─────┘  └────┬─────┘  └────┬─────┘       │
│       │             │              │              │             │
│       └─────────────┴──────────────┴──────────────┘             │
│                          │                                      │
│                    ┌─────▼─────┐                                │
│                    │  API      │                                │
│                    │  Service  │                                │
│                    │  (Axios)  │                                │
│                    └─────┬─────┘                                │
└──────────────────────────┼──────────────────────────────────────┘
                           │ HTTP/REST
                           │ JSON
┌──────────────────────────▼──────────────────────────────────────┐
│                      API GATEWAY LAYER                          │
│                   (Spring Boot - Port 8080)                     │
├─────────────────────────────────────────────────────────────────┤
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐         │
│  │   Product    │  │    Order     │  │Optimization  │         │
│  │ Controller   │  │  Controller  │  │  Controller  │         │
│  └──────┬───────┘  └──────┬───────┘  └──────┬───────┘         │
│         │                 │                  │                 │
│  ┌──────▼─────────────────▼──────────────────▼───────┐         │
│  │              Service Layer                        │         │
│  │  (Business Logic + Algorithms)                    │         │
│  └──────┬────────────────────────────────────────────┘         │
│         │                                                       │
│  ┌──────▼────────────────────────────────────────────┐         │
│  │         Data Access Layer (Repository)            │         │
│  └──────┬────────────────────────────────────────────┘         │
└─────────┼───────────────────────────────────────────────────────┘
          │
┌─────────▼───────────────────────────────────────────────────────┐
│                      DATA LAYER                                 │
│              (HashMap + File Storage)                           │
├─────────────────────────────────────────────────────────────────┤
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐         │
│  │   Products   │  │    Orders    │  │  Warehouse   │         │
│  │   HashMap    │  │     List     │  │    Graph     │         │
│  └──────────────┘  └──────────────┘  └──────────────┘         │
│                                                                 │
│  ┌──────────────────────────────────────────────────┐          │
│  │         File System (inventory.txt)              │          │
│  └──────────────────────────────────────────────────┘          │
└─────────────────────────────────────────────────────────────────┘
```

## 📊 Component Architecture

### Frontend Component Hierarchy

```
App (Router + Context Provider)
│
├── Login Page
│   └── Authentication Form
│
└── Main Layout
    ├── Sidebar
    │   ├── Navigation Links
    │   ├── User Profile
    │   └── Theme Toggle
    │
    └── Main Content
        ├── Dashboard
        │   ├── Stat Cards (4)
        │   ├── Bar Chart (Stock Levels)
        │   ├── Pie Chart (Best Sellers)
        │   └── Products Table
        │
        ├── Inventory
        │   ├── Search Bar (Debounced)
        │   ├── Add Product Button
        │   ├── Products Table
        │   └── Modal (Add/Edit Form)
        │
        ├── Orders
        │   ├── Order Stats Cards (3)
        │   ├── New Order Button
        │   ├── Order History Table
        │   └── Modal (Order Form)
        │
        └── Optimization
            ├── Shortest Path Card
            ├── Range Query Card
            └── Storage Optimization Card
```

## 🔄 Data Flow

### 1. Product Management Flow

```
User Action (Add Product)
    │
    ▼
Form Validation (Client-side)
    │
    ▼
API Call (POST /api/products)
    │
    ▼
Backend Validation
    │
    ▼
HashMap Insert (O(1))
    │
    ▼
File Persistence
    │
    ▼
Success Response
    │
    ▼
Toast Notification
    │
    ▼
UI Update (Re-fetch)
```

### 2. Search Flow with Debounce

```
User Types in Search Box
    │
    ▼
Debounce Timer (300ms)
    │
    ▼
Filter Products (Client-side)
    │
    ▼
Update Filtered List
    │
    ▼
Re-render Table
```

### 3. Authentication Flow

```
Login Form Submit
    │
    ▼
POST /api/auth/login
    │
    ▼
Backend Validates Credentials
    │
    ▼
Generate JWT Token
    │
    ▼
Return Token + User Data
    │
    ▼
Store in localStorage
    │
    ▼
Update Context (Global State)
    │
    ▼
Redirect to Dashboard
    │
    ▼
All API Calls Include Token
```

## 🚀 Deployment Options

### Option 1: Local Development

**Frontend:**
```bash
cd warehouse-frontend
npm install
npm start
# Runs on http://localhost:3000
```

**Backend:**
```bash
cd src
javac Main.java models/*.java services/*.java utils/*.java
java Main
# Runs on http://localhost:8080
```

### Option 2: Production Deployment

#### Frontend (Netlify)

1. **Build the app:**
```bash
npm run build
```

2. **Deploy to Netlify:**
```bash
# Install Netlify CLI
npm install -g netlify-cli

# Login
netlify login

# Deploy
netlify deploy --prod --dir=build
```

3. **Configure Environment:**
```
Site Settings → Environment Variables
REACT_APP_API_URL=https://your-backend-url.com/api
```

#### Backend (Heroku)

1. **Create Procfile:**
```
web: java -cp target/classes Main
```

2. **Deploy:**
```bash
heroku create warehouse-backend
git push heroku main
```

#### Full Stack (AWS)

**Frontend (S3 + CloudFront):**
```bash
# Build
npm run build

# Upload to S3
aws s3 sync build/ s3://warehouse-frontend

# Create CloudFront distribution
aws cloudfront create-distribution \
  --origin-domain-name warehouse-frontend.s3.amazonaws.com
```

**Backend (EC2 or Elastic Beanstalk):**
```bash
# Package application
jar cvf warehouse.jar -C target/classes .

# Deploy to Elastic Beanstalk
eb init warehouse-backend
eb create production
eb deploy
```

### Option 3: Docker Deployment

**Frontend Dockerfile:**
```dockerfile
FROM node:18-alpine
WORKDIR /app
COPY package*.json ./
RUN npm install
COPY . .
RUN npm run build
FROM nginx:alpine
COPY --from=0 /app/build /usr/share/nginx/html
EXPOSE 80
CMD ["nginx", "-g", "daemon off;"]
```

**Backend Dockerfile:**
```dockerfile
FROM openjdk:17-alpine
WORKDIR /app
COPY src/ ./src/
RUN javac src/Main.java src/models/*.java src/services/*.java src/utils/*.java
CMD ["java", "-cp", "src", "Main"]
EXPOSE 8080
```

**Docker Compose:**
```yaml
version: '3.8'
services:
  frontend:
    build: ./warehouse-frontend
    ports:
      - "3000:80"
    environment:
      - REACT_APP_API_URL=http://backend:8080/api
    depends_on:
      - backend

  backend:
    build: ./
    ports:
      - "8080:8080"
    volumes:
      - ./data:/app/data
```

**Run:**
```bash
docker-compose up -d
```

## 🔧 Configuration

### Environment Variables

**Frontend (.env):**
```env
REACT_APP_API_URL=http://localhost:8080/api
REACT_APP_ENV=development
```

**Backend (application.properties):**
```properties
server.port=8080
cors.allowed.origins=http://localhost:3000
jwt.secret=your-secret-key
jwt.expiration=86400000
```

## 🔒 Security Configuration

### CORS Setup (Backend)

```java
@Configuration
public class CorsConfig {
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/api/**")
                    .allowedOrigins("http://localhost:3000", "https://your-domain.com")
                    .allowedMethods("GET", "POST", "PUT", "DELETE")
                    .allowedHeaders("*")
                    .allowCredentials(true);
            }
        };
    }
}
```

### JWT Authentication (Frontend)

```javascript
// Axios interceptor
api.interceptors.request.use((config) => {
  const token = localStorage.getItem('token');
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

// Handle 401 errors
api.interceptors.response.use(
  response => response,
  error => {
    if (error.response?.status === 401) {
      localStorage.removeItem('token');
      window.location.href = '/login';
    }
    return Promise.reject(error);
  }
);
```

## 📈 Performance Optimization

### Frontend Optimizations

1. **Code Splitting:**
```javascript
const Dashboard = React.lazy(() => import('./pages/Dashboard'));
const Inventory = React.lazy(() => import('./pages/Inventory'));

<Suspense fallback={<Loading />}>
  <Routes>
    <Route path="/" element={<Dashboard />} />
    <Route path="/inventory" element={<Inventory />} />
  </Routes>
</Suspense>
```

2. **Memoization:**
```javascript
const MemoizedChart = React.memo(({ data }) => (
  <BarChart data={data}>
    {/* Chart components */}
  </BarChart>
));
```

3. **Debounced Search:**
```javascript
const debouncedSearch = useCallback(
  debounce((query) => searchProducts(query), 300),
  []
);
```

### Backend Optimizations

1. **Caching:**
```java
private Map<String, Product> cache = new HashMap<>();
```

2. **Lazy Loading:**
```java
public List<Product> getProducts(int page, int size) {
    return products.stream()
        .skip(page * size)
        .limit(size)
        .collect(Collectors.toList());
}
```

## 🧪 Testing Strategy

### Frontend Testing

**Unit Tests (Jest):**
```javascript
test('debounce delays function execution', () => {
  jest.useFakeTimers();
  const func = jest.fn();
  const debounced = debounce(func, 300);
  
  debounced();
  expect(func).not.toBeCalled();
  
  jest.advanceTimersByTime(300);
  expect(func).toBeCalled();
});
```

**Integration Tests:**
```javascript
test('login flow works correctly', async () => {
  render(<App />);
  
  fireEvent.change(screen.getByLabelText('Email'), {
    target: { value: 'admin@test.com' }
  });
  fireEvent.change(screen.getByLabelText('Password'), {
    target: { value: 'password' }
  });
  fireEvent.click(screen.getByText('Sign In'));
  
  await waitFor(() => {
    expect(screen.getByText('Dashboard')).toBeInTheDocument();
  });
});
```

## 📊 Monitoring & Analytics

### Frontend Monitoring

```javascript
// Error boundary
class ErrorBoundary extends React.Component {
  componentDidCatch(error, errorInfo) {
    // Log to monitoring service
    console.error('Error:', error, errorInfo);
  }
}

// Performance monitoring
useEffect(() => {
  const startTime = performance.now();
  
  return () => {
    const endTime = performance.now();
    console.log(`Component rendered in ${endTime - startTime}ms`);
  };
}, []);
```

## 🔄 CI/CD Pipeline

### GitHub Actions Workflow

```yaml
name: Deploy

on:
  push:
    branches: [ main ]

jobs:
  build-and-deploy:
    runs-on: ubuntu-latest
    
    steps:
    - uses: actions/checkout@v2
    
    - name: Setup Node.js
      uses: actions/setup-node@v2
      with:
        node-version: '18'
    
    - name: Install dependencies
      run: npm install
      working-directory: ./warehouse-frontend
    
    - name: Build
      run: npm run build
      working-directory: ./warehouse-frontend
    
    - name: Deploy to Netlify
      uses: netlify/actions/cli@master
      with:
        args: deploy --prod --dir=warehouse-frontend/build
      env:
        NETLIFY_AUTH_TOKEN: ${{ secrets.NETLIFY_TOKEN }}
        NETLIFY_SITE_ID: ${{ secrets.NETLIFY_SITE_ID }}
```

## 📝 API Documentation

### Example API Responses

**GET /api/products**
```json
{
  "data": [
    {
      "productId": "P001",
      "name": "Laptop",
      "stock": 50,
      "price": 999.99,
      "section": "A1",
      "salesCount": 10
    }
  ],
  "status": "success"
}
```

**POST /api/orders**
```json
{
  "orderId": "ORD001",
  "items": {
    "P001": 5,
    "P002": 10
  }
}
```

**Response:**
```json
{
  "status": "COMPLETED",
  "message": "Order processed successfully",
  "orderId": "ORD001"
}
```

## 🎯 Best Practices Summary

✅ **Frontend:**
- Component-based architecture
- Context API for global state
- Debounced search
- Protected routes
- Error boundaries
- Loading states
- Toast notifications

✅ **Backend:**
- RESTful API design
- JWT authentication
- CORS configuration
- Error handling
- Input validation
- Logging

✅ **Deployment:**
- Environment variables
- Docker containerization
- CI/CD pipeline
- Monitoring
- Backup strategy

---

**System is production-ready with modern architecture and deployment options!**
