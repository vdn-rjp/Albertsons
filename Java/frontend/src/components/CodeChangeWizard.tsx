import React, { useState } from 'react';
import { Dialog, DialogTitle, DialogContent, DialogActions, Button, TextField, Box, Typography, CircularProgress } from '@mui/material';
import axios from 'axios';

interface CodeChangeWizardProps {
  open: boolean;
  onClose: () => void;
  onSuccess: () => void;
  apiBase: string;
}

const CodeChangeWizard: React.FC<CodeChangeWizardProps> = ({ open, onClose, onSuccess, apiBase }) => {
  const [step, setStep] = useState(1);
  const [currentCIC, setCurrentCIC] = useState('');
  const [item, setItem] = useState<any>(null);
  const [newCIC, setNewCIC] = useState('');
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const [success, setSuccess] = useState('');
  const [smicGroup, setSmicGroup] = useState('');
  const [smicCategory, setSmicCategory] = useState('');
  const [smicClazz, setSmicClazz] = useState('');
  const [smicSclass, setSmicSclass] = useState('');
  const [smicSsclass, setSmicSsclass] = useState('');

  const handleNext = async () => {
    setError('');
    if (step === 1) {
      setLoading(true);
      try {
        const res = await axios.get(`${apiBase}/${currentCIC}`);
        setItem(res.data);
        setSmicGroup(res.data.smicGroup || '');
        setSmicCategory(res.data.smicCategory || '');
        setSmicClazz(res.data.smicClazz || '');
        setSmicSclass(res.data.smicSclass || '');
        setSmicSsclass(res.data.smicSsclass || '');
        setStep(2);
      } catch (err: any) {
        setError(err?.response?.data || 'Item not found');
      } finally {
        setLoading(false);
      }
    } else if (step === 2) {
      setStep(3);
    } else if (step === 3) {
      if (!newCIC) {
        setError('Please enter a new CIC');
        return;
      }
      setStep(4);
    } else if (step === 4) {
      setLoading(true);
      try {
        await axios.post(`${apiBase}/${currentCIC}/change-code`, {
          newCic: newCIC,
          smicGroup,
          smicCategory,
          smicClazz,
          smicSclass,
          smicSsclass
        });
        setSuccess('Code change successful!');
        onSuccess();
      } catch (err: any) {
        const errMsg = err?.response?.data;
        if (typeof errMsg === 'string') setError(errMsg);
        else if (errMsg && errMsg.error) setError(errMsg.error);
        else setError(err.message || 'Code change failed');
      } finally {
        setLoading(false);
      }
    }
  };

  const handleBack = () => {
    setError('');
    if (step === 2) setStep(1);
    else if (step === 3) setStep(2);
    else if (step === 4) setStep(3);
  };

  const handleClose = () => {
    setStep(1);
    setCurrentCIC('');
    setItem(null);
    setNewCIC('');
    setError('');
    setSuccess('');
    onClose();
  };

  return (
    <Dialog open={open} onClose={handleClose} maxWidth="sm" fullWidth>
      <DialogTitle>Item Code Change (PF6)</DialogTitle>
      <DialogContent>
        {step === 1 && (
          <Box>
            <TextField label="Current CIC" value={currentCIC} onChange={e => setCurrentCIC(e.target.value)} fullWidth sx={{ mb: 2 }} />
            <Typography variant="body2" color="textSecondary">Enter the CIC of the item you want to change.</Typography>
          </Box>
        )}
        {step === 2 && item && (
          <Box>
            <Typography variant="subtitle1">Current Item Details</Typography>
            <pre style={{ background: '#f8f8f8', padding: 12, borderRadius: 4 }}>{JSON.stringify(item, null, 2)}</pre>
            <Typography variant="body2" color="textSecondary">Review the item details and proceed.</Typography>
          </Box>
        )}
        {step === 3 && (
          <Box>
            <TextField label="New CIC" value={newCIC} onChange={e => setNewCIC(e.target.value)} fullWidth sx={{ mb: 2 }} />
            <TextField label="SMIC Group" value={smicGroup} onChange={e => setSmicGroup(e.target.value)} fullWidth sx={{ mb: 2 }} />
            <TextField label="SMIC Category" value={smicCategory} onChange={e => setSmicCategory(e.target.value)} fullWidth sx={{ mb: 2 }} />
            <TextField label="SMIC Class" value={smicClazz} onChange={e => setSmicClazz(e.target.value)} fullWidth sx={{ mb: 2 }} />
            <TextField label="SMIC SClass" value={smicSclass} onChange={e => setSmicSclass(e.target.value)} fullWidth sx={{ mb: 2 }} />
            <TextField label="SMIC SSClass" value={smicSsclass} onChange={e => setSmicSsclass(e.target.value)} fullWidth sx={{ mb: 2 }} />
            <Typography variant="body2" color="textSecondary">Enter the new CIC and update SMIC fields if needed.</Typography>
          </Box>
        )}
        {step === 4 && (
          <Box>
            <Typography variant="subtitle1">Confirm Code Change</Typography>
            <Typography>Change CIC from <b>{currentCIC}</b> to <b>{newCIC}</b>?</Typography>
          </Box>
        )}
        {loading && <Box display="flex" justifyContent="center" my={2}><CircularProgress /></Box>}
        {error && <Typography color="error" sx={{ mt: 2 }}>{error}</Typography>}
        {success && <Typography color="success.main" sx={{ mt: 2 }}>{success}</Typography>}
      </DialogContent>
      <DialogActions>
        {step > 1 && step < 4 && <Button onClick={handleBack}>Back</Button>}
        <Button onClick={handleClose}>Cancel</Button>
        {step < 4 && <Button onClick={handleNext} disabled={loading} variant="contained">Next</Button>}
        {step === 4 && <Button onClick={handleNext} disabled={loading} variant="contained">Submit</Button>}
      </DialogActions>
    </Dialog>
  );
};

export default CodeChangeWizard; 