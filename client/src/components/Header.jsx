import { AppBar, Button, Stack, Toolbar, Typography } from '@mui/material';
import { Link } from 'react-router-dom';
import { useDispatch, useSelector } from 'react-redux';
import { logout } from '../store/authSlice';

export default function Header() {
  const { user } = useSelector((state) => state.auth);
  const dispatch = useDispatch();
  return (
    <AppBar position="static" sx={{ bgcolor: 'background.paper', color: 'text.primary', borderBottom: 1, borderColor: 'divider' }}>
      <Toolbar sx={{ gap: 2, flexWrap: 'wrap' }}>
        <Typography component={Link} to="/" variant="h6" sx={{ color: 'inherit', textDecoration: 'none', flexGrow: 1 }}>
          Kufar
        </Typography>
        <Stack direction="row" spacing={1} alignItems="center">
          <Button color="inherit" component={Link} to="/">Объявления</Button>
          <Button color="inherit" component={Link} to="/items/new">Подать объявление</Button>
          {user ? <>
            <Typography>{user.login}</Typography>
            <Button color="inherit" onClick={() => dispatch(logout())}>Выйти</Button>
          </> : <Button color="inherit" component={Link} to="/login">Войти</Button>}
        </Stack>
      </Toolbar>
    </AppBar>
  );
}
