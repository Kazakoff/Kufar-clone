import { createAsyncThunk, createSlice } from '@reduxjs/toolkit';
import api from '../api/axios';

export const fetchItems = createAsyncThunk('items/fetch', async (params = {}) => {
  const { data } = await api.get('/items', { params });
  return data;
});

export const createItem = createAsyncThunk('items/create', async (formData, { rejectWithValue }) => {
  try {
    const { data } = await api.post('/items', formData);
    return data;
  } catch (error) {
    return rejectWithValue(error.response?.data?.detail || 'Не удалось опубликовать объявление');
  }
});

const itemsSlice = createSlice({
  name: 'items',
  initialState: { items: [], status: 'idle', error: null, createStatus: 'idle' },
  reducers: { resetCreate(state) { state.createStatus = 'idle'; } },
  extraReducers: (builder) => {
    builder.addCase(fetchItems.pending, (state) => { state.status = 'loading'; state.error = null; });
    builder.addCase(fetchItems.fulfilled, (state, action) => { state.status = 'succeeded'; state.items = action.payload; });
    builder.addCase(fetchItems.rejected, (state, action) => { state.status = 'failed'; state.error = action.error.message; });
    builder.addCase(createItem.pending, (state) => { state.createStatus = 'loading'; state.error = null; });
    builder.addCase(createItem.fulfilled, (state, action) => {
      state.createStatus = 'succeeded';
      state.items.unshift(action.payload);
    });
    builder.addCase(createItem.rejected, (state, action) => {
      state.createStatus = 'failed';
      state.error = action.payload;
    });
  }
});

export const { resetCreate } = itemsSlice.actions;
export default itemsSlice.reducer;
