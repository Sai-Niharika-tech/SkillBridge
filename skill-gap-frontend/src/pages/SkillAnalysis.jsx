import { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { resumeService } from '../services/resumeService';
import { skillService } from '../services/skillService';
import { useAuth } from '../hooks/useAuth';
import ResumeUploader from '../components/ResumeUploader';
import SkillCard from '../components/SkillCard';
import LoadingSpinner from '../components/LoadingSpinner';
import { Zap, Plus, ChevronDown, FileText, Keyboard, CheckCircle } from 'lucide-react';
import toast from 'react-hot-toast';
import './SkillAnalysis.css';

export default function SkillAnalysis() {
  const { user } = useAuth();
  const navigate = useNavigate();

  const [mode, setMode] = useState('manual');
  const [jobRoles, setJobRoles] = useState([]);
  const [selectedRole, setSelectedRole] = useState('');
  const [skills, setSkills] = useState([]);
  const [skillInput, setSkillInput] = useState('');
  const [loading, setLoading] = useState(false);
  const [extracting, setExtracting] = useState(false);
  const [extractDone, setExtractDone] = useState(false);

  useEffect(() => {
    skillService.getAllJobRoles()
      .then(r => setJobRoles(r.data))
      .catch(() => toast.error('Failed to load job roles'));
  }, []);

  // Switch mode — clear skills and state
  const switchMode = (newMode) => {
    setMode(newMode);
    setSkills([]);
    setSkillInput('');
    setExtractDone(false);
  };

  // Add skill manually
  const addSkill = (value) => {
    const trimmed = value.trim();
    if (!trimmed) return;
    if (skills.map(s => s.toLowerCase()).includes(trimmed.toLowerCase())) {
      toast('Skill already added', { icon: '⚠️' });
      return;
    }
    setSkills(s => [...s, trimmed]);
    setSkillInput('');
  };

  const handleKeyDown = (e) => {
    if (e.key === 'Enter' || e.key === ',') {
      e.preventDefault();
      addSkill(skillInput);
    }
  };

  const removeSkill = (skill) => {
    setSkills(prev => prev.filter(s => s !== skill));
  };

  // PDF uploaded — extract skills via backend
  const handleFileSelect = async (file) => {
    setExtracting(true);
    setExtractDone(false);
    setSkills([]);

    try {
      const res = await resumeService.uploadResume(file);
      console.log('Upload response:', res.data); // debug log

      const extracted = res.data?.extractedSkills || [];

      if (extracted.length === 0) {
        toast.error('No skills found in resume. Try adding them manually below.');
      } else {
        setSkills(extracted);
        setExtractDone(true);
        toast.success(`✅ Extracted ${extracted.length} skills from your resume!`);
      }
    } catch (err) {
      console.error('Upload error:', err);
      const msg = err.response?.data?.message || 'Failed to extract skills from resume';
      toast.error(msg);
    } finally {
      setExtracting(false);
    }
  };

  const handleFileClear = () => {
    setSkills([]);
    setExtractDone(false);
  };

  // Run analysis
  const handleAnalyze = async () => {
    if (!selectedRole) {
      toast.error('Please select a job role');
      return;
    }
    if (skills.length === 0) {
      toast.error('Please add at least one skill');
      return;
    }

    setLoading(true);
    try {
      const res = await resumeService.analyzeManual(skills, Number(selectedRole));
      toast.success('Analysis complete!');
      navigate(`/recommendations/${res.data.analysisId}`, {
        state: { result: res.data },
      });
    } catch (err) {
      console.error('Analyze error:', err);
      toast.error(err.response?.data?.message || 'Analysis failed. Please try again.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="analysis-page">
      <div className="container">

        <div className="analysis-header fade-in">
          <h1 className="analysis-title">Skill Gap Analysis</h1>
          <p className="analysis-sub">
            Add your skills and choose a target role to get your personalized report
          </p>
        </div>

        <div className="analysis-layout">

          {/* ── LEFT PANEL ── */}
          <div className="analysis-left fade-in-delay-1">

            {/* Mode toggle */}
            <div className="mode-toggle">
              <button
                className={`mode-btn ${mode === 'manual' ? 'active' : ''}`}
                onClick={() => switchMode('manual')}
              >
                <Keyboard size={15} /> Enter Manually
              </button>
              <button
                className={`mode-btn ${mode === 'resume' ? 'active' : ''}`}
                onClick={() => switchMode('resume')}
              >
                <FileText size={15} /> Upload Resume
              </button>
            </div>

            {/* ── RESUME MODE ── */}
            {mode === 'resume' && (
              <div className="section-block">
                <label className="form-label">Upload Your Resume (PDF)</label>

                <ResumeUploader
                  onFileSelect={handleFileSelect}
                  onClear={handleFileClear}
                />

                {/* Extracting spinner */}
                {extracting && (
                  <div className="extracting-wrap">
                    <LoadingSpinner size="sm" text="Extracting skills with AI…" />
                  </div>
                )}

                {/* Success banner */}
                {extractDone && skills.length > 0 && !extracting && (
                  <div className="extract-success">
                    <CheckCircle size={16} />
                    <span>
                      {skills.length} skills extracted. Review below, then select a job role and analyze.
                    </span>
                  </div>
                )}

                {/* Extracted skills chips */}
                {skills.length > 0 && !extracting && (
                  <div className="extracted-skills-wrap">
                    <p className="form-label" style={{ marginBottom: 10 }}>
                      Extracted Skills — click × to remove any
                    </p>
                    <div className="skills-chips">
                      {skills.map(s => (
                        <SkillCard
                          key={s}
                          skill={s}
                          type="user"
                          onRemove={removeSkill}
                        />
                      ))}
                    </div>

                    {/* Allow adding more skills manually even in resume mode */}
                    <div className="skill-input-row" style={{ marginTop: 14 }}>
                      <input
                        className="form-input"
                        value={skillInput}
                        onChange={e => setSkillInput(e.target.value)}
                        onKeyDown={handleKeyDown}
                        placeholder="Add more skills manually…"
                      />
                      <button
                        className="btn btn-secondary"
                        onClick={() => addSkill(skillInput)}
                      >
                        <Plus size={16} />
                      </button>
                    </div>
                  </div>
                )}
              </div>
            )}

            {/* ── MANUAL MODE ── */}
            {mode === 'manual' && (
              <div className="section-block">
                <label className="form-label">Your Skills</label>
                <div className="skill-input-row">
                  <input
                    className="form-input"
                    value={skillInput}
                    onChange={e => setSkillInput(e.target.value)}
                    onKeyDown={handleKeyDown}
                    placeholder="Type a skill and press Enter… e.g. Java"
                    autoFocus
                  />
                  <button
                    className="btn btn-secondary"
                    onClick={() => addSkill(skillInput)}
                  >
                    <Plus size={16} />
                  </button>
                </div>
                <p className="input-hint">
                  Press Enter or comma to add · e.g. Java, React, Docker, MySQL
                </p>

                {skills.length > 0 && (
                  <div className="skills-chips" style={{ marginTop: 14 }}>
                    {skills.map(s => (
                      <SkillCard
                        key={s}
                        skill={s}
                        type="user"
                        onRemove={removeSkill}
                      />
                    ))}
                  </div>
                )}

                {skills.length === 0 && (
                  <div className="skills-empty">
                    <p>No skills added yet. Start typing above.</p>
                  </div>
                )}
              </div>
            )}

            {/* ── JOB ROLE SELECTOR (always visible) ── */}
            <div className="section-block">
              <label className="form-label">Target Job Role</label>
              <div className="select-wrap">
                <select
                  className="form-input form-select"
                  value={selectedRole}
                  onChange={e => setSelectedRole(e.target.value)}
                >
                  <option value="">Select a job role…</option>
                  {jobRoles.map(r => (
                    <option key={r.id} value={r.id}>
                      {r.title} — {r.level}
                    </option>
                  ))}
                </select>
                <ChevronDown size={16} className="select-icon" />
              </div>
            </div>

            {/* Skills count summary */}
            {skills.length > 0 && (
              <div className="skills-summary">
                <span className="badge badge-purple">{skills.length} skills ready</span>
                {selectedRole && (
                  <span className="badge badge-green">Job role selected ✓</span>
                )}
              </div>
            )}

            {/* Analyze button */}
            <button
              className="btn btn-primary btn-lg analyze-btn"
              onClick={handleAnalyze}
              disabled={loading || extracting || skills.length === 0 || !selectedRole}
            >
              {loading ? (
                <>
                  <span className="btn-spinner" />
                  Analyzing your skills…
                </>
              ) : (
                <>
                  <Zap size={17} />
                  Analyze My Skills
                  {skills.length > 0 && ` (${skills.length})`}
                </>
              )}
            </button>

            {/* Helper text when button is disabled */}
            {(skills.length === 0 || !selectedRole) && !loading && (
              <p className="analyze-hint">
                {skills.length === 0 && !selectedRole
                  ? '⬆ Add skills and select a job role to continue'
                  : skills.length === 0
                  ? '⬆ Add at least one skill to continue'
                  : '⬆ Select a job role to continue'}
              </p>
            )}

          </div>

          {/* ── RIGHT PANEL — live role preview ── */}
          <div className="analysis-right fade-in-delay-2">
            {selectedRole ? (
              <RolePreview roleId={selectedRole} userSkills={skills} />
            ) : (
              <div className="role-placeholder">
                <div className="placeholder-icon">
                  <Zap size={28} />
                </div>
                <p className="placeholder-text">
                  Select a job role to preview required skills and see your live match score
                </p>
              </div>
            )}
          </div>

        </div>
      </div>
    </div>
  );
}

// ── Live Role Preview Component ──
function RolePreview({ roleId, userSkills }) {
  const [role, setRole] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    setLoading(true);
    skillService.getJobRoleById(roleId)
      .then(r => setRole(r.data))
      .catch(() => toast.error('Failed to load role details'))
      .finally(() => setLoading(false));
  }, [roleId]);

  if (loading) {
    return (
      <div className="role-placeholder">
        <LoadingSpinner size="sm" text="Loading role details…" />
      </div>
    );
  }

  if (!role) return null;

  const userLower = userSkills.map(s => s.toLowerCase().trim());
  const required = role.requiredSkills || [];
  const preferred = role.preferredSkills || [];

  const matched = required.filter(s => userLower.includes(s.toLowerCase().trim()));
  const missing = required.filter(s => !userLower.includes(s.toLowerCase().trim()));
  const pct = required.length > 0
    ? Math.round((matched.length / required.length) * 100)
    : 0;

  const scoreColor = pct >= 70
    ? 'var(--green)'
    : pct >= 40
    ? 'var(--amber)'
    : 'var(--red)';

  return (
    <div className="role-preview card">

      {/* Header */}
      <div className="role-preview-header">
        <div>
          <h3 className="role-preview-title">{role.title}</h3>
          <div className="role-meta">
            {role.industry && (
              <span className="badge badge-blue">{role.industry}</span>
            )}
            {role.level && (
              <span className="badge badge-purple">{role.level}</span>
            )}
          </div>
        </div>
        <div className="preview-score">
          <span className="preview-pct" style={{ color: scoreColor }}>
            {pct}%
          </span>
          <span className="preview-pct-label">match</span>
        </div>
      </div>

      {/* Progress bar */}
      <div className="progress-bar" style={{ marginBottom: 20 }}>
        <div
          className="progress-fill"
          style={{
            width: `${pct}%`,
            background: `linear-gradient(90deg, ${scoreColor}, ${scoreColor}aa)`,
          }}
        />
      </div>

      {/* Stats row */}
      <div className="preview-stats-row">
        <div className="preview-stat">
          <span className="preview-stat-val" style={{ color: 'var(--green)' }}>
            {matched.length}
          </span>
          <span className="preview-stat-label">matched</span>
        </div>
        <div className="preview-stat">
          <span className="preview-stat-val" style={{ color: 'var(--red)' }}>
            {missing.length}
          </span>
          <span className="preview-stat-label">missing</span>
        </div>
        <div className="preview-stat">
          <span className="preview-stat-val">{required.length}</span>
          <span className="preview-stat-label">required total</span>
        </div>
      </div>

      <hr className="divider" />

      {/* Matched skills */}
      <div className="preview-section">
        <p className="preview-section-label">
          ✅ Skills You Have ({matched.length}/{required.length})
        </p>
        <div className="skills-chips">
          {matched.length > 0
            ? matched.map(s => <SkillCard key={s} skill={s} type="matched" />)
            : <p className="preview-none">None yet — add your skills on the left</p>
          }
        </div>
      </div>

      {/* Missing skills */}
      <div className="preview-section">
        <p className="preview-section-label">
          ❌ Skills to Learn ({missing.length})
        </p>
        <div className="skills-chips">
          {missing.length > 0
            ? missing.map(s => <SkillCard key={s} skill={s} type="missing" />)
            : (
              <p className="preview-none" style={{ color: 'var(--green)' }}>
                🎉 You have all required skills!
              </p>
            )
          }
        </div>
      </div>

      {/* Preferred skills */}
      {preferred.length > 0 && (
        <div className="preview-section">
          <p className="preview-section-label">
            ⭐ Preferred Skills ({preferred.length})
          </p>
          <div className="skills-chips">
            {preferred.map(s => (
              <SkillCard key={s} skill={s} type="neutral" />
            ))}
          </div>
        </div>
      )}

    </div>
  );
}