# Rulare DUDE din PowerShell (Java 17+)
$ErrorActionPreference = "Stop"

$scriptRoot = Split-Path -Parent $MyInvocation.MyCommand.Path
$dudeRoot = Join-Path $scriptRoot "dude"

if (-not (Test-Path $dudeRoot)) {
	Write-Error "Folderul A1\dude nu exista."
}

Set-Location $dudeRoot

$required = @(
	"classes",
	"liquidlnf.jar",
	"intellij.jar",
	"memoria.jar",
	"metrics.jar",
	"common.jar",
	"dude.jar",
	"java2html.jar",
	"recoder.jar"
)

$missing = $required | Where-Object { -not (Test-Path (Join-Path $dudeRoot $_)) }
if ($missing.Count -gt 0) {
	Write-Host "Lipsesc dependinte DUDE:" -ForegroundColor Red
	$missing | ForEach-Object { Write-Host " - $_" }
	exit 1
}

$cpEntries = @(
	".\\classes",
	".\\liquidlnf.jar",
	".\\intellij.jar",
	".\\memoria.jar",
	".\\metrics.jar",
	".\\common.jar",
	".\\dude.jar",
	".\\java2html.jar",
	".\\recoder.jar"
)

# Include optional legacy runtime jars only if available.
if (Test-Path ".\\jre1502\\lib\\tools.jar") {
	$cpEntries = @(".\\jre1502\\lib\\tools.jar") + $cpEntries
}
if (Test-Path ".\\jre1502\\lib\\rt.jar") {
	$cpEntries = @(".\\jre1502\\lib\\rt.jar") + $cpEntries
}

$classpath = $cpEntries -join ";"

java --add-exports=java.desktop/sun.awt.shell=ALL-UNNAMED -Xms256m -Xmx1536m -classpath $classpath lrg.dude.gui.GUIStarter
