import { useState } from 'react';
import { Alert, Button, Stack, TextField, Typography } from '@mui/material';
import { Link, Navigate, useNavigate } from 'react-router-dom';
import { useDispatch, useSelector } from 'react-redux';
import { login } from '../store/authSlice';

export default function LoginPage() {
  const [form, setForm] = useState({ login: '', password: '' });
  const dispatch = useDispatch();
  const navigate = useNavigate();
  const { user, status, error } = useSelector((state) => state.auth);
  if (user) return <Navigate to="/" replace />;
  const submit = async (event) => {
    event.preventDefault();
    const result = await dispatch(login(form));
    if (login.fulfilled.match(result)) navigate('/');
  };
  return (
    <Stack component="form" onSubmit={submit} spacing={2} sx={{ maxWidth: 420, mx: 'auto' }}>
      <Typography variant="h4">Вход</Typography>
      {error && <Alert severity="error">{error}</Alert>}
      <TextField label="Логин" required value={form.login} onChange={(e) => setForm({ ...form, login: e.target.value })} />
      <TextField label="Пароль" type="password" required value={form.password} onChange={(e) => setForm({ ...form, password: e.target.value })} />
      <Button type="submit" variant="contained" disabled={status === 'loading'}>Войти</Button>
      <Typography>Нет аккаунта? <Link to="/register">Зарегистрироваться</Link></Typography>
    </Stack>
  );
}
