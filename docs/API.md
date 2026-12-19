# API v1

The backend PHP project was deleted at the user's request. This document specifies the
contract that an API implementation must satisfy so the Android and iOS apps work unchanged.

All responses are JSON UTF-8 with envelopes:

```json
{ "ok": true, "data": {} }
{ "ok": false, "error": { "code": "VALIDATION_ERROR", "message": "..." } }
```

Auth: JWT bearer access token + refresh token. Separate `customer` and `admin` audiences
via `X-Auth-Audience`. Admin endpoints check role on every request.

## Customer

| Method | Path | Notes |
| --- | --- | --- |
| POST | `/auth/register` | name, email, password, phone |
| POST | `/auth/login` | returns access_token, refresh_token, user |
| POST | `/auth/refresh` | refresh_token |
| POST | `/auth/forgot-password`, `/auth/reset-password` | email/token/password |
| POST | `/auth/admin-login` | admin credentials, returns role |
| GET | `/catalog/categories` | active categories |
| GET | `/catalog/menu?q=&category=&veg=&min_price=&max_price` | available dishes |
| GET | `/catalog/featured` | featured dishes |
| GET | `/catalog/item/{id}` | dish detail |
| GET | `/home` | banners, offers, hours, restaurant info |
| POST | `/cart/quote` | items, promo_code, order_type, points_to_redeem; server-authoritative totals |
| POST | `/orders` | customer details + quoted cart; server recalculates everything |
| GET | `/orders`, `/orders/{id}` | own orders |
| POST | `/orders/{id}/reorder` | returns available items and unavailable list |
| GET | `/loyalty/summary`, `/loyalty/history` | points/tier/history |
| GET/PUT | `/profile`, `/profile/password` | profile + password |
| POST | `/contact` | contact form |

## Admin

`/admin/dashboard`, `/admin/orders`, `/admin/orders/{id}/status`, `/admin/menu`,
`/admin/categories`, `/admin/customers`, `/admin/promos`, `/admin/loyalty/settings`,
`/admin/reports`, `/admin/reports/csv`, `/admin/settings`, `/admin/upload`.

Roles: Admin (all), Manager (all except settings), Staff (dashboard + orders only).

## Business rules

* Prices, discounts, tax, delivery fee and points are calculated server-side only.
* Statuses: Pending â†’ Preparing â†’ Ready â†’ Delivered, or Cancelled.
* Delivery fee only for `delivery`; free-delivery promo removes it.
* Points: 1 per Rs. 1,000 by default; 100 points = Rs. 500 discount; credited only on
  Delivered once (`points_credited`), reversed on cancellation; every change logged.
* Promo errors: expired, not started, usage limit, per-customer limit, below minimum,
  not eligible, inactive.
* Currency `Rs. `; timezone `Asia/Karachi`; MySQL session `+05:00`.
* There is no table-booking endpoint, route, table creation or UI anywhere.

Example quote:

```bash
curl -X POST https://api.example.com/api/v1/cart/quote \
  -H 'Content-Type: application/json' \
  -d '{"items":[{"menu_item_id":1,"quantity":2}],"promo_code":"WELCOME10","order_type":"delivery","points_to_redeem":100}'
```

```json
{ "ok": true, "data": { "subtotal": 1200.00, "discount": 120.00,
  "loyalty_discount": 500.00, "tax": 0, "delivery_fee": 0,
  "total": 580.00, "points_earned_estimate": 1, "currency": "Rs. " } }
```

