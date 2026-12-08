/** Returns an error message, or an empty string when the amount is acceptable. */
export function validateAmount(text, remaining) {
  const value = text.trim();
  if (!value) return 'Enter an amount.';
  if (!/^\d+(\.\d{1,2})?$/.test(value)) {
    return 'Enter a positive number with at most 2 decimal places (no commas or symbols).';
  }
  if (Number(value) <= 0) return 'Amount must be greater than zero.';
  if (Number(value) > remaining) return 'Amount cannot be more than the remaining balance.';
  return '';
}
