export const debounce = (func, delay = 300) => {
  let timeoutId;
  return (...args) => {
    clearTimeout(timeoutId);
    timeoutId = setTimeout(() => func(...args), delay);
  };
};

export const formatCurrency = (amount) => {
  return new Intl.NumberFormat('en-IN', {
    style: 'currency',
    currency: 'INR',
  }).format(amount);
};

export const formatDate = (date) => {
  return new Intl.DateTimeFormat('en-US', {
    year: 'numeric',
    month: 'short',
    day: 'numeric',
    hour: '2-digit',
    minute: '2-digit',
  }).format(new Date(date));
};

export const getStockStatus = (stock) => {
  if (stock === 0) return { label: 'Out of Stock', class: 'badge-danger' };
  if (stock < 10) return { label: 'Low Stock', class: 'badge-warning' };
  return { label: 'In Stock', class: 'badge-success' };
};

export const validateProduct = (product) => {
  const errors = {};
  if (!product.productId) errors.productId = 'Product ID is required';
  if (!product.name) errors.name = 'Name is required';
  if (product.stock < 0) errors.stock = 'Stock cannot be negative';
  if (product.price <= 0) errors.price = 'Price must be greater than 0';
  return errors;
};
