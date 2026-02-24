import axios from 'axios';

const API_BASE_URL = process.env.REACT_APP_API_URL || 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

api.interceptors.request.use((config) => {
  const token = localStorage.getItem('token');
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

const STORAGE_KEY = 'warehouse_products';
const ORDERS_KEY = 'warehouse_orders';

const loadProducts = () => {
  const saved = localStorage.getItem(STORAGE_KEY);
  return saved ? JSON.parse(saved) : [
    { productId: 'P001', name: 'Laptop', stock: 50, price: 999.99, section: 'A1', salesCount: 10 },
    { productId: 'P002', name: 'Mouse', stock: 200, price: 29.99, section: 'A2', salesCount: 40 },
    { productId: 'P003', name: 'Keyboard', stock: 150, price: 79.99, section: 'B1', salesCount: 20 },
    { productId: 'P004', name: 'Monitor', stock: 75, price: 299.99, section: 'B2', salesCount: 5 },
    { productId: 'P005', name: 'Headphones', stock: 5, price: 149.99, section: 'C1', salesCount: 0 },
    { productId: 'P006', name: 'Webcam', stock: 8, price: 89.99, section: 'A1', salesCount: 0 },
    { productId: 'P007', name: 'USB Cable', stock: 300, price: 9.99, section: 'A2', salesCount: 75 },
    { productId: 'P008', name: 'Desk Lamp', stock: 120, price: 39.99, section: 'B1', salesCount: 0 },
  ];
};

const saveProducts = (products) => {
  localStorage.setItem(STORAGE_KEY, JSON.stringify(products));
};

const loadOrders = () => {
  const saved = localStorage.getItem(ORDERS_KEY);
  return saved ? JSON.parse(saved) : [];
};

const saveOrders = (orders) => {
  localStorage.setItem(ORDERS_KEY, JSON.stringify(orders));
};

let mockProducts = loadProducts();
let mockOrders = loadOrders();

export const productService = {
  getAll: () => Promise.resolve({ data: [...mockProducts] }),
  getById: (id) => Promise.resolve({ data: mockProducts.find(p => p.productId === id) }),
  search: (query) => Promise.resolve({ data: mockProducts.filter(p => p.name.includes(query)) }),
  add: (product) => {
    mockProducts.push({ ...product, salesCount: 0 });
    saveProducts(mockProducts);
    return Promise.resolve({ data: product });
  },
  update: (id, product) => {
    const index = mockProducts.findIndex(p => p.productId === id);
    if (index !== -1) {
      mockProducts[index] = { ...mockProducts[index], ...product };
      saveProducts(mockProducts);
    }
    return Promise.resolve({ data: product });
  },
  delete: (id) => {
    mockProducts = mockProducts.filter(p => p.productId !== id);
    saveProducts(mockProducts);
    return Promise.resolve({ data: { message: 'Deleted' } });
  },
  getLowStock: () => Promise.resolve({ data: mockProducts.filter(p => p.stock < 10) }),
};

export const orderService = {
  getAll: () => Promise.resolve({ data: mockOrders }),
  getById: (id) => Promise.resolve({ data: mockOrders.find(o => o.orderId === id) }),
  create: (order) => {
    let canFulfill = true;
    const errors = [];

    for (const [productId, quantity] of Object.entries(order.items)) {
      const product = mockProducts.find(p => p.productId === productId);
      if (!product) {
        errors.push(`Product ${productId} not found`);
        canFulfill = false;
      } else if (product.stock < quantity) {
        errors.push(`Insufficient stock for ${product.name}`);
        canFulfill = false;
      }
    }

    if (canFulfill) {
      for (const [productId, quantity] of Object.entries(order.items)) {
        const product = mockProducts.find(p => p.productId === productId);
        product.stock -= quantity;
        product.salesCount = (product.salesCount || 0) + quantity;
      }
      saveProducts(mockProducts);

      const newOrder = { ...order, status: 'COMPLETED', timestamp: Date.now() };
      mockOrders.push(newOrder);
      saveOrders(mockOrders);
      return Promise.resolve({ data: newOrder });
    } else {
      const failedOrder = { ...order, status: 'FAILED', timestamp: Date.now() };
      mockOrders.push(failedOrder);
      saveOrders(mockOrders);
      return Promise.reject({ response: { data: { message: errors.join(', ') } } });
    }
  },
  getHistory: () => Promise.resolve({ data: mockOrders }),
};

export const optimizationService = {
  getShortestPath: (start, end) => {
    const graph = {
      'A1': { 'A2': 5, 'B1': 10 },
      'A2': { 'A1': 5, 'B2': 7, 'C1': 15 },
      'B1': { 'A1': 10, 'B2': 6, 'C1': 8 },
      'B2': { 'A2': 7, 'B1': 6, 'C1': 9 },
      'C1': { 'A2': 15, 'B1': 8, 'B2': 9 }
    };

    const distances = {};
    const previous = {};
    const unvisited = new Set(Object.keys(graph));

    Object.keys(graph).forEach(node => distances[node] = Infinity);
    distances[start] = 0;

    while (unvisited.size > 0) {
      let current = null;
      let minDist = Infinity;
      unvisited.forEach(node => {
        if (distances[node] < minDist) {
          minDist = distances[node];
          current = node;
        }
      });

      if (current === end) break;
      unvisited.delete(current);

      Object.entries(graph[current]).forEach(([neighbor, weight]) => {
        const newDist = distances[current] + weight;
        if (newDist < distances[neighbor]) {
          distances[neighbor] = newDist;
          previous[neighbor] = current;
        }
      });
    }

    const path = [];
    let current = end;
    while (current) {
      path.unshift(current);
      current = previous[current];
    }

    return Promise.resolve({ data: { path, distance: distances[end] } });
  },
};

export const authService = {
  login: (credentials) => {
    console.log('Login attempt:', credentials);
    const email = credentials.email?.trim() || '';
    const password = credentials.password?.trim() || '';
    
    if (email === 'admin@warehouse.com' && password === 'admin123') {
      return Promise.resolve({
        data: {
          token: 'mock-jwt-token-' + Date.now(),
          user: { name: 'Admin User', email: email, role: 'Administrator' }
        }
      });
    }
    return Promise.reject({ response: { data: { message: 'Invalid credentials. Use admin@warehouse.com / admin123' } } });
  },
  register: (userData) => Promise.resolve({ data: { message: 'Registration successful' } }),
  logout: () => {
    localStorage.removeItem('token');
    localStorage.removeItem('user');
  },
};

export default api;
