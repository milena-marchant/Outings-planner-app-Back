package restaurant.controller.model

import org.locationtech.jts.geom.Point

data class PointLocation(
    val x: Double,
    val y: Double
)

fun Point.toLocation(): PointLocation{
    return PointLocation(x,y)
}
