// reactapp/src/components/AdoptionRequestForm.js
import React, { useState } from 'react';
import { createAdoptionRequest } from '../utils/api';

export default function AdoptionRequestForm({ petId, onSuccess }) {
  const [form, setForm] = useState({ applicantName:'', applicantEmail:'', applicantPhone:'' });
  const [errors, setErrors] = useState([]);
  const [apiError, setApiError] = useState('');
  const [loading, setLoading] = useState(false);

  const validate = () => {
    const errs = [];
    if (form.applicantName.length < 2) errs.push('Name must be at least 2 characters');
    if (!/\S+@\S+\.\S+/.test(form.applicantEmail)) errs.push('Email is invalid');
    if (!form.applicantPhone) errs.push('Phone is required');
    return errs;
  };

  const handleSubmit = async e => {
    e.preventDefault();
    const v = validate(); if(v.length){ setErrors(v); return; }
    setLoading(true); setErrors([]); setApiError('');
    try {
      await createAdoptionRequest({ petId, ...form });
      onSuccess();
    } catch (err) {
      setApiError(err.response?.data?.message || 'Submission failed');
    } finally { setLoading(false); }
  };

  return (
    <form onSubmit={handleSubmit}>
      {errors.map(e=> <p key={e} className="error">{e}</p>)}
      {apiError && <p className="error">{apiError}</p>}
      <input placeholder="Name" value={form.applicantName}
             onChange={e=>setForm({...form,applicantName:e.target.value})}/>
      <input placeholder="Email" value={form.applicantEmail}
             onChange={e=>setForm({...form,applicantEmail:e.target.value})}/>
      <input placeholder="Phone" value={form.applicantPhone}
             onChange={e=>setForm({...form,applicantPhone:e.target.value})}/>
      <button type="submit" disabled={loading}>Submit</button>
    </form>
  );
}
