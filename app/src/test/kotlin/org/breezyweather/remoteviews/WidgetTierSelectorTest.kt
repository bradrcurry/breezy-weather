/*
 * This file is part of Breezy Weather.
 *
 * Breezy Weather is free software: you can redistribute it and/or modify it
 * under the terms of the GNU Lesser General Public License as published by the
 * Free Software Foundation, version 3 of the License.
 *
 * Breezy Weather is distributed in the hope that it will be useful, but
 * WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY
 * or FITNESS FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public
 * License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Breezy Weather. If not, see <https://www.gnu.org/licenses/>.
 */

package org.breezyweather.remoteviews

import org.breezyweather.remoteviews.common.ContentTier
import org.breezyweather.remoteviews.common.WidgetTierSelector
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class WidgetTierSelectorTest {

    @Test
    fun testGlance1x1() {
        assertEquals(ContentTier.GLANCE_1X1, WidgetTierSelector.selectTier(60f, 60f))
        assertEquals(ContentTier.GLANCE_1X1, WidgetTierSelector.selectTier(80f, 90f))
    }

    @Test
    fun testCompactWide2x1() {
        assertEquals(ContentTier.COMPACT_WIDE_2X1, WidgetTierSelector.selectTier(120f, 80f))
        assertEquals(ContentTier.COMPACT_WIDE_2X1, WidgetTierSelector.selectTier(150f, 95f))
    }

    @Test
    fun testBanner3x1And4x1() {
        assertEquals(ContentTier.BANNER_3X1, WidgetTierSelector.selectTier(180f, 80f))
        assertEquals(ContentTier.BANNER_4X1, WidgetTierSelector.selectTier(250f, 80f))
        assertEquals(ContentTier.BANNER_4X1, WidgetTierSelector.selectTier(380f, 85f))
    }

    @Test
    fun testCompactSquare2x2() {
        assertEquals(ContentTier.COMPACT_SQUARE_2X2, WidgetTierSelector.selectTier(120f, 130f))
    }

    @Test
    fun testHourlyCards() {
        assertEquals(ContentTier.HOURLY_3X2, WidgetTierSelector.selectTier(160f, 140f))
        assertEquals(ContentTier.HOURLY_4X2, WidgetTierSelector.selectTier(240f, 140f))
        assertEquals(ContentTier.HOURLY_5X2, WidgetTierSelector.selectTier(320f, 140f))
    }

    @Test
    fun testAllInOneForecast3Rows() {
        assertEquals(ContentTier.ALL_IN_ONE_4X3, WidgetTierSelector.selectTier(240f, 220f))
        assertEquals(ContentTier.ALL_IN_ONE_5X3, WidgetTierSelector.selectTier(320f, 220f))
        assertEquals(ContentTier.ALL_IN_ONE_5X3, WidgetTierSelector.selectTier(380f, 260f))
    }

    @Test
    fun testExpandedDashboard() {
        // Pixel 11 Pro 4x4 / 4x5 / 4x6 full expansion: height >= 270dp
        assertEquals(ContentTier.DASHBOARD_FULLSCREEN, WidgetTierSelector.selectTier(380f, 320f))
        assertEquals(ContentTier.DASHBOARD_FULLSCREEN, WidgetTierSelector.selectTier(380f, 450f))
    }
}
