import api from './api';

export const skillService = {
  getAllJobRoles: () => api.get('/job-roles'),
  getJobRoleById: (id) => api.get(`/job-roles/${id}`),
  getSkillsGrouped: () => api.get('/skills/grouped'),
  searchSkills: (query) => api.get(`/skills/search?query=${query}`),
  getReport: (analysisId) => api.get(`/recommendations/report/${analysisId}`),
  getHistory: () => api.get('/recommendations/history'),
  getDashboard: () => api.get('/recommendations/dashboard'),
// For delete
  deleteReport: (analysisId) => api.delete(`/recommendations/report/${analysisId}`),
};
