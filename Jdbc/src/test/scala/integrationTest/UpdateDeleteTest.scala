package integrationTest

import Artist_ETL.Crud.ArtistCRUD
import Artist_ETL.config.ConfigH2
import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers
import org.slf4j.{Logger, LoggerFactory}

import java.sql.Connection

class UpdateDeleteTest extends AnyFlatSpec with Matchers{

  val loggerFactory: Logger = LoggerFactory.getLogger(getClass)
  loggerFactory.info("H2 connected")

  "ArtistCrud.update " should "update the values in h2 database" in{
  val connection: Connection =  ConfigH2.getConnection

    val stmt = connection.createStatement()
    stmt.execute(CreateAndInsertDummyData.createTableSQL)

    val crud = new ArtistCRUD
    crud.insertArtists(CreateAndInsertDummyData.artists, ConfigH2)
    stmt.executeQuery("SELECT COUNT(*) FROM Artist")

    val updateSql =
      """
        UPDATE Artist
        SET playcount = '1000'
       """


    val count = stmt.executeUpdate(updateSql)

    loggerFactory.info(s"Updated $count rows")

    connection.close()

  }

  "ArtistCrud.delete" should "delete one row from Artists" in {
  val connection: Connection =  ConfigH2.getConnection

    val deleteSql =
      """
        DELETE FROM Artist WHERE artist_name = 'Artist2'
       """

    val stmt = connection.createStatement()
    stmt.executeUpdate("DROP TABLE IF EXISTS Artist")
    stmt.execute(CreateAndInsertDummyData.createTableSQL)

    val crud = new ArtistCRUD
    crud.insertArtists(CreateAndInsertDummyData.artists, ConfigH2)
    stmt.executeQuery("SELECT COUNT(*) FROM Artist")

    val count = stmt.executeUpdate(deleteSql)

    loggerFactory.info(s"Deleted $count rows")
    val finalCount = stmt.executeQuery("SELECT COUNT(*) FROM Artist")
    loggerFactory.info(s"Final row count is $finalCount")

    connection.close()


  }

}
