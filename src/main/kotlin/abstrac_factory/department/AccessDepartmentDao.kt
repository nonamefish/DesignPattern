package abstrac_factory.department

import abstrac_factory.logger

class AccessDepartmentDao : IDepartmentDao {
    override fun insert(department: Department) {
        logger.debug("在 Access 中給 Department 表增加一條紀錄")
    }

    override fun getDepartment(id: Int): Department? {
        logger.debug("在 Access 中根據 ID 得到 Department 表一條紀錄")
        return null
    }
}