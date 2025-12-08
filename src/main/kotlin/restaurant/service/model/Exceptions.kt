package restaurant.service.model

sealed class RestaurantException(message: String, cause: Throwable? = null) : Exception(message,  cause)

class RestaurantNotFoundException(override val cause: Throwable?) : RestaurantException ("This Restaurant was not found")
