import React from 'react';
import { Routes, Route, Link, useLocation } from 'react-router-dom';
import { ThemeProvider, createTheme } from '@mui/material/styles';
import { CssBaseline, Box, AppBar, Toolbar, Typography, Drawer, List, ListItem, ListItemButton, ListItemIcon, ListItemText, Container } from '@mui/material';
import { Inventory, Settings, History, Category, Business, LocalOffer, Store, Public, Code, ListAlt, GroupWork, SwapHoriz, Gavel, AllInbox, EmojiFlags, Event } from '@mui/icons-material';
import ItemsPage from './pages/ItemsPage';
import LookupsPage from './pages/LookupsPage';
import AuditPage from './pages/AuditPage';
import { SnackbarProvider } from './components/SnackbarProvider';
import BrandsPage from './pages/BrandsPage';
import ItemTypesPage from './pages/ItemTypesPage';
import VendorsPage from './pages/VendorsPage';
import TaxCodesPage from './pages/TaxCodesPage';
import UOMsPage from './pages/UOMsPage';
import COOLsPage from './pages/COOLsPage';
import CRCsPage from './pages/CRCsPage';
import CommonCodesPage from './pages/CommonCodesPage';
import SMICsPage from './pages/SMICsPage';
import TransferChargesPage from './pages/TransferChargesPage';
import TariffsPage from './pages/TariffsPage';
import PackagingTypesPage from './pages/PackagingTypesPage';
import EthnicTypesPage from './pages/EthnicTypesPage';
import SeasonalTypesPage from './pages/SeasonalTypesPage';
import CommonCostCodesPage from './pages/CommonCostCodesPage';

const drawerWidth = 240;

const theme = createTheme({
  palette: {
    primary: {
      main: '#00008B',
      light: '#1a1a9e',
      dark: '#000066',
      contrastText: '#ffffff',
    },
    secondary: {
      main: '#ff6b35',
      light: '#ff8a5c',
      dark: '#e55a2b',
    },
    background: {
      default: '#f5f5f5',
      paper: '#ffffff',
    },
    text: {
      primary: '#1a1a1a',
      secondary: '#666666',
    },
  },
  typography: {
    fontFamily: '"Roboto", "Helvetica", "Arial", sans-serif',
    h4: {
      fontWeight: 600,
      color: '#00008B',
    },
    h5: {
      fontWeight: 500,
      color: '#00008B',
    },
    h6: {
      fontWeight: 500,
      color: '#00008B',
    },
  },
  components: {
    MuiAppBar: {
      styleOverrides: {
        root: {
          backgroundColor: '#00008B',
          boxShadow: '0 2px 8px rgba(0, 0, 139, 0.3)',
        },
      },
    },
    MuiDrawer: {
      styleOverrides: {
        paper: {
          backgroundColor: '#00008B',
          color: '#ffffff',
          width: drawerWidth,
          boxShadow: '2px 0 8px rgba(0, 0, 0, 0.15)',
        },
      },
    },
    MuiListItemButton: {
      styleOverrides: {
        root: {
          '&:hover': {
            backgroundColor: 'rgba(255, 255, 255, 0.1)',
          },
          '&.Mui-selected': {
            backgroundColor: 'rgba(255, 255, 255, 0.2)',
            '&:hover': {
              backgroundColor: 'rgba(255, 255, 255, 0.25)',
            },
          },
        },
      },
    },
    MuiPaper: {
      styleOverrides: {
        root: {
          boxShadow: '0 2px 8px rgba(0, 0, 0, 0.1)',
          borderRadius: 8,
        },
      },
    },
    MuiTableContainer: {
      styleOverrides: {
        root: {
          boxShadow: '0 4px 12px rgba(0, 0, 0, 0.1)',
          borderRadius: 8,
          overflow: 'hidden',
        },
      },
    },
    MuiTableHead: {
      styleOverrides: {
        root: {
          backgroundColor: '#00008B',
          '& .MuiTableCell-head': {
            color: '#ffffff',
            fontWeight: 600,
            fontSize: '0.875rem',
          },
        },
      },
    },
    MuiTableCell: {
      styleOverrides: {
        root: {
          borderBottom: '1px solid #e0e0e0',
          padding: '12px 16px',
        },
      },
    },
    MuiTableRow: {
      styleOverrides: {
        root: {
          '&:hover': {
            backgroundColor: 'rgba(0, 0, 139, 0.04)',
          },
          '&:nth-of-type(even)': {
            backgroundColor: '#fafafa',
          },
        },
      },
    },
    MuiButton: {
      styleOverrides: {
        root: {
          borderRadius: 6,
          textTransform: 'none',
          fontWeight: 500,
          boxShadow: '0 2px 4px rgba(0, 0, 0, 0.1)',
          '&:hover': {
            boxShadow: '0 4px 8px rgba(0, 0, 0, 0.15)',
          },
        },
        contained: {
          backgroundColor: '#00008B',
          '&:hover': {
            backgroundColor: '#000066',
          },
        },
      },
    },
    MuiTextField: {
      styleOverrides: {
        root: {
          '& .MuiOutlinedInput-root': {
            borderRadius: 6,
          },
        },
      },
    },
  },
});

