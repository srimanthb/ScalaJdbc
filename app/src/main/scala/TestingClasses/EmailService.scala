package TestingClasses

trait EmailService {
  def send(email : String) : Unit

}
class UserService(emailService: EmailService) {
  def userEmail(mail : String) = {
    emailService.send(mail)
  }
}

