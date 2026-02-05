package restaurant.service

import org.springframework.data.jpa.domain.Specification
import org.springframework.stereotype.Service
import restaurant.controller.model.VegeStates
import restaurant.controller.model.VisitedStates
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
        visited : VisitedStates? = null,
        vegetarianOption : VegeStates? = null
    ) : List<Restaurant> {
        var restaurantSpecification = Specification<Restaurant> {root, _, builder -> null }
        if ( typeOfFood != null) {
            restaurantSpecification = restaurantSpecification.and(containsFoodType(typeOfFood))
        }
        if (visited != null) {
            restaurantSpecification = when (visited) {
                VisitedStates.VISITED -> restaurantSpecification.and(isVisited(true))
                VisitedStates.NOT_VISITED -> restaurantSpecification.and(isVisited(false))
                VisitedStates.UNKNOWN -> restaurantSpecification.and(isVisited(null))
            }

        }
        if (vegetarianOption != null) {
            restaurantSpecification = when (vegetarianOption) {
                VegeStates.VEGETARIAN -> restaurantSpecification.and(hasVegetarianOption(true))
                VegeStates.NOT_VEGETARIAN -> restaurantSpecification.and(hasVegetarianOption(false))
                VegeStates.UNKNOWN -> restaurantSpecification.and(hasVegetarianOption(null))
            }

        }
        return restaurantRepository.findAll(restaurantSpecification)
    }
}