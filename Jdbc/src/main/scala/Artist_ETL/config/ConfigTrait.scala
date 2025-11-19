package Artist_ETL.config

import java.sql.Connection

trait ConfigTrait {

  def getUserName: String

  def getPassword: String

  def getUrl: String

  def getConnection: Connection

  def path: String

}
