import React, { useEffect, useState } from 'react';
import { useParams, useNavigate } from 'react-router';
import { Box, Typography, Button, Paper, CircularProgress } from '@mui/material';
// Change 'getActivityById' to 'getActivityDetail' to match your api.js
import { getActivityDetail } from '../services/api'; 

const ActivityDetail = () => {
  const { id } = useParams();
  const navigate = useNavigate();
  const [activity, setActivity] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchDetail = async () => {
      try {
        // Use your existing function name
        const response = await getActivityDetail(id); 
        setActivity(response.data);
      } catch (error) {
        console.error("Error fetching detail:", error);
      } finally {
        setLoading(false);
      }
    };
    fetchDetail();
  }, [id]);

  if (loading) return <Box sx={{ display: 'flex', justifyContent: 'center', mt: 4 }}><CircularProgress /></Box>;
  if (!activity) return <Typography>Activity not found.</Typography>;

  return (
    <Box sx={{ maxWidth: 600, mx: 'auto', mt: 4 }}>
      <Button onClick={() => navigate('/activities')} sx={{ mb: 2 }}>&larr; Back to List</Button>
      <Paper sx={{ p: 4 }}>
        <Typography variant="h4" color="primary" gutterBottom>{activity.type}</Typography>
        <Typography variant="h6">Duration: {activity.duration} minutes</Typography>
        <Typography variant="h6">Calories Burned: {activity.caloriesBurned} kcal</Typography>
        <Typography variant="body1" sx={{ mt: 2, color: 'text.secondary' }}>
          Date Logged: {new Date(activity.date || Date.now()).toLocaleDateString()}
        </Typography>
      </Paper>
    </Box>
  );
};

export default ActivityDetail;