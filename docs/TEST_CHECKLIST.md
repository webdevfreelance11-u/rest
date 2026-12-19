# Test checklist

- Guest: browse menu, filter veg/non-veg and price, add item, checkout cod, see order number.
- Registered: register/login, dashboard points + tier, place order, view history and detail.
- Promo: valid code applies; expired/inactive/minimum/limit cases show clear errors.
- Points: 1 per Rs. 1,000; 100 points = Rs. 500; min/max limits; earn only on Delivered;
  reverse on Cancelled; every change in points history.
- Reorder: available items refill cart; unavailable items are reported.
- Staff roles: Staff sees dashboard + orders; Manager also sees menu/customers/promos/
  loyalty/reports; Admin also sees settings.
- Offline: cached menu shown, retry button works, friendly empty states.
- Themes: light/dark/system toggle; 48dp tap targets; TalkBack/VoiceOver labels.
- Booking: confirm no table-booking screen, route, button, nav item or API endpoint exists.

## Future improvements
Online payments, push notifications, image CDN, offline order queue, native PDF generation,
deep links, localization, UI tests, screenshots.

