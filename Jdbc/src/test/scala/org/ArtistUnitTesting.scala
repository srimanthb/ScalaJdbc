package org

import org.mockito.scalatest.MockitoSugar
import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers
import Artist_ETL.config.ConfigurationObject

import java.sql.{Connection, SQLException}

class ArtistUnitTesting extends AnyFlatSpec with Matchers with MockitoSugar {

  val mockConn: Connection = mock[Connection]
  val mockConf: ConfigurationObject.type = mock[ConfigurationObject.type]

  "ConfigurationObject" should "get connection" in {
    when(mockConf.getConnection).thenReturn(mockConn)

    val result = mockConf.getConnection

    result shouldBe mockConn
  }

  "ConfigurationObject" should "throw SQLException when connection fails" in {
    when(mockConf.getConnection).thenThrow(new SQLException("Connection not established"))

    val exception = intercept[SQLException] {
      mockConf.getConnection
    }
    exception.getMessage should include("Connection not established")
  }

}
