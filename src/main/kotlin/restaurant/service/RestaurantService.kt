package restaurant.service

import org.springframework.data.jpa.domain.Specification
import org.springframework.stereotype.Service
import restaurant.persistence.Restaurant
import restaurant.persistence.RestaurantRepository
import restaurant.service.model.RestaurantNotFoundException
import restaurant.service.model.containsFoodType
import restaurant.service.model.hasVegetarianOption
import restaurant.service.model.isVisited

@Service
class RestaurantService(private val restaurantRepository: RestaurantRepository) {
    fun getRestaurantById (id: Int) : Restaurant {
        if (!restaurantRepository.existsById(id)) throw RestaurantNotFoundException(null)

        return restaurantRepository.findById(id).get()
    }

    fun getRestaurantByQuery(
        typeOfFood : String? = null,
        visited : Boolean? = null,
        vegetarianOption : Boolean? = null
    ) : List<Restaurant> {
        var restaurantSpecification = Specification<Restaurant> {root, _, builder -> null }
        if ( typeOfFood != null) {
            restaurantSpecification = restaurantSpecification.and(containsFoodType(typeOfFood))
        }
        if (visited != null) {
            restaurantSpecification = restaurantSpecification.and(isVisited(visited))
        }
        if (vegetarianOption != null) {
            restaurantSpecification = restaurantSpecification.and(hasVegetarianOption(vegetarianOption))
        }
        return restaurantRepository.findAll(restaurantSpecification)
    }
}