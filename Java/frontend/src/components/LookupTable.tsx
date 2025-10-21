import React from 'react';
import {
  Table, TableBody, TableCell, TableContainer, TableHead, TableRow, Paper, Button
} from '@mui/material';

export interface LookupRow {
  code: string;
  description: string;
  [key: string]: any;
}

interface LookupTableProps {
  rows: LookupRow[];
  columns: { field: string; headerName: string; width?: number }[];
  onEdit: (row: LookupRow) => void;
  onDelete: (code: string) => void;
}

const headerStyle = {
  backgroundColor: '#00008B',
  color: '#fff',
  fontWeight: 700,
  fontSize: '0.95rem',
  border: 0,
  padding: '10px 8px',
};

const cellStyle = {
  fontSize: '0.93rem',
  border: 0,
  padding: '10px 8px',
  background: 'inherit',
};

const LookupTable: React.FC<LookupTableProps> = ({ rows, columns, onEdit, onDelete }) => (
  <TableContainer component={Paper} elevation={3} sx={{ width: '100%', overflowX: 'auto', borderRadius: 4, boxShadow: '0 4px 24px 0 rgba(0,0,139,0.08)', background: '#fff', my: 3, p: 2 }}>
    <Table stickyHeader size="small" sx={{ minWidth: 500, borderCollapse: 'separate', borderSpacing: 0 }}>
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
          <TableCell align="center" sx={{ backgroundColor: '#1a237e', color: '#fff', fontWeight: 700, fontSize: '1.12rem', borderBottom: '2px solid #e0e0e0', padding: '14px 10px', letterSpacing: 0.4 }}>Actions</TableCell>
        </TableRow>
      </TableHead>
      <TableBody>
        {rows.length === 0 ? (
          <TableRow>
            <TableCell colSpan={columns.length + 1} align="center" sx={{ color: '#888', fontStyle: 'italic', background: '#f8f8fc', borderRadius: 2 }}>
              No records found.
            </TableCell>
          </TableRow>
        ) : (
          rows.map((row, idx) => (
            <TableRow
              key={row.code}
              hover
              sx={{
                backgroundColor: idx % 2 === 0 ? '#f8fafd' : '#fff',
                transition: 'background 0.2s',
                '&:hover': { backgroundColor: '#e3eaff' },
                borderRadius: 2,
              }}
            >
              {columns.map((col) => (
                <TableCell key={col.field} sx={{ fontSize: '0.97rem', border: 0, padding: '13px 10px', color: '#222' }} align="center">{row[col.field]}</TableCell>
              ))}
              <TableCell sx={{ border: 0, minWidth: 120, background: 'inherit' }} align="center">
                <Button onClick={() => onEdit(row)} size="small" variant="contained" sx={{
                  minWidth: 60,
                  borderRadius: 999,
                  boxShadow: '0 2px 8px 0 rgba(0,0,139,0.10)',
                  fontWeight: 600,
                  px: 2.5,
                  py: 1,
                  background: '#00008B',
                  color: '#fff',
                  mr: 1,
                  '&:hover': { background: '#1a1a9e', color: '#fff' },
                }}>Edit</Button>
                <Button onClick={() => onDelete(row.code)} size="small" variant="outlined" color="error" sx={{
                  minWidth: 60,
                  borderRadius: 999,
                  fontWeight: 600,
                  px: 2.5,
                  py: 1,
                  boxShadow: '0 2px 8px 0 rgba(255,0,0,0.08)',
                  borderColor: '#ff6b35',
                  color: '#ff6b35',
                  '&:hover': { background: '#ffede5', borderColor: '#ff6b35', color: '#e55a2b' },
                }}>Delete</Button>
              </TableCell>
            </TableRow>
          ))
        )}
      </TableBody>
    </Table>
  </TableContainer>
);

export default LookupTable; 