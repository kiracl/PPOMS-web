/**
 * Get current date formatted as YYMM (e.g., 2602)
 */
export function getCurrentPlanMonth(): string {
  const date = new Date();
  const year = date.getFullYear().toString().slice(2);
  const month = (date.getMonth() + 1).toString().padStart(2, '0');
  return `${year}${month}`;
}
