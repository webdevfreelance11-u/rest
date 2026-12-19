<?php
declare(strict_types=1);

use Dotenv\Dotenv;

$envPath = __DIR__ . '/../../../../.env';
$dotenv = Dotenv\Dotenv::createImmutable(dirname(dirn(dirname(dirname(__DIR__)))));
$dotenv->load();

// Database configuration from .env
$host = $_ENV['DB_HOST'] ?? 'localhost';
$db = $_ENV['DB_NAME'] ?? 'restaurant_db';
$user = $_ENV['DB_USER'] ?? 'restaurant_user';
$password = $_ENV['DB_PASS'] ?? 'secure_password';

try {
    $pdo = new PDO(
        "mysql:host={$host};dbname={$db};charset=utf8mb4",
        $user,
        $password,
        [
            PDO::ATTR_ERRMODE => PDO::ERRMODE_EXCEPTION,
            PDO::ATTR_DEFAULT_FETCH_MODE => PDO::FETCH_ASSOC,
            PDO::ATTR_EMULATE_PREPARES => false,
            PDO::MYSQL_ATTR_INIT_COMMAND => "SET time_zone = '+05:00'",
        ]
    );
} catch (PDOException $e) {
    http_response_code(500);
    echo json_encode(["ok" => false, "error" => ["code" => "db_connection", "message" => "Database connection failed: " . $e->getMessage()]]);
    exit;
}