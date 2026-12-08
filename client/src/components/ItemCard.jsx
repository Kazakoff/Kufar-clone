import { Link } from 'react-router-dom';
import { Card, CardContent, Typography } from '@mui/material';
import ImageView from './ImageView';

export default function ItemCard({ item }) {
  return (
    <Card component={Link} to={`/items/${item.id}`} sx={{
      bgcolor: 'background.paper',
      color: 'inherit',
      textDecoration: 'none',
      height: '100%',
      transition: 'border-color 120ms ease',
      '&:hover': { borderColor: 'text.secondary' }
    }}>
      <ImageView src={item.imageUrl} hasImage={item.hasImage} alt={item.title} />
      <CardContent>
        <Typography variant="h6">{item.title}</Typography>
        <Typography fontWeight="bold">{item.price} BYN</Typography>
        <Typography color="text.secondary">{item.city || 'Город не указан'}</Typography>
      </CardContent>
    </Card>
  );
}
