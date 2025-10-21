import React, { useState, useEffect } from 'react';
import { Dialog, DialogTitle, DialogContent, DialogActions, Button, TextField, Box, Typography, CircularProgress } from '@mui/material';
import axios from 'axios';

interface MergeWizardProps {
  open: boolean;
  onClose: () => void;
  onSuccess: () => void;
  apiBase: string;
  defaultSourceCIC?: string;
}

const MergeWizard: React.FC<MergeWizardProps> = ({ open, onClose, onSuccess, apiBase, defaultSourceCIC }) => {
  const [step, setStep] = useState(1);
  const [sourceCIC, setSourceCIC] = useState(defaultSourceCIC || '');
  const [sourceItem, setSourceItem] = useState<any>(null);
  const [targetCic, setTargetCic] = useState('');
  const [targetItem, setTargetItem] = useState<any>(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const [success, setSuccess] = useState('');

  useEffect(() => {
    if (open) {
      setStep(1);
      setSourceCIC(defaultSourceCIC || '');
      setSourceItem(null);
      setTargetCic('');
      setTargetItem(null);
      setError('');
      setSuccess('');
    }
  }, [open, defaultSourceCIC]);

  const handleNext = async () => {
    setError('');
    if (step === 1) {
      if (!sourceCIC) {
        setError('Please enter the source CIC');
        return;
      }
      setLoading(true);
      try {
        const res = await axios.get(`${apiBase}/${sourceCIC}`);
        setSourceItem(res.data);
        setStep(2);
      } catch (err: any) {
        setError(err?.response?.data || 'Source item not found');
      } finally {
        setLoading(false);
      }
    } else if (step === 2) {
      setStep(3);
    } else if (step === 3) {
      if (!targetCic) {
        setError('Please enter the target CIC');
        return;
      }
      setLoading(true);
      try {
        const res = await axios.get(`${apiBase}/${targetCic}`);
        setTargetItem(res.data);
        setStep(4);
      } catch (err: any) {
        setError(err?.response?.data || 'Target item not found');
      } finally {
        setLoading(false);
      }
    } else if (step === 4) {
      setStep(5);
    } else if (step === 5) {
      setLoading(true);
      try {
        await axios.post(`${apiBase}/${sourceCIC}/merge`, { targetCic });
        setSuccess('Merge successful!');
        onSuccess();
      } catch (err: any) {
        const errMsg = err?.response?.data;
        if (typeof errMsg === 'string') setError(errMsg);
        else if (errMsg && errMsg.error) setError(errMsg.error);
        else setError(err.message || 'Merge failed');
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
    else if (step === 5) setStep(4);
  };

  const handleClose = () => {
    setStep(1);
    setSourceCIC(defaultSourceCIC || '');
    setSourceItem(null);
    setTargetCic('');
    setTargetItem(null);
    setError('');
    setSuccess('');
    onClose();
  };

  return (
    <Dialog open={open} onClose={handleClose} maxWidth="sm" fullWidth>
      <DialogTitle>Item Merge (PF7)</DialogTitle>
      <DialogContent>
        {step === 1 && (
          <Box>
            <TextField label="Source CIC" value={sourceCIC} onChange={e => setSourceCIC(e.target.value)} fullWidth sx={{ mb: 2 }} />
            <Typography variant="body2" color="textSecondary">Enter the CIC of the item you want to merge from.</Typography>
          </Box>
        )}
        {step === 2 && sourceItem && (
          <Box>
            <Typography variant="subtitle1">Source Item Details</Typography>
            <pre style={{ background: '#f8f8f8', padding: 12, borderRadius: 4 }}>{JSON.stringify(sourceItem, null, 2)}</pre>
            <Typography variant="body2" color="textSecondary">Review the source item details and proceed.</Typography>
          </Box>
        )}
        {step === 3 && (
          <Box>
            <TextField label="Target CIC" value={targetCic} onChange={e => setTargetCic(e.target.value)} fullWidth sx={{ mb: 2 }} />
            <Typography variant="body2" color="textSecondary">Enter the CIC of the item you want to merge into.</Typography>
          </Box>
        )}
        {step === 4 && targetItem && (
          <Box>
            <Typography variant="subtitle1">Target Item Details</Typography>
            <pre style={{ background: '#f8f8f8', padding: 12, borderRadius: 4 }}>{JSON.stringify(targetItem, null, 2)}</pre>
            <Typography variant="body2" color="textSecondary">Review the target item details and proceed.</Typography>
          </Box>
        )}
        {step === 5 && (
          <Box>
            <Typography variant="subtitle1">Confirm Merge</Typography>
            <Typography>Merge <b>{sourceCIC}</b> into <b>{targetCic}</b>?</Typography>
          </Box>
        )}
        {loading && <Box display="flex" justifyContent="center" my={2}><CircularProgress /></Box>}
        {error && <Typography color="error" sx={{ mt: 2 }}>{error}</Typography>}
        {success && <Typography color="success.main" sx={{ mt: 2 }}>{success}</Typography>}
      </DialogContent>
      <DialogActions>
        {step > 1 && step < 5 && <Button onClick={handleBack}>Back</Button>}
        <Button onClick={handleClose}>Cancel</Button>
        {step < 5 && <Button onClick={handleNext} disabled={loading} variant="contained">Next</Button>}
        {step === 5 && <Button onClick={handleNext} disabled={loading} variant="contained">Submit</Button>}
      </DialogActions>
    </Dialog>
  );
};

export default MergeWizard; 