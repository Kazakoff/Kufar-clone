import { useEffect, useState } from 'react';
import { Box, Typography } from '@mui/material';

export default function ImageView({ src, hasImage, alt, height = 220 }) {
  const [failed, setFailed] = useState(false);
  useEffect(() => setFailed(false), [src]);
  if (!hasImage || failed) {
    return (
      <Box sx={{ height, bgcolor: '#21262d', display: 'flex', alignItems: 'center', justifyContent: 'center' }}>
        <Typography color="text.secondary">Нет фото</Typography>
      </Box>
    );
  }
  return <Box component="img" src={src} alt={alt} onError={() => setFailed(true)}
    sx={{ width: '100%', height, objectFit: 'cover', display: 'block' }} />;
}
