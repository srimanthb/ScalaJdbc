package org

import Artist_ETL.Crud.ArtistCRUD
import Artist_ETL.config.ConfigurationObject
import org.mockito.ArgumentMatchers.anyString
import org.mockito.scalatest.MockitoSugar
import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers

import java.sql.{Connection, PreparedStatement}

class UpdateANdDeleteTest extends AnyFlatSpec with Matchers with MockitoSugar {

  val mockDb: ConfigurationObject.type = mock[ConfigurationObject.type]
  val mockConnection: Connection = mock[Connection]
  val mockPreparedStatement: PreparedStatement = mock[PreparedStatement]
  "ArtistCRUD.updateArtists" should "successfully update artists" in {

    when(mockDb.getConnection).thenReturn(mockConnection)
    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement)
    when(mockPreparedStatement.executeUpdate()).thenReturn(5)
    doNothing.when(mockConnection).close()

    val update = new ArtistCRUD().updateArtist(mockDb)

    update shouldBe 5

  }

  "ArtistCRUD.updateArtists" should "return nothing " in {
    when(mockPreparedStatement.executeUpdate()).thenReturn(0)
    val res = new ArtistCRUD().updateArtist(mockDb)
    res shouldBe 0

  }
  "ArtistCRUD.deleteArtists" should "successfully delete data " in {

    when(mockDb.getConnection).thenReturn(mockConnection)
    when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement)
    when(mockPreparedStatement.execute()).thenReturn(true)
    doNothing.when(mockConnection).close()

    val delete = new ArtistCRUD().deleteArtist(mockDb)

    delete shouldBe true

  }


}