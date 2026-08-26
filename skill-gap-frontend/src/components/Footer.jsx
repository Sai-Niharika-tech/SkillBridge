import { Zap } from 'lucide-react';
import './Footer.css';

export default function Footer() {
  return (
    <footer className="footer">
      <div className="container footer-inner">
        <div className="footer-brand">
          <Zap size={14} fill="currentColor" />
          <span>SkillBridge</span>
        </div>
        <p className="footer-text">AI-powered career gap analysis</p>
      </div>
    </footer>
  );
}
