import React, { useEffect, useState } from 'react';
import axios from 'axios';
import { Box, Button, Typography, CircularProgress, TextField, Dialog, DialogTitle, DialogContent, DialogActions, Stepper, Step, StepLabel, Tabs, Tab } from '@mui/material';
import ItemTable, { Item } from '../components/ItemTable';
import ItemForm from '../components/ItemForm';
import { useSnackbar } from '../components/SnackbarProvider';
import CodeChangeWizard from '../components/CodeChangeWizard';
import MergeWizard from '../components/MergeWizard';
import { useNavigate } from 'react-router-dom';

const API_BASE = 'http://localhost:8080/api/items';
const LOOKUP_ENDPOINTS = {
  brands: '/api/brands',
  itemTypes: '/api/itemtypes',
  vendors: '/api/vendors',
  taxCodes: '/api/taxcodes',
  uoms: '/api/uoms',
  cools: '/api/cools',
  crcs: '/api/crcs',
  commonCodes: '/api/commoncodes',
  smics: '/api/smics',
  transferChargeCodes: '/api/transferchargecodes',
  tariffCodes: '/api/tariffcodes',
  packagingTypes: '/api/packagingtypes',
  ethnicTypes: '/api/ethnictypes',
  seasonalTypes: '/api/seasonaltypes',
  commonCostCodes: '/api/commoncostcodes',
};

