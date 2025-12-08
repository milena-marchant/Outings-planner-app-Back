package restaurant.service.model

import org.springframework.data.jpa.domain.Specification
import restaurant.persistence.Restaurant
import restaurant.persistence.get

fun containsFoodType(foodType : String) : Specification<Restaurant> {
    return Specification<Restaurant> { root, _, builder ->
        builder.like(root.get(Restaurant::typeOfFood), "%$foodType%")
    }
}

fun isVisited(visited : Boolean) : Specification<Restaurant> {
    return Specification<Restaurant> {root, _, builder ->
        builder.equal(root.get(Restaurant::visited), visited)
    }
}

fun hasVegetarianOption(vegetarianOption : Boolean) : Specification<Restaurant> {
    return Specification<Restaurant> {root, _, builder ->
        builder.equal(root.get(Restaurant::vegetarianOption), vegetarianOption)
    }
}

//check if works as intended
fun allEntries() : Specification<Restaurant> {
    return Specification<Restaurant> {root, _, builder ->
        null
    }
}