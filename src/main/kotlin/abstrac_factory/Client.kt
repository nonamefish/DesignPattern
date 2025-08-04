package abstrac_factory

import abstrac_factory.factory.SqlServerFactory
import abstrac_factory.service_locator.DataAccess
import mu.KotlinLogging
import abstrac_factory.user.User


val logger = KotlinLogging.logger {}

fun main() {
    /** By Abstract Factory*/
    val factory = SqlServerFactory()

    val userDao = factory.createUserDao()
    userDao.insert(User(1, "DoReMi"))
    userDao.insert(User(2, "FaDo"))

    val departmentDao = factory.createDepartmentDao()
    departmentDao.getDepartment(1)

    /** By Data Access*/
    val userDao2 = DataAccess.createUserDao()
    userDao2.insert(User(1, "DoReMi"))

    val departmentDao2 = DataAccess.createDepartmentDao()
    departmentDao2.getDepartment(1)
}