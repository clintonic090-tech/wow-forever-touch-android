$ErrorActionPreference = 'Stop'

$repoDir = Split-Path -Parent $PSScriptRoot
$dest = Join-Path $repoDir 'app\src\main\assets\bundled_components'
$releaseUrl = if ($env:COMPONENTS_URL) { $env:COMPONENTS_URL } else { 'https://github.com/jaredgei/wow-forever-android/releases/download/components-v1' }

$downloads = @(
    @{ Name = 'proton-11.0-90624-arm64ec.wcp'; Url = "$releaseUrl/proton-11.0-90624-arm64ec.wcp" },
    @{ Name = 'dxvk-2.4.1-wow-aarch64-test.wcp'; Url = "$releaseUrl/dxvk-2.4.1-wow-aarch64-test.wcp" },
    @{ Name = 'turnip-wow-scheduler-test.zip'; Url = "$releaseUrl/turnip-wow-scheduler-test.zip" },
    @{ Name = 'turnip-V32-RP6sched.zip'; Url = 'https://raw.githubusercontent.com/arusiasotto/wow-forever-a840/main/driver/turnip-V32-RP6sched.zip' }
)

New-Item -ItemType Directory -Force -Path $dest | Out-Null

foreach ($d in $downloads) {
    $out = Join-Path $dest $d.Name
    if ((Test-Path $out) -and (Get-Item $out).Length -gt 0) {
        Write-Host "have $($d.Name)"
        continue
    }
    Write-Host "Downloading $($d.Name)..."
    curl.exe -fL --retry 3 -o "$out.part" $d.Url
    if ($LASTEXITCODE -ne 0) { throw "Failed to download $($d.Name)" }
    Move-Item -Force "$out.part" $out
}

Write-Host 'Verifying SHA-256 checksums...'
$shaFile = Join-Path $PSScriptRoot 'components.sha256'
$lines = Get-Content $shaFile | Where-Object { $_.Trim() -ne '' }
$ok = $true
foreach ($line in $lines) {
    $parts = $line -split '\s+'
    $expected = $parts[0].ToLower()
    $name = $parts[1].Trim()
    $actual = (Get-FileHash -Algorithm SHA256 (Join-Path $dest $name)).Hash.ToLower()
    if ($actual -eq $expected) {
        Write-Host "OK: $name"
    } else {
        Write-Error "SHA-256 mismatch for $name (expected $expected, got $actual)"
        $ok = $false
    }
}

if (-not $ok) { exit 1 }
Write-Host 'All bundled runtime components verified!'
