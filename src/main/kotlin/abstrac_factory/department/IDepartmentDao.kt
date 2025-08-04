package abstrac_factory.department

interface IDepartmentDao {
    fun insert(department: Department)
    fun getDepartment(id: Int): Department?
}