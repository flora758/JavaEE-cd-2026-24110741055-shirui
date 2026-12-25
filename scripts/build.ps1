# Build the app into build\webapp without Maven.
# Usage (from repo root): powershell -ExecutionPolicy Bypass -File scripts\build.ps1
# Produce a deployable WAR as well: powershell -ExecutionPolicy Bypass -File scripts\build.ps1 -War
param([switch]$War)
$ErrorActionPreference = "Stop"

$root = Split-Path -Parent $PSScriptRoot
$src = Join-Path $root "src"
$webapp = Join-Path $root "webapp"
$build = Join-Path $root "build"
$classes = Join-Path $build "classes"
$outWebapp = Join-Path $build "webapp"

if ($env:JAVA_HOME) {
    $javac = Join-Path $env:JAVA_HOME "bin\javac.exe"
} else {
    $cmd = Get-Command javac.exe -ErrorAction SilentlyContinue
    if (-not $cmd) { throw "javac was not found. Install JDK 8 or JDK 11, set JAVA_HOME, or add javac to PATH." }
    $javac = $cmd.Source
}
if (-not (Test-Path $javac)) { throw "javac not found: $javac" }

if (Test-Path $build) { Remove-Item $build -Recurse -Force }
New-Item -ItemType Directory -Path $classes -Force | Out-Null

$sources = Get-ChildItem -Path $src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
if (-not $sources) { throw "No Java sources found under src." }

$libs = Get-ChildItem -Path (Join-Path $webapp "WEB-INF\lib") -Filter *.jar | ForEach-Object { $_.FullName }
$classpath = (($libs + (Join-Path $root "lib\javax.servlet-api-4.0.1.jar")) -join ";")

& $javac -encoding UTF-8 -source 1.8 -target 1.8 -cp $classpath -d $classes $sources
if ($LASTEXITCODE -ne 0) { throw "Compilation failed. Check the javac output above." }

Copy-Item (Join-Path $src "struts.xml") (Join-Path $classes "struts.xml") -Force
Copy-Item (Join-Path $src "db.properties") (Join-Path $classes "db.properties") -Force
Copy-Item $webapp $outWebapp -Recurse -Force
Copy-Item (Join-Path $classes "*") (Join-Path $outWebapp "WEB-INF\classes") -Recurse -Force

Write-Host "Build complete: $outWebapp"

if ($War) {
    $jar = Join-Path (Split-Path -Parent $javac) "jar.exe"
    if (-not (Test-Path $jar)) { throw "jar.exe not found next to javac: $jar" }
    $warPath = Join-Path $build "struts.war"
    & $jar cf $warPath -C $outWebapp .
    if ($LASTEXITCODE -ne 0) { throw "WAR packaging failed." }
    Write-Host "WAR: $warPath"
}

Write-Host "Next: copy build\webapp to Tomcat 9 webapps\<context> and start Tomcat."
