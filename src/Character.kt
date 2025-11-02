class Character(
    val id: String,
    val name: String,
    val gender: String,
    val dialogue: String,
    val room: String,
    val isVisitor: Boolean,
    var isDead: Boolean = false,
    var isIn: Boolean = false
)