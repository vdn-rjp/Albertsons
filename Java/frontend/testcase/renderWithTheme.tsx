import React, { ReactElement } from 'react';
import { render, RenderOptions } from '@testing-library/react';
import { ThemeProvider, createTheme } from '@mui/material/styles';

const theme = createTheme();

const renderWithTheme = (
  ui: ReactElement,
  options?: Omit<RenderOptions, 'wrapper'>
) =>
  render(<ThemeProvider theme={theme}>{ui}</ThemeProvider>, options);

// Re-export everything from @testing-library/react
export * from '@testing-library/react';
export { renderWithTheme }; 