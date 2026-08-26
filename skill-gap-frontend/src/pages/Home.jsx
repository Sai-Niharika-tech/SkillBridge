import { Link } from 'react-router-dom';
import { useAuth } from '../hooks/useAuth';
import {
  Zap, ArrowRight, BrainCircuit, Target, BookOpen,
  BarChart3, Upload, CheckCircle, Rocket
} from 'lucide-react';
import './Home.css';

const features = [
  {
    icon: <Upload size={20} />,
    title: 'Upload or Enter Skills',
    desc: 'Drop your PDF resume or manually list your current skills in seconds.',
  },
  {
    icon: <BrainCircuit size={20} />,
    title: 'AI Skill Extraction',
    desc: 'Gemini AI reads your resume and intelligently extracts every technical skill.',
  },
  {
    icon: <Target size={20} />,
    title: 'Gap Analysis',
    desc: 'Compare your skills against real job role requirements and see your match score.',
  },
  {
    icon: <BookOpen size={20} />,
    title: 'Learning Roadmap',
    desc: 'Get a personalised step-by-step learning plan with free courses to close the gaps.',
  },
  {
    icon: <BarChart3 size={20} />,
    title: 'Career Readiness Score',
    desc: 'A clear 0-100 score showing exactly how job-ready you are right now.',
  },
  {
    icon: <Rocket size={20} />,
    title: 'Project Recommendations',
    desc: 'Build practical projects that prove your new skills to future employers.',
  },
];

const roles = [
  'Frontend Developer', 'Backend Developer', 'Full Stack Developer',
  'Data Scientist', 'DevOps Engineer', 'ML Engineer',
];

export default function Home() {
  const { isAuthenticated } = useAuth();

  return (
    <div className="home">
      {/* Hero */}
      <section className="hero">
        <div className="hero-glow" />
        <div className="container hero-content">
          <div className="hero-badge fade-in">
            <Zap size={12} fill="currentColor" />
            Powered by Google Gemini AI
          </div>
          <h1 className="hero-title fade-in-delay-1">
            Know exactly what skills<br />
            <span className="text-glow">you're missing</span>
          </h1>
          <p className="hero-subtitle fade-in-delay-2">
            Upload your resume, pick a job role, and get an AI-generated career readiness
            score with a personalised learning roadmap — in under 60 seconds.
          </p>
          <div className="hero-actions fade-in-delay-3">
            {isAuthenticated ? (
              <Link to="/analyze" className="btn btn-primary btn-lg">
                Start Analyzing <ArrowRight size={18} />
              </Link>
            ) : (
              <>
                <Link to="/register" className="btn btn-primary btn-lg">
                  Get Started Free <ArrowRight size={18} />
                </Link>
                <Link to="/login" className="btn btn-secondary btn-lg">
                  Sign In
                </Link>
              </>
            )}
          </div>

          {/* Role pills */}
          <div className="role-pills fade-in-delay-3">
            {roles.map(r => (
              <span key={r} className="role-pill">{r}</span>
            ))}
          </div>
        </div>
      </section>

      {/* Features */}
      <section className="features-section">
        <div className="container">
          <div className="section-header">
            <h2 className="section-title">Everything you need to<br />land your next role</h2>
            <p className="section-sub">From resume to roadmap in one seamless flow</p>
          </div>
          <div className="features-grid">
            {features.map((f, i) => (
              <div key={i} className="feature-card" style={{ animationDelay: `${i * 0.07}s` }}>
                <div className="feature-icon">{f.icon}</div>
                <h3 className="feature-title">{f.title}</h3>
                <p className="feature-desc">{f.desc}</p>
              </div>
            ))}
          </div>
        </div>
      </section>

      {/* CTA */}
      <section className="cta-section">
        <div className="container">
          <div className="cta-card">
            <div className="cta-glow" />
            <h2 className="cta-title">Ready to close your skill gaps?</h2>
            <p className="cta-sub">Join and start your AI-powered career analysis today.</p>
            <Link to={isAuthenticated ? '/analyze' : '/register'} className="btn btn-primary btn-lg">
              {isAuthenticated ? 'Analyze My Skills' : 'Create Free Account'}
              <ArrowRight size={18} />
            </Link>
          </div>
        </div>
      </section>
    </div>
  );
}
