package de.yannick.thbwidget

/**
 * Richtpreise pro Ort in Baht (Stand Dez. 2026):
 * - Massage = 1 Std. traditionelle Thai-Massage im einfachen Massage-Shop
 * - Kokosnuss = frische Trinkkokosnuss vom Straßen- oder Strandstand
 */
data class ThaiLocation(val name: String, val massageThb: Int, val coconutThb: Int)

object ThaiUnits {
    val LOCATIONS = listOf(
        ThaiLocation("Koh Phi Phi", massageThb = 300, coconutThb = 80),
        ThaiLocation("Koh Lanta", massageThb = 300, coconutThb = 60),
        ThaiLocation("Krabi", massageThb = 300, coconutThb = 60),
        ThaiLocation("Chiang Mai", massageThb = 200, coconutThb = 40),
        ThaiLocation("Bangkok", massageThb = 250, coconutThb = 50)
    )
}
