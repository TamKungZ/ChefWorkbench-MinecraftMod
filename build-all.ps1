$ErrorActionPreference = "Stop"

$root = Split-Path -Parent $MyInvocation.MyCommand.Path
$project = Join-Path $root "forge-1.20.1"
$sharedGradleHome = if ($env:GRADLE_USER_HOME) {
    $env:GRADLE_USER_HOME
} else {
    Join-Path $root ".gradle-user-home"
}

New-Item -ItemType Directory -Force $sharedGradleHome | Out-Null

$preferredJdks = @(
    "G:\Java\JDK\temurin-jdk-17.0.18+8",
    "G:\Java\JDK\zulu17.62.17-ca-jdk17.0.17-win_x64",
    "G:\Java\JDK\jdk-17.0.3.1"
)

function Get-JavaMajor {
    param([string]$JavaHome)

    $java = Join-Path $JavaHome "bin\java.exe"
    if (-not (Test-Path $java)) {
        return $null
    }

    $startInfo = [System.Diagnostics.ProcessStartInfo]::new()
    $startInfo.FileName = $java
    $startInfo.Arguments = "-version"
    $startInfo.UseShellExecute = $false
    $startInfo.RedirectStandardError = $true
    $startInfo.RedirectStandardOutput = $true
    $startInfo.CreateNoWindow = $true

    $process = [System.Diagnostics.Process]::new()
    $process.StartInfo = $startInfo
    [void]$process.Start()
    $versionOutput = $process.StandardError.ReadLine()
    if (-not $versionOutput) {
        $versionOutput = $process.StandardOutput.ReadLine()
    }
    $process.WaitForExit()

    if ($versionOutput -match 'version "1\.(\d+)') {
        return [int]$Matches[1]
    }
    if ($versionOutput -match 'version "(\d+)') {
        return [int]$Matches[1]
    }

    return $null
}

$candidates = [System.Collections.Generic.List[string]]::new()
$preferredJdks | ForEach-Object { $candidates.Add($_) }

if ($env:JAVA_HOME) {
    $candidates.Add($env:JAVA_HOME)
}

Get-Command java.exe -All -ErrorAction SilentlyContinue | ForEach-Object {
    $candidates.Add((Split-Path -Parent (Split-Path -Parent $_.Source)))
}

$javaHome = $candidates |
    Where-Object { $_ -and (Test-Path $_) -and (Get-JavaMajor $_) -eq 17 } |
    Select-Object -First 1

if (-not $javaHome) {
    throw "Java 17 JDK was not found. Install it or set JAVA_HOME."
}

$env:JAVA_HOME = $javaHome
$env:PATH = "$(Join-Path $javaHome 'bin');$env:PATH"
$env:GRADLE_USER_HOME = $sharedGradleHome

Write-Host "Java 17: $javaHome"
Write-Host "Building Forge 1.20.1..."

Push-Location $project
try {
    & .\gradlew.bat build --no-daemon
    if ($LASTEXITCODE -ne 0) {
        throw "Forge 1.20.1 build failed with exit code $LASTEXITCODE."
    }
}
finally {
    Pop-Location
}

Write-Host "Build completed successfully."
