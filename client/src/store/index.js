import { configureStore } from '@reduxjs/toolkit';
import auth from './authSlice';
import items from './itemsSlice';
import itemDetail from './itemDetailSlice';
import seller from './sellerSlice';

export default configureStore({
  reducer: { auth, items, itemDetail, seller }
});
