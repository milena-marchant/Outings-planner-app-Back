package restaurant.controller

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler
import restaurant.service.model.RestaurantNotFoundException

@ControllerAdvice
class RestaurantControllerExceptionHandler() : ResponseEntityExceptionHandler() {
    @ExceptionHandler(RestaurantNotFoundException::class)
    fun handleNotFoundRestaurant(ex : RestaurantNotFoundException) : ResponseEntity<String> {
        logger.warn("Restaurant not found Exception happened!", ex)
        return ResponseEntity.status(404).body("restaurant not found")
    }
}