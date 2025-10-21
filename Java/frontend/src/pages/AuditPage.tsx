import React, { useEffect, useState } from 'react';
import axios from 'axios';
import { Box, Typography, TextField, CircularProgress, Table, TableBody, TableCell, TableContainer, TableHead, TableRow, Paper } from '@mui/material';

const API_BASE = 'http://localhost:8080/api/itemaudits';

const columns = [
  { field: 'cic', headerName: 'CIC' },
  { field: 'fieldName', headerName: 'Field' },
  { field: 'oldValue', headerName: 'Old Value' },
  { field: 'newValue', headerName: 'New Value' },
  { field: 'userId', headerName: 'User' },
  { field: 'timestamp', headerName: 'Timestamp' },
];

const AuditPage: React.FC = () => {
  const [audits, setAudits] = useState<any[]>([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);
  const [filter, setFilter] = useState('');

  const fetchAudits = async () => {
    setLoading(true);
    setError(null);
    try {
      const res = await axios.get(API_BASE);
      setAudits(res.data);
    } catch (err: any) {
      setError('Failed to fetch audit records');
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchAudits();
  }, []);

  const filtered = filter ? audits.filter(a => a.cic.includes(filter)) : audits;

  return (
    <Box>
      <Typography variant="h5" mb={2}>Audit Trail</Typography>
      <TextField label="Filter by CIC" value={filter} onChange={e => setFilter(e.target.value)} sx={{ mb: 2 }} />
      {loading ? <CircularProgress /> : error ? <Typography color="error">{error}</Typography> : (
        <TableContainer component={Paper} sx={{ maxHeight: 600, borderRadius: 4, boxShadow: '0 4px 24px 0 rgba(0,0,139,0.08)', background: '#fff', my: 3, p: 2 }}>
          <Table stickyHeader size="small">
            <TableHead>
              <TableRow>
                {columns.map((col) => (
                  <TableCell key={col.field} align="center" sx={{
                    backgroundColor: '#1a237e',
                    color: '#fff',
                    fontWeight: 700,
                    fontSize: '1.12rem',
                    borderBottom: '2px solid #e0e0e0',
                    padding: '14px 10px',
                    letterSpacing: 0.4,
                  }}>{col.headerName}</TableCell>
                ))}
              </TableRow>
            </TableHead>
            <TableBody>
              {filtered.map((a) => (
                <TableRow key={a.id || a._id} hover>
                  <TableCell>{a.cic}</TableCell>
                  <TableCell>{a.fieldName}</TableCell>
                  <TableCell>{a.oldValue}</TableCell>
                  <TableCell>{a.newValue}</TableCell>
                  <TableCell>{a.userId}</TableCell>
                  <TableCell>{new Date(a.timestamp).toLocaleString()}</TableCell>
                </TableRow>
              ))}
            </TableBody>
          </Table>
        </TableContainer>
      )}
    </Box>
  );
};

export default AuditPage; 