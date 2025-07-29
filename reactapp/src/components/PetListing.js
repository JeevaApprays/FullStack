// reactapp/src/components/PetListing.js
import React, { useState, useEffect } from 'react';
import { getPets } from '../utils/api';
import { SPECIES_OPTIONS, STATUS_OPTIONS } from '../utils/constants';

export default function PetListing() {
  const [pets, setPets] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [speciesFilter, setSpeciesFilter] = useState('All');
  const [statusFilter, setStatusFilter] = useState('All');

  useEffect(() => {
    getPets()
      .then(data => setPets(data))
      .catch(() => setError('Failed to load pets'))
      .finally(() => setLoading(false));
  }, []);

  if (loading) return <p>Loading pets...</p>;
  if (error)   return <p>{error}</p>;
  if (!pets.length) return <p>No pets found.</p>;

  const filtered = pets.filter(p => 
    (speciesFilter==='All'||p.species===speciesFilter)
    && (statusFilter==='All'||p.adoptionStatus===statusFilter)
  );

  return (
    <div>
      <div>
        <select data-testid="species-filter"
                value={speciesFilter}
                onChange={e=>setSpeciesFilter(e.target.value)}>
          {SPECIES_OPTIONS.map(s=><option key={s}>{s}</option>)}
        </select>
        <select data-testid="status-filter"
                value={statusFilter}
                onChange={e=>setStatusFilter(e.target.value)}>
          {STATUS_OPTIONS.map(s=><option key={s}>{s}</option>)}
        </select>
      </div>
      {filtered.map(p=>(
        <div key={p.id} className="pet-card">
          <h2>{p.name}</h2>
          <p>{p.species} — {p.breed}</p>
          <p>{p.age >=12? `${Math.floor(p.age/12)} years`:`${p.age} months`}</p>
          <p className={`status ${p.adoptionStatus.toLowerCase()}`}>
            {p.adoptionStatus}
          </p>
          <button onClick={()=>window.location.href=`/pets/${p.id}`}>
            View Details
          </button>
        </div>
      ))}
    </div>
  );
}
