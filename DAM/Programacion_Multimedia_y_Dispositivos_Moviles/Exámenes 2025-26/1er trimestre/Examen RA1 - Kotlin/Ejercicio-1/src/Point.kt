data class Point (val x: Double, val y: Double) {
    operator fun minus(point2: Point): Point {
        return Point (this.x - point2.x , this.y - point2.y)
    }
}

fun Double.toPoint(y: Double): Point{
    return Point(this, y)
}
