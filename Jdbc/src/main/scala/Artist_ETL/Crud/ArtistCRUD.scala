package Artist_ETL.Crud

import Artist_ETL.modelClass.Artist
import Artist_ETL.config.ConfigTrait
import org.slf4j.LoggerFactory

import scala.util.Using

class ArtistCRUD {

  private val logger = LoggerFactory.getLogger(getClass)

  def createArtistTable(db: ConfigTrait): Boolean = {
    val createTableSQL =
      """
      IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='Artist' AND xtype='U')
      CREATE TABLE Artist (
        user_id NVARCHAR(500),
        rank NVARCHAR(500),
        artist_name NVARCHAR(500),
        playcount NVARCHAR(500),
        mbid NVARCHAR(500)
      );
      """

    Using.resource(db.getConnection) { conn =>
      val stmt = conn.createStatement()
      stmt.execute(createTableSQL)
      logger.info("Artist table verified/created successfully.")
      stmt.close()
      true
    }
  }

  def insertArtists(artists: List[Artist], db: ConfigTrait): (Int, Int) = {
    var successCount = 0
    var errorCount = 0

    if (artists.isEmpty) {
      logger.info("Artist list is empty")
      return (0, 0)
    }

    Using.resource(db.getConnection) { conn =>
      conn.setAutoCommit(false)
      val insertSQL =
        """
        INSERT INTO Artist (user_id, rank, artist_name, playcount, mbid)
        VALUES (?, ?, ?, ?, ?)
        """

      Using.resource(conn.prepareStatement(insertSQL)) { ps =>
        artists.foreach { artist =>
          try {
            ps.setString(1, artist.user_id)
            ps.setString(2, artist.rank)
            ps.setString(3, artist.artist_name)
            ps.setString(4, artist.playcount)
            ps.setString(5, artist.mbid)
            ps.addBatch()
            successCount += 1
          } catch {
            case ex: Exception =>
              errorCount += 1
              logger.error(s"Error preparing batch for ${artist.user_id}: ${ex.getMessage}")
          }
        }
        try {
          ps.executeBatch();
          conn.commit()
        } catch {
          case e: Exception =>
            conn.rollback()
            logger.error(s"Failed to execute batch : ${e.getMessage}")
        }
      }
    }

    logger.info(s"Inserted $successCount records, $errorCount failed.")
    (successCount, errorCount)
  }

  def updateArtist(db: ConfigTrait): Int = {
    var updatedCount = 0
    val updateSQL =
      """
      UPDATE Artist
      SET playcount = '1000'
      """

    Using.resource(db.getConnection) { conn =>
      val prepareStmt = conn.prepareStatement(updateSQL)

      updatedCount = prepareStmt.executeUpdate()
    }
    logger.info(s"Updated $updatedCount artist(s).")
    updatedCount
  }


  def  deleteArtist(db: ConfigTrait): Boolean = {
    val deleteSQL =
      """
      DELETE FROM Artist WHERE artist_name = 'Ladytron'
      """

    Using.resource(db.getConnection) { conn =>
      val ps = conn.prepareStatement(deleteSQL)
      val res = ps.execute()
      logger.info(s"Deleted artist with artist_name = Ladytron")
      res
    }

  }

}
