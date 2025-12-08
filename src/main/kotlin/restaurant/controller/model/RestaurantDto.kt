package restaurant.controller.model

data class RestaurantDto(
    val id: Int,
    val name : String,
    val url : String?,
    val coordinates: PointLocation?,
    val typeofFood : String?,
    val vegetarianOption : Boolean?,
    val visited : Boolean?,
    val priceRange : Int?,
    val photos : List<String>
    )