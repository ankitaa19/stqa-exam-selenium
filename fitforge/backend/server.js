const express = require('express');
const mongoose = require('mongoose');
const cors = require('cors');
require('dotenv').config();

const authRoutes = require('./routes/auth');
const progressRoutes = require('./routes/progress');
const weightLossRoutes = require('./routes/weightloss');
const muscleGainRoutes = require('./routes/musclegain');
const coreStrengthRoutes = require('./routes/corestrength');
const flexibilityMobilityRoutes = require('./routes/flexibilitymobility');
const enduranceRoutes = require('./routes/endurance');
const generalFitnessRoutes = require('./routes/generalfitness');
const dashboardRoutes = require('./routes/dashboard');
const dietRoutes = require('./routes/diet');
const dietCyclicalRoutes = require('./routes/dietCyclical');
const reminderRoutes = require('./routes/reminders');
const reminderScheduler = require('./services/reminderScheduler');

const app = express();

// DEBUG: Verify environment variables loaded
console.log('🔐 Environment Check:');
console.log('  JWT_SECRET:', process.env.JWT_SECRET ? '✅ Loaded' : '❌ MISSING');
console.log('  JWT_EXPIRE:', process.env.JWT_EXPIRE || 'default: 7d');
console.log('  MONGODB_URI:', process.env.MONGODB_URI ? '✅ Loaded' : '❌ MISSING');
console.log('  PORT:', process.env.PORT || '3000');
console.log('');

// Middleware
app.use(cors());

// Custom JSON error handler BEFORE express.json()
app.use((err, req, res, next) => {
  if (err instanceof SyntaxError && err.status === 400 && 'body' in err) {
    console.error('❌ JSON Parse Error:', {
      message: err.message,
      position: err.status,
      body: req.body
    });
    return res.status(400).json({
      success: false,
      message: 'Invalid JSON in request body',
      error: err.message
    });
  }
  next();
});

app.use(express.json({ limit: '50mb' }));
app.use(express.urlencoded({ extended: true, limit: '50mb' }));

// Debug middleware - log all requests
app.use((req, res, next) => {
  if (req.method !== 'GET') {
    console.log(`📨 ${req.method} ${req.path}`, {
      contentType: req.get('content-type'),
      bodySize: JSON.stringify(req.body).length
    });
  }
  next();
});

// Routes
app.use('/api/auth', authRoutes);
app.use('/api/progress', progressRoutes);
app.use('/api/weightloss', weightLossRoutes);
app.use('/api/musclegain', muscleGainRoutes);
app.use('/api/corestrength', coreStrengthRoutes);
app.use('/api/flexibilitymobility', flexibilityMobilityRoutes);
app.use('/api/endurance', enduranceRoutes);
app.use('/api/generalfitness', generalFitnessRoutes);
app.use('/api/dashboard', dashboardRoutes);
app.use('/api/diet', dietRoutes);
app.use('/api/diet-cyclical', dietCyclicalRoutes); // New 31-day cyclical diet system
app.use('/api/reminders', reminderRoutes); // Workout reminder routes

// Health check
app.get('/api/health', (req, res) => {
  res.json({ status: 'ok', message: 'FitForge API is running' });
});

// Error handling middleware
app.use((err, req, res, next) => {
  // Handle JSON parsing errors
  if (err instanceof SyntaxError && err.status === 400 && 'body' in err) {
    console.error('❌ JSON Parse Error on', req.path, ':', err.message);
    return res.status(400).json({
      success: false,
      message: 'Invalid JSON in request body. Please check your request format.',
      error: err.message
    });
  }

  // Handle other errors
  console.error('❌ Error on', req.path, ':', err);
  res.status(err.status || 500).json({
    success: false,
    message: err.message || 'Internal server error',
    error: process.env.NODE_ENV === 'development' ? err.stack : undefined
  });
});

// MongoDB Connection
const PORT = process.env.PORT || 3000;
const MONGODB_URI = process.env.MONGODB_URI || 'mongodb://localhost:27017/fitforge';

mongoose
  .connect(MONGODB_URI)
  .then(() => {
    console.log('✅ MongoDB connected successfully');

    // Start the reminder scheduler
    reminderScheduler.start();
    console.log('⏰ Reminder scheduler started');

    app.listen(PORT, () => {
      console.log(`🚀 Server running on port ${PORT}`);
    });
  })
  .catch((err) => {
    console.error('❌ MongoDB connection error:', err);
    process.exit(1);
  });
