import com.example.homework20.data.model.UserDto
import com.example.homework20.domain.model.UserEntity

fun UserDto.toDomain() = UserEntity(
    id = id,
    fullName = "$firstName $lastName",
    avatar = avatar
)
