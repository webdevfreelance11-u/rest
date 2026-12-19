<?php
header('Content-Type: application/json');
header('Access-Control-Allow-Origin: *');
header('Access-Control-Allow-Methods: GET, OPTIONS');
header('Access-Control-Allow-Headers: Content-Type');

require_once __DIR__ . '/config/db.php';
require_once __DIR__ . '/functions.php';

$method = $_SERVER['REQUEST_METHOD'];
$uri = $_SERVER['REQUEST_URI'];
$path = parse_uri($uri);

// Handle CORS preflight
if ($method === 'OPTIONS') {
    header('Access-Control-Max-Age: 86400');
    header('Content-Type: application/json');
    http_response_code(200);
    exit;
}

// Get home page data
if ($method === 'GET' && $path === '/home') {
    // Get categories
    $catStmt = $pdo->query("SELECT * FROM rest_categories WHERE is_active = 1 ORDER BY name ASC");
    $categories = $catStmt->fetchAll();
    
    // Get featured items
    $featStmt = $pdo->prepare("SELECT mi.*, c.name AS category_name FROM rest_menu_items mi JOIN rest_categories c ON c.id = mi.category_id WHERE mi.is_active = 1 AND mi.is_featured = 1 LIMIT 6");
    $featStmt->execute();
    $featured = $featStmt->fetchAll();
    
    // Get some popular items (random)
    $popStmt = $pdo->prepare("SELECT mi.*, c.name AS category_name FROM rest_menu_items mi JOIN rest_categories c ON c.id = mi.category_id WHERE mi.is_active = 1 ORDER BY RAND() LIMIT 6");
    $popStmt->execute();
    $popular = $popStmt->fetchAll();
    
    // Get restaurant info/settings
    $settingsStmt = $pdo->query("SELECT * FROM rest_settings WHERE is_active = 1");
    $settings = $settingsStmt->fetchAll();
    
    $homeData = [
        'categories' => $categories,
        'featured' => $featured,
        'popular' => $popular,
        'settings' => array_column($settings, null, 'key'),
    ];
    
    echo json_encode(["ok" => true, "data" => $homeData]);
}