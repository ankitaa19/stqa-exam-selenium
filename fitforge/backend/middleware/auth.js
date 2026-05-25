const jwt = require('jsonwebtoken');

/**
 * JWT Authentication Middleware
 * Verifies Bearer token in Authorization header
 *
 * Usage: router.get('/protected', auth, (req, res) => { ... })
 * Header: Authorization: Bearer <token>
 */
module.exports = function (req, res, next) {
  try {
    // Extract token from Authorization header
    const authHeader = req.header('Authorization');

    if (!authHeader) {
      return res.status(401).json({
        success: false,
        message: 'No authorization header provided',
        code: 'NO_AUTH_HEADER'
      });
    }

    // Check Bearer format
    if (!authHeader.startsWith('Bearer ')) {
      return res.status(401).json({
        success: false,
        message: 'Invalid authorization header format. Use: Bearer <token>',
        code: 'INVALID_FORMAT'
      });
    }

    // Extract token
    const token = authHeader.substring(7); // Remove "Bearer "

    if (!token) {
      return res.status(401).json({
        success: false,
        message: 'No token provided',
        code: 'NO_TOKEN'
      });
    }

    // Verify token
    const decoded = jwt.verify(token, process.env.JWT_SECRET);

    // Attach user info to request
    req.user = decoded;
    next();

  } catch (err) {
    // Handle different JWT errors
    if (err.name === 'TokenExpiredError') {
      return res.status(403).json({
        success: false,
        message: 'Token has expired',
        code: 'TOKEN_EXPIRED',
        expiredAt: err.expiredAt
      });
    }

    if (err.name === 'JsonWebTokenError') {
      return res.status(403).json({
        success: false,
        message: 'Invalid token signature or malformed token',
        code: 'INVALID_TOKEN'
      });
    }

    // Generic error
    return res.status(403).json({
      success: false,
      message: 'Token verification failed',
      code: 'AUTH_ERROR',
      error: err.message
    });
  }
};
