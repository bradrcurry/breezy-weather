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

package org.breezyweather.remoteviews.common

import androidx.annotation.LayoutRes
import org.breezyweather.R

enum class ContentTier(
    @LayoutRes val layoutResId: Int,
    val description: String,
) {
    GLANCE_1X1(R.layout.widget_material_you_forecast_1x1, "Compact 1x1 Glance"),
    COMPACT_WIDE_2X1(R.layout.widget_material_you_forecast_2x1, "Compact Wide 2x1"),
    COMPACT_SQUARE_2X2(R.layout.widget_material_you_forecast_2x2, "Compact Square 2x2"),
    BANNER_3X1(R.layout.widget_material_you_forecast_3x1, "Banner 3x1"),
    BANNER_4X1(R.layout.widget_material_you_forecast_4x1, "Banner 4x1"),
    HOURLY_3X2(R.layout.widget_material_you_forecast_3x2, "Hourly Card 3x2"),
    HOURLY_4X2(R.layout.widget_material_you_forecast_4x2, "Hourly Card 4x2"),
    HOURLY_5X2(R.layout.widget_material_you_forecast_5x2, "Hourly Card 5x2"),
    ALL_IN_ONE_4X3(R.layout.widget_material_you_forecast_4x3, "All-in-One 4x3"),
    ALL_IN_ONE_5X3(R.layout.widget_material_you_forecast_5x3, "All-in-One 5x3"),
    DASHBOARD_FULLSCREEN(R.layout.widget_material_you_forecast_dashboard, "Expanded Dashboard 4x5+"),
}

object WidgetTierSelector {

    /**
     * Maps available widget width and height in dp to the optimal [ContentTier].
     *
     * Based on Android's standard cell estimation heuristic:
     * - 1 row:  height < 110dp
     * - 2 rows: 110dp <= height < 190dp
     * - 3 rows: 190dp <= height < 270dp
     * - 4+ rows (Full screen): height >= 270dp
     */
    fun selectTier(widthDp: Float, heightDp: Float): ContentTier {
        return when {
            // 4+ rows tall (Expanded full screen): Dashboard layout
            heightDp >= 270f -> ContentTier.DASHBOARD_FULLSCREEN

            // 3 rows tall: All-in-One daily forecast layouts
            heightDp >= 190f -> {
                when {
                    widthDp >= 280f -> ContentTier.ALL_IN_ONE_5X3
                    widthDp >= 180f -> ContentTier.ALL_IN_ONE_4X3
                    else -> ContentTier.COMPACT_SQUARE_2X2
                }
            }

            // 2 rows tall: Hourly forecast strip layouts
            heightDp >= 110f -> {
                when {
                    widthDp >= 280f -> ContentTier.HOURLY_5X2
                    widthDp >= 200f -> ContentTier.HOURLY_4X2
                    widthDp >= 140f -> ContentTier.HOURLY_3X2
                    widthDp >= 100f -> ContentTier.COMPACT_SQUARE_2X2
                    else -> ContentTier.GLANCE_1X1
                }
            }

            // 1 row tall: Compact banners and glanceable tiles
            else -> {
                when {
                    widthDp >= 220f -> ContentTier.BANNER_4X1
                    widthDp >= 160f -> ContentTier.BANNER_3X1
                    widthDp >= 100f -> ContentTier.COMPACT_WIDE_2X1
                    else -> ContentTier.GLANCE_1X1
                }
            }
        }
    }
}
