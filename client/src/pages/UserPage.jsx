import { useEffect } from 'react';
import { Alert, Grid, Stack, Typography } from '@mui/material';
import { useDispatch, useSelector } from 'react-redux';
import { useParams } from 'react-router-dom';
import { fetchSeller } from '../store/sellerSlice';
import ItemCard from '../components/ItemCard';
import Loading from '../components/Loading';

export default function UserPage() {
  const { id } = useParams();
  const dispatch = useDispatch();
  const { user, items, status, error } = useSelector((state) => state.seller);
  useEffect(() => { dispatch(fetchSeller(id)); }, [dispatch, id]);
  if (status === 'loading' || status === 'idle') return <Loading />;
  if (status === 'failed') return <Alert severity="error">{error}</Alert>;
  return (
    <Stack spacing={3}>
      <Typography variant="h4">{[user.firstName, user.lastName].filter(Boolean).join(' ') || user.login}</Typography>
      <Typography>Город: {user.city || 'не указан'}</Typography>
      {user.email && <Typography>Email: {user.email}</Typography>}
      {user.phone && <Typography>Телефон: {user.phone}</Typography>}
      {user.about && <Typography>{user.about}</Typography>}
      <Typography variant="h5">Объявления продавца</Typography>
      <Grid container spacing={2}>
        {items.map((item) => <Grid item xs={12} sm={6} md={4} key={item.id}><ItemCard item={item} /></Grid>)}
      </Grid>
      {items.length === 0 && <Typography>У продавца пока нет объявлений.</Typography>}
    </Stack>
  );
}
