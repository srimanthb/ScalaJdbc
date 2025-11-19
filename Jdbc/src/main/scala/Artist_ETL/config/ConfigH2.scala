package Artist_ETL.config

import java.sql.{Connection, DriverManager}


object ConfigH2 extends ConfigTrait {
  override def getUserName: String = "sa"
  override def getPassword: String = ""
  override def getUrl: String = "jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1"
  override def path: String = ""

  override def getConnection: Connection = DriverManager.getConnection(getUrl, getUserName, getPassword)
}
