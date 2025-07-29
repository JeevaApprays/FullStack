// reactapp/src/components/PetDetails.js
import React, { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { getPetById } from '../utils/api';
import AdoptionRequestForm from './AdoptionRequestForm';

export default function PetDetails() {
  const { id } = useParams();
  const nav = useNavigate();
  const [pet, setPet] = useState(null);
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(true);
  const [showForm, setShowForm] = useState(false);

  useEffect(() => {
    getPetById(id)
      .then(data => {
        if (!data) setError('Pet not found');
        else setPet(data);
      })
      .catch(() => setError('Could not fetch pet details'))
      .finally(() => setLoading(false));
  }, [id]);

  if (loading) return <p>Loading...</p>;
  if (error)   return <p>{error}</p>;

  return (
    <div>
      <h1>{pet.name}</h1>
      {pet.imageUrl && <img src={pet.imageUrl} alt={pet.name} />}
      <p>{pet.species} — {pet.breed}</p>
      <p>{pet.age>=12?`${Math.floor(pet.age/12)} years`:`${pet.age} months`}</p>
      <p>{pet.description}</p>
      <p>Status: {pet.adoptionStatus}</p>
      {pet.adoptionStatus==='Available' ? (
        showForm
          ? <AdoptionRequestForm petId={pet.id} onSuccess={()=>nav('/')} />
          : <button onClick={()=>setShowForm(true)}>Adopt Me</button>
      ) : (
        <p>{pet.adoptionStatus === 'Pending' ? 'Adoption pending' : 'Already adopted'}</p>
      )}
    </div>
  );
}
