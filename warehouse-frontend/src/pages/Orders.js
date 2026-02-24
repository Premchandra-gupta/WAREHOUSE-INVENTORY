import React, { useState, useEffect } from 'react';
import { Plus, ShoppingCart, CheckCircle, XCircle } from 'lucide-react';
import { orderService, productService } from '../services/api';
import { formatDate } from '../utils/helpers';
import Loading from '../components/Loading';
import toast from 'react-hot-toast';

const Orders = () => {
  const [orders, setOrders] = useState([]);
  const [products, setProducts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [showModal, setShowModal] = useState(false);
  const [orderItems, setOrderItems] = useState([{ productId: '', quantity: 1 }]);
  const [orderId, setOrderId] = useState('');

  useEffect(() => {
    fetchData();
  }, []);

  const fetchData = async () => {
    try {
      setLoading(true);
      const [ordersRes, productsRes] = await Promise.all([
        orderService.getHistory(),
        productService.getAll(),
      ]);
      setOrders(ordersRes.data || []);
      setProducts(productsRes.data);
    } catch (error) {
      toast.error('Failed to load orders');
    } finally {
      setLoading(false);
    }
  };

  const handleAddItem = () => {
    setOrderItems([...orderItems, { productId: '', quantity: 1 }]);
  };

  const handleRemoveItem = (index) => {
    setOrderItems(orderItems.filter((_, i) => i !== index));
  };

  const handleItemChange = (index, field, value) => {
    const updated = [...orderItems];
    updated[index][field] = value;
    setOrderItems(updated);
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      const orderData = {
        orderId: orderId || `ORD${Date.now()}`,
        items: orderItems.reduce((acc, item) => {
          if (item.productId) {
            acc[item.productId] = parseInt(item.quantity);
          }
          return acc;
        }, {}),
      };

      await orderService.create(orderData);
      toast.success('Order processed successfully');
      setShowModal(false);
      setOrderId('');
      setOrderItems([{ productId: '', quantity: 1 }]);
      fetchData();
    } catch (error) {
      toast.error(error.response?.data?.message || 'Failed to process order');
    }
  };

  if (loading) return <Loading message="Loading orders..." />;

  return (
    <div className="fade-in">
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '2rem' }}>
        <div>
          <h1 style={{ fontSize: '2rem', fontWeight: 'bold', marginBottom: '0.5rem' }}>
            Orders
          </h1>
          <p style={{ color: 'var(--text-secondary)' }}>
            Process and manage warehouse orders
          </p>
        </div>
        <button onClick={() => setShowModal(true)} className="btn btn-primary">
          <Plus size={20} />
          New Order
        </button>
      </div>

      <div className="grid grid-3" style={{ marginBottom: '2rem' }}>
        <div className="card" style={{ background: 'linear-gradient(135deg, #10B981 0%, #059669 100%)', color: 'white' }}>
          <div style={{ display: 'flex', alignItems: 'center', gap: '1rem' }}>
            <CheckCircle size={40} />
            <div>
              <p style={{ fontSize: '0.875rem', opacity: 0.9 }}>Completed Orders</p>
              <h3 style={{ fontSize: '1.75rem', fontWeight: 'bold', marginTop: '0.25rem' }}>
                {orders.filter(o => o.status === 'COMPLETED').length}
              </h3>
            </div>
          </div>
        </div>

        <div className="card" style={{ background: 'linear-gradient(135deg, #EF4444 0%, #DC2626 100%)', color: 'white' }}>
          <div style={{ display: 'flex', alignItems: 'center', gap: '1rem' }}>
            <XCircle size={40} />
            <div>
              <p style={{ fontSize: '0.875rem', opacity: 0.9 }}>Failed Orders</p>
              <h3 style={{ fontSize: '1.75rem', fontWeight: 'bold', marginTop: '0.25rem' }}>
                {orders.filter(o => o.status === 'FAILED').length}
              </h3>
            </div>
          </div>
        </div>

        <div className="card" style={{ background: 'linear-gradient(135deg, #FF9900 0%, #FF8C00 100%)', color: 'white' }}>
          <div style={{ display: 'flex', alignItems: 'center', gap: '1rem' }}>
            <ShoppingCart size={40} />
            <div>
              <p style={{ fontSize: '0.875rem', opacity: 0.9 }}>Total Orders</p>
              <h3 style={{ fontSize: '1.75rem', fontWeight: 'bold', marginTop: '0.25rem' }}>
                {orders.length}
              </h3>
            </div>
          </div>
        </div>
      </div>

      <div className="card">
        <h3 style={{ fontSize: '1.25rem', fontWeight: '600', marginBottom: '1.5rem' }}>
          Order History
        </h3>
        <div style={{ overflowX: 'auto' }}>
          <table className="table">
            <thead>
              <tr>
                <th>Order ID</th>
                <th>Items</th>
                <th>Status</th>
                <th>Date</th>
              </tr>
            </thead>
            <tbody>
              {orders.map((order) => (
                <tr key={order.orderId}>
                  <td style={{ fontWeight: '500' }}>{order.orderId}</td>
                  <td>{Object.keys(order.items || {}).length} items</td>
                  <td>
                    <span className={`badge ${order.status === 'COMPLETED' ? 'badge-success' : 'badge-danger'}`}>
                      {order.status}
                    </span>
                  </td>
                  <td>{formatDate(order.timestamp)}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>

      {showModal && (
        <div className="modal-overlay" onClick={() => setShowModal(false)}>
          <div className="modal" onClick={(e) => e.stopPropagation()}>
            <h2 style={{ fontSize: '1.5rem', fontWeight: 'bold', marginBottom: '1.5rem' }}>
              Process New Order
            </h2>

            <form onSubmit={handleSubmit}>
              <div style={{ display: 'flex', flexDirection: 'column', gap: '1rem' }}>
                <div>
                  <label style={{ display: 'block', marginBottom: '0.5rem', fontSize: '0.875rem', fontWeight: '500' }}>
                    Order ID (Optional)
                  </label>
                  <input
                    type="text"
                    value={orderId}
                    onChange={(e) => setOrderId(e.target.value)}
                    className="input"
                    placeholder="Auto-generated if empty"
                  />
                </div>

                <div>
                  <label style={{ display: 'block', marginBottom: '0.5rem', fontSize: '0.875rem', fontWeight: '500' }}>
                    Order Items
                  </label>
                  {orderItems.map((item, index) => (
                    <div key={index} style={{ display: 'flex', gap: '0.5rem', marginBottom: '0.5rem' }}>
                      <select
                        value={item.productId}
                        onChange={(e) => handleItemChange(index, 'productId', e.target.value)}
                        className="input"
                        style={{ flex: 2 }}
                        required
                      >
                        <option value="">Select Product</option>
                        {products.map((p) => (
                          <option key={p.productId} value={p.productId}>
                            {p.name} (Stock: {p.stock})
                          </option>
                        ))}
                      </select>
                      <input
                        type="number"
                        value={item.quantity}
                        onChange={(e) => handleItemChange(index, 'quantity', e.target.value)}
                        className="input"
                        style={{ flex: 1 }}
                        min="1"
                        required
                      />
                      {orderItems.length > 1 && (
                        <button
                          type="button"
                          onClick={() => handleRemoveItem(index)}
                          className="btn btn-danger"
                        >
                          Remove
                        </button>
                      )}
                    </div>
                  ))}
                  <button
                    type="button"
                    onClick={handleAddItem}
                    className="btn"
                    style={{ marginTop: '0.5rem', background: 'var(--bg-secondary)' }}
                  >
                    <Plus size={16} />
                    Add Item
                  </button>
                </div>

                <div style={{ display: 'flex', gap: '1rem', marginTop: '1rem' }}>
                  <button type="submit" className="btn btn-primary" style={{ flex: 1 }}>
                    Process Order
                  </button>
                  <button
                    type="button"
                    onClick={() => setShowModal(false)}
                    className="btn"
                    style={{ flex: 1, background: 'var(--bg-secondary)' }}
                  >
                    Cancel
                  </button>
                </div>
              </div>
            </form>
          </div>
        </div>
      )}
    </div>
  );
};

export default Orders;
