package abstrac_factory.user

import abstrac_factory.logger

class AccessUserDao : IUserDao {
    override fun insert(user: User) {
        logger.debug("在 Access 中給 User 表增加一條紀錄")
    }

    override fun getUser(id: Int): User? {
        logger.debug("在 Access 中根據 ID 得到 User 表一條紀錄")
        return null
    }
}