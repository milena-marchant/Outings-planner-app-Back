package restaurant.persistence

import jakarta.persistence.AttributeConverter
import tools.jackson.core.type.TypeReference
import tools.jackson.databind.ObjectMapper

class JsonConverter: AttributeConverter<List<String>, String> {
    val mapper = ObjectMapper()
    override fun convertToDatabaseColumn(data : List<String>) : String {
        return mapper.writeValueAsString(data)
    }

    override fun convertToEntityAttribute(p0: String?): List<String>? {
        return mapper.readValue(p0, object : TypeReference<List<String>>(){})
    }
}