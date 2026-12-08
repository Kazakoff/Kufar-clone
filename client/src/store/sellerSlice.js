import { createAsyncThunk, createSlice } from '@reduxjs/toolkit';
import api from '../api/axios';

export const fetchSeller = createAsyncThunk('seller/fetch', async (id) => {
  const [user, items] = await Promise.all([
    api.get(`/users/${id}`),
    api.get('/items', { params: { sellerId: id } })
  ]);
  return { user: user.data, items: items.data };
});

const slice = createSlice({
  name: 'seller',
  initialState: { user: null, items: [], status: 'idle', error: null },
  reducers: {},
  extraReducers: (builder) => {
    builder.addCase(fetchSeller.pending, (state) => { state.status = 'loading'; state.user = null; });
    builder.addCase(fetchSeller.fulfilled, (state, action) => {
      state.status = 'succeeded';
      state.user = action.payload.user;
      state.items = action.payload.items;
    });
    builder.addCase(fetchSeller.rejected, (state, action) => { state.status = 'failed'; state.error = action.error.message; });
  }
});

export default slice.reducer;
