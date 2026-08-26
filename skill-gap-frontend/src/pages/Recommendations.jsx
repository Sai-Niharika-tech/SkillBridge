import { useEffect, useState } from 'react';
import { useParams, useLocation, Link } from 'react-router-dom';
import { skillService } from '../services/skillService';
import SkillCard from '../components/SkillCard';
import LoadingSpinner from '../components/LoadingSpinner';
import {
  ArrowLeft, BookOpen, Rocket, Map, Trophy,
  ExternalLink, CheckCircle, XCircle, Star,
  BarChart3, Zap
} from 'lucide-react';
import {
  RadialBarChart, RadialBar, ResponsiveContainer,
  PieChart, Pie, Cell, Tooltip
} from 'recharts';
import './Recommendations.css';

export default function Recommendations() {
  const { analysisId } = useParams();
  const location = useLocation();
  const [data, setData] = useState(location.state?.result || null);
  const [loading, setLoading] = useState(!data);
  const [activeTab, setActiveTab] = useState('overview');

  useEffect(() => {
    if (!data && analysisId) {
      skillService.getReport(analysisId)
        .then(r => setData(r.data))
        .catch(() => {})
        .finally(() => setLoading(false));
    }
  }, [analysisId]);

  if (loading) {
    return (
      <div className="page-center">
        <LoadingSpinner size="lg" text="Loading your career report…" />
      </div>
    );
  }

  if (!data) {
    return (
      <div className="page-center">
        <div style={{ textAlign: 'center' }}>
          <p style={{ color: 'var(--text-2)', marginBottom: 16 }}>Report not found.</p>
          <Link to="/dashboard" className="btn btn-secondary">Back to Dashboard</Link>
        </div>
      </div>
    );
  }

  const score = data.careerReadinessScore ?? data.matchPercentage ?? 0;
  const match = data.matchPercentage ?? 0;
  const matched = data.matchedSkills || [];
  const missing = data.missingSkills || [];
  const courses = data.suggestedCourses || [];
  const projects = data.projectRecommendations || [];

  const pieData = [
    { name: 'Matched', value: matched.length, color: 'var(--green)' },
    { name: 'Missing', value: missing.length, color: 'var(--red)' },
  ];

  const scoreColor = score >= 70 ? 'var(--green)' : score >= 40 ? 'var(--amber)' : 'var(--red)';
  const scoreLabel = score >= 70 ? 'Job Ready' : score >= 40 ? 'Getting There' : 'Needs Work';

  const tabs = [
    { id: 'overview', label: 'Overview', icon: <BarChart3 size={14} /> },
    { id: 'courses', label: `Courses (${courses.length})`, icon: <BookOpen size={14} /> },
    { id: 'projects', label: `Projects (${projects.length})`, icon: <Rocket size={14} /> },
    { id: 'roadmap', label: 'Roadmap', icon: <Map size={14} /> },
  ];

  return (
    <div className="reco-page">
      <div className="container">
        {/* Back */}
        <Link to="/dashboard" className="back-link fade-in">
          <ArrowLeft size={15} /> Back to Dashboard
        </Link>

        {/* Hero header */}
        <div className="reco-hero fade-in">
          <div className="reco-hero-info">
            <div className="reco-badge">
              <Zap size={12} fill="currentColor" /> AI Analysis Complete
            </div>
            <h1 className="reco-title">{data.jobRoleTitle || data.targetJobRole}</h1>
            <p className="reco-sub">{data.aiInsights || data.insights || 'Your personalised career readiness report is ready.'}</p>
          </div>

          {/* Score ring */}
          <div className="reco-score-card">
            <div className="big-score-ring">
              <svg viewBox="0 0 120 120" width="140" height="140">
                <circle cx="60" cy="60" r="50" fill="none" stroke="var(--bg-3)" strokeWidth="8" />
                <circle cx="60" cy="60" r="50" fill="none"
                  stroke={scoreColor} strokeWidth="8"
                  strokeDasharray={`${(score / 100) * 314.2} 314.2`}
                  strokeLinecap="round"
                  transform="rotate(-90 60 60)"
                  style={{ transition: 'stroke-dasharray 1s ease' }}
                />
              </svg>
              <div className="big-ring-center">
                <span className="big-ring-score" style={{ color: scoreColor }}>{Math.round(score)}</span>
                <span className="big-ring-max">/100</span>
              </div>
            </div>
            <p className="score-label" style={{ color: scoreColor }}>{scoreLabel}</p>
            <div className="match-pct-row">
              <span className="match-pct-value">{match.toFixed(1)}%</span>
              <span className="match-pct-label">Skill Match</span>
            </div>
          </div>
        </div>

        {/* Quick stats */}
        <div className="quick-stats fade-in-delay-1">
          <div className="quick-stat">
            <CheckCircle size={16} style={{ color: 'var(--green)' }} />
            <span className="qs-val">{matched.length}</span>
            <span className="qs-label">Skills Matched</span>
          </div>
          <div className="quick-stat-divider" />
          <div className="quick-stat">
            <XCircle size={16} style={{ color: 'var(--red)' }} />
            <span className="qs-val">{missing.length}</span>
            <span className="qs-label">Skills Missing</span>
          </div>
          <div className="quick-stat-divider" />
          <div className="quick-stat">
            <BookOpen size={16} style={{ color: 'var(--blue)' }} />
            <span className="qs-val">{courses.length}</span>
            <span className="qs-label">Courses Suggested</span>
          </div>
          <div className="quick-stat-divider" />
          <div className="quick-stat">
            <Rocket size={16} style={{ color: 'var(--amber)' }} />
            <span className="qs-val">{projects.length}</span>
            <span className="qs-label">Projects Suggested</span>
          </div>
        </div>

        {/* Tabs */}
        <div className="tabs fade-in-delay-2">
          {tabs.map(t => (
            <button key={t.id} className={`tab-btn ${activeTab === t.id ? 'active' : ''}`}
              onClick={() => setActiveTab(t.id)}>
              {t.icon} {t.label}
            </button>
          ))}
        </div>

        {/* Tab content */}
        <div className="tab-content fade-in">

          {/* OVERVIEW */}
          {activeTab === 'overview' && (
            <div className="tab-panel">
              <div className="overview-grid">
                {/* Matched */}
                <div className="card">
                  <h3 className="card-heading"><CheckCircle size={16} style={{color:'var(--green)'}}/> Skills You Have</h3>
                  <div className="skills-chips">
                    {matched.length > 0
                      ? matched.map(s => <SkillCard key={s} skill={s} type="matched" />)
                      : <p className="none-text">None matched yet</p>}
                  </div>
                </div>

                {/* Missing */}
                <div className="card">
                  <h3 className="card-heading"><XCircle size={16} style={{color:'var(--red)'}}/> Skills to Learn</h3>
                  <div className="skills-chips">
                    {missing.length > 0
                      ? missing.map(s => <SkillCard key={s} skill={s} type="missing" />)
                      : <p className="none-text" style={{color:'var(--green)'}}>You have all required skills! 🎉</p>}
                  </div>
                </div>
              </div>

              {/* Pie chart */}
              {(matched.length + missing.length) > 0 && (
                <div className="card chart-card">
                  <h3 className="card-heading"><Trophy size={16} style={{color:'var(--amber)'}}/> Skill Distribution</h3>
                  <div className="chart-wrap">
                    <ResponsiveContainer width="100%" height={200}>
                      <PieChart>
                        <Pie data={pieData} cx="50%" cy="50%" innerRadius={55} outerRadius={80}
                          paddingAngle={3} dataKey="value">
                          {pieData.map((entry, i) => (
                            <Cell key={i} fill={entry.color} />
                          ))}
                        </Pie>
                        <Tooltip formatter={(v, n) => [v, n]} contentStyle={{
                          background: 'var(--bg-card)', border: '1px solid var(--border)',
                          borderRadius: 8, fontSize: 13
                        }} />
                      </PieChart>
                    </ResponsiveContainer>
                    <div className="chart-legend">
                      {pieData.map(d => (
                        <div key={d.name} className="legend-item">
                          <span className="legend-dot" style={{ background: d.color }} />
                          <span>{d.name}: <strong>{d.value}</strong></span>
                        </div>
                      ))}
                    </div>
                  </div>
                </div>
              )}
            </div>
          )}

          {/* COURSES */}
          {activeTab === 'courses' && (
            <div className="tab-panel">
              {courses.length > 0 ? (
                <div className="courses-grid">
                  {courses.map((c, i) => (
                    <div key={i} className="course-card card">
                      <div className="course-header">
                        <span className="badge badge-blue">{c.platform}</span>
                        {c.level && <span className="badge badge-purple">{c.level}</span>}
                      </div>
                      <h3 className="course-title">{c.title}</h3>
                      {c.skillCovered && (
                        <p className="course-skill">
                          <Star size={12} /> Covers: <strong>{c.skillCovered}</strong>
                        </p>
                      )}
                      {c.duration && <p className="course-duration">⏱ {c.duration}</p>}
                      {c.url && (
                        <a href={c.url} target="_blank" rel="noopener noreferrer"
                          className="btn btn-secondary btn-sm course-link">
                          View Course <ExternalLink size={13} />
                        </a>
                      )}
                    </div>
                  ))}
                </div>
              ) : (
                <div className="empty-tab">
                  <BookOpen size={32} />
                  <p>No courses available. Try re-running the analysis with the Gemini API key configured.</p>
                </div>
              )}
            </div>
          )}

          {/* PROJECTS */}
          {activeTab === 'projects' && (
            <div className="tab-panel">
              {projects.length > 0 ? (
                <div className="projects-list">
                  {projects.map((p, i) => (
                    <div key={i} className="project-card card">
                      <div className="project-num">0{i + 1}</div>
                      <div className="project-body">
                        <h3 className="project-title">
                          {typeof p === 'string' ? p.split(':')[0] : p.title}
                        </h3>
                        {typeof p !== 'string' && p.description && (
                          <p className="project-desc">{p.description}</p>
                        )}
                        {typeof p === 'string' && p.includes(':') && (
                          <p className="project-desc">{p.split(':').slice(1).join(':').trim()}</p>
                        )}
                        {typeof p !== 'string' && p.skillsUsed?.length > 0 && (
                          <div className="skills-chips" style={{ marginTop: 10 }}>
                            {p.skillsUsed.map(s => <SkillCard key={s} skill={s} type="neutral" />)}
                          </div>
                        )}
                      </div>
                      {typeof p !== 'string' && p.difficulty && (
                        <span className={`badge ${p.difficulty === 'Beginner' ? 'badge-green' :
                          p.difficulty === 'Advanced' ? 'badge-red' : 'badge-amber'}`}>
                          {p.difficulty}
                        </span>
                      )}
                    </div>
                  ))}
                </div>
              ) : (
                <div className="empty-tab">
                  <Rocket size={32} />
                  <p>No project suggestions yet. Configure the Gemini API for AI-powered recommendations.</p>
                </div>
              )}
            </div>
          )}

          {/* ROADMAP */}
          {activeTab === 'roadmap' && (
            <div className="tab-panel">
              <div className="card roadmap-card">
                <h3 className="card-heading"><Map size={16} /> Your Learning Roadmap</h3>
                {data.learningRoadmap ? (
                  <div className="roadmap-steps">
                    {data.learningRoadmap.split('\n').filter(Boolean).map((step, i) => (
                      <div key={i} className="roadmap-step">
                        <div className="step-marker">{i + 1}</div>
                        <p className="step-text">{step.replace(/^\d+\.\s*/, '')}</p>
                      </div>
                    ))}
                  </div>
                ) : (
                  <p className="none-text">Configure the Gemini API key to get your personalised roadmap.</p>
                )}
              </div>
            </div>
          )}
        </div>

        {/* Footer actions */}
        <div className="reco-footer fade-in-delay-3">
          <Link to="/analyze" className="btn btn-secondary">
            <Zap size={15} /> New Analysis
          </Link>
          <Link to="/dashboard" className="btn btn-ghost">
            Back to Dashboard
          </Link>
        </div>
      </div>
    </div>
  );
}
