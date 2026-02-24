import React from 'react';
import { NavLink } from 'react-router-dom';
import { LayoutDashboard, Package, ShoppingCart, Navigation, LogOut, Moon, Sun } from 'lucide-react';
import { useApp } from '../context/AppContext';

const Sidebar = () => {
  const { theme, toggleTheme, user, logout } = useApp();

  const navItems = [
    { path: '/', icon: LayoutDashboard, label: 'Dashboard' },
    { path: '/inventory', icon: Package, label: 'Inventory' },
    { path: '/orders', icon: ShoppingCart, label: 'Orders' },
    { path: '/optimization', icon: Navigation, label: 'Shortest Path' },
  ];

  return (
    <div className="sidebar">
      <div style={{ marginBottom: '2rem' }}>
        <h2 style={{ fontSize: '1.5rem', fontWeight: 'bold', color: 'var(--primary)' }}>
          📦 Warehouse
        </h2>
        <p style={{ fontSize: '0.875rem', color: 'var(--text-secondary)', marginTop: '0.25rem' }}>
          Inventory System
        </p>
      </div>

      {user && (
        <div className="card" style={{ marginBottom: '1.5rem', padding: '1rem' }}>
          <div style={{ display: 'flex', alignItems: 'center', gap: '0.75rem' }}>
            <div style={{ 
              width: '40px', 
              height: '40px', 
              borderRadius: '50%', 
              background: 'var(--primary)',
              display: 'flex',
              alignItems: 'center',
              justifyContent: 'center',
              color: 'white',
              fontWeight: 'bold'
            }}>
              {user.name?.charAt(0) || 'A'}
            </div>
            <div>
              <div style={{ fontWeight: '600', fontSize: '0.875rem' }}>{user.name || 'Admin'}</div>
              <div style={{ fontSize: '0.75rem', color: 'var(--text-secondary)' }}>
                {user.role || 'Administrator'}
              </div>
            </div>
          </div>
        </div>
      )}

      <nav>
        {navItems.map((item) => (
          <NavLink
            key={item.path}
            to={item.path}
            className={({ isActive }) => `nav-item ${isActive ? 'active' : ''}`}
          >
            <item.icon size={20} />
            <span>{item.label}</span>
          </NavLink>
        ))}
      </nav>

      <div style={{ marginTop: 'auto', paddingTop: '2rem' }}>
        <button
          onClick={toggleTheme}
          className="nav-item"
          style={{ width: '100%', border: 'none', background: 'none' }}
        >
          {theme === 'light' ? <Moon size={20} /> : <Sun size={20} />}
          <span>{theme === 'light' ? 'Dark Mode' : 'Light Mode'}</span>
        </button>
        
        {user && (
          <button
            onClick={logout}
            className="nav-item"
            style={{ width: '100%', border: 'none', background: 'none', color: 'var(--danger)' }}
          >
            <LogOut size={20} />
            <span>Logout</span>
          </button>
        )}
      </div>
    </div>
  );
};

export default Sidebar;
