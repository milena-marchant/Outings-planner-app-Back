package restaurant.controller.model

data class RestaurantDto(
    val id: Int,
    val name : String,
    val url : String?,
    val coordinates: PointLocation?,
    val typeOfFood : String?,
    val vegetarianOption : Boolean?,
    val visited : Boolean?,
    val priceRange : Int?,
    val photos : List<String>
    )

data class SimplifiedRestaurantDto(
    val id: Int,
    val name : String,
    val typeOfFood: String?,
    val photos : List<String>
)