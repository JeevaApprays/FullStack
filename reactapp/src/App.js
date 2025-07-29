// reactapp/src/App.js
import React from 'react';
import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom';
import PetListing from './components/PetListing';
import PetDetails from './components/PetDetails';

function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/"           element={<PetListing />} />
        <Route path="/pets/:id"   element={<PetDetails />} />
        <Route path="*"           element={<div>Page Not Found</div>} />
      </Routes>
    </BrowserRouter>
  );
}

export default App;
