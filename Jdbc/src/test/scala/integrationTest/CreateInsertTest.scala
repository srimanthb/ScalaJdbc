package integrationTest

import Artist_ETL.Crud.ArtistCRUD
import Artist_ETL.config.ConfigH2
import Artist_ETL.modelClass.Artist
import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers
import org.slf4j
import org.slf4j.LoggerFactory

import java.sql.{Connection, Statement}

class CreateInsertTest extends AnyFlatSpec with Matchers {

  val loggerFactory: slf4j.Logger = LoggerFactory.getLogger(getClass)

    val connection: Connection =  ConfigH2.getConnection
    loggerFactory.info("H2 connected")


    val stmt: Statement = connection.createStatement()
  stmt.executeUpdate("DROP TABLE IF EXISTS Artist")
    stmt.execute(CreateAndInsertDummyData.createTableSQL)

  "insertArtists" should "INSERT into H2 DB successfully" in {

    val crud = new ArtistCRUD
    val (successCount, errorCount) = crud.insertArtists(CreateAndInsertDummyData.artists, ConfigH2)

    successCount shouldBe 2
    errorCount shouldBe 0

    val rs = stmt.executeQuery("SELECT COUNT(*) FROM Artist")
    rs.next()
    rs.getInt(1) shouldBe 2

    loggerFactory.info("Created and inserted into h2")
    connection.close()
  }
  "insertArtists" should "not contain more than 0 errorCount" in {

    val crud = new ArtistCRUD
    val (_, errorCount) = crud.insertArtists(CreateAndInsertDummyData.artists, ConfigH2)

    errorCount should not be > (0)

//    val rs = stmt.executeQuery("SELECT COUNT(*) FROM Artist")
//    rs.next()
//    rs.getInt(1) shouldBe 2

//    loggerFactory.info("Created and inserted into h2")
    connection.close()
  }

}
