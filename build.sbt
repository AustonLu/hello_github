ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "2.13.18"

// Set UTF-8 encoding for JVM to fix Windows firtool Unicode issues
javaOptions ++= Seq(
  "-Dfile.encoding=UTF-8",
  "-Dsun.jnu.encoding=UTF-8"
)

libraryDependencies += "org.chipsalliance" %% "chisel" % "7.5.0"

libraryDependencies += compilerPlugin(
  "org.chipsalliance" % s"chisel-plugin_${scalaVersion.value}" % "7.5.0"
)

libraryDependencies += "edu.berkeley.cs" %% "chiseltest" % "6.0.0"

