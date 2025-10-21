import React from 'react';
import {
  Table, TableBody, TableCell, TableContainer, TableHead, TableRow, Paper, Button
} from '@mui/material';

export interface Item {
  cic?: string;
  upc: string;
  merchDesc: string;
  whseDesc: string;
  signScaleDesc: string;
  internetDesc: string;
  packDescSize: string;
  numSize: string;
  uom: string;
  corpStatus: string;
  itemType: string;
  brandCode: string;
  displayItem: boolean;
  otb: boolean;
  organic: boolean;
  healthmark: boolean;
  internetItem: boolean;
  smicGroup: string;
  smicCategory: string;
  smicClazz: string;
  smicSclass: string;
  smicSsclass: string;
  vendorCode: string;
  commonCode: string;
  crc: string;
  packaging: string;
  ethnic: string;
  seasonal: string;
  transferCharge: string;
  tariff: string;
  tax: string;
  cool: string;
  vendorOrderCode?: string;
  commonCostCode?: string;
}

interface ItemTableProps {
  items: Item[];
  onEdit: (item: Item) => void;
  onDelete: (cic: string) => void;
  lookups: any;
  selectedItem?: Item;
  onSelect?: (item: Item) => void;
}

function lookupLabel(arr: any[], value: string, codeField: string, labelField: string) {
  if (!arr) return value;
  const found = arr.find((x) => x[codeField] === value);
  return found ? found[labelField] : value;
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

const ItemTable: React.FC<ItemTableProps> = ({ items, onEdit, onDelete, lookups, selectedItem, onSelect }) => (
  <TableContainer component={Paper} elevation={3} sx={{ width: '100%', overflowX: 'auto', borderRadius: 4, boxShadow: '0 4px 24px 0 rgba(0,0,139,0.08)', background: '#fff', my: 3, p: 2 }}>
    <Table stickyHeader size="small" sx={{ minWidth: 1200, borderCollapse: 'separate', borderSpacing: 0 }}>
      <TableHead>
        <TableRow>
          {['CIC','UPC','Merch Desc','Whse Desc','Sign/Scale Desc','Internet Desc','Pack Desc Size','Num Size','UOM','Status','Item Type','Brand','Display','OTB','Organic','Healthmark','Internet','SMIC Group','SMIC Category','SMIC Class','SMIC SClass','SMIC SSClass','Vendor','Vendor Order Code','Tax','COOL','Common','Common Cost Code','CRC','Packaging','Ethnic','Seasonal','Transfer Charge','Tariff','Actions'].map((header) => (
            <TableCell key={header} align="center" sx={{
              backgroundColor: '#1a237e',
              color: '#fff',
              fontWeight: 700,
              fontSize: '1.12rem',
              borderBottom: '2px solid #e0e0e0',
              padding: '14px 10px',
              letterSpacing: 0.4,
            }}>{header}</TableCell>
          ))}
        </TableRow>
      </TableHead>
      <TableBody>
        {items.length === 0 ? (
          <TableRow>
            <TableCell colSpan={29} align="center" sx={{ color: '#888', fontStyle: 'italic', background: '#f8f8fc', borderRadius: 2 }}>
              No items found.
            </TableCell>
          </TableRow>
        ) : (
          items.map((item, idx) => (
            <TableRow
              key={item.cic}
              hover
              selected={selectedItem?.cic === item.cic}
              onClick={e => {
                // Prevent row click if Edit/Delete button is clicked
                if ((e.target as HTMLElement).closest('button')) return;
                onSelect && onSelect(item);
              }}
              sx={{
                backgroundColor: selectedItem?.cic === item.cic ? '#c7e0ff' : idx % 2 === 0 ? '#f8fafd' : '#fff',
                transition: 'background 0.2s',
                '&:hover': { backgroundColor: selectedItem?.cic === item.cic ? '#b3d6fa' : '#e3eaff' },
                borderRadius: 2,
                cursor: 'pointer',
              }}
            >
              <TableCell sx={cellStyle} align="center">{item.cic}</TableCell>
              <TableCell sx={cellStyle} align="center">{item.upc}</TableCell>
              <TableCell sx={cellStyle} align="center">{item.merchDesc}</TableCell>
              <TableCell sx={cellStyle} align="center">{item.whseDesc}</TableCell>
              <TableCell sx={cellStyle} align="center">{item.signScaleDesc}</TableCell>
              <TableCell sx={cellStyle} align="center">{item.internetDesc}</TableCell>
              <TableCell sx={cellStyle} align="center">{item.packDescSize}</TableCell>
              <TableCell sx={cellStyle} align="center">{item.numSize}</TableCell>
              <TableCell sx={cellStyle} align="center">{lookupLabel(lookups.uoms, item.uom, 'code', 'description')}</TableCell>
              <TableCell sx={cellStyle} align="center">{item.corpStatus}</TableCell>
              <TableCell sx={cellStyle} align="center">{lookupLabel(lookups.itemTypes, item.itemType, 'itemType', 'description')}</TableCell>
              <TableCell sx={cellStyle} align="center">{lookupLabel(lookups.brands, item.brandCode, 'brandCode', 'brandName')}</TableCell>
              <TableCell sx={cellStyle} align="center">{item.displayItem ? 'Y' : 'N'}</TableCell>
              <TableCell sx={cellStyle} align="center">{item.otb ? 'Y' : 'N'}</TableCell>
              <TableCell sx={cellStyle} align="center">{item.organic ? 'Y' : 'N'}</TableCell>
              <TableCell sx={cellStyle} align="center">{item.healthmark ? 'Y' : 'N'}</TableCell>
              <TableCell sx={cellStyle} align="center">{item.internetItem ? 'Y' : 'N'}</TableCell>
              <TableCell sx={cellStyle} align="center">{item.smicGroup}</TableCell>
              <TableCell sx={cellStyle} align="center">{item.smicCategory}</TableCell>
              <TableCell sx={cellStyle} align="center">{item.smicClazz}</TableCell>
              <TableCell sx={cellStyle} align="center">{item.smicSclass}</TableCell>
              <TableCell sx={cellStyle} align="center">{item.smicSsclass}</TableCell>
              <TableCell sx={cellStyle} align="center">{lookupLabel(lookups.vendors, item.vendorCode, 'vendorCode', 'name')}</TableCell>
              <TableCell sx={cellStyle} align="center">{item.vendorOrderCode ?? ''}</TableCell>
              <TableCell sx={cellStyle} align="center">{lookupLabel(lookups.taxCodes, item.tax, 'code', 'description')}</TableCell>
              <TableCell sx={cellStyle} align="center">{lookupLabel(lookups.cools, item.cool, 'code', 'description')}</TableCell>
              <TableCell sx={cellStyle} align="center">{lookupLabel(lookups.commonCodes, item.commonCode, 'commonCode', 'description')}</TableCell>
              <TableCell sx={cellStyle} align="center">{item.commonCostCode ?? ''}</TableCell>
              <TableCell sx={cellStyle} align="center">{lookupLabel(lookups.crcs, item.crc, 'crc', 'description')}</TableCell>
              <TableCell sx={cellStyle} align="center">{lookupLabel(lookups.packagingTypes, item.packaging, 'code', 'description')}</TableCell>
              <TableCell sx={cellStyle} align="center">{lookupLabel(lookups.ethnicTypes, item.ethnic, 'code', 'description')}</TableCell>
              <TableCell sx={cellStyle} align="center">{lookupLabel(lookups.seasonalTypes, item.seasonal, 'code', 'description')}</TableCell>
              <TableCell sx={cellStyle} align="center">{lookupLabel(lookups.transferChargeCodes, item.transferCharge, 'code', 'description')}</TableCell>
              <TableCell sx={cellStyle} align="center">{lookupLabel(lookups.tariffCodes, item.tariff, 'code', 'description')}</TableCell>
              <TableCell sx={{ ...cellStyle, minWidth: 120 }} align="center">
                <Button onClick={() => onEdit(item)} size="small" variant="contained" sx={{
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
                <Button onClick={() => onDelete(item.cic!)} size="small" variant="outlined" color="error" sx={{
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

export default ItemTable; 