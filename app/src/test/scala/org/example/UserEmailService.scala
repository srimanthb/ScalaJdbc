package org.example

import TestingClasses.{EmailService, UserService}

import org.mockito.scalatest.MockitoSugar
import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers

class UserEmailService extends AnyFlatSpec with Matchers with MockitoSugar{

  "UserService" should "send an email to " in {
    val mockEmail = mock[EmailService]
    val service = new UserService(mockEmail)

    service.userEmail("hello@gmail.com")

    verify(mockEmail).send("hello@gmail.com")
    verify(mockEmail,times(1)).send(any[String])

    "EmailService" should "send email to " in{
      val mockEmail = mock[EmailService]
//      doAnswer(invocation.  => {
//        val args = invocation.getArgument
//        println(s"sending email to ${args}")
//        true
//      }).when(mockEmail).send(any[String])
    }

  }

}
