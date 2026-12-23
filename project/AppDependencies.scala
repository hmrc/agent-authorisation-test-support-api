import play.sbt.PlayImport.ws
import sbt.*

object AppDependencies {

  private val bootstrapVersion: String = "10.10.0"
  private val playVersion: String = "play-30"

  val compile: Seq[ModuleID] = Seq(
    ws,
    "uk.gov.hmrc"        %% s"bootstrap-backend-$playVersion" % bootstrapVersion,
    "org.playframework"  %% "play-json"                       % "3.0.6",
    "uk.gov.hmrc"        %% s"domain-$playVersion"            % "11.0.0"
  )

  val test: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"        %% s"bootstrap-test-$playVersion"    % bootstrapVersion % Test
  )
}
