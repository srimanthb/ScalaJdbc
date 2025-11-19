package Artist_ETL.config

import com.typesafe.config.{Config, ConfigFactory}

import java.sql.{Connection, DriverManager}

object ConfigurationObject extends ConfigTrait {

  private val config: Config = ConfigFactory.load()
  private val databaseConfig = config.getConfig("db")

  override def getUserName: String = databaseConfig.getString("userName")

  override def getPassword: String = databaseConfig.getString("password")

  override def getUrl: String = databaseConfig.getString("url")

  override def path: String = databaseConfig.getString("path")

  override def getConnection: Connection = DriverManager.getConnection(getUrl, getUserName, getPassword)
}
