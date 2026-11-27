package model

@JvmInline
value class Name(val value: String) {
    init {
        require(isValid(value)){ "Invalid name $value" }
    }
    override fun toString() = value
    companion object {
        fun isValid(name: String) =
            name.isNotBlank() && name.all{ it.isLetterOrDigit() }
    }
}

