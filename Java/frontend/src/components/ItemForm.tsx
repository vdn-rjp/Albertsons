import React, { useState, useEffect } from 'react';
import { Box, Button, TextField, MenuItem, Dialog, DialogTitle, DialogContent, DialogActions, Checkbox, FormControlLabel, Stepper, Step, StepLabel } from '@mui/material';
import { Item } from './ItemTable';
import axios from 'axios';

interface ItemFormProps {
  open: boolean;
  item?: Item;
  onSave: (item: Item) => void;
  onCancel: () => void;
  lookups: any;
}

const statusOptions = ['V', 'D', 'S', 'N'];

const steps = ['Basic Info', 'Classification', 'Common Codes', 'Vendor Order Code', 'Review'];

const ItemForm: React.FC<ItemFormProps> = ({ open, item, onSave, onCancel, lookups }) => {
  const [form, setForm] = useState<Omit<Item, 'cic'>>(item ? { ...item } : {
    upc: '', merchDesc: '', whseDesc: '', signScaleDesc: '', internetDesc: '', packDescSize: '', numSize: '', uom: '', corpStatus: '', itemType: '', brandCode: '', displayItem: false, otb: false, organic: false, healthmark: false, internetItem: false, smicGroup: '', smicCategory: '', smicClazz: '', smicSclass: '', smicSsclass: '', vendorCode: '', tax: '', cool: '', commonCode: '', commonCostCode: '', crc: '', packaging: '', ethnic: '', seasonal: '', transferCharge: '', tariff: '', vendorOrderCode: ''
  });
  const [errors, setErrors] = useState<{ [key: string]: string }>({});
  const [allItems, setAllItems] = useState<Item[]>([]);
  const [step, setStep] = useState(0);

  useEffect(() => {
    setForm(item ? { ...item } : {
      upc: '', merchDesc: '', whseDesc: '', signScaleDesc: '', internetDesc: '', packDescSize: '', numSize: '', uom: '', corpStatus: '', itemType: '', brandCode: '', displayItem: false, otb: false, organic: false, healthmark: false, internetItem: false, smicGroup: '', smicCategory: '', smicClazz: '', smicSclass: '', smicSsclass: '', vendorCode: '', tax: '', cool: '', commonCode: '', commonCostCode: '', crc: '', packaging: '', ethnic: '', seasonal: '', transferCharge: '', tariff: '', vendorOrderCode: ''
    });
    axios.get('/api/items').then(res => setAllItems(res.data)).catch(() => {});
    setStep(0);
  }, [item, open]);

  const handleChange = (e: React.ChangeEvent<HTMLInputElement | HTMLTextAreaElement>) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const handleCheckbox = (e: React.ChangeEvent<HTMLInputElement>) => {
    setForm({ ...form, [e.target.name]: e.target.checked });
  };

  const handleNext = () => {
    if (validateStep()) setStep(step + 1);
  };
  const handleBack = () => setStep(step - 1);

  const validateStep = () => {
    const newErrors: { [key: string]: string } = {};
    if (step === 0) {
      if (!form.upc) newErrors.upc = 'UPC is required';
      if (!form.merchDesc) newErrors.merchDesc = 'Description is required';
      if (!form.brandCode) newErrors.brandCode = 'Brand is required';
      if (!form.itemType) newErrors.itemType = 'Type is required';
      if (!form.corpStatus) newErrors.corpStatus = 'Status is required';
    }
    if (step === 2) {
      if (form.commonCode && form.commonCode !== '0' && (!form.commonCostCode || form.commonCostCode === '0')) {
        newErrors.commonCostCode = 'Common Cost Code is required if Common Code is entered';
      }
      if ((!form.commonCode || form.commonCode === '0') && form.commonCostCode && form.commonCostCode !== '0') {
        newErrors.commonCostCode = 'Common Cost Code must be empty/zero if Common Code is empty/zero';
      }
    }
    if (step === 3 && form.internetItem) {
      if (!form.vendorOrderCode || form.vendorOrderCode === '0') {
        newErrors.vendorOrderCode = 'Vendor Order Code is required for internet items';
      } else {
        // Uniqueness check (exclude self)
        if (allItems.some(i => i.cic !== item?.cic && i.vendorOrderCode === form.vendorOrderCode)) {
          newErrors.vendorOrderCode = 'Vendor Order Code must be unique for internet items';
        }
      }
    }
    setErrors(newErrors);
    return Object.keys(newErrors).length === 0;
  };

  const handleSubmit = () => {
    if (validateStep()) onSave(item ? { ...form, cic: item.cic } as Item : form as Item);
  };

  return (
    <Dialog open={open} onClose={onCancel} maxWidth="md" fullWidth>
      <DialogTitle>{item ? 'Edit Item' : 'Add Item'}</DialogTitle>
      <DialogContent>
        <Stepper activeStep={step} sx={{ mb: 3 }}>
          {steps.map((label, idx) => (
            <Step key={label} completed={step > idx}>
              <StepLabel>{label}</StepLabel>
            </Step>
          ))}
        </Stepper>
        {step === 0 && (
          <Box sx={{ display: 'flex', flexWrap: 'wrap', gap: 2 }}>
            {item && (
              <Box sx={{ minWidth: 250, flex: '1 1 250px' }}>
                <TextField label="CIC" name="cic" value={item.cic} fullWidth disabled />
              </Box>
            )}
            <Box sx={{ minWidth: 250, flex: '1 1 250px' }}>
              <TextField label="UPC" name="upc" value={form.upc} onChange={handleChange} error={!!errors.upc} helperText={errors.upc} fullWidth />
            </Box>
            <Box sx={{ minWidth: 250, flex: '1 1 250px' }}>
              <TextField label="Merch Desc" name="merchDesc" value={form.merchDesc} onChange={handleChange} error={!!errors.merchDesc} helperText={errors.merchDesc} fullWidth />
            </Box>
            <Box sx={{ minWidth: 250, flex: '1 1 250px' }}>
              <TextField label="Whse Desc" name="whseDesc" value={form.whseDesc} onChange={handleChange} fullWidth />
            </Box>
            <Box sx={{ minWidth: 250, flex: '1 1 250px' }}>
              <TextField label="Sign/Scale Desc" name="signScaleDesc" value={form.signScaleDesc} onChange={handleChange} fullWidth />
            </Box>
            <Box sx={{ minWidth: 250, flex: '1 1 250px' }}>
              <TextField label="Internet Desc" name="internetDesc" value={form.internetDesc} onChange={handleChange} fullWidth />
            </Box>
            <Box sx={{ minWidth: 250, flex: '1 1 250px' }}>
              <TextField label="Pack Desc Size" name="packDescSize" value={form.packDescSize} onChange={handleChange} fullWidth />
            </Box>
            <Box sx={{ minWidth: 250, flex: '1 1 250px' }}>
              <TextField label="Num Size" name="numSize" value={form.numSize} onChange={handleChange} fullWidth />
            </Box>
            <Box sx={{ minWidth: 250, flex: '1 1 250px' }}>
              <TextField select label="UOM" name="uom" value={form.uom} onChange={handleChange} fullWidth>
                {lookups.uoms?.map((u: any) => (
                  <MenuItem key={u.code} value={u.code}>{u.description}</MenuItem>
                ))}
              </TextField>
            </Box>
            <Box sx={{ minWidth: 250, flex: '1 1 250px' }}>
              <TextField select label="Status" name="corpStatus" value={form.corpStatus} onChange={handleChange} error={!!errors.corpStatus} helperText={errors.corpStatus} fullWidth>
                {statusOptions.map((s) => (
                  <MenuItem key={s} value={s}>{s}</MenuItem>
                ))}
              </TextField>
            </Box>
            <Box sx={{ minWidth: 250, flex: '1 1 250px' }}>
              <TextField select label="Item Type" name="itemType" value={form.itemType} onChange={handleChange} error={!!errors.itemType} helperText={errors.itemType} fullWidth>
                {lookups.itemTypes?.map((t: any) => (
                  <MenuItem key={t.itemType} value={t.itemType}>{t.description}</MenuItem>
                ))}
              </TextField>
            </Box>
            <Box sx={{ minWidth: 250, flex: '1 1 250px' }}>
              <TextField select label="Brand" name="brandCode" value={form.brandCode} onChange={handleChange} error={!!errors.brandCode} helperText={errors.brandCode} fullWidth>
                {lookups.brands?.map((b: any) => (
                  <MenuItem key={b.brandCode} value={b.brandCode}>{b.brandName}</MenuItem>
                ))}
              </TextField>
            </Box>
            <Box sx={{ minWidth: 250, flex: '1 1 250px' }}>
              <FormControlLabel control={<Checkbox checked={form.displayItem} onChange={handleCheckbox} name="displayItem" />} label="Display Item" />
            </Box>
            <Box sx={{ minWidth: 250, flex: '1 1 250px' }}>
              <FormControlLabel control={<Checkbox checked={form.otb} onChange={handleCheckbox} name="otb" />} label="OTB" />
            </Box>
            <Box sx={{ minWidth: 250, flex: '1 1 250px' }}>
              <FormControlLabel control={<Checkbox checked={form.organic} onChange={handleCheckbox} name="organic" />} label="Organic" />
            </Box>
            <Box sx={{ minWidth: 250, flex: '1 1 250px' }}>
              <FormControlLabel control={<Checkbox checked={form.healthmark} onChange={handleCheckbox} name="healthmark" />} label="Healthmark" />
            </Box>
            <Box sx={{ minWidth: 250, flex: '1 1 250px' }}>
              <FormControlLabel control={<Checkbox checked={form.internetItem} onChange={handleCheckbox} name="internetItem" />} label="Internet Item" />
            </Box>
          </Box>
        )}
        {step === 1 && (
          <Box sx={{ display: 'flex', flexWrap: 'wrap', gap: 2 }}>
            <Box sx={{ mb: 2 }}>
              <TextField select label="SMIC" name="smicGroup" value={form.smicGroup} onChange={handleChange} fullWidth>
                {lookups.smics?.map((s: any) => (
                  <MenuItem key={s.group} value={s.group}>{s.description}</MenuItem>
                ))}
              </TextField>
            </Box>
            <Box sx={{ mb: 2 }}>
              <TextField select label="Vendor" name="vendorCode" value={form.vendorCode} onChange={handleChange} fullWidth>
                {lookups.vendors?.map((v: any) => (
                  <MenuItem key={v.vendorCode} value={v.vendorCode}>{v.name}</MenuItem>
                ))}
              </TextField>
            </Box>
            <Box sx={{ mb: 2 }}>
              <TextField select label="Tax" name="tax" value={form.tax} onChange={handleChange} fullWidth>
                {lookups.taxCodes?.map((t: any) => (
                  <MenuItem key={t.code} value={t.code}>{t.description}</MenuItem>
                ))}
              </TextField>
            </Box>
            <Box sx={{ mb: 2 }}>
              <TextField select label="COOL" name="cool" value={form.cool} onChange={handleChange} fullWidth>
                {lookups.cools?.map((c: any) => (
                  <MenuItem key={c.code} value={c.code}>{c.description}</MenuItem>
                ))}
              </TextField>
            </Box>
            <Box sx={{ mb: 2 }}>
              <TextField select label="Packaging" name="packaging" value={form.packaging} onChange={handleChange} fullWidth>
                {lookups.packagingTypes?.map((p: any) => (
                  <MenuItem key={p.code} value={p.code}>{p.description}</MenuItem>
                ))}
              </TextField>
            </Box>
            <Box sx={{ mb: 2 }}>
              <TextField select label="Ethnic" name="ethnic" value={form.ethnic} onChange={handleChange} fullWidth>
                {lookups.ethnicTypes?.map((e: any) => (
                  <MenuItem key={e.code} value={e.code}>{e.description}</MenuItem>
                ))}
              </TextField>
            </Box>
            <Box sx={{ mb: 2 }}>
              <TextField select label="Seasonal" name="seasonal" value={form.seasonal} onChange={handleChange} fullWidth>
                {lookups.seasonalTypes?.map((s: any) => (
                  <MenuItem key={s.code} value={s.code}>{s.description}</MenuItem>
                ))}
              </TextField>
            </Box>
            <Box sx={{ mb: 2 }}>
              <TextField select label="Transfer Charge" name="transferCharge" value={form.transferCharge} onChange={handleChange} fullWidth>
                {lookups.transferChargeCodes?.map((t: any) => (
                  <MenuItem key={t.code} value={t.code}>{t.description}</MenuItem>
                ))}
              </TextField>
            </Box>
            <Box sx={{ mb: 2 }}>
              <TextField select label="Tariff" name="tariff" value={form.tariff} onChange={handleChange} fullWidth>
                {lookups.tariffCodes?.map((t: any) => (
                  <MenuItem key={t.code} value={t.code}>{t.description}</MenuItem>
                ))}
              </TextField>
            </Box>
          </Box>
        )}
        {step === 2 && (
          <Box>
            <TextField select label="Common Code" name="commonCode" value={form.commonCode} onChange={handleChange} fullWidth>
              {lookups.commonCodes?.map((c: any) => (
                <MenuItem key={c.commonCode} value={c.commonCode}>{c.description}</MenuItem>
              ))}
            </TextField>
            <TextField select label="Common Cost Code" name="commonCostCode" value={form.commonCostCode || ''} onChange={handleChange} fullWidth required={!!form.commonCode && form.commonCode !== '0'} error={!!errors.commonCostCode} helperText={errors.commonCostCode} sx={{ mt: 2 }}>
              {lookups.commonCostCodes?.map((c: any) => (
                <MenuItem key={c.costCode} value={c.costCode}>{c.description}</MenuItem>
              ))}
            </TextField>
          </Box>
        )}
        {step === 3 && form.internetItem && (
          <Box>
            <TextField
              select
              label="Vendor Order Code"
              name="vendorOrderCode"
              value={form.vendorOrderCode || ''}
              onChange={handleChange}
              fullWidth
              required
              error={!!errors.vendorOrderCode}
              helperText={errors.vendorOrderCode}
            >
              {lookups.vendorOrderCodes?.map((code: string) => (
                <MenuItem key={code} value={code}>{code}</MenuItem>
              ))}
            </TextField>
          </Box>
        )}
        {step === 4 && (
          <Box>
            <pre style={{ background: '#f8f8f8', padding: 12, borderRadius: 4 }}>{JSON.stringify(form, null, 2)}</pre>
          </Box>
        )}
      </DialogContent>
      <DialogActions>
        {step > 0 && <Button onClick={handleBack}>Back</Button>}
        <Button onClick={onCancel}>Cancel</Button>
        {step < steps.length - 1 && <Button onClick={handleNext} variant="contained">Next</Button>}
        {step === steps.length - 1 && <Button onClick={handleSubmit} variant="contained">Submit</Button>}
      </DialogActions>
    </Dialog>
  );
};

export default ItemForm; 