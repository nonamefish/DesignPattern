package abstrac_factory.user

interface IUserDao {
    fun insert(user: User)
    fun getUser(id: Int) : User?
}