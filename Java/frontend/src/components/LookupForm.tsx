import React, { useState, useEffect } from 'react';
import { Dialog, DialogTitle, DialogContent, DialogActions, TextField, Button, Box } from '@mui/material';
import { LookupRow } from './LookupTable';

interface LookupFormProps {
  open: boolean;
  row?: LookupRow;
  onSave: (row: LookupRow) => void;
  onCancel: () => void;
  codeLabel?: string;
  descriptionLabel?: string;
}

const LookupForm: React.FC<LookupFormProps> = ({ open, row, onSave, onCancel, codeLabel = 'Code', descriptionLabel = 'Description' }) => {
  const [form, setForm] = useState<LookupRow>(row || { code: '', description: '' });
  const [errors, setErrors] = useState<{ [key: string]: string }>({});

  useEffect(() => {
    setForm(row || { code: '', description: '' });
  }, [row, open]);

  const handleChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const validate = () => {
    const newErrors: { [key: string]: string } = {};
    if (!form.code) newErrors.code = `${codeLabel} is required`;
    if (!form.description) newErrors.description = `${descriptionLabel} is required`;
    setErrors(newErrors);
    return Object.keys(newErrors).length === 0;
  };

  const handleSubmit = () => {
    if (validate()) {
      onSave(form);
    }
  };

  return (
    <Dialog open={open} onClose={onCancel} maxWidth="xs" fullWidth>
      <DialogTitle>{row ? 'Edit' : 'Add'} {codeLabel}</DialogTitle>
      <DialogContent>
        <Box display="flex" flexDirection="column" gap={2} mt={1}>
          <TextField label={codeLabel} name="code" value={form.code} onChange={handleChange} error={!!errors.code} helperText={errors.code} fullWidth disabled={!!row} />
          <TextField label={descriptionLabel} name="description" value={form.description} onChange={handleChange} error={!!errors.description} helperText={errors.description} fullWidth />
        </Box>
      </DialogContent>
      <DialogActions>
        <Button onClick={onCancel}>Cancel</Button>
        <Button onClick={handleSubmit} variant="contained">Save</Button>
      </DialogActions>
    </Dialog>
  );
};

export default LookupForm; 