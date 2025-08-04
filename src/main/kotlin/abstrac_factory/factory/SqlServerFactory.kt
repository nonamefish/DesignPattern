package abstrac_factory.factory

import abstrac_factory.department.IDepartmentDao
import abstrac_factory.department.SqlServerDepartmentDao
import abstrac_factory.user.IUserDao
import abstrac_factory.user.SqlServerUserDao

class SqlServerFactory : IFactory {
    override fun createUserDao(): IUserDao {
        return SqlServerUserDao()
    }

    override fun createDepartmentDao(): IDepartmentDao {
        return SqlServerDepartmentDao()
    }
}