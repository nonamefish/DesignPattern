package abstrac_factory.factory

import abstrac_factory.department.AccessDepartmentDao
import abstrac_factory.department.IDepartmentDao
import abstrac_factory.user.AccessUserDao
import abstrac_factory.user.IUserDao

class AccessFactory : IFactory {
    override fun createUserDao(): IUserDao {
        return AccessUserDao()
    }

    override fun createDepartmentDao(): IDepartmentDao {
        return AccessDepartmentDao()
    }
}