<?php
/**
 * API Router - Directs requests to the appropriate handler
 * 
 * Usage: http://your-domain.com/rest/api/index.php?endpoint=catalog.menu
 * Or with pretty URLs: http://your-domain.com/rest/api/catalog.menu
 */

header('Content-Type: application/json');
header('Access-Control-Allow-Origin: *');
header('Access-Control-Allow-Methods: GET, POST, PUT, DELETE, OPTIONS');
header('Access-Control-Allow-Headers: Content-Type, Authorization');

// Handle CORS preflight
if ($_SERVER['REQUEST_METHOD'] === 'OPTIONS') {
    header('Access-Control-Max-Age: 86400');
    header('Content-Type: application/json');
    http_response_code(200);
    exit;
}

// Read the requested endpoint
$endpoint = $_GET['endpoint'] ?? 'home';
$method = $_SERVER['REQUEST_METHOD'];

// Security headers
header('X-Content-Type-Options: nosniff');
header('X-Frame-Options: SAMEORIGIN');

// Include config and database
require_once __DIR__ . '/config/db.php';

// Route to the appropriate handler
switch ($endpoint) {
    case 'auth.login':
        require __DIR__ . '/auth.php';
        break;
    
    case 'auth.register':
        require __DIR__ . '/auth.php';
        break;
    
    case 'home':
        require __DIR__ . '/home.php';
        break;
    
    case 'catalog.categories':
        require __DIR__ . '/catalog.php';
        break;
    
    case 'catalog.menu':
        require __DIR__ . '/catalog.php';
        break;
    
    case 'cart.add':
        require __DIR__ . '/cart.php';
        break;
    
    case 'orders.create':
        require __DIR__ . '/orders.php';
        break;
    
    case 'loyalty.summary':
        require __DIR__ . '/loyalty.php';
        break;
    
    case 'contact':
        require __DIR__ . '/contact.php';
        break;
    
    default:
        // Default to home endpoint
        require __DIR__ . '/home.php';
        break;
}