const menuItems = [
  { text: 'Items', icon: <Inventory />, path: '/' },
  { text: 'Audit Trail', icon: <History />, path: '/audit' },
  { text: 'Brands', icon: <Category />, path: '/lookups/brands' },
  { text: 'Item Types', icon: <ListAlt />, path: '/lookups/item-types' },
  { text: 'Vendors', icon: <Business />, path: '/lookups/vendors' },
  { text: 'Tax Codes', icon: <LocalOffer />, path: '/lookups/tax-codes' },
  { text: 'UOMs', icon: <Store />, path: '/lookups/uoms' },
  { text: 'COOLs', icon: <Public />, path: '/lookups/cools' },
  { text: 'CRCs', icon: <Code />, path: '/lookups/crcs' },
  { text: 'Common Codes', icon: <ListAlt />, path: '/lookups/common-codes' },
  { text: 'SMICs', icon: <GroupWork />, path: '/lookups/smics' },
  { text: 'Transfer Charges', icon: <SwapHoriz />, path: '/lookups/transfer-charges' },
  { text: 'Tariffs', icon: <Gavel />, path: '/lookups/tariffs' },
  { text: 'Packaging Types', icon: <AllInbox />, path: '/lookups/packaging-types' },
  { text: 'Ethnic Types', icon: <EmojiFlags />, path: '/lookups/ethnic-types' },
  { text: 'Seasonal Types', icon: <Event />, path: '/lookups/seasonal-types' },
  { text: 'Common Cost Codes', icon: <ListAlt />, path: '/lookups/common-cost-codes' },
];

function NavigationDrawer() {
  const location = useLocation();
  
  return (
    <Drawer
      variant="permanent"
      sx={{
        width: drawerWidth,
        flexShrink: 0,
        [`& .MuiDrawer-paper`]: {
          width: drawerWidth,
          boxSizing: 'border-box',
          background: 'linear-gradient(180deg, #1a237e 0%, #283593 100%)',
          color: '#fff',
          borderRight: '1.5px solid #e0e0e0',
          boxShadow: '2px 0 12px 0 rgba(26,35,126,0.08)',
        },
      }}
    >
      <Toolbar />
      <Box sx={{ overflow: 'auto', mt: 2 }}>
        <List>
          {menuItems.map((item) => (
            <ListItem key={item.text} disablePadding>
              <ListItemButton
                component={Link}
                to={item.path}
                selected={location.pathname === item.path}
                sx={{
                  mx: 1,
                  borderRadius: 2,
                  mb: 0.5,
                  py: 0.5,
                  minHeight: 36,
                  '& .MuiListItemIcon-root': { minWidth: 28, mr: 1 },
                  '& .MuiListItemText-primary': {
                    fontWeight: location.pathname === item.path ? 500 : 400,
                    fontSize: '0.97rem',
                  },
                  '&:hover': {
                    backgroundColor: 'rgba(255,255,255,0.10)',
                  },
                  '&.Mui-selected': {
                    backgroundColor: 'rgba(255,255,255,0.16)',
                    '&:hover': {
                      backgroundColor: 'rgba(255,255,255,0.22)',
                    },
                  },
                }}
              >
                <ListItemIcon sx={{ color: 'inherit', minWidth: 28, mr: 1, fontSize: 22 }}>
                  {item.icon}
                </ListItemIcon>
                <ListItemText 
                  primary={item.text} 
                />
              </ListItemButton>
            </ListItem>
          ))}
        </List>
      </Box>
    </Drawer>
  );
}

// Update PlaceholderPage to accept description prop
const PlaceholderPage = ({ pfKey, functionName, program, description }: { pfKey: string, functionName: string, program: string, description: string }) => (
  <Box p={4}>
    <Typography variant="h5">{functionName} ({pfKey}) (Placeholder)</Typography>
    <Typography variant="body1" sx={{ mt: 2 }}>
      This would take you to <b>{program}</b> - {functionName} (PF{pfKey.replace('PF', '')}).
    </Typography>
    <Typography variant="body2" sx={{ mt: 1, color: 'text.secondary' }}>
      {description}
    </Typography>
  </Box>
);

