import { Routes, Route, Navigate } from 'react-router-dom';
import Login from './components/Login';
import Register from './components/Register';
import FacilityList from './components/FacilityList';
import FacilityForm from './components/FacilityForm';
import FacilityDetails from './components/FacilityDetails';
import { useState, useEffect } from 'react';
import { getCurrentUser } from './api';

function App() {
  const [user, setUser] = useState(null);

  useEffect(() => {
    const fetchUser = async () => {
      try {
        const currentUser = await getCurrentUser();
        setUser(currentUser);
      } catch (err) {
        setUser(null);
      }
    };
    fetchUser();
  }, []);

  const handleLogout = () => {
    setUser(null);
  };

  return (
    <div className="app-container">
      <header>
        <h1 style={{height:20, marginTop:1 , marginBottom:13}}>FacilityHub</h1>
        {user && (
          <>
            <span>Welcome, {user.username} ({user.role})</span>
            <button onClick={handleLogout}>Logout</button>
          </>
        )}
      </header>
      <Routes>
        <Route path="/login" element={<Login setUser={setUser} />} />
        <Route path="/register" element={<Register setUser={setUser} />} />
        <Route
          path="/dashboard"
          element={user ? <FacilityList user={user} /> : <Navigate to="/login" />}
        />
        <Route
          path="/facility/create"
          element={user && user.role === 'ADMIN' ? <FacilityForm /> : <Navigate to="/login" />}
        />
        <Route
          path="/facility/edit/:id"
          element={user && user.role === 'ADMIN' ? <FacilityForm /> : <Navigate to="/login" />}
        />
        <Route
          path="/facility/:id"
          element={user ? <FacilityDetails /> : <Navigate to="/login" />}
        />
        <Route path="/" element={<Navigate to="/login" />} />
      </Routes>
    </div>
  );
}


export default App