fun List<Int?>?.SumarElementos(): Int{
    return this?.filterNotNull()?.sum() ?: 0
}