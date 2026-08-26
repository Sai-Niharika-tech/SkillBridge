import api from './api';

export const resumeService = {
  uploadResume: (file) => {
    const form = new FormData();
    form.append('file', file);
    return api.post('/resume/upload', form, {
      headers: { 'Content-Type': 'multipart/form-data' },
    });
  },

  analyzeManual: (skills, jobRoleId) =>
    api.post('/resume/analyze-manual', { manualSkills: skills, jobRoleId }),

  analyzeWithSkills: (skills, jobRoleId) =>
    api.post('/resume/analyze', { skills, jobRoleId }),

  uploadAndAnalyze: (file, jobRoleId) => {
    const form = new FormData();
    form.append('file', file);
    return api.post(`/resume/upload-and-analyze?jobRoleId=${jobRoleId}`, form, {
      headers: { 'Content-Type': 'multipart/form-data' },
    });
  },
};
