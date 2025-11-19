package integrationTest

import Artist_ETL.modelClass.Artist

object CreateAndInsertDummyData {


  val createTableSQL: String =
    """
        CREATE TABLE Artist (
        user_id NVARCHAR(500),
        rank NVARCHAR(500),
        artist_name NVARCHAR(500),
        playcount NVARCHAR(500),
        mbid NVARCHAR(500)
        );
      |""".stripMargin


  val artists = List(
    Artist("1", "10", "Artist1", "100", "mbid1"),
    Artist("2", "20", "Artist2", "200", "mbid2")
  )


}
