package restaurant.persistence

import jakarta.persistence.criteria.Path
import kotlin.reflect.KProperty1

fun <T> Path<*>.get(prop: KProperty1<*, T?>): Path<T> = this.get(prop.name)