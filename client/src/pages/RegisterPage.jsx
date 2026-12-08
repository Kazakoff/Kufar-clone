import { useState } from 'react';
import { Alert, Button, Stack, TextField, Typography } from '@mui/material';
import { Link, useNavigate } from 'react-router-dom';
import api, { errorMessage } from '../api/axios';

const emptyForm = { login: '', password: '', email: '', firstName: '', lastName: '', phone: '', city: '', about: '' };

export default function RegisterPage() {
  const [form, setForm] = useState(emptyForm);
  const [error, setError] = useState('');
  const navigate = useNavigate();
  const submit = async (event) => {
    event.preventDefault();
    setError('');
    try {
      await api.post('/auth/register', form);
      navigate('/login', { state: { message: 'Аккаунт создан. Теперь войдите.' } });
    } catch (requestError) {
      const fields = requestError.response?.data?.errors;
      setError(fields?.map((item) => `${item.field}: ${item.message}`).join('; ') || errorMessage(requestError));
    }
  };
  const field = (name, label, props = {}) => (
    <TextField key={name} label={label} value={form[name]} onChange={(e) => setForm({ ...form, [name]: e.target.value })} {...props} />
  );
  return (
    <Stack component="form" onSubmit={submit} spacing={2} sx={{ maxWidth: 520, mx: 'auto' }}>
      <Typography variant="h4">Регистрация</Typography>
      {error && <Alert severity="error">{error}</Alert>}
      {field('login', 'Логин', { required: true })}
      {field('password', 'Пароль (минимум 6 символов)', { type: 'password', required: true })}
      {field('email', 'Email', { type: 'email' })}
      {field('firstName', 'Имя')}{field('lastName', 'Фамилия')}
      {field('phone', 'Телефон')}{field('city', 'Город')}
      {field('about', 'О себе', { multiline: true, minRows: 3 })}
      <Button type="submit" variant="contained">Создать аккаунт</Button>
      <Typography>Уже зарегистрированы? <Link to="/login">Войти</Link></Typography>
    </Stack>
  );
}
