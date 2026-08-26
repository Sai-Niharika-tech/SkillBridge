import './LoadingSpinner.css';

export default function LoadingSpinner({ size = 'md', text = '' }) {
  const sizes = { sm: 16, md: 32, lg: 48 };
  const px = sizes[size] || 32;
  return (
    <div className="spinner-wrap">
      <svg width={px} height={px} viewBox="0 0 32 32" className="spinner-svg">
        <circle cx="16" cy="16" r="12" fill="none" stroke="var(--border)" strokeWidth="2.5" />
        <circle cx="16" cy="16" r="12" fill="none" stroke="var(--accent)" strokeWidth="2.5"
          strokeDasharray="56" strokeDashoffset="40" strokeLinecap="round" />
      </svg>
      {text && <p className="spinner-text">{text}</p>}
    </div>
  );
}
