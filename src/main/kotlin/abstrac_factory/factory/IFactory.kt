package abstrac_factory.factory

import abstrac_factory.department.IDepartmentDao
import abstrac_factory.user.IUserDao

interface IFactory {
    fun createUserDao(): IUserDao
    fun createDepartmentDao(): IDepartmentDao
}