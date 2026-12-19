<?php
header('Content-Type: application/json');
header('Access-Control-Allow-Origin: *');
header('Access-Control-Allow-Methods: POST, GET, OPTIONS');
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

// Create new order
if ($method === 'POST' && $path === '/orders') {
    // For now, accept order without authentication (will require auth later)
    $data = json_decode(file_get_contents('php://input'), true);
    $name = $data['name'] ?? '';
    $phone = $data['phone'] ?? '';
    $email = $data['email'] ?? '';
    $address = $data['address'] ?? '';
    $order_type = $data['order_type'] ?? 'delivery'; // delivery or pickup
    $payment_method = $data['payment_method'] ?? 'cash';
    $notes = $data['notes'] ?? '';
    $subtotal = $data['subtotal'] ?? 0;
    $delivery_fee = $data['delivery_fee'] ?? 0;
    $tax = $data['tax'] ?? 0;
    $total = $data['total'] ?? 0;
    
    // Validate required fields
    if (empty($name) || empty($phone)) {
        http_response_code(400);
        echo json_encode(["ok" => false, "error" => ["code" => "validation_error", "message" => "Name and phone are required"]]);
        exit;
    }
    
    // Insert order
    $stmt = $pdo->prepare("INSERT INTO rest_orders (user_name, user_phone, user_email, user_address, order_type, payment_method, notes, subtotal, delivery_fee, tax, total, status, created_at) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 'pending', NOW())");
    $stmt->execute([$name, $phone, $email, $address, $order_type, $payment_method, $notes, $subtotal, $delivery_fee, $tax, $total]);
    
    $order_id = $pdo->lastInsertId();
    
    echo json_encode(["ok" => true, "data" => ["order_id" => $order_id, "message" => "Order created successfully", "status" => "pending"]]);
} elseif ($method === 'GET' && starts_with($path, '/orders/')) {
    // Get order by ID (would require auth in production)
    $orderId = substr($path, strlen('/orders/'));
    $stmt = $pdo->prepare("SELECT * FROM rest_orders WHERE id = ?");
    $stmt->execute([$orderId]);
    $order = $stmt->fetch();
    
    if ($order) {
        echo json_encode(["ok" => true, "data" => $order]);
    } else {
        http_response_code(404);
        echo json_encode(["ok" => false, "error" => ["code" => "not_found", "message" => "Order not found"]]);
    }
}