import { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { getAllFacilities, deleteFacility } from '../api';

function FacilityList({ user }) {
  const [facilities, setFacilities] = useState([]);
  const navigate = useNavigate();
  const isAdmin = user.role === 'ADMIN';

  useEffect(() => {
    fetchFacilities();
  }, []);

  const fetchFacilities = async () => {
    try {
      const data = await getAllFacilities();
      setFacilities(data);
    } catch (err) {
      console.error('Error fetching facilities:', err);
    }
  };

  const handleDelete = async (id) => {
    try {
      await deleteFacility(id);
      setFacilities(facilities.filter((facility) => facility.id !== id));
    } catch (err) {
      console.error('Error deleting facility:', err);
    }
  };

  return (
    <div className="facility-container">
      <h2>{isAdmin ? 'Admin Dashboard - Your Facilities' : 'User Dashboard - All Facilities'}</h2>
      {isAdmin && (
        <button onClick={() => navigate('/facility/create')}>
          Create New Facility
        </button>
      )}
      <table>
        <thead>
          <tr>
            <th>Name</th>
            <th>Description</th>
            <th>Available</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          {facilities.map((facility) => (
            <tr key={facility.id}>
              <td>{facility.name}</td>
              <td>{facility.description}</td>
              <td>{facility.available ? 'Yes' : 'No'}</td>
              <td>
                <button onClick={() => navigate(`/facility/${facility.id}`)}>
                  View Details
                </button>
                {isAdmin && facility.createdBy.id === user.id && (
                  <>
                    <button onClick={() => navigate(`/facility/edit/${facility.id}`)}>
                      Edit
                    </button>
                    <button onClick={() => handleDelete(facility.id)}>Delete</button>
                  </>
                )}
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default FacilityList;