function App() {
  return (
    <ThemeProvider theme={theme}>
      <CssBaseline />
      <SnackbarProvider>
        <Box sx={{ display: 'flex' }}>
          <AppBar position="fixed" sx={{ zIndex: (theme) => theme.zIndex.drawer + 1, background: '#1a237e', color: '#fff', boxShadow: '0 2px 8px rgba(26,35,126,0.13)', borderBottom: '2px solid #16205c', py: 0.5 }}>
            <Toolbar sx={{ display: 'flex', alignItems: 'center', minHeight: 68, pl: 2 }}>
              <img src="/albertsons_logo.png" alt="Albertsons Logo" style={{ width: 38, height: 38, objectFit: 'contain', marginRight: 18, verticalAlign: 'middle' }} />
              <Typography variant="h6" noWrap component="div" sx={{ fontWeight: 700, letterSpacing: 1, fontSize: '1.22rem', verticalAlign: 'middle', color: '#fff' }}>
                MEC030 Merchandising System
              </Typography>
            </Toolbar>
          </AppBar>
          <NavigationDrawer />
          <Box component="main" sx={{ flexGrow: 1, bgcolor: 'background.default', minHeight: '100vh' }}>
            <Toolbar />
            <Container maxWidth="xl" sx={{ mt: 3, mb: 3 }}>
              <Routes>
                <Route path="/" element={<ItemsPage />} />
                <Route path="/audit" element={<AuditPage />} />
                <Route path="/lookups/brands" element={<BrandsPage />} />
                <Route path="/lookups/item-types" element={<ItemTypesPage />} />
                <Route path="/lookups/vendors" element={<VendorsPage />} />
                <Route path="/lookups/tax-codes" element={<TaxCodesPage />} />
                <Route path="/lookups/uoms" element={<UOMsPage />} />
                <Route path="/lookups/cools" element={<COOLsPage />} />
                <Route path="/lookups/crcs" element={<CRCsPage />} />
                <Route path="/lookups/common-codes" element={<CommonCodesPage />} />
                <Route path="/lookups/smics" element={<SMICsPage />} />
                <Route path="/lookups/transfer-charges" element={<TransferChargesPage />} />
                <Route path="/lookups/tariffs" element={<TariffsPage />} />
                <Route path="/lookups/packaging-types" element={<PackagingTypesPage />} />
                <Route path="/lookups/ethnic-types" element={<EthnicTypesPage />} />
                <Route path="/lookups/seasonal-types" element={<SeasonalTypesPage />} />
                <Route path="/lookups/common-cost-codes" element={<CommonCostCodesPage />} />
                <Route path="/lookups/nutritional-info" element={<PlaceholderPage pfKey="PF2" functionName="Nutritional Info" program="MEC280" description="Nutritional Information Maintenance Screen." />} />
                <Route path="/lookups/distribution-centers" element={<PlaceholderPage pfKey="PF4/PF5/PF9" functionName="Distribution Centers" program="MEC055/MEC035/MEC140" description="Display and setup Distribution Centers and ROGs for the item." />} />
                <Route path="/lookups/jurisdictional" element={<PlaceholderPage pfKey="PF8" functionName="Jurisdictional F/M" program="MEC520" description="Jurisdictional File Maintenance screen." />} />
                <Route path="/lookups/distribution-center-info" element={<PlaceholderPage pfKey="PF10" functionName="Distribution Center Info" program="MEC040" description="Distribution Center Information screen." />} />
                <Route path="/lookups/retail-info" element={<PlaceholderPage pfKey="PF11" functionName="Retail Info" program="MEC060" description="Retail Information screen." />} />
                <Route path="/lookups/independent-info" element={<PlaceholderPage pfKey="PF13" functionName="Independent Info" program="MEC050" description="Independent Information screen." />} />
                <Route path="/lookups/environmental-info" element={<PlaceholderPage pfKey="PF14" functionName="Environmental F/M" program="MEC281" description="Environmental File Maintenance screen." />} />
                <Route path="/lookups/multiple-upcs" element={<PlaceholderPage pfKey="PF17" functionName="Multiple UPCs" program="MEC070" description="Multiple UPCs screen for the item." />} />
                <Route path="/lookups/group-items" element={<PlaceholderPage pfKey="PF18" functionName="Group Items" program="MEC100" description="Display Group Items screen." />} />
                <Route path="/lookups/coop-rate-maintenance" element={<PlaceholderPage pfKey="PF22" functionName="COOP Rate Maintenance" program="WMC400" description="COOP Rate Maintenance screen." />} />
              </Routes>
            </Container>
          </Box>
        </Box>
      </SnackbarProvider>
    </ThemeProvider>
  );
}

export default App; 