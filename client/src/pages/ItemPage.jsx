import { useEffect } from 'react';
import { Alert, Button, Link as MuiLink, Stack, Typography } from '@mui/material';
import { Link, useNavigate, useParams } from 'react-router-dom';
import { useDispatch, useSelector } from 'react-redux';
import { fetchItem } from '../store/itemDetailSlice';
import ImageView from '../components/ImageView';
import Loading from '../components/Loading';

export default function ItemPage() {
  const { id } = useParams();
  const dispatch = useDispatch();
  const navigate = useNavigate();
  const { item, status, error } = useSelector((state) => state.itemDetail);
  useEffect(() => { dispatch(fetchItem(id)); }, [dispatch, id]);
  if (status === 'loading' || status === 'idle') return <Loading />;
  if (status === 'failed') return <Alert severity="error">{error}</Alert>;
  return (
    <Stack spacing={2} sx={{ maxWidth: 800, mx: 'auto' }}>
      <Button onClick={() => navigate(-1)} sx={{ alignSelf: 'flex-start' }}>Назад</Button>
      <ImageView src={item.imageUrl} hasImage={item.hasImage} alt={item.title} height={420} />
      <Typography variant="h4">{item.title}</Typography>
      <Typography variant="h5" fontWeight="bold">{item.price} BYN</Typography>
      <Typography>{item.city || 'Город не указан'}</Typography>
      <Typography sx={{ whiteSpace: 'pre-wrap' }}>{item.description}</Typography>
      <Typography color="text.secondary">{new Date(item.createdAt).toLocaleString('ru-RU')}</Typography>
      <Typography>Продавец: <MuiLink component={Link} to={`/users/${item.sellerId}`}>{item.sellerLogin}</MuiLink>
        {item.sellerCity ? `, ${item.sellerCity}` : ''}</Typography>
    </Stack>
  );
}
