package Artist_ETL.main

import Artist_ETL.Crud.ArtistCRUD
import Artist_ETL.config.ConfigurationObject
import Artist_ETL.service.ArtistService
import org.slf4j.LoggerFactory

object ArtistMain {

  def main(args: Array[String]): Unit = {

    val logger = LoggerFactory.getLogger(getClass)
    logger.info("Starting CSV → SQL Server import process...")

    val service = new ArtistService()
    val crud = new ArtistCRUD()

    crud.createArtistTable(ConfigurationObject)
    val (successCount, failureCount) = service.readCSVAndInsert(batchSize = 20000, ConfigurationObject)

    logger.info(s"Import Completed: $successCount successful, $failureCount failed.")


    logger.info("Updating the values of Artist")
    crud.updateArtist(ConfigurationObject)

    logger.info("Deleting data from Artist")
    crud.deleteArtist(ConfigurationObject)

  }

}