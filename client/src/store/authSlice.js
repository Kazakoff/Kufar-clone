import { createAsyncThunk, createSlice } from '@reduxjs/toolkit';
import api from '../api/axios';

const storedUser = localStorage.getItem('user');
const initialState = {
  token: localStorage.getItem('token'),
  user: storedUser ? JSON.parse(storedUser) : null,
  status: 'idle',
  error: null
};

export const login = createAsyncThunk('auth/login', async (credentials, { rejectWithValue }) => {
  try {
    const { data } = await api.post('/auth/login', credentials);
    localStorage.setItem('token', data.token);
    localStorage.setItem('user', JSON.stringify(data.user));
    return data;
  } catch (error) {
    return rejectWithValue(error.response?.data?.detail || 'Неверный логин или пароль');
  }
});

const authSlice = createSlice({
  name: 'auth',
  initialState,
  reducers: {
    logout(state) {
      state.token = null;
      state.user = null;
      state.status = 'idle';
      state.error = null;
      localStorage.removeItem('token');
      localStorage.removeItem('user');
    }
  },
  extraReducers: (builder) => {
    builder.addCase(login.pending, (state) => { state.status = 'loading'; state.error = null; });
    builder.addCase(login.fulfilled, (state, action) => {
      state.status = 'succeeded';
      state.token = action.payload.token;
      state.user = action.payload.user;
    });
    builder.addCase(login.rejected, (state, action) => {
      state.status = 'failed';
      state.error = action.payload;
    });
  }
});

export const { logout } = authSlice.actions;
export default authSlice.reducer;
