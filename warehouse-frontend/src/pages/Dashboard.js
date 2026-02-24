import React, { useState, useEffect } from 'react';
import { BarChart, Bar, XAxis, YAxis, CartesianGrid, Tooltip, ResponsiveContainer } from 'recharts';
import { Package, AlertTriangle, DollarSign } from 'lucide-react';
import { productService } from '../services/api';
import { formatCurrency } from '../utils/helpers';
import Loading from '../components/Loading';
import toast from 'react-hot-toast';

const Dashboard = () => {
  const [stats, setStats] = useState({ total: 0, lowStock: 0, totalValue: 0 });
  const [products, setProducts] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchData();
  }, []);

  const fetchData = async () => {
    try {
      setLoading(true);
      const [productsRes, lowStockRes] = await Promise.all([
        productService.getAll(),
        productService.getLowStock(),
      ]);

      const allProducts = productsRes.data;
      setProducts(allProducts);

      const totalValue = allProducts.reduce((sum, p) => sum + (p.stock * p.price), 0);
      setStats({
        total: allProducts.length,
        lowStock: lowStockRes.data.length,
        totalValue,
      });
    } catch (error) {
      toast.error('Failed to load dashboard data');
    } finally {
      setLoading(false);
    }
  };

  if (loading) return <Loading message="Loading dashboard..." />;

  const stockData = products.slice(0, 8).map(p => ({
    name: p.name.substring(0, 10),
    stock: p.stock,
  }));

  const COLORS = ['#FF9900', '#232F3E', '#37475A', '#10B981', '#F59E0B'];

  return (
    <div className="fade-in">
      <div style={{ marginBottom: '2rem' }}>
        <h1 style={{ fontSize: '2rem', fontWeight: 'bold', marginBottom: '0.5rem' }}>
          Dashboard
        </h1>
        <p style={{ color: 'var(--text-secondary)' }}>
          Welcome back! Here's your warehouse overview.
        </p>
      </div>

      <div className="grid grid-3" style={{ marginBottom: '2rem' }}>
        <div className="stat-card">
          <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'start' }}>
            <div>
              <p style={{ opacity: 0.9, fontSize: '0.875rem' }}>Total Products</p>
              <h2 style={{ fontSize: '2rem', fontWeight: 'bold', marginTop: '0.5rem' }}>
                {stats.total}
              </h2>
            </div>
            <Package size={32} style={{ opacity: 0.8 }} />
          </div>
        </div>

        <div className="stat-card" style={{ background: 'linear-gradient(135deg, #EF4444 0%, #DC2626 100%)' }}>
          <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'start' }}>
            <div>
              <p style={{ opacity: 0.9, fontSize: '0.875rem' }}>Low Stock Alerts</p>
              <h2 style={{ fontSize: '2rem', fontWeight: 'bold', marginTop: '0.5rem' }}>
                {stats.lowStock}
              </h2>
            </div>
            <AlertTriangle size={32} style={{ opacity: 0.8 }} />
          </div>
        </div>

        <div className="stat-card" style={{ background: 'linear-gradient(135deg, #10B981 0%, #059669 100%)' }}>
          <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'start' }}>
            <div>
              <p style={{ opacity: 0.9, fontSize: '0.875rem' }}>Inventory Value</p>
              <h2 style={{ fontSize: '2rem', fontWeight: 'bold', marginTop: '0.5rem' }}>
                {formatCurrency(stats.totalValue)}
              </h2>
            </div>
            <DollarSign size={32} style={{ opacity: 0.8 }} />
          </div>
        </div>
      </div>

      <div className="grid grid-2" style={{ marginBottom: '2rem' }}>
        <div className="card">
          <h3 style={{ fontSize: '1.25rem', fontWeight: '600', marginBottom: '1.5rem' }}>
            Stock Levels
          </h3>
          <ResponsiveContainer width="100%" height={300}>
            <BarChart data={stockData}>
              <CartesianGrid strokeDasharray="3 3" stroke="var(--border-color)" />
              <XAxis dataKey="name" stroke="var(--text-secondary)" />
              <YAxis stroke="var(--text-secondary)" />
              <Tooltip 
                contentStyle={{ 
                  background: 'var(--bg-primary)', 
                  border: '1px solid var(--border-color)',
                  borderRadius: '8px'
                }} 
              />
              <Bar dataKey="stock" fill="var(--primary)" radius={[8, 8, 0, 0]} />
            </BarChart>
          </ResponsiveContainer>
        </div>
      </div>

      <div className="card">
        <h3 style={{ fontSize: '1.25rem', fontWeight: '600', marginBottom: '1.5rem' }}>
          Recent Products
        </h3>
        <div style={{ overflowX: 'auto' }}>
          <table className="table">
            <thead>
              <tr>
                <th>Product ID</th>
                <th>Name</th>
                <th>Stock</th>
                <th>Price</th>
                <th>Status</th>
              </tr>
            </thead>
            <tbody>
              {products.slice(0, 5).map((product) => (
                <tr key={product.productId}>
                  <td style={{ fontWeight: '500' }}>{product.productId}</td>
                  <td>{product.name}</td>
                  <td>{product.stock}</td>
                  <td>{formatCurrency(product.price)}</td>
                  <td>
                    <span className={`badge ${product.stock < 10 ? 'badge-warning' : 'badge-success'}`}>
                      {product.stock < 10 ? 'Low Stock' : 'In Stock'}
                    </span>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
};

export default Dashboard;
