package restaurant.controller

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import restaurant.persistence.Restaurant
import restaurant.service.RestaurantService
import restaurant.controller.model.RestaurantDto
import restaurant.controller.model.SimplifiedRestaurantDto
import restaurant.controller.model.VegeStates
import restaurant.controller.model.VisitedStates
import restaurant.controller.model.toLocation

@RestController
@RequestMapping("/restaurant")
class RestaurantController(private val restaurantService : RestaurantService) {
    @GetMapping
    fun getRestaurant(@RequestParam foodType : String?, @RequestParam visited : VisitedStates?, @RequestParam vege : VegeStates?) : ResponseEntity<List<RestaurantDto>> {
        val matchRestaurants = restaurantService.getRestaurantByQuery(foodType, visited, vege)
        return ResponseEntity.status(HttpStatus.OK).body(matchRestaurants.map {it.toDto()})
    }

    @GetMapping("/simple")
    fun getSimpleRestaurant(@RequestParam foodType : String?, @RequestParam visited : VisitedStates?, @RequestParam vege : VegeStates?) : ResponseEntity<List<SimplifiedRestaurantDto>> {
        val matchRestaurants = restaurantService.getRestaurantByQuery(foodType, visited, vege)
        val simpleRestaurantsDto = matchRestaurants.map{it.toSimpleDto()}
        return ResponseEntity.status(HttpStatus.OK).body(simpleRestaurantsDto)
    }

    @GetMapping("/typeOfFood")
    fun getAllTypeOfFood() : ResponseEntity<Set<String>> {
        val allRestaurants = restaurantService.getRestaurantByQuery()
        var foodTypes = allRestaurants.map{it.typeOfFood ?: ""}
        foodTypes = foodTypes.filter { it != "" }
        return ResponseEntity.status(HttpStatus.OK).body(foodTypes.toSet())
    }

    @GetMapping("/{id}")
    fun getRestaurantById(@PathVariable id : Int) : ResponseEntity<RestaurantDto> {
        val restaurant = restaurantService.getRestaurantById(id)
        return ResponseEntity.status(HttpStatus.OK).body(restaurant.toDto())
    }

    fun Restaurant.toDto() : RestaurantDto {
        return RestaurantDto(
            id = id, name = name, url = url, coordinates = coordinates?.toLocation(), typeOfFood = typeOfFood,
            vegetarianOption = vegetarianOption,visited = visited, priceRange = priceRange, photos = photos
        )
    }

    fun Restaurant.toSimpleDto() : SimplifiedRestaurantDto {
        return SimplifiedRestaurantDto(
            id = id, name = name, typeOfFood = typeOfFood, photos = photos
        )
    }
}