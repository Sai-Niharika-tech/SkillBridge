import { X } from 'lucide-react';
import './SkillCard.css';

export default function SkillCard({ skill, type = 'neutral', onRemove }) {
  const typeClass = {
    matched: 'skill-matched',
    missing: 'skill-missing',
    neutral: 'skill-neutral',
    user: 'skill-user',
  }[type] || 'skill-neutral';

  return (
    <span className={`skill-chip ${typeClass}`}>
      {type === 'matched' && <span className="skill-dot green" />}
      {type === 'missing' && <span className="skill-dot red" />}
      {skill}
      {onRemove && (
        <button className="skill-remove" onClick={() => onRemove(skill)} aria-label="Remove">
          <X size={12} />
        </button>
      )}
    </span>
  );
}
