// reactapp/src/utils/api.js
import axios from 'axios';
const BASE = '/api';

export const getPets = () => axios.get(`${BASE}/pets`).then(r => r.data);
export const getPetById = id => axios.get(`${BASE}/pets/${id}`)
  .then(r => r.data)
  .catch(err => {
    if (err.response?.status === 404) return null;
    throw err;
  });
export const createAdoptionRequest = payload =>
  axios.post(`${BASE}/adoption-requests`, payload).then(r => r.data);

  