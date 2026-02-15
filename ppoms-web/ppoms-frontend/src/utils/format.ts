/**
 * Format number with thousand separators
 * @param num The number to format
 * @param precision Decimal places (default 0)
 * @returns Formatted string
 */
export function formatNumber(num: number | string, precision: number = 0): string {
  if (num === undefined || num === null || num === '') {
    return ''
  }
  const n = Number(num)
  if (isNaN(n)) {
    return String(num)
  }
  return n.toLocaleString('en-US', {
    minimumFractionDigits: precision,
    maximumFractionDigits: precision
  })
}

/**
 * Format quantity (integer, thousand separator)
 */
export function formatQuantity(num: number | string): string {
  return formatNumber(num, 0)
}

/**
 * Format amount/money (2 decimal places, thousand separator)
 */
export function formatMoney(num: number | string): string {
  return formatNumber(num, 2)
}
