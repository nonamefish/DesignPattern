package abstrac_factory.service_locator

import abstrac_factory.department.IDepartmentDao
import abstrac_factory.user.IUserDao

/***
 * 符合開放封閉 & 依賴反轉(IoC)
 * 開放封閉：新增一個數據訪問方式，ex: Oracle，除了新增跟 Oracle 有關的 Dao 外，僅會修正 DataAccess db 的設定，不會修改到原本的 code
 * 依賴反轉：將設定 DB 來源的方式移到 DataAccess field，解除 client 端的依賴，client 直街操作 db Dao，但並不知道使用哪個 db
 */
object DataAccess {

    private val assembleName = "abstrac_factory"
    private val db = "Access" // 也可以放在 app configuration 裡

    fun createUserDao(): IUserDao {
        val className = assembleName + "." + "user" + "." + db + "UserDao"
        val clazz = Class.forName(className)
        return clazz.getDeclaredConstructor().newInstance() as IUserDao
    }

    fun createDepartmentDao(): IDepartmentDao {
        val className = assembleName + "." + "department" + "." + db + "DepartmentDao"
        val clazz = Class.forName(className)
        return clazz.getDeclaredConstructor().newInstance() as IDepartmentDao
    }

    // creat..dao

}