<?php
header('Content-Type: application/json');
header('Access-Control-Allow-Origin: *');
header('Access-Control-Allow-Methods: GET, POST, PUT, DELETE, OPTIONS');
header('Access-Control-Allow-Headers: Content-Type, Authorization');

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

// Get cart quote/estimate
if ($method === 'GET' && $path === '/cart/quote') {
    // This would typically require authentication and cart data
    // For now, return a default quote structure
    echo json_encode(["ok" => true, "data" => ["subtotal" => 0, "items_count" => 0, "delivery_fee" => 0, "total" => 0]]);
} elseif ($method === 'POST' && $path === '/cart/add') {
    $data = json_decode(file_get_contents('php://input'), true);
    $dish_id = $data['dish_id'] ?? 0;
    $quantity = $data['quantity'] ?? 1;
    
    // Validate dish exists
    $stmt = $pdo->prepare("SELECT * FROM rest_menu_items WHERE id = ? AND is_active = 1");
    $stmt->execute([$dish_id]);
    $dish = $stmt->fetch();
    
    if (!$dish) {
        http_response_code(404);
        echo json_encode(["ok" => false, "error" => ["code" => "dish_not_found", "message" => "Dish not found"]]);
        exit;
    }
    
    // Insert or update cart item
    // For simplicity, we'll just return success
    echo json_encode(["ok" => true, "data" => ["dish_id" => $dish_id, "quantity" => $quantity, "price" => $dish['price'] * $quantity]]);
} elseif ($method === 'POST' && $path === '/cart/remove') {
    $data = json_decode(file_get_contents('php://input'), true);
    $dish_id = $data['dish_id'] ?? 0;
    
    // Remove item from cart
    echo json_encode(["ok" => true, "data" => ["message" => "Item removed from cart"]]);
}