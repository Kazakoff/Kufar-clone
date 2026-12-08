import React from 'react';
import ReactDOM from 'react-dom/client';
import { Provider } from 'react-redux';
import { createTheme, ThemeProvider } from '@mui/material/styles';
import App from './App';
import store from './store';

const theme = createTheme({
  palette: {
    mode: 'dark',
    primary: { main: '#2f81f7', contrastText: '#ffffff' },
    background: { default: '#0d1117', paper: '#161b22' },
    text: { primary: '#e6edf3', secondary: '#8b949e' },
    divider: '#30363d'
  },
  shape: { borderRadius: 6 },
  components: {
    MuiAppBar: { styleOverrides: { root: { boxShadow: 'none' } } },
    MuiCard: {
      styleOverrides: {
        root: { border: '1px solid #30363d', boxShadow: 'none' }
      }
    },
    MuiButton: {
      styleOverrides: {
        contained: { boxShadow: 'none', '&:hover': { boxShadow: 'none' } }
      }
    }
  }
});

ReactDOM.createRoot(document.getElementById('root')).render(
  <React.StrictMode>
    <Provider store={store}>
      <ThemeProvider theme={theme}><App /></ThemeProvider>
    </Provider>
  </React.StrictMode>
);
