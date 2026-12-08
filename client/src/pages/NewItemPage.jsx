import { useEffect, useState } from 'react';
import { Alert, Button, Stack, TextField, Typography } from '@mui/material';
import { Navigate, useNavigate } from 'react-router-dom';
import { useDispatch, useSelector } from 'react-redux';
import { createItem, resetCreate } from '../store/itemsSlice';

const MAX_FILE_SIZE = 2 * 1024 * 1024;

export default function NewItemPage() {
  const dispatch = useDispatch();
  const navigate = useNavigate();
  const { user } = useSelector((state) => state.auth);
  const { createStatus, error } = useSelector((state) => state.items);
  const [form, setForm] = useState({ title: '', description: '', price: '', city: '' });
  const [file, setFile] = useState(null);
  const [preview, setPreview] = useState('');
  const [fileError, setFileError] = useState('');
  useEffect(() => () => { if (preview) URL.revokeObjectURL(preview); }, [preview]);
  useEffect(() => { dispatch(resetCreate()); }, [dispatch]);
  if (!user) return <Navigate to="/login" replace />;
  const chooseFile = (event) => {
    const selected = event.target.files?.[0];
    setFileError('');
    if (!selected) return;
    if (!selected.type.startsWith('image/')) {
      setFile(null);
      setPreview('');
      setFileError('Выберите файл изображения.');
      return;
    }
    if (selected.size > MAX_FILE_SIZE) {
      setFile(null);
      setPreview('');
      setFileError('Размер фото не должен превышать 2 МБ.');
      return;
    }
    setFile(selected);
    setPreview(URL.createObjectURL(selected));
  };
  const submit = async (event) => {
    event.preventDefault();
    if (!file) {
      setFileError('Добавьте фото объявления.');
      return;
    }
    const body = new FormData();
    Object.entries(form).forEach(([key, value]) => body.append(key, value));
    body.append('image', file);
    const result = await dispatch(createItem(body));
    if (createItem.fulfilled.match(result)) navigate(`/items/${result.payload.id}`);
  };
  return (
    <Stack component="form" onSubmit={submit} spacing={2} sx={{ maxWidth: 600, mx: 'auto' }}>
      <Typography variant="h4">Новое объявление</Typography>
      {error && createStatus === 'failed' && <Alert severity="error">{error}</Alert>}
      {fileError && <Alert severity="error">{fileError}</Alert>}
      <TextField label="Название" required value={form.title} onChange={(e) => setForm({ ...form, title: e.target.value })} />
      <TextField label="Описание" multiline minRows={4} value={form.description} onChange={(e) => setForm({ ...form, description: e.target.value })} />
      <TextField label="Цена, BYN" type="number" required inputProps={{ min: 0, step: '0.01' }} value={form.price} onChange={(e) => setForm({ ...form, price: e.target.value })} />
      <TextField label="Город" value={form.city} onChange={(e) => setForm({ ...form, city: e.target.value })} />
      <Button component="label" variant="outlined">
        Выбрать фото
        <input hidden type="file" accept="image/*" onChange={chooseFile} />
      </Button>
      {file && <Typography>{file.name}</Typography>}
      {preview && <img src={preview} alt="Предпросмотр" style={{ maxWidth: '100%', maxHeight: 300, objectFit: 'contain' }} />}
      <Button type="submit" variant="contained" disabled={createStatus === 'loading'}>Опубликовать</Button>
    </Stack>
  );
}
