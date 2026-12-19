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

// Get loyalty summary
if ($method === 'GET' && $path === '/loyalty/summary') {
    // Would require authentication in production
    // For now, return placeholder data
    echo json_encode(["ok" => true, "data" => [
        "points_balance" => 1500,
        "tier" => "Silver",
        "tier_name" => "Silver Member",
        "points_to_next_tier" => 500,
        "last_earned" => date('Y-m-d H:i:s'),
        "earn_rate" => "10 points per $1 spent"
    ]]);
} elseif ($method === 'GET' && starts_with($path, '/loyalty/history')) {
    // Get loyalty history
    $limit = $_GET['limit'] ?? 10;
    $offset = $_GET['offset'] ?? 0;
    
    $stmt = $pdo->prepare("SELECT * FROM rest_loyalty_history ORDER BY earned_at DESC LIMIT ? OFFSET ?");
    $stmt->execute([(int)$limit, (int)$offset]);
    $history = $stmt->fetchAll();
    
    echo json_encode(["ok" => true, "data" => $history]);
}