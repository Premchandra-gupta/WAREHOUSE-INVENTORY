import React, { useState } from 'react';
import { Navigation } from 'lucide-react';
import { optimizationService } from '../services/api';
import toast from 'react-hot-toast';

const Optimization = () => {
  const [pathResult, setPathResult] = useState(null);
  const [pathForm, setPathForm] = useState({ start: 'A1', end: 'C1' });
  const [loading, setLoading] = useState(false);

  const sections = ['A1', 'A2', 'B1', 'B2', 'C1'];

  const handleFindPath = async (e) => {
    e.preventDefault();
    try {
      setLoading(true);
      const response = await optimizationService.getShortestPath(pathForm.start, pathForm.end);
      setPathResult(response.data);
      toast.success('Path calculated successfully');
    } catch (error) {
      toast.error('Failed to calculate path');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="fade-in">
      <div style={{ marginBottom: '2rem' }}>
        <h1 style={{ fontSize: '2rem', fontWeight: 'bold', marginBottom: '0.5rem' }}>
          Shortest Path
        </h1>
        <p style={{ color: 'var(--text-secondary)' }}>
          Find optimal route between warehouse sections
        </p>
      </div>

      <div className="card">
        <div style={{ display: 'flex', alignItems: 'center', gap: '0.75rem', marginBottom: '1.5rem' }}>
          <Navigation size={24} style={{ color: 'var(--primary)' }} />
          <h3 style={{ fontSize: '1.25rem', fontWeight: '600' }}>
            Shortest Picking Path
          </h3>
        </div>
        <p style={{ color: 'var(--text-secondary)', marginBottom: '1.5rem', fontSize: '0.875rem' }}>
          Find the optimal route between warehouse sections using Dijkstra's algorithm
        </p>

        <form onSubmit={handleFindPath}>
          <div style={{ display: 'grid', gridTemplateColumns: '1fr 1fr', gap: '1rem', marginBottom: '1rem' }}>
            <div>
              <label style={{ display: 'block', marginBottom: '0.5rem', fontSize: '0.875rem', fontWeight: '500' }}>
                Start Section
              </label>
              <select
                value={pathForm.start}
                onChange={(e) => setPathForm({ ...pathForm, start: e.target.value })}
                className="input"
              >
                {sections.map((s) => (
                  <option key={s} value={s}>{s}</option>
                ))}
              </select>
            </div>

            <div>
              <label style={{ display: 'block', marginBottom: '0.5rem', fontSize: '0.875rem', fontWeight: '500' }}>
                End Section
              </label>
              <select
                value={pathForm.end}
                onChange={(e) => setPathForm({ ...pathForm, end: e.target.value })}
                className="input"
              >
                {sections.map((s) => (
                  <option key={s} value={s}>{s}</option>
                ))}
              </select>
            </div>
          </div>

          <button type="submit" className="btn btn-primary" disabled={loading} style={{ width: '100%' }}>
            {loading ? 'Calculating...' : 'Find Shortest Path'}
          </button>
        </form>

        {pathResult && (
          <div style={{ marginTop: '1.5rem', padding: '1rem', background: 'var(--bg-secondary)', borderRadius: '8px' }}>
            <div style={{ marginBottom: '0.5rem' }}>
              <strong>Path:</strong> {pathResult.path?.join(' → ') || 'No path found'}
            </div>
            <div>
              <strong>Distance:</strong> {pathResult.distance} meters
            </div>
          </div>
        )}
      </div>

      <div className="card" style={{ marginTop: '2rem' }}>
        <h4 style={{ fontWeight: '600', marginBottom: '1rem' }}>Algorithm Details</h4>
        <div style={{ display: 'grid', gap: '0.75rem', fontSize: '0.875rem' }}>
          <div style={{ display: 'flex', justifyContent: 'space-between' }}>
            <span style={{ color: 'var(--text-secondary)' }}>Shortest Path:</span>
            <span style={{ fontWeight: '500' }}>Dijkstra's Algorithm - O((V+E) log V)</span>
          </div>
        </div>
      </div>
    </div>
  );
};

export default Optimization;
