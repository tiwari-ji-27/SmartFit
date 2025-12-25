import React, { useState } from 'react';
import { TextField, Button, Box, Typography, Grid, Paper } from '@mui/material';
// FIX: Changed 'createActivity' to 'addActivity' to match your api.js
import { addActivity } from '../services/api'; 

const ActivityForm = ({ onActivitiesAdded }) => {
  const [formData, setFormData] = useState({
    type: '',
    duration: '',
    caloriesBurned: ''
  });

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      // FIX: Use 'addActivity' to match your mentor's backend logic
      await addActivity(formData); 
      setFormData({ type: '', duration: '', caloriesBurned: '' });
      if (onActivitiesAdded) onActivitiesAdded();
    } catch (error) {
      console.error("Error creating activity:", error);
    }
  };

  return (
    <Paper sx={{ p: 3, mb: 4 }}>
      <Typography variant="h6" gutterBottom>Add New Activity</Typography>
      <Box component="form" onSubmit={handleSubmit}>
        <Grid container spacing={2}>
          <Grid item xs={12} md={4}>
            <TextField
              fullWidth
              label="Activity Type"
              value={formData.type}
              onChange={(e) => setFormData({ ...formData, type: e.target.value })}
              required
            />
          </Grid>
          <Grid item xs={12} md={3}>
            <TextField
              fullWidth
              type="number"
              label="Duration (mins)"
              value={formData.duration}
              onChange={(e) => setFormData({ ...formData, duration: e.target.value })}
              required
            />
          </Grid>
          <Grid item xs={12} md={3}>
            <TextField
              fullWidth
              type="number"
              label="Calories"
              value={formData.caloriesBurned}
              onChange={(e) => setFormData({ ...formData, caloriesBurned: e.target.value })}
              required
            />
          </Grid>
          <Grid item xs={12} md={2} sx={{ display: 'flex', alignItems: 'center' }}>
            <Button type="submit" variant="contained" fullWidth size="large">
              Add
            </Button>
          </Grid>
        </Grid>
      </Box>
    </Paper>
  );
};

export default ActivityForm;