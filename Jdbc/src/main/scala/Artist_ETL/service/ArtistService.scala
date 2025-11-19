package Artist_ETL.service

import Artist_ETL.Crud.ArtistCRUD
import Artist_ETL.config.ConfigurationObject
import Artist_ETL.modelClass.Artist
import com.github.tototoshi.csv.CSVReader
import org.slf4j.LoggerFactory

import scala.util.Using

class ArtistService {

  private val crud = new ArtistCRUD()
  private val logger = LoggerFactory.getLogger(getClass)

  def readCSVAndInsert(batchSize: Int, db: ConfigurationObject.type): (Int, Int) = {
    logger.info(s"Processing CSV file at: ${db.path}")

    var successCount = 0
    var errorCount = 0
    var currentBatch = List.empty[Artist]

    Using.resource(CSVReader.open(new java.io.File(db.path))) { reader =>
      val records = reader.iteratorWithHeaders

      while (records.hasNext) {
        try {
          val row = records.next()
          val artist = Artist(
            user_id = row.getOrElse("user_id", ""),
            rank = row.getOrElse("rank", ""),
            artist_name = row.getOrElse("artist_name", ""),
            playcount = row.getOrElse("playcount", ""),
            mbid = row.getOrElse("mbid", "")
          )

          currentBatch = artist :: currentBatch

          successCount += 1
          if (successCount % batchSize == 0) {
            crud.insertArtists(currentBatch.reverse, db)
            currentBatch = List.empty[Artist]
            logger.info(s"Inserted $successCount records so far...")
          }
        } catch {

          case e: Exception =>
            errorCount += 1
            e.printStackTrace()

        }

      }

      if (currentBatch.nonEmpty) {
        val (success, errors) = crud.insertArtists(currentBatch, db)
        successCount += success
        errorCount += errors
      }


      logger.info(s"Import completed: $successCount inserted, $errorCount errors")
      (successCount, errorCount)
    }
  }
}
