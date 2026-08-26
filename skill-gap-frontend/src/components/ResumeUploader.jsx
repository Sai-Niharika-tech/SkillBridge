import { useCallback, useState } from 'react';
import { useDropzone } from 'react-dropzone';
import { Upload, FileText, X, CheckCircle } from 'lucide-react';
import './ResumeUploader.css';

export default function ResumeUploader({ onFileSelect, onClear }) {
  const [file, setFile] = useState(null);

  const onDrop = useCallback((accepted) => {
    if (accepted.length > 0) {
      setFile(accepted[0]);
      onFileSelect(accepted[0]);
    }
  }, [onFileSelect]);

  const { getRootProps, getInputProps, isDragActive } = useDropzone({
    onDrop,
    accept: { 'application/pdf': ['.pdf'] },
    maxFiles: 1,
    maxSize: 10 * 1024 * 1024,
  });

  const clearFile = (e) => {
    e.stopPropagation();
    setFile(null);
    onClear?.();
  };

  return (
    <div className={`dropzone ${isDragActive ? 'drag-active' : ''} ${file ? 'has-file' : ''}`}
      {...getRootProps()}>
      <input {...getInputProps()} />

      {file ? (
        <div className="dropzone-file">
          <div className="file-icon">
            <FileText size={24} />
          </div>
          <div className="file-info">
            <p className="file-name">{file.name}</p>
            <p className="file-size">{(file.size / 1024).toFixed(1)} KB — PDF</p>
          </div>
          <div className="file-status">
            <CheckCircle size={18} className="check-icon" />
          </div>
          <button className="file-clear" onClick={clearFile} aria-label="Remove file">
            <X size={14} />
          </button>
        </div>
      ) : (
        <div className="dropzone-empty">
          <div className="upload-icon-wrap">
            <Upload size={22} />
          </div>
          <p className="dropzone-title">
            {isDragActive ? 'Drop your resume here' : 'Upload Resume PDF'}
          </p>
          <p className="dropzone-hint">Drag & drop or click to browse — PDF up to 10MB</p>
        </div>
      )}
    </div>
  );
}
