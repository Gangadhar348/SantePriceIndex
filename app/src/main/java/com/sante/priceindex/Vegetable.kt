package com.sante.priceindex

data class Vegetable(
    val id: String,
    val name: String,
    val kannada: String,
    val emoji: String,
    val mandiPrice: Int,      // ₹/kg at mandi
    val trend: Trend,
    val season: String,
    val insight: String
) {
    enum class Trend { UP, DOWN, STABLE }

    companion object {
        private const val TRANSPORT = 3.5
        private const val WASTE_PCT = 10.0
        private const val MARGIN_PCT = 20.0

        val ALL = listOf(
            Vegetable("onion",   "Onion",   "ಈರುಳ್ಳಿ",      "🧅", 18, Trend.UP,     "Kharif arrivals delayed",       "Arrivals from Karnataka reduced by 15%. Prices likely to rise ₹2–3 by tomorrow. Good time to stock up today."),
            Vegetable("tomato",  "Tomato",  "ಟೊಮೇಟೊ",        "🍅", 22, Trend.DOWN,   "Surplus supply from Kolar",     "Heavy rains in Kolar have increased tomato supply significantly. Prices may fall ₹4–5 this week. Avoid over-stocking."),
            Vegetable("potato",  "Potato",  "ಆಲೂಗಡ್ಡೆ",     "🥔", 24, Trend.STABLE, "Cold storage stock adequate",   "MP cold storage stock is releasing normally. No significant price change expected for the next 7–10 days."),
            Vegetable("chilli",  "Chilli",  "ಮೆಣಸಿನಕಾಯಿ",  "🌶️", 80, Trend.UP,     "Guntur supply disrupted",       "Guntur Mandi supply is low due to pest damage in farms. Prices may increase sharply next week. Consider stocking today."),
            Vegetable("garlic",  "Garlic",  "ಬೆಳ್ಳುಳ್ಳಿ",   "🧄", 60, Trend.STABLE, "MP arrivals normal",            "Madhya Pradesh garlic arriving at normal volumes. No significant price change expected for the next 2 weeks."),
            Vegetable("brinjal", "Brinjal", "ಬದನೆಕಾಯಿ",     "🍆", 14, Trend.DOWN,   "Local farm surplus",            "Local farmers have bumper crop this season. Brinjal prices expected to fall ₹2–3 this week. Do not over-purchase."),
            Vegetable("beans",   "Beans",   "ಅವರೆಕಾಯಿ",     "🫘", 45, Trend.UP,     "Off-season scarcity",           "Off-season shortage is pushing prices up. This is a good time to buy extra stock before further price rise next week.")
        )
    }

    fun calcRRP(
        transport: Double = TRANSPORT,
        wastePct: Double = WASTE_PCT,
        marginPct: Double = MARGIN_PCT
    ): Int {
        val wasteCost = mandiPrice * wastePct / 100.0
        val adjusted = mandiPrice + transport + wasteCost
        return (adjusted * (1 + marginPct / 100.0)).toInt()
    }
}
