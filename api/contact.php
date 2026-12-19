<?php
header('Content-Type: application/json');
header('Access-Control-Allow-Origin: *');
header('Access-Control-Allow-Methods: POST, OPTIONS');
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

// Submit contact form
if ($method === 'POST' && $path === '/contact') {
    $data = json_decode(file_get_contents('php://input'), true);
    $name = $data['name'] ?? '';
    $email = $data['email'] ?? '';
    $phone = $data['phone'] ?? '';
    $subject = $data['subject'] ?? '';
    $message = $data['message'] ?? '';
    
    // Validate required fields
    if (empty($name) || empty($email) || empty($message)) {
        http_response_code(400);
        echo json_encode(["ok" => false, "error" => ["code" => "validation_error", "message" => "Name, email, and message are required"]]);
        exit;
    }
    
    // Insert contact message into database
    $stmt = $pdo->prepare("INSERT INTO rest_contact_messages (name, email, phone, subject, message, status, created_at) VALUES (?, ?, ?, ?, ?, 'new', NOW())");
    $stmt->execute([$name, $email, $phone, $subject, $message]);
    
    $message_id = $pdo->lastInsertId();
    
    echo json_encode(["ok" => true, "data" => ["message_id" => $message_id, "message" => "Message sent successfully. We'll get back to you soon."]]);
}