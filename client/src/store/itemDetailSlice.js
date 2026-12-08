import { createAsyncThunk, createSlice } from '@reduxjs/toolkit';
import api from '../api/axios';

export const fetchItem = createAsyncThunk('itemDetail/fetch', async (id) => {
  const { data } = await api.get(`/items/${id}`);
  return data;
});

const slice = createSlice({
  name: 'itemDetail',
  initialState: { item: null, status: 'idle', error: null },
  reducers: {},
  extraReducers: (builder) => {
    builder.addCase(fetchItem.pending, (state) => { state.status = 'loading'; state.item = null; });
    builder.addCase(fetchItem.fulfilled, (state, action) => { state.status = 'succeeded'; state.item = action.payload; });
    builder.addCase(fetchItem.rejected, (state, action) => { state.status = 'failed'; state.error = action.error.message; });
  }
});

export default slice.reducer;
