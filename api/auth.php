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

// Authentication endpoints
if ($path === '/auth/login' && $method === 'POST') {
    $data = json_decode(file_get_contents('php://input'), true);
    $email = $data['email'] ?? '';
    $password = $data['password'] ?? '';
    
    $stmt = $pdo->prepare("SELECT * FROM rest_users WHERE email = ?");
    $stmt->execute([$email]);
    $user = $stmt->fetch();
    
    if ($user && password_verify($password, $user['password_hash'])) {
        // Generate JWT token
        $key = $_ENV['JWT_SECRET'] ?? 'change-this-to-a-long-random-secret';
        $token = jwt_encode([
            'iat' => time(),
            'exp' => time() + (15 * 60),
            'sub' => $user['id'],
            'role' => $user['role'],
        ], $key);
        
        echo json_encode(["ok" => true, "data" => ["token" => $token, "role" => $user['role'], "user_id" => $user['id']]]);
    } else {
        http_response_code(401);
        echo json_encode(["ok" => false, "error" => ["code" => "auth_failed", "message" => "Invalid credentials"]]);
    }
} elseif ($path === '/auth/register' && $method === 'POST') {
    $data = json_decode(file_get_contents('php://input'), true);
    $name = $data['name'] ?? '';
    $email = $data['email'] ?? '';
    $phone = $data['phone'] ?? '';
    $password = $data['password'] ?? '';
    $role = $data['role'] ?? 'customer';
    
    // Check if user already exists
    $stmt = $pdo->prepare("SELECT * FROM rest_users WHERE email = ?");
    $stmt->execute([$email]);
    $existing = $stmt->fetch();
    
    if ($existing) {
        http_response_code(400);
        echo json_encode(["ok" => false, "error" => ["code" => "user_exists", "message" => "Email already registered"]]);
        exit;
    }
    
    // Hash password
    $password_hash = password_hash($password, PASSWORD_DEFAULT);
    
    // Insert user
    $stmt = $pdo->prepare("INSERT INTO rest_users (name, email, phone, password_hash, role) VALUES (?, ?, ?, ?, ?)");
    $stmt->execute([$name, $email, $phone, $password_hash, $role]);
    
    $user_id = $pdo->lastInsertId();
    
    // Generate JWT token
    $key = $_ENV['JWT_SECRET'] ?? 'change-this-to-a-long-random-secret';
    $token = jwt_encode([
        'iat' => time(),
        'exp' => time() + (15 * 60),
        'sub' => $user_id,
        'role' => $role,
    ], $key);
    
    echo json_encode(["ok" => true, "data" => ["token" => $token, "role" => $role, "user_id" => $user_id]]);
} elseif ($path === '/auth/profile' && $method === 'GET') {
    // Requires authentication - would check JWT token
    // For now, return placeholder
    echo json_encode(["ok" => true, "data" => ["id" => 1, "name" => "User", "email" => "user@example.com", "role" => "customer"]]);
} elseif ($path === '/auth/logout' && $method === 'POST') {
    echo json_encode(["ok" => true, "data" => ["message" => "Logged out successfully"]]);
}

function parse_uri($uri) {
    $uri = parse_url($uri, PHP_URL_PATH);
    $uri = preg_replace('/^\/+|\/+$/', '', $uri);
    return $uri;
}

function starts_with($string, $prefix) {
    return $prefix !== '' && substr($string, 0, strlen($prefix)) === $prefix;
}