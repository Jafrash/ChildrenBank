# build.ps1 - compile sources and create a runnable jar without Maven
param(
    [switch]$Run
)

$root = Split-Path -Parent $MyInvocation.MyCommand.Definition
$src = Join-Path $root 'src\main\java'
$out = Join-Path $root 'out'

if (Test-Path $out) { Remove-Item $out -Recurse -Force }
New-Item -ItemType Directory -Path $out | Out-Null

$files = Get-ChildItem -Path $src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
if (-not $files) { Write-Error "No Java source files found under $src"; exit 1 }

Write-Host "Compiling Java sources..."
javac -d $out $files
if ($LASTEXITCODE -ne 0) { Write-Error "Compilation failed"; exit $LASTEXITCODE }

$manifest = Join-Path $root 'manifest.txt'
"Main-Class: com.childbank.Main" | Out-File -Encoding ASCII -FilePath $manifest

Write-Host "Creating jar..."
jar cfm childrenbank.jar $manifest -C $out .
if ($LASTEXITCODE -ne 0) { Write-Error "Jar creation failed"; exit $LASTEXITCODE }

Write-Host "Built: $root\childrenbank.jar"

if ($Run) {
    Write-Host "Running..."
    java -jar (Join-Path $root 'childrenbank.jar')
}
