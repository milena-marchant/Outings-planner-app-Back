package restaurant.controller

import org.locationtech.jts.geom.Point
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
import restaurant.controller.model.toLocation

@RestController
@RequestMapping("/restaurant")
class RestaurantController(private val service : RestaurantService) {
    @GetMapping
    fun getRestaurant(@RequestParam foodType : String?, @RequestParam visited : Boolean?, @RequestParam vege : Boolean?) : ResponseEntity<List<RestaurantDto>> {
        val matchRestaurants = service.getRestaurantByQuery(foodType, visited, vege)
        return ResponseEntity.status(200).body(matchRestaurants.map {it.toDto()})
    }

    @GetMapping("/simple")
    fun getSimpleRestaurant(@RequestParam foodType : String?, @RequestParam visited : Boolean?, @RequestParam vege : Boolean?) : ResponseEntity<List<SimplifiedRestaurantDto>> {
        val matchRestaurants = service.getRestaurantByQuery(foodType, visited, vege)
        val simpleRestaurantsDto = matchRestaurants.map{it.toSimpleDto()}
        return ResponseEntity.status(200).body(simpleRestaurantsDto)
    }

    @GetMapping("/{id}")
    fun getRestaurantById(@PathVariable id : Int) : ResponseEntity<RestaurantDto> {
        val restaurant = service.getRestaurantById(id)
        return ResponseEntity.status(200).body(restaurant.toDto())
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