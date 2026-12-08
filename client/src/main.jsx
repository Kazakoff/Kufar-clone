import React from 'react';
import ReactDOM from 'react-dom/client';
import { Provider } from 'react-redux';
import { createTheme, ThemeProvider } from '@mui/material/styles';
import App from './App';
import store from './store';

const theme = createTheme({ palette: { primary: { main: '#c69e00' } } });

ReactDOM.createRoot(document.getElementById('root')).render(
  <React.StrictMode>
    <Provider store={store}>
      <ThemeProvider theme={theme}><App /></ThemeProvider>
    </Provider>
  </React.StrictMode>
);
