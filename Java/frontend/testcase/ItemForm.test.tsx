import React from 'react';
import { render, screen, fireEvent } from '@testing-library/react';
import ItemForm from '../src/components/ItemForm';

describe('ItemForm', () => {
  const lookups = {
    uoms: [{ code: 'EA', description: 'Each' }],
    itemTypes: [{ itemType: '001', description: 'Type 1' }],
    brands: [{ brandCode: 'BR001', brandName: 'Brand 1' }],
    vendors: [{ vendorCode: 'V001', name: 'Vendor 1' }],
    taxCodes: [{ code: 'GST', description: 'GST' }],
    cools: [{ code: 'US', description: 'United States' }],
    packagingTypes: [{ code: 'BOX', description: 'Box' }],
    smics: [{ group: 'A1', description: 'SMIC 1' }],
    commonCodes: [], crcs: [], ethnicTypes: [], seasonalTypes: [], transferChargeCodes: [], tariffCodes: []
  };
  it('renders and can cancel', () => {
    const onCancel = jest.fn();
    render(
      <ItemForm open={true} lookups={lookups} onSave={jest.fn()} onCancel={onCancel} />
    );
    expect(screen.getByText('Add Item')).toBeInTheDocument();
    fireEvent.click(screen.getByText('Cancel'));
    expect(onCancel).toHaveBeenCalled();
  });
  it('shows validation error on save', () => {
    const onSave = jest.fn();
    render(
      <ItemForm open={true} lookups={lookups} onSave={onSave} onCancel={jest.fn()} />
    );
    fireEvent.click(screen.getByText('Save'));
    expect(screen.getByText('UPC is required')).toBeInTheDocument();
    expect(onSave).not.toHaveBeenCalled();
  });
  it('can fill and save basic info', () => {
    const onSave = jest.fn();
    render(
      <ItemForm open={true} lookups={lookups} onSave={onSave} onCancel={jest.fn()} />
    );
    fireEvent.change(screen.getByLabelText('UPC'), { target: { value: '123456789012' } });
    fireEvent.change(screen.getByLabelText('Merch Desc'), { target: { value: 'Test Item' } });
    fireEvent.change(screen.getByLabelText('Brand'), { target: { value: 'BR001' } });
    fireEvent.change(screen.getByLabelText('Item Type'), { target: { value: '001' } });
    fireEvent.change(screen.getByLabelText('Status'), { target: { value: 'V' } });
    fireEvent.click(screen.getByText('Next'));
    // Should go to next step
    expect(screen.getByText('Classification')).toBeInTheDocument();
  });
  it('can go back and forth between steps', () => {
    render(
      <ItemForm open={true} lookups={lookups} onSave={jest.fn()} onCancel={jest.fn()} />
    );
    // Fill required fields
    fireEvent.change(screen.getByLabelText('UPC'), { target: { value: '123456789012' } });
    fireEvent.change(screen.getByLabelText('Merch Desc'), { target: { value: 'Test Item' } });
    fireEvent.change(screen.getByLabelText('Brand'), { target: { value: 'BR001' } });
    fireEvent.change(screen.getByLabelText('Item Type'), { target: { value: '001' } });
    fireEvent.change(screen.getByLabelText('Status'), { target: { value: 'V' } });
    fireEvent.click(screen.getByText('Next'));
    fireEvent.click(screen.getByText('Back'));
    expect(screen.getByText('Basic Info')).toBeInTheDocument();
  });
}); 