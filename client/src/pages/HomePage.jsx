import { useEffect, useState } from 'react';
import { Alert, Button, Grid, MenuItem, Select, Stack, TextField, Typography } from '@mui/material';
import { useDispatch, useSelector } from 'react-redux';
import { fetchItems } from '../store/itemsSlice';
import ItemCard from '../components/ItemCard';
import Loading from '../components/Loading';

export default function HomePage() {
  const dispatch = useDispatch();
  const { items, status, error } = useSelector((state) => state.items);
  const [filters, setFilters] = useState({ keyword: '', city: '', sortBy: 'createdAt', direction: 'desc' });
  useEffect(() => { dispatch(fetchItems({ sortBy: 'createdAt', direction: 'desc' })); }, [dispatch]);
  const update = (key) => (event) => setFilters({ ...filters, [key]: event.target.value });
  const search = (event) => {
    event.preventDefault();
    const params = Object.fromEntries(Object.entries(filters).filter(([, value]) => value));
    dispatch(fetchItems(params));
  };
  return (
    <Stack spacing={3}>
      <Typography variant="h4">Объявления</Typography>
      <Stack component="form" onSubmit={search} direction={{ xs: 'column', md: 'row' }} spacing={2}>
        <TextField label="Ключевые слова" value={filters.keyword} onChange={update('keyword')} />
        <TextField label="Город" value={filters.city} onChange={update('city')} />
        <Select value={filters.sortBy} onChange={update('sortBy')} aria-label="Сортировка">
          <MenuItem value="createdAt">По дате</MenuItem><MenuItem value="price">По цене</MenuItem>
          <MenuItem value="title">По названию</MenuItem><MenuItem value="city">По городу</MenuItem>
        </Select>
        <Select value={filters.direction} onChange={update('direction')} aria-label="Направление">
          <MenuItem value="desc">По убыванию</MenuItem><MenuItem value="asc">По возрастанию</MenuItem>
        </Select>
        <Button type="submit" variant="contained">Найти</Button>
      </Stack>
      {status === 'loading' && <Loading />}
      {status === 'failed' && <Alert severity="error">{error}</Alert>}
      {status === 'succeeded' && items.length === 0 && <Typography>Объявления не найдены.</Typography>}
      <Grid container spacing={2}>
        {items.map((item) => <Grid item xs={12} sm={6} md={4} key={item.id}><ItemCard item={item} /></Grid>)}
      </Grid>
    </Stack>
  );
}
