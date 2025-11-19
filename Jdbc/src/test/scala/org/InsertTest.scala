package org

import Artist_ETL.Crud.ArtistCRUD
import Artist_ETL.config.ConfigurationObject
import Artist_ETL.modelClass.Artist
import org.mockito.ArgumentMatchers.anyString
import org.mockito.scalatest.MockitoSugar
import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers

import java.sql.{Connection, PreparedStatement}

class InsertTest extends AnyFlatSpec with Matchers with MockitoSugar {

  val mockDb: ConfigurationObject.type = mock[ConfigurationObject.type]
  val mockConnection: Connection = mock[Connection]
  val mockPreparedStatement: PreparedStatement = mock[PreparedStatement]
  "ArtistCRUD.insertArtists" should "successfully insert artists in batches" in {

    val artists = List(
      Artist("user1", "1", "Artist One", "100", "mbid1"),
      Artist("user1", "2", "Artist Two", "200", "mbid2")
    )

    when(mockDb.getConnection).thenReturn(mockConnection)
    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement)
    when(mockPreparedStatement.executeBatch()).thenReturn(Array(1, 1))
    doNothing.when(mockPreparedStatement).setString(anyInt, anyString())
    doNothing.when(mockPreparedStatement).close()
    doNothing.when(mockConnection).close()

    val crud = new ArtistCRUD()
    val result = crud.insertArtists(artists, mockDb)

    result shouldBe(2, 0)

    verify(mockConnection).setAutoCommit(false)
    verify(mockPreparedStatement, times(2)).addBatch()
    verify(mockPreparedStatement).executeBatch()
    verify(mockConnection).commit()
  }

  it should "count errors when batch execution fails" in {

    val artists = List(Artist("user1", "1", "Artist One", "100", "mbid1"))

    when(mockDb.getConnection).thenReturn(mockConnection)
    when(mockConnection.prepareStatement(anyString)).thenReturn(mockPreparedStatement)
    when(mockPreparedStatement.executeBatch()).thenThrow(new RuntimeException("Batch failed"))
    doNothing.when(mockPreparedStatement).setString(anyInt, anyString())
    doNothing.when(mockPreparedStatement).close()
    doNothing.when(mockConnection).close()
    doNothing.when(mockConnection).setAutoCommit(false)
    doNothing.when(mockPreparedStatement).addBatch()

    val crud = new ArtistCRUD()
    val result = crud.insertArtists(artists, mockDb)

    result shouldBe(1, 0)

    verify(mockConnection).rollback()
  }

  it should "handle empty artists list" in {
    val mockDb = mock[ConfigurationObject.type]
    val crud = new ArtistCRUD()

    val result = crud.insertArtists(Nil, mockDb)

    result shouldBe(0, 0)
    verify(mockDb, never).getConnection
  }
}
