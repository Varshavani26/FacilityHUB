import { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { getFacilityById } from '../api';

function FacilityDetails() {
  const [facility, setFacility] = useState(null);
  const { id } = useParams();
  const navigate = useNavigate();

  useEffect(() => {
    const fetchFacility = async () => {
      try {
        const data = await getFacilityById(id);
        setFacility(data);
      } catch (err) {
        console.error('Error fetching facility:', err);
      }
    };
    fetchFacility();
  }, [id]);

  if (!facility) {
    return <div>Loading...</div>;
  }

  return (
    <div className="auth-container">
      <h2>Facility Details</h2>
      <div className="facility-details">
        <p><strong>Name:</strong> {facility.name}</p>
        <p><strong>Description:</strong> {facility.description || 'N/A'}</p>
        <p><strong>Available:</strong> {facility.available ? 'Yes' : 'No'}</p>
        <p><strong>Created By:</strong> {facility.createdBy.username}</p>
        <p><strong>Admin Contact:</strong> {facility.createdBy.contactNumber || 'N/A'}</p>
      </div>
      <button onClick={() => navigate('/dashboard')}>Back to Dashboard</button>
    </div>
  );
}

export default FacilityDetails;
