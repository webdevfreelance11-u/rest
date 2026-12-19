<?php
/**
 * Helper functions for the API
 */

// Parse URI into path components
function parse_uri($uri) {
    $uri = parse_url($uri, PHP_URL_PATH);
    $uri = preg_replace('/^\/+|\/+$/', '', $uri);
    return $uri;
}

// Check if string starts with prefix
function starts_with($string, $prefix) {
    return $prefix !== '' && substr($string, 0, strlen($prefix)) === $prefix;
}

// Format currency using the app's CurrencyFormatter logic
function format_currency($amount, $currency = 'PKR') {
    return number_format($amount, 2) . ' ' . $currency;
}

// Check rate limit (simple implementation)
function check_rate_limit($key, $limit = 100, $period = 60) {
    // Simple rate limiting - in production, use Redis or Memcached
    $cache_key = "rate_limit:{$key}";
    $count = isset($_SESSION[$cache_key]) ? $_SESSION[$cache_key] : 0;
    
    if ($count >= $limit) {
        return false;
    }
    
    $_SESSION[$cache_key] = $count + 1;
    return true;
}