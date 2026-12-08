import { useEffect } from 'react';
import { Container, CssBaseline } from '@mui/material';
import { BrowserRouter, Navigate, Route, Routes } from 'react-router-dom';
import { useDispatch } from 'react-redux';
import Header from './components/Header';
import HomePage from './pages/HomePage';
import LoginPage from './pages/LoginPage';
import RegisterPage from './pages/RegisterPage';
import ItemPage from './pages/ItemPage';
import UserPage from './pages/UserPage';
import NewItemPage from './pages/NewItemPage';
import { logout } from './store/authSlice';

function AppContent() {
  const dispatch = useDispatch();
  useEffect(() => {
    const clearSession = () => dispatch(logout());
    window.addEventListener('auth:logout', clearSession);
    return () => window.removeEventListener('auth:logout', clearSession);
  }, [dispatch]);
  return (
    <>
      <Header />
      <Container maxWidth="lg" sx={{ py: 4 }}>
        <Routes>
          <Route path="/" element={<HomePage />} />
          <Route path="/login" element={<LoginPage />} />
          <Route path="/register" element={<RegisterPage />} />
          <Route path="/items/new" element={<NewItemPage />} />
          <Route path="/items/:id" element={<ItemPage />} />
          <Route path="/users/:id" element={<UserPage />} />
          <Route path="*" element={<Navigate to="/" replace />} />
        </Routes>
      </Container>
    </>
  );
}

export default function App() {
  return <BrowserRouter><CssBaseline /><AppContent /></BrowserRouter>;
}
