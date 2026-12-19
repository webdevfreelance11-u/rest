import Foundation

struct ApiEnvelope<T: Decodable>: Decodable { let ok: Bool; let data: T?; let error: ApiError? }
struct ApiError: Decodable, LocalizedError { let code: String; let message: String
    var errorDescription: String? { message } }

struct Dish: Identifiable, Decodable {
    let id: Int
    let name: String
    let description: String?
    let price: Double
    let image_url: String?
    let is_veg: Bool
    let is_available: Bool
    let category_name: String?
}

struct Order: Identifiable, Decodable {
    let id: Int
    let order_number: String
    let status: String
    let total_amount: Double
    let created_at: String?
}

struct CartLine: Encodable {
    let menu_item_id: Int
    let quantity: Int
}

struct Totals: Decodable {
    let subtotal: Double
    let discount: Double
    let tax: Double
    let delivery_fee: Double
    let total: Double
    let currency: String?
}

struct QuoteRequest: Encodable {
    let items: [CartLine]
    let promo_code: String?
    let order_type: String
    let points_to_redeem: Int
}
