import { useEffect, useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '../hooks/useAuth';
import { skillService } from '../services/skillService';
import LoadingSpinner from '../components/LoadingSpinner';
import {
    BarChart3, Zap, Clock, Trophy, ArrowRight,
    TrendingUp, Target, BookOpen, Trash2
} from 'lucide-react';
import toast from 'react-hot-toast';
import './Dashboard.css';

export default function Dashboard() {
    const { user } = useAuth();
    const navigate = useNavigate();
    const [dashboard, setDashboard] = useState(null);
    const [history, setHistory] = useState([]);
    const [loading, setLoading] = useState(true);
    const [deletingId, setDeletingId] = useState(null);
    const [confirmId, setConfirmId] = useState(null);

    useEffect(() => {
        loadData();
    }, []);

    const loadData = async () => {
        setLoading(true);
        try {
            const [dashRes, histRes] = await Promise.all([
                skillService.getDashboard(),
                skillService.getHistory(),
            ]);
            setDashboard(dashRes.data);
            setHistory(histRes.data || []);
        } catch (e) {
            toast.error('Failed to load dashboard');
        } finally {
            setLoading(false);
        }
    };

    const handleDeleteClick = (id) => {
        setConfirmId(id);
    };

    const handleDeleteConfirm = async () => {
        const id = confirmId;
        setConfirmId(null);
        setDeletingId(id);
        try {
            await skillService.deleteReport(id);
            toast.success('Analysis deleted');
            // Refresh dashboard and history
            await loadData();
        } catch (err) {
            toast.error('Failed to delete analysis');
        } finally {
            setDeletingId(null);
        }
    };

    const handleDeleteCancel = () => {
        setConfirmId(null);
    };

    if (loading) {
        return (
            <div className="page-center">
                <LoadingSpinner size="lg" text="Loading your dashboard…" />
            </div>
        );
    }

    const hasData = dashboard?.totalAnalyses > 0;

    return (
        <div className="dashboard-page">
            <div className="container">

                {/* Confirm dialog */}
                {confirmId && (
                    <div className="confirm-overlay">
                        <div className="confirm-box">
                            <h3 className="confirm-title">Delete Analysis?</h3>
                            <p className="confirm-sub">
                                This will permanently delete this analysis report.
                                This action cannot be undone.
                            </p>
                            <div className="confirm-actions">
                                <button
                                    className="btn btn-danger"
                                    onClick={handleDeleteConfirm}
                                >
                                    <Trash2 size={15} /> Yes, Delete
                                </button>
                                <button
                                    className="btn btn-secondary"
                                    onClick={handleDeleteCancel}
                                >
                                    Cancel
                                </button>
                            </div>
                        </div>
                    </div>
                )}

                {/* Header */}
                <div className="dash-header fade-in">
                    <div>
                        <h1 className="dash-title">
                            Hey, {user?.fullName?.split(' ')[0] || user?.username} 👋
                        </h1>
                        <p className="dash-sub">Here's your career readiness overview</p>
                    </div>
                    <Link to="/analyze" className="btn btn-primary">
                        <Zap size={16} /> New Analysis
                    </Link>
                </div>

                {hasData ? (
                    <>
                        {/* Stats */}
                        <div className="stats-grid fade-in-delay-1">
                            <div className="stat-card">
                                <div className="stat-icon blue"><BarChart3 size={18} /></div>
                                <div className="stat-info">
                                    <p className="stat-value">{dashboard.totalAnalyses}</p>
                                    <p className="stat-label">Total Analyses</p>
                                </div>
                            </div>
                            <div className="stat-card">
                                <div className="stat-icon green"><Trophy size={18} /></div>
                                <div className="stat-info">
                                    <p className="stat-value">
                                        {dashboard.averageReadinessScore}
                                        <span>/100</span>
                                    </p>
                                    <p className="stat-label">Avg Readiness Score</p>
                                </div>
                            </div>
                            <div className="stat-card">
                                <div className="stat-icon purple"><TrendingUp size={18} /></div>
                                <div className="stat-info">
                                    <p className="stat-value">
                                        {dashboard.bestMatch?.matchPercentage?.toFixed(0)}%
                                    </p>
                                    <p className="stat-label">Best Match</p>
                                </div>
                            </div>
                            <div className="stat-card">
                                <div className="stat-icon amber"><Target size={18} /></div>
                                <div className="stat-info">
                                    <p className="stat-value">
                                        {dashboard.latestAnalysis?.matchPercentage?.toFixed(0)}%
                                    </p>
                                    <p className="stat-label">Latest Match</p>
                                </div>
                            </div>
                        </div>

                        {/* Latest analysis */}
                        {dashboard.latestAnalysis && (
                            <div className="latest-card card card-accent fade-in-delay-2">
                                <div className="latest-left">
                                    <span className="badge badge-purple">Latest</span>
                                    <h3 className="latest-role">
                                        {dashboard.latestAnalysis.jobRole}
                                    </h3>
                                    <p className="latest-date">
                                        <Clock size={13} />
                                        {new Date(dashboard.latestAnalysis.createdAt)
                                            .toLocaleDateString()}
                                    </p>
                                </div>
                                <div className="latest-right">
                                    <div className="score-ring">
                                        <svg viewBox="0 0 60 60" width="80" height="80">
                                            <circle cx="30" cy="30" r="24" fill="none"
                                                stroke="var(--bg-3)" strokeWidth="4" />
                                            <circle cx="30" cy="30" r="24" fill="none"
                                                stroke="var(--accent)" strokeWidth="4"
                                                strokeDasharray={`${(dashboard.latestAnalysis.readinessScore / 100) * 150.8} 150.8`}
                                                strokeLinecap="round"
                                                transform="rotate(-90 30 30)" />
                                        </svg>
                                        <span className="ring-label">
                                            {dashboard.latestAnalysis.readinessScore}
                                        </span>
                                    </div>
                                    <p className="ring-sub">Readiness Score</p>
                                </div>
                                <Link
                                    to={`/recommendations/${dashboard.latestAnalysis.id}`}
                                    className="btn btn-secondary latest-btn"
                                >
                                    View Report <ArrowRight size={15} />
                                </Link>
                            </div>
                        )}

                        {/* History */}
                        <div className="history-section fade-in-delay-3">
                            <h2 className="section-heading">
                                <Clock size={16} /> Analysis History
                            </h2>
                            <div className="history-list">
                                {history.map((item) => (
                                    <div key={item.id} className="history-row">
                                        <div className="history-info">
                                            <p className="history-role">{item.jobRoleTitle}</p>
                                            <p className="history-date">
                                                {new Date(item.createdAt).toLocaleDateString(
                                                    'en-US', {
                                                        month: 'short',
                                                        day: 'numeric',
                                                        year: 'numeric'
                                                    }
                                                )}
                                            </p>
                                        </div>
                                        <div className="history-stats">
                                            <div className="history-bar-wrap">
                                                <div className="progress-bar"
                                                    style={{ width: 120 }}>
                                                    <div className="progress-fill"
                                                        style={{ width: `${item.matchPercentage}%` }} />
                                                </div>
                                                <span className="history-pct">
                                                    {item.matchPercentage?.toFixed(0)}%
                                                </span>
                                            </div>
                                            <span className={`badge ${
                                                item.careerReadinessScore >= 70
                                                    ? 'badge-green'
                                                    : item.careerReadinessScore >= 40
                                                    ? 'badge-amber'
                                                    : 'badge-red'
                                            }`}>
                                                {item.careerReadinessScore}/100
                                            </span>
                                        </div>
                                        <div className="history-actions">
                                            <Link
                                                to={`/recommendations/${item.id}`}
                                                className="btn btn-ghost btn-sm"
                                            >
                                                Report <ArrowRight size={13} />
                                            </Link>
                                            <button
                                                className="btn btn-ghost btn-sm delete-btn"
                                                onClick={() => handleDeleteClick(item.id)}
                                                disabled={deletingId === item.id}
                                                title="Delete this analysis"
                                            >
                                                {deletingId === item.id
                                                    ? <span className="btn-spinner"
                                                        style={{ width: 13, height: 13 }} />
                                                    : <Trash2 size={14} />
                                                }
                                            </button>
                                        </div>
                                    </div>
                                ))}
                            </div>
                        </div>
                    </>
                ) : (
                    <div className="empty-state fade-in-delay-1">
                        <div className="empty-icon"><BookOpen size={32} /></div>
                        <h2 className="empty-title">No analyses yet</h2>
                        <p className="empty-sub">
                            Upload your resume or enter your skills to get
                            your first career readiness report.
                        </p>
                        <Link to="/analyze" className="btn btn-primary btn-lg">
                            <Zap size={17} /> Start My First Analysis
                        </Link>
                    </div>
                )}
            </div>
        </div>
    );
}