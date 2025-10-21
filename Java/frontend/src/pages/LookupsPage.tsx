import React, { useEffect, useState } from 'react';
import { Box, Tabs, Tab, Button, CircularProgress } from '@mui/material';
import LookupTable, { LookupRow } from '../components/LookupTable';
import LookupForm from '../components/LookupForm';
import axios from 'axios';
import { Link } from 'react-router-dom';
import { ListItem, ListItemText } from '@mui/material';

const LOOKUPS = [
  { label: 'Brands', key: 'brands', api: '/api/brands', codeField: 'brandCode', descField: 'brandName', codeLabel: 'Brand Code', descriptionLabel: 'Brand Name' },
  { label: 'Item Types', key: 'itemtypes', api: '/api/itemtypes', codeField: 'itemType', descField: 'description', codeLabel: 'Item Type', descriptionLabel: 'Description' },
  { label: 'Vendors', key: 'vendors', api: '/api/vendors', codeField: 'vendorCode', descField: 'name', codeLabel: 'Vendor Code', descriptionLabel: 'Vendor Name' },
  { label: 'Tax Codes', key: 'taxcodes', api: '/api/taxcodes', codeField: 'code', descField: 'description', codeLabel: 'Tax Code', descriptionLabel: 'Description' },
  { label: 'UOMs', key: 'uoms', api: '/api/uoms', codeField: 'code', descField: 'description', codeLabel: 'UOM Code', descriptionLabel: 'Description' },
  { label: 'COOLs', key: 'cools', api: '/api/cools', codeField: 'code', descField: 'description', codeLabel: 'COOL Code', descriptionLabel: 'Description' },
  { label: 'CRCs', key: 'crcs', api: '/api/crcs', codeField: 'crcCode', descField: 'description', codeLabel: 'CRC Code', descriptionLabel: 'Description' },
  { label: 'Common Codes', key: 'commoncodes', api: '/api/commoncodes', codeField: 'commonCode', descField: 'description', codeLabel: 'Common Code', descriptionLabel: 'Description' },
  { label: 'SMICs', key: 'smics', api: '/api/smics', codeField: 'group', descField: 'description', codeLabel: 'SMIC Group', descriptionLabel: 'Description' },
  { label: 'Transfer Charge Codes', key: 'transferchargecodes', api: '/api/transferchargecodes', codeField: 'code', descField: 'description', codeLabel: 'Transfer Charge Code', descriptionLabel: 'Description' },
  { label: 'Tariff Codes', key: 'tariffcodes', api: '/api/tariffcodes', codeField: 'code', descField: 'description', codeLabel: 'Tariff Code', descriptionLabel: 'Description' },
  { label: 'Packaging Types', key: 'packagingtypes', api: '/api/packagingtypes', codeField: 'code', descField: 'description', codeLabel: 'Packaging Type', descriptionLabel: 'Description' },
  { label: 'Ethnic Types', key: 'ethnictypes', api: '/api/ethnictypes', codeField: 'code', descField: 'description', codeLabel: 'Ethnic Type', descriptionLabel: 'Description' },
  { label: 'Seasonal Types', key: 'seasonaltypes', api: '/api/seasonaltypes', codeField: 'code', descField: 'description', codeLabel: 'Seasonal Type', descriptionLabel: 'Description' },
  { label: 'Common Cost Codes', key: 'commoncostcodes', api: '/api/commoncostcodes', codeField: 'costCode', descField: 'description', codeLabel: 'Cost Code', descriptionLabel: 'Description' },
  // Add more lookups here if needed
];

const API_BASE = 'http://localhost:8080';

const columns = [
  { field: 'code', headerName: 'Code', width: 150 },
  { field: 'description', headerName: 'Description', width: 200 },
];

const LookupsPage: React.FC = () => {
  const [tab, setTab] = useState(0);
  const [data, setData] = useState<{ [key: string]: LookupRow[] }>({});
  const [loading, setLoading] = useState(false);
  const [formOpen, setFormOpen] = useState(false);
  const [editingRow, setEditingRow] = useState<LookupRow | undefined>(undefined);

  const current = LOOKUPS[tab];

  const fetchData = async () => {
    setLoading(true);
    try {
      const res = await axios.get(API_BASE + current.api);
      // Normalize to { code, description }
      const rows = res.data.map((r: any) => ({ code: r[current.codeField], description: r[current.descField] }));
      setData((prev) => ({ ...prev, [current.key]: rows }));
    } catch (err) {
      // TODO: handle error
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchData();
    // eslint-disable-next-line
  }, [tab]);

  const handleAdd = () => {
    setEditingRow(undefined);
    setFormOpen(true);
  };

  const handleEdit = (row: LookupRow) => {
    setEditingRow(row);
    setFormOpen(true);
  };

  const handleDelete = async (code: string) => {
    if (!window.confirm('Delete this record?')) return;
    try {
      await axios.delete(`${API_BASE}${current.api}/${code}`);
      fetchData();
    } catch (err) {
      // TODO: handle error
    }
  };

  const handleSave = async (row: LookupRow) => {
    try {
      if (editingRow) {
        await axios.put(`${API_BASE}${current.api}/${row.code}`, row);
      } else {
        await axios.post(`${API_BASE}${current.api}`, row);
      }
      setFormOpen(false);
      fetchData();
    } catch (err) {
      // TODO: handle error
    }
  };

  return (
    <Box>
      <Tabs value={tab} onChange={(_, v) => setTab(v)}>
        {LOOKUPS.map((l) => <Tab key={l.key} label={l.label} />)}
      </Tabs>
      <Box mt={2}>
        <Button variant="contained" onClick={handleAdd} sx={{ mb: 2 }}>Add {current.label}</Button>
        {loading ? <CircularProgress /> : (
          <LookupTable
            rows={data[current.key] || []}
            columns={columns}
            onEdit={handleEdit}
            onDelete={handleDelete}
          />
        )}
        <LookupForm
          open={formOpen}
          row={editingRow}
          onSave={handleSave}
          onCancel={() => setFormOpen(false)}
          codeLabel={current.codeLabel}
          descriptionLabel={current.descriptionLabel}
        />
      </Box>
    </Box>
  );
};

export default LookupsPage; 