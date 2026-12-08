const rupees = new Intl.NumberFormat('en-IN', { style: 'currency', currency: 'INR' });

export const formatINR = (value) => rupees.format(value);

export const formatDate = (value) =>
  new Date(value).toLocaleDateString('en-IN', { day: '2-digit', month: 'short', year: 'numeric' });

export const statusLabel = (status) =>
  ({ UNPAID: 'Unpaid', PARTIALLY_PAID: 'Partially paid', PAID: 'Paid' })[status] || status;
