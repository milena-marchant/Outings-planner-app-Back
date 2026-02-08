package restaurant.persistence

import jakarta.persistence.*
import org.locationtech.jts.geom.Point

@Entity
@Table(name = "RESTAURANT")
class Restaurant (
    @Id @GeneratedValue
    var id: Int = 0,

    @Column(unique = true)
    var name: String,

    @Column
    var url: String?,

    @Column(columnDefinition = "POINT")
    var coordinates: Point?,

    @Column
    var typeOfFood: String?,

    @Column
    var vegetarianOption: Boolean?,

    @Column
    var visited: Boolean?,

    @Column
    var priceRange: Int?,

    @Column(columnDefinition = "text")
    @Convert(converter = JsonConverter::class)
    var photos: List<String>
){

}