const ItemsPage: React.FC = () => {
  const [items, setItems] = useState<Item[]>([]);
  const [loading, setLoading] = useState(false);
  const [formOpen, setFormOpen] = useState(false);
  const [editingItem, setEditingItem] = useState<Item | undefined>(undefined);
  const [lookups, setLookups] = useState<any>({});
  const [lookupsLoading, setLookupsLoading] = useState(true);
  const { showMessage } = useSnackbar();
  const [codeChangeOpen, setCodeChangeOpen] = useState(false);
  const [mergeOpen, setMergeOpen] = useState(false);
  const [workflowCIC, setWorkflowCIC] = useState('');
  const [workflowTarget, setWorkflowTarget] = useState('');
  const [workflowLoading, setWorkflowLoading] = useState(false);
  const [selectedItem, setSelectedItem] = useState<Item | undefined>(undefined);
  const [pfKeyDialog, setPfKeyDialog] = useState<{ open: boolean, key: string, desc: string } | null>(null);
  const navigate = useNavigate();
  const [cscModalOpen, setCscModalOpen] = useState(false);
  const [lacModalOpen, setLacModalOpen] = useState(false);
  const [lacUpc, setLacUpc] = useState('');
  const [lacDesc, setLacDesc] = useState('');
  const [lacLoading, setLacLoading] = useState(false);
  const [lacStep, setLacStep] = useState(0);
  const [rippleDialogOpen, setRippleDialogOpen] = useState(false);
  const [rippleTab, setRippleTab] = useState(0);
  const [pendingAd, setPendingAd] = useState<any[]>([]);
  const [pendingPrice, setPendingPrice] = useState<any[]>([]);
  const [usItemChange, setUsItemChange] = useState<any[]>([]);
  const [scopChange, setScopChange] = useState<any[]>([]);
  const [rippleLoading, setRippleLoading] = useState(false);

  const pfKeyDescriptions: Record<string, string> = {
    CLEAR: 'End CICS Session',
    ENTER: 'Process input',
    PF2: 'Nutritional F/M (MEC280)',
    PF3: 'Exit / Return',
    PF4: 'Display Dst Cntrs/ROGs (MEC055)',
    PF5: 'Display Distribution Centers (MEC035)',
    PF8: 'Jurisdictional F/M (MECXXX)',
    PF9: 'Setup Distribution Centers (MEC140)',
    PF10: 'Dst Cntr Info (MEC040)',
    PF11: 'Retail Info (MEC060)',
    PF13: 'Independent Info (MEC050)',
    PF14: 'Environmental F/M (MEC281)',
    PF15: 'Main Menu',
    PF16: 'Common Codes F/M (MEC220)',
    PF17: 'Multiple UPCs (MEC070)',
    PF18: 'Display Group Items (MEC100)',
    PF19: 'CSC Assignment/Lookup (MEC032/034)',
    PF20: 'Brand/Item Type Search (SMC020/030)',
    PF21: 'Assign Display LAC',
    PF22: 'COOP Rate Maintenance (WMC400)',
  };

  const pfKeyApiMap: Record<string, string> = {
    CLEAR: '/clear-session',
    ENTER: '/enter-process-input',
    PF2: '/pf2-nutritional-info',
    PF3: '/pf3-exit-return',
    PF4: '/pf4-display-dst-cntrs',
    PF5: '/pf5-display-dc',
    PF8: '/pf8-jurisdictional-fm',
    PF9: '/pf9-setup-dc',
    PF10: '/pf10-dst-cntr-info',
    PF11: '/pf11-retail-info',
    PF13: '/pf13-independent-info',
    PF14: '/pf14-environmental-fm',
    PF15: 'pf15-main-menu',
    PF16: '/pf16-common-codes-fm',
    PF17: '/pf17-multiple-upcs',
    PF18: '/pf18-display-group-items',
    PF19: '/pf19-csc-assignment',
    PF20: '/pf20-brand-item-type-search',
    PF21: '/pf21-assign-display-lac',
    PF22: '/pf22-coop-rate-maintenance',
  };

  async function handlePFKey(key: string) {
    // Navigation PF keys
    if (key === 'PF16') { navigate('/lookups/common-codes'); return; }
    if (key === 'PF20') { navigate('/lookups/brands'); return; }
    if (key === 'PF3' || key === 'PF15') { navigate('/'); return; }
    if (key === 'PF4' || key === 'PF5' || key === 'PF9') { navigate('/lookups/distribution-centers'); return; }
    if (key === 'PF8') { navigate('/lookups/jurisdictional'); return; }
    if (key === 'PF10') { navigate('/lookups/distribution-center-info'); return; }
    if (key === 'PF11') { navigate('/lookups/retail-info'); return; }
    if (key === 'PF13') { navigate('/lookups/independent-info'); return; }
    if (key === 'PF14') { navigate('/lookups/environmental-info'); return; }
    if (key === 'PF17') { navigate('/lookups/multiple-upcs'); return; }
    if (key === 'PF18') { navigate('/lookups/group-items'); return; }
    if (key === 'PF22') { navigate('/lookups/coop-rate-maintenance'); return; }
    // Modal PF keys
    if (key === 'PF19') { setCscModalOpen(true); return; }
    if (key === 'PF21') {
      setLacUpc('');
      setLacDesc('');
      setLacStep(0);
      setLacModalOpen(true);
      return;
    }
    // Session/exit keys
    if (key === 'CLEAR') { setPfKeyDialog({ open: true, key, desc: 'Session end (logout) not implemented.' }); return; }
    // Default: backend call or dialog
    const endpoint = pfKeyApiMap[key];
    if (endpoint) {
      try {
        const res = await axios.post(`${API_BASE}${endpoint}`);
        setPfKeyDialog({ open: true, key, desc: res.data });
      } catch (err: any) {
        const msg = err?.response?.data || err.message || 'Error calling backend.';
        setPfKeyDialog({ open: true, key, desc: msg });
      }
    } else {
      setPfKeyDialog({ open: true, key, desc: pfKeyDescriptions[key] || '' });
    }
  }

  const fetchItems = async () => {
    setLoading(true);
    try {
      const res = await axios.get(API_BASE);
      setItems(res.data);
    } catch (err) {
      // TODO: handle error
    } finally {
      setLoading(false);
    }
  };

  const fetchLookups = async () => {
    setLookupsLoading(true);
    try {
      const results = await Promise.all(
        Object.entries(LOOKUP_ENDPOINTS).map(async ([key, url]) => {
          const res = await axios.get('http://localhost:8080' + url);
          return [key, res.data];
        })
      );
      // Fetch vendor order codes for dropdown
      const vendorOrderCodesRes = await axios.get('http://localhost:8080/api/items/vendorordercodes');
      const lookupsObj = Object.fromEntries(results);
      lookupsObj.vendorOrderCodes = vendorOrderCodesRes.data;
      setLookups(lookupsObj);
    } catch (err) {
      // TODO: handle error
    } finally {
      setLookupsLoading(false);
    }
  };

  const fetchRipples = async (cic: string) => {
    setRippleLoading(true);
    try {
      const [ad, price, uschg, scopchg] = await Promise.all([
        axios.get(`/api/pendingad/cic/${cic}`).then(r => r.data),
        axios.get(`/api/pendingprice/cic/${cic}`).then(r => r.data),
        axios.get(`/api/usitemchange/cic/${cic}`).then(r => r.data),
        axios.get(`/api/scopchange/cic/${cic}`).then(r => r.data),
      ]);
      setPendingAd(ad);
      setPendingPrice(price);
      setUsItemChange(uschg);
      setScopChange(scopchg);
    } catch (e) {
      setPendingAd([]); setPendingPrice([]); setUsItemChange([]); setScopChange([]);
    } finally {
      setRippleLoading(false);
    }
  };

  const handleViewRipples = async () => {
    if (!selectedItem || !selectedItem.cic) return;
    await fetchRipples(selectedItem.cic as string);
    setRippleTab(0);
    setRippleDialogOpen(true);
  };

  useEffect(() => {
    fetchItems();
    fetchLookups();
  }, []);

  const handleAdd = () => {
    setEditingItem(undefined);
    setFormOpen(true);
  };

  const handleEdit = (item: Item) => {
    setEditingItem(item);
    setSelectedItem(item);
    setFormOpen(true);
  };

  const handleDelete = async (cic: string) => {
    if (!window.confirm('Delete this item?')) return;
    try {
      await axios.delete(`${API_BASE}/${cic}`);
      fetchItems();
    } catch (err) {
      // TODO: handle error
    }
  };

  const handleSave = async (item: Item) => {
    try {
      if (editingItem) {
        await axios.put(`${API_BASE}/${item.cic}`, item);
      } else {
        const { cic, ...itemWithoutCic } = item;
        await axios.post(API_BASE, itemWithoutCic);
      }
      setFormOpen(false);
      fetchItems();
    } catch (err: any) {
      const msg = err?.response?.data || err.message || 'Save failed';
      showMessage(msg, 'error');
    }
  };

  const handleCodeChange = async () => {
    setWorkflowLoading(true);
    try {
      await axios.post(`${API_BASE}/${workflowCIC}/change-code`, {
        newCic: workflowTarget,
        smicGroup: selectedItem?.smicGroup,
        smicCategory: selectedItem?.smicCategory,
        smicClazz: selectedItem?.smicClazz,
        smicSclass: selectedItem?.smicSclass,
        smicSsclass: selectedItem?.smicSsclass
      });
      showMessage('Code change successful', 'success');
      setCodeChangeOpen(false);
      fetchItems();
    } catch (err: any) {
      console.error('PF6 error:', err);
      const msg = err?.response?.data || err.message || 'Code change failed';
      showMessage(msg, 'error');
    } finally {
      setWorkflowLoading(false);
    }
  };

  const handleMergeOpen = (item?: Item) => {
    setSelectedItem(item);
    setMergeOpen(true);
  };

  const handleLacAssign = async () => {
    if (!selectedItem || !selectedItem.displayItem) {
      setPfKeyDialog({ open: true, key: 'PF21', desc: 'You must select a displayer item to assign a LAC.' });
      setLacModalOpen(false);
      return;
    }
    setLacLoading(true);
    try {
      const res = await axios.post(`${API_BASE}/pf21-assign-display-lac`, {
        cic: selectedItem.cic,
        upc: lacUpc,
        description: lacDesc
      });
      setPfKeyDialog({ open: true, key: 'PF21', desc: 'LAC UPC assigned successfully.' });
      setLacModalOpen(false);
      fetchItems();
    } catch (err: any) {
      const msg = err?.response?.data || err.message || 'Failed to assign LAC UPC.';
      setPfKeyDialog({ open: true, key: 'PF21', desc: msg });
    } finally {
      setLacLoading(false);
    }
  };

  const handleLacNext = () => setLacStep(lacStep + 1);
  const handleLacBack = () => setLacStep(lacStep - 1);
  const handleLacReset = () => { setLacStep(0); setLacModalOpen(false); };

  if (lookupsLoading) {
    return <Box display="flex" justifyContent="center" alignItems="center" minHeight="300px"><CircularProgress /></Box>;
  }

  return (
    <Box>
      <Box display="flex" alignItems="center" justifyContent="space-between" mb={2}>
        <Typography variant="h5">Items</Typography>
        <Box>
          <Button variant="contained" onClick={handleAdd} sx={{ mr: 1 }}>Add Item</Button>
        </Box>
      </Box>
      <Box mb={2}>
        <Box display="flex" flexWrap="wrap" gap={1}>
          <Button variant="outlined" onClick={() => handlePFKey('CLEAR')}>CLEAR</Button>
          <Button variant="outlined" onClick={() => handlePFKey('PF2')}>PF2 Nutritional F/M</Button>
          <Button variant="outlined" onClick={() => handlePFKey('PF3')}>PF3 Exit / Return</Button>
          <Button variant="outlined" onClick={() => handlePFKey('PF4')}>PF4 Display Dst Cntrs/ROGs</Button>
          <Button variant="outlined" onClick={() => handlePFKey('PF5')}>PF5 Display Distribution Centers</Button>
          <Button variant="outlined" onClick={() => setCodeChangeOpen(true)}>PF6 Code Change</Button>
          <Button variant="outlined" onClick={() => handleMergeOpen()}>PF7 Merge</Button>
          <Button variant="outlined" onClick={() => handlePFKey('PF8')}>PF8 Jurisdictional F/M</Button>
          <Button variant="outlined" onClick={() => handlePFKey('PF9')}>PF9 Setup Distribution Centers</Button>
          <Button variant="outlined" onClick={() => handlePFKey('PF10')}>PF10 Dst Cntr Info</Button>
          <Button variant="outlined" onClick={() => handlePFKey('PF11')}>PF11 Retail Info</Button>
          <Button variant="outlined" onClick={() => handlePFKey('PF13')}>PF13 Independent Info</Button>
          <Button variant="outlined" onClick={() => handlePFKey('PF14')}>PF14 Environmental F/M</Button>
          <Button variant="outlined" onClick={() => handlePFKey('PF15')}>PF15 Main Menu</Button>
          <Button variant="outlined" onClick={() => handlePFKey('PF16')}>PF16 Common Codes F/M</Button>
          <Button variant="outlined" onClick={() => handlePFKey('PF17')}>PF17 Multiple UPCs</Button>
          <Button variant="outlined" onClick={() => handlePFKey('PF18')}>PF18 Display Group Items</Button>
          <Button variant="outlined" onClick={() => handlePFKey('PF19')}>PF19 CSC Assignment/Lookup</Button>
          <Button variant="outlined" onClick={() => handlePFKey('PF20')}>PF20 Brand/Item Type Search</Button>
          <Button variant="outlined" onClick={() => handlePFKey('PF21')}>PF21 Assign Display LAC</Button>
          <Button variant="outlined" onClick={() => handlePFKey('PF22')}>PF22 COOP Rate Maintenance</Button>
          <Button variant="outlined" onClick={handleViewRipples} disabled={!selectedItem}>View Ripples</Button>
        </Box>
      </Box>
      <ItemTable
        items={items}
        onEdit={handleEdit}
        onDelete={handleDelete}
        lookups={lookups}
        selectedItem={selectedItem}
        onSelect={setSelectedItem}
      />
      <ItemForm
        open={formOpen}
        item={editingItem}
        onSave={handleSave}
        onCancel={() => setFormOpen(false)}
        lookups={lookups}
      />
      <CodeChangeWizard
        open={codeChangeOpen}
        onClose={() => setCodeChangeOpen(false)}
        onSuccess={fetchItems}
        apiBase={API_BASE}
      />
      <MergeWizard
        open={mergeOpen}
        onClose={() => setMergeOpen(false)}
        onSuccess={fetchItems}
        apiBase={API_BASE}
        defaultSourceCIC={selectedItem?.cic}
      />
      <Dialog open={!!pfKeyDialog?.open} onClose={() => setPfKeyDialog(null)}>
        <DialogTitle>{pfKeyDialog?.key ? `PF Key ${pfKeyDialog.key}` : 'PF Key'}</DialogTitle>
        <DialogContent>
          <Typography>
            {pfKeyDialog?.desc
              ? pfKeyDialog.desc
              : 'This function is not yet implemented.'}
          </Typography>
        </DialogContent>
        <DialogActions>
          <Button onClick={() => setPfKeyDialog(null)}>Close</Button>
        </DialogActions>
      </Dialog>
      <Dialog open={cscModalOpen} onClose={() => setCscModalOpen(false)}>
        <DialogTitle>CSC Assignment/Lookup (PF19)</DialogTitle>
        <DialogContent>
          <Typography>
            This would take you to <b>MEC032</b> (Assignment) or <b>MEC034</b> (Lookup) - CSC Assignment/Lookup (PF19).<br/>
            <span style={{ color: '#666' }}>Assign or look up Case Stack Codes (CSC) for the item.</span>
          </Typography>
        </DialogContent>
        <DialogActions>
          <Button onClick={() => setCscModalOpen(false)}>Close</Button>
        </DialogActions>
      </Dialog>
      <Dialog open={lacModalOpen} onClose={handleLacReset} maxWidth="sm" fullWidth>
        <DialogTitle>Assign Display LAC (PF21)</DialogTitle>
        <DialogContent>
          <Stepper activeStep={lacStep} alternativeLabel sx={{ mb: 2 }}>
            <Step><StepLabel>Select Item</StepLabel></Step>
            <Step><StepLabel>Enter LAC UPC</StepLabel></Step>
            <Step><StepLabel>Review & Confirm</StepLabel></Step>
          </Stepper>
          {lacStep === 0 && (
            <Box>
              <Typography gutterBottom>
                Selected Item CIC: <b>{selectedItem?.cic || 'None selected'}</b><br/>
                Display Item: <b>{selectedItem?.displayItem ? 'Yes' : 'No'}</b>
              </Typography>
              {!selectedItem ? (
                <Typography color="error">Please select a displayer item from the table before proceeding.</Typography>
              ) : !selectedItem.displayItem ? (
                <Typography color="error">The selected item is not a displayer item. Please select a displayer item.</Typography>
              ) : (
                <Typography color="success.main">Ready to assign LAC UPC to this displayer item.</Typography>
              )}
            </Box>
          )}
          {lacStep === 1 && (
            <Box>
              <TextField
                label="LAC UPC"
                value={lacUpc}
                onChange={e => setLacUpc(e.target.value)}
                fullWidth
                margin="normal"
                autoFocus
              />
              <TextField
                label="Description"
                value={lacDesc}
                onChange={e => setLacDesc(e.target.value)}
                fullWidth
                margin="normal"
              />
            </Box>
          )}
          {lacStep === 2 && (
            <Box>
              <Typography gutterBottom>Review your entry:</Typography>
              <Typography>CIC: <b>{selectedItem?.cic}</b></Typography>
              <Typography>LAC UPC: <b>{lacUpc}</b></Typography>
              <Typography>Description: <b>{lacDesc}</b></Typography>
            </Box>
          )}
        </DialogContent>
        <DialogActions>
          {lacStep > 0 && <Button onClick={handleLacBack} disabled={lacLoading}>Back</Button>}
          {lacStep < 2 && <Button onClick={handleLacNext} disabled={lacStep === 0 ? (!selectedItem || !selectedItem.displayItem) : (!lacUpc || !lacDesc)} variant="contained">Next</Button>}
          {lacStep === 2 && <Button onClick={handleLacAssign} disabled={lacLoading} variant="contained">Assign</Button>}
          <Button onClick={handleLacReset} disabled={lacLoading}>Cancel</Button>
        </DialogActions>
      </Dialog>
      <Dialog open={rippleDialogOpen} onClose={() => setRippleDialogOpen(false)} maxWidth="md" fullWidth>
        <DialogTitle>Ripple Records for CIC: {selectedItem?.cic}</DialogTitle>
        <DialogContent>
          <Tabs value={rippleTab} onChange={(_, v) => setRippleTab(v)}>
            <Tab label="PendingAd" />
            <Tab label="PendingPrice" />
            <Tab label="USItemChange" />
            <Tab label="SCOPChange" />
          </Tabs>
          {rippleLoading ? <CircularProgress /> : (
            <Box mt={2}>
              {rippleTab === 0 && <pre style={{ background: '#f8f8f8', padding: 12, borderRadius: 4 }}>{JSON.stringify(pendingAd, null, 2)}</pre>}
              {rippleTab === 1 && <pre style={{ background: '#f8f8f8', padding: 12, borderRadius: 4 }}>{JSON.stringify(pendingPrice, null, 2)}</pre>}
              {rippleTab === 2 && <pre style={{ background: '#f8f8f8', padding: 12, borderRadius: 4 }}>{JSON.stringify(usItemChange, null, 2)}</pre>}
              {rippleTab === 3 && <pre style={{ background: '#f8f8f8', padding: 12, borderRadius: 4 }}>{JSON.stringify(scopChange, null, 2)}</pre>}
            </Box>
          )}
        </DialogContent>
        <DialogActions>
          <Button onClick={() => setRippleDialogOpen(false)}>Close</Button>
        </DialogActions>
      </Dialog>
    </Box>
  );
};

export default ItemsPage; 