import React, { useEffect, useState } from 'react';
import axios from 'axios';
import LookupTable, { LookupRow } from '../components/LookupTable';
import LookupForm from '../components/LookupForm';
import { Box, Button, Typography } from '@mui/material';

const API_URL = 'http://localhost:8080/api/seasonaltypes';

const columns = [
  { field: 'code', headerName: 'Seasonal Type Code' },
  { field: 'description', headerName: 'Description' },
];

const SeasonalTypesPage: React.FC = () => {
  const [rows, setRows] = useState<LookupRow[]>([]);
  const [loading, setLoading] = useState(false);
  const [formOpen, setFormOpen] = useState(false);
  const [editingRow, setEditingRow] = useState<LookupRow | undefined>(undefined);

  const fetchRows = async () => {
    setLoading(true);
    try {
      const res = await axios.get(API_URL);
      setRows(res.data.map((s: any) => ({ code: s.code, description: s.description })));
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => { fetchRows(); }, []);

  const handleEdit = (row: LookupRow) => {
    setEditingRow(row);
    setFormOpen(true);
  };
  const handleDelete = async (code: string) => {
    await axios.delete(`${API_URL}/${code}`);
    fetchRows();
  };
  const handleSave = async (row: LookupRow) => {
    if (editingRow) {
      await axios.put(`${API_URL}/${row.code}`, { code: row.code, description: row.description });
    } else {
      await axios.post(API_URL, { code: row.code, description: row.description });
    }
    setFormOpen(false);
    setEditingRow(undefined);
    fetchRows();
  };

  return (
    <Box>
      <Box display="flex" alignItems="center" justifyContent="space-between" mb={2}>
        <Typography variant="h5">Seasonal Types</Typography>
        <Button variant="contained" onClick={() => { setEditingRow(undefined); setFormOpen(true); }}>Add Seasonal Type</Button>
      </Box>
      <LookupTable rows={rows} columns={columns} onEdit={handleEdit} onDelete={handleDelete} />
      <LookupForm open={formOpen} row={editingRow} onSave={handleSave} onCancel={() => setFormOpen(false)} codeLabel="Seasonal Type Code" descriptionLabel="Description" />
    </Box>
  );
};

export default SeasonalTypesPage; 