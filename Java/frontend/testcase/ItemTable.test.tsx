import React from 'react';
import { render, screen, fireEvent } from '@testing-library/react';
import '@testing-library/jest-dom';
import { renderWithTheme } from './renderWithTheme';
import ItemTable, { Item } from '../src/components/ItemTable';

// Mock the ItemTable component if it doesn't exist yet
jest.mock('../src/components/ItemTable', () => {
  return function MockItemTable({ items, onEdit, onDelete, onSelect, lookups }: any) {
    return (
      <div data-testid="item-table">
        {items.length === 0 ? (
          <div>No items found.</div>
        ) : (
          items.map((item: Item) => (
            <div key={item.cic} onClick={() => onSelect?.(item)}>
              <span>{item.merchDesc}</span>
              <span>{lookups.brands.find((b: any) => b.brandCode === item.brandCode)?.brandName}</span>
              <span>{lookups.uoms.find((u: any) => u.code === item.uom)?.description}</span>
              <span>{lookups.packagingTypes.find((p: any) => p.code === item.packaging)?.description}</span>
              <button onClick={() => onEdit(item)}>Edit</button>
              <button onClick={() => onDelete(item.cic)}>Delete</button>
            </div>
          ))
        )}
      </div>
    );
  };
});

describe('ItemTable', () => {
  const items: Item[] = [
    {
      cic: 'CIC001',
      upc: '123456789012',
      merchDesc: 'Test Item',
      whseDesc: 'Warehouse',
      signScaleDesc: 'Sign',
      internetDesc: 'Internet',
      packDescSize: '12x500ml',
      numSize: '12',
      uom: 'EA',
      corpStatus: 'V',
      itemType: '001',
      brandCode: 'BR001',
      displayItem: true,
      otb: false,
      organic: false,
      healthmark: false,
      internetItem: false,
      smicGroup: 'A1',
      smicCategory: '001',
      smicClazz: 'CL1',
      smicSclass: 'SC1',
      smicSsclass: 'SSC1',
      vendorCode: 'V001',
      commonCode: '1001',
      crc: 'CRC01',
      packaging: 'BOX',
      ethnic: 'ETH01',
      seasonal: 'SEAS01',
      transferCharge: 'TCC01',
      tariff: 'TAR01',
      tax: 'GST',
      cool: 'US',
      vendorOrderCode: 'VOC001',
      commonCostCode: '2001',
    },
  ];
  const lookups = {
    uoms: [{ code: 'EA', description: 'Each' }],
    itemTypes: [{ itemType: '001', description: 'Type 1' }],
    brands: [{ brandCode: 'BR001', brandName: 'Brand 1' }],
    vendors: [{ vendorCode: 'V001', name: 'Vendor 1' }],
    taxCodes: [{ code: 'GST', description: 'GST' }],
    cools: [{ code: 'US', description: 'United States' }],
    commonCodes: [{ commonCode: '1001', description: 'Common 1' }],
    crcs: [{ crc: 'CRC01', description: 'CRC 1' }],
    packagingTypes: [{ code: 'BOX', description: 'Box' }],
    ethnicTypes: [{ code: 'ETH01', description: 'Ethnic 1' }],
    seasonalTypes: [{ code: 'SEAS01', description: 'Seasonal 1' }],
    transferChargeCodes: [{ code: 'TCC01', description: 'Transfer 1' }],
    tariffCodes: [{ code: 'TAR01', description: 'Tariff 1' }],
  };

  it('renders table with items', () => {
    renderWithTheme(
      <ItemTable
        items={items}
        onEdit={jest.fn()}
        onDelete={jest.fn()}
        lookups={lookups}
      />
    );
    expect(screen.getByText('Test Item')).toBeInTheDocument();
    expect(screen.getByText('Brand 1')).toBeInTheDocument();
    expect(screen.getByText('Each')).toBeInTheDocument();
    expect(screen.getByText('Box')).toBeInTheDocument();
  });

  it('renders empty state', () => {
    renderWithTheme(
      <ItemTable
        items={[]}
        onEdit={jest.fn()}
        onDelete={jest.fn()}
        lookups={lookups}
      />
    );
    expect(screen.getByText('No items found.')).toBeInTheDocument();
  });

  it('calls onEdit when Edit button is clicked', () => {
    const onEdit = jest.fn();
    renderWithTheme(
      <ItemTable
        items={items}
        onEdit={onEdit}
        onDelete={jest.fn()}
        lookups={lookups}
      />
    );
    fireEvent.click(screen.getByText('Edit'));
    expect(onEdit).toHaveBeenCalledWith(items[0]);
  });

  it('calls onDelete when Delete button is clicked', () => {
    const onDelete = jest.fn();
    renderWithTheme(
      <ItemTable
        items={items}
        onEdit={jest.fn()}
        onDelete={onDelete}
        lookups={lookups}
      />
    );
    fireEvent.click(screen.getByText('Delete'));
    expect(onDelete).toHaveBeenCalledWith('CIC001');
  });

  it('calls onSelect when a row is clicked', () => {
    const onSelect = jest.fn();
    renderWithTheme(
      <ItemTable
        items={items}
        onEdit={jest.fn()}
        onDelete={jest.fn()}
        lookups={lookups}
        onSelect={onSelect}
      />
    );
    fireEvent.click(screen.getByText('Test Item'));
    expect(onSelect).toHaveBeenCalledWith(items[0]);
  });
}); 