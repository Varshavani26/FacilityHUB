import axios from 'axios';

const API_URL = 'http://localhost:9090/api';

const api = axios.create({
  baseURL: API_URL,
  withCredentials: true,
});

export const registerUser = async (userData) => {
  const response = await api.post('/auth/register', userData);
  return response.data;
};

export const loginUser = async (userData) => {
  const response = await api.post('/auth/login', userData);
  return response.data;
};

export const logoutUser = async () => {
  await api.post('/auth/logout');
};

export const getCurrentUser = async () => {
  const response = await api.get('/auth/me');
  return response.data;
};

export const createFacility = async (facilityData) => {
  const response = await api.post('/facilities/create', facilityData);
  return response.data;
};

export const getAllFacilities = async () => {
  const response = await api.get('/facilities/all');
  return response.data;
};

export const getFacilityById = async (id) => {
  const response = await api.get(`/facilities/${id}`);
  return response.data;
};

export const updateFacility = async (id, facilityData) => {
  const response = await api.put(`/facilities/${id}`, facilityData);
  return response.data;
};

export const deleteFacility = async (id) => {
  await api.delete(`/facilities/${id}`);
};
