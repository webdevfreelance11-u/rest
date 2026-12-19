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

// Get all categories
if ($method === 'GET' && $path === '/catalog/categories') {
    $stmt = $pdo->query("SELECT * FROM rest_categories WHERE is_active = 1 ORDER BY name ASC");
    $categories = $stmt->fetchAll();
    
    echo json_encode(["ok" => true, "data" => $categories]);
} elseif ($method === 'GET' && starts_with($path, '/catalog/categories/')) {
    // Get category by ID
    $categoryId = substr($path, strlen('/catalog/categories/'));
    $stmt = $pdo->prepare("SELECT * FROM rest_categories WHERE id = ? AND is_active = 1");
    $stmt->execute([$categoryId]);
    $category = $stmt->fetch();
    
    if ($category) {
        echo json_encode(["ok" => true, "data" => $category]);
    } else {
        http_response_code(404);
        echo json_encode(["ok" => false, "error" => ["code" => "not_found", "message" => "Category not found"]]);
    }
} elseif ($method === 'GET' && $path === '/catalog/menu') {
    // Get menu items with optional filters
    $query = $_GET['q'] ?? '';
    $category_id = $_GET['category'] ?? null;
    $veg = $_GET['veg'] ?? null;
    $min_price = $_GET['min_price'] ?? null;
    $max_price = $_GET['max_price'] ?? null;
    
    $sql = "SELECT mi.*, c.name AS category_name FROM rest_menu_items mi JOIN rest_categories c ON c.id = mi.category_id WHERE mi.is_active = 1";
    $params = [];
    
    if (!empty($query)) {
        $sql .= " AND (mi.name LIKE ? OR mi.description LIKE ?)";
        $params[] = "%$query%";
        $params[] = "%$query%";
    }
    
    if ($category_id !== null) {
        $sql .= " AND mi.category_id = ?";
        $params[] = $category_id;
    }
    
    if ($veg !== null) {
        $sql .= " AND mi.is_veg = ?";
        $params[] = $veg;
    }
    
    if ($min_price !== null) {
        $sql .= " AND mi.price >= ?";
        $params[] = $min_price;
    }
    
    if ($max_price !== null) {
        $sql .= " AND mi.price <= ?";
        $params[] = $max_price;
    }
    
    $stmt = $pdo->prepare($sql);
    $stmt->execute($params);
    $menuItems = $stmt->fetchAll();
    
    echo json_encode(["ok" => true, "data" => $menuItems]);
} elseif ($method === 'GET' && starts_with($path, '/catalog/featured')) {
    // Get featured items
    $limit = $_GET['limit'] ?? 6;
    $stmt = $pdo->prepare("SELECT mi.*, c.name AS category_name FROM rest_menu_items mi JOIN rest_categories c ON c.id = mi.category_id WHERE mi.is_active = 1 AND mi.is_featured = 1 LIMIT ?");
    $stmt->execute([(int)$limit]);
    $featured = $stmt->fetchAll();
    
    echo json_encode(["ok" => true, "data" => $featured]);
}

// Helper functions
function parse_uri($uri) {
    $uri = parse_url($uri, PHP_URL_PATH);
    $uri = preg_replace('/^\/+|\/+$/', '', $uri);
    return $uri;
}

function starts_with($string, $prefix) {
    return $prefix !== '' && substr($string, 0, strlen($prefix)) === $prefix;
}