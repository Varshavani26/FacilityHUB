import { useState, useEffect } from 'react';
import { useNavigate, useParams } from 'react-router-dom';
import { createFacility, updateFacility, getAllFacilities } from '../api';

function FacilityForm() {
  const [facility, setFacility] = useState({
    name: '',
    description: '',
    available: false,
  });
  const { id } = useParams();
  const navigate = useNavigate();

  useEffect(() => {
    if (id) {
      fetchFacility();
    }
  }, [id]);

  const fetchFacility = async () => {
    try {
      const facilities = await getAllFacilities();
      const existing = facilities.find((f) => f.id === parseInt(id));
      if (existing) {
        setFacility(existing);
      }
    } catch (err) {
      console.error('Error fetching facility:', err);
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      if (id) {
        await updateFacility(id, facility);
      } else {
        await createFacility(facility);
      }
      navigate('/dashboard');
    } catch (err) {
      console.error('Error saving facility:', err);
    }
  };

  return (
    <div className="auth-container">
      <h2>{id ? 'Edit Facility' : 'Create Facility'}</h2>
      <form onSubmit={handleSubmit}>
        <div className="form-group">
          <label>Name</label>
          <input
            type="text"
            value={facility.name}
            onChange={(e) =>
              setFacility({ ...facility, name: e.target.value })
            }
            required
          />
        </div>
        <div className="form-group">
          <label>Description</label>
          <textarea
            value={facility.description}
            onChange={(e) =>
              setFacility({ ...facility, description: e.target.value })
            }
          />
        </div>
        <div className="form-group">
          <label>
            <input
              type="checkbox"
              checked={facility.available}
              onChange={(e) =>
                setFacility({ ...facility, available: e.target.checked })
              }
            />
            Available
          </label>
        </div>
        <button type="submit">{id ? 'Update' : 'Create'}</button>
        <button type="button" onClick={() => navigate('/dashboard')}>
          Cancel
        </button>
      </form>
    </div>
  );
}

export default FacilityForm;

