<#
.SYNOPSIS
    Seed de imagens dos controles via API Quarkus -> SeaweedFS.
    Gera imagens de produto com .NET Drawing no estilo da loja.
    Execute APOS: docker compose up -d  E  ./mvnw quarkus:dev
#>

param(
    [string]$ApiUrl = "http://localhost:8080",
    [string]$Login  = "admin",
    [string]$Senha  = "123456"
)

$ErrorActionPreference = "Stop"
Add-Type -AssemblyName System.Drawing
Add-Type -AssemblyName System.Net.Http

function Write-Ok  { param($m) Write-Host $m -ForegroundColor Green  }
function Write-Err { param($m) Write-Host $m -ForegroundColor Red    }
function Write-Inf { param($m) Write-Host $m -ForegroundColor Cyan   }
function Write-Wrn { param($m) Write-Host $m -ForegroundColor Yellow }

Write-Inf "=================================================="
Write-Inf "  PRESSTART - Seed de Imagens (SeaweedFS)"
Write-Inf "  API: $ApiUrl"
Write-Inf "=================================================="

# ── 1) Autenticar ─────────────────────────────────────────────────────────────
Write-Host ""
Write-Inf "[1/3] Autenticando como '$Login'..."

$authBody = @{ login = $Login; senha = $Senha } | ConvertTo-Json
try {
    $authResp = Invoke-RestMethod -Uri "$ApiUrl/auth" -Method POST `
        -ContentType "application/json" -Body $authBody
    $TOKEN = $authResp.token
    if (-not $TOKEN) { throw "Token nao encontrado." }
    Write-Ok "  OK - $($authResp.nome) [$($authResp.perfil)]"
} catch {
    Write-Err "  FALHA: $_"
    exit 1
}

# ── 2) Funcao de geracao de imagem (System.Drawing, PS 5.1 safe) ──────────────
function New-ProductImage {
    param(
        [string]$NomeProduto,
        [string]$Marca,
        [string]$Plataforma,
        [string]$Cor,
        [string]$Preco,
        [string]$AccentHex = "FFE600",
        [int]$W = 800,
        [int]$H = 600
    )

    # Converte hex -> Color
    [int]$ar = [Convert]::ToInt32($AccentHex.Substring(0,2), 16)
    [int]$ag = [Convert]::ToInt32($AccentHex.Substring(2,2), 16)
    [int]$ab = [Convert]::ToInt32($AccentHex.Substring(4,2), 16)
    $accent  = [System.Drawing.Color]::FromArgb(255, $ar, $ag, $ab)
    $accent60= [System.Drawing.Color]::FromArgb(60,  $ar, $ag, $ab)
    $accent30= [System.Drawing.Color]::FromArgb(30,  $ar, $ag, $ab)
    $bg1     = [System.Drawing.Color]::FromArgb(255,  14, 11, 26)
    $bg2     = [System.Drawing.Color]::FromArgb(255,  22, 18, 42)
    $white   = [System.Drawing.Color]::FromArgb(255, 255,253,242)
    $gray    = [System.Drawing.Color]::FromArgb(180, 176,168,196)

    $bmp = New-Object System.Drawing.Bitmap($W, $H)
    $g   = [System.Drawing.Graphics]::FromImage($bmp)
    $g.SmoothingMode     = [System.Drawing.Drawing2D.SmoothingMode]::AntiAlias
    $g.TextRenderingHint = [System.Drawing.Text.TextRenderingHint]::AntiAlias

    # Background
    $rect = New-Object System.Drawing.Rectangle(0, 0, $W, $H)
    $grad = New-Object System.Drawing.Drawing2D.LinearGradientBrush(
        $rect, $bg1, $bg2,
        [System.Drawing.Drawing2D.LinearGradientMode]::ForwardDiagonal
    )
    $g.FillRectangle($grad, 0, 0, $W, $H)
    $grad.Dispose()

    # Pontos de grade
    $dotB = New-Object System.Drawing.SolidBrush([System.Drawing.Color]::FromArgb(15,255,255,255))
    [int]$gx = 24
    while ($gx -lt $W) {
        [int]$gy = 24
        while ($gy -lt $H) {
            $g.FillEllipse($dotB, $gx, $gy, 2, 2)
            $gy += 28
        }
        $gx += 28
    }
    $dotB.Dispose()

    # Faixa accent no topo
    $topB = New-Object System.Drawing.SolidBrush($accent)
    $g.FillRectangle($topB, 0, 0, $W, 5)
    $topB.Dispose()

    # ── Silhueta simplificada do controle (formas basicas) ─────────────────
    [int]$cx = $W / 2
    [int]$cy = $H / 2 - 30

    # Corpo central
    $bodyB = New-Object System.Drawing.SolidBrush($accent30)
    $bodyRect = New-Object System.Drawing.Rectangle(($cx - 130), ($cy - 55), 260, 110)
    $g.FillEllipse($bodyB, $bodyRect)
    $bodyB.Dispose()

    $bodyP = New-Object System.Drawing.Pen($accent60, 2)
    $g.DrawEllipse($bodyP, $bodyRect)
    $bodyP.Dispose()

    # Grip esquerdo
    $gripLB = New-Object System.Drawing.SolidBrush($accent30)
    $gripL  = New-Object System.Drawing.Rectangle(($cx - 150), ($cy + 20), 60, 80)
    $g.FillEllipse($gripLB, $gripL)
    $gripLB.Dispose()
    $gripLP = New-Object System.Drawing.Pen($accent60, 2)
    $g.DrawEllipse($gripLP, $gripL)
    $gripLP.Dispose()

    # Grip direito
    $gripRB = New-Object System.Drawing.SolidBrush($accent30)
    $gripR  = New-Object System.Drawing.Rectangle(($cx + 90), ($cy + 20), 60, 80)
    $g.FillEllipse($gripRB, $gripR)
    $gripRB.Dispose()
    $gripRP = New-Object System.Drawing.Pen($accent60, 2)
    $g.DrawEllipse($gripRP, $gripR)
    $gripRP.Dispose()

    # D-pad
    $dB = New-Object System.Drawing.SolidBrush($accent60)
    $g.FillRectangle($dB, ($cx - 95), ($cy + 5), 8, 24)
    $g.FillRectangle($dB, ($cx - 107), ($cy + 13), 32, 8)
    $dB.Dispose()

    # Botoes (triangulo/circulo/X/quadrado estilo PS)
    $btnB = New-Object System.Drawing.SolidBrush($accent)
    $g.FillEllipse($btnB, ($cx + 55), ($cy - 15), 14, 14)  # cima
    $g.FillEllipse($btnB, ($cx + 75), ($cy + 5),  14, 14)  # direita
    $g.FillEllipse($btnB, ($cx + 55), ($cy + 25), 14, 14)  # baixo
    $g.FillEllipse($btnB, ($cx + 35), ($cy + 5),  14, 14)  # esquerda
    $btnB.Dispose()

    # Analogicos
    $anaB = New-Object System.Drawing.SolidBrush($accent60)
    $g.FillEllipse($anaB, ($cx - 70), ($cy - 20), 28, 28)
    $g.FillEllipse($anaB, ($cx + 42), ($cy + 30), 28, 28)
    $anaB.Dispose()
    $anaP = New-Object System.Drawing.Pen($accent, 1)
    $g.DrawEllipse($anaP, ($cx - 70), ($cy - 20), 28, 28)
    $g.DrawEllipse($anaP, ($cx + 42), ($cy + 30), 28, 28)
    $anaP.Dispose()

    # ── Painel inferior ────────────────────────────────────────────────────
    # Linha divisora
    $lineP = New-Object System.Drawing.Pen([System.Drawing.Color]::FromArgb(100, $ar, $ag, $ab), 1)
    $g.DrawLine($lineP, 40, ($H - 105), ($W - 40), ($H - 105))
    $lineP.Dispose()

    # Badge de marca (canto sup esq)
    $badgeB = New-Object System.Drawing.SolidBrush([System.Drawing.Color]::FromArgb(50, $ar, $ag, $ab))
    $g.FillRectangle($badgeB, 24, 18, 170, 30)
    $badgeB.Dispose()
    $badgeP = New-Object System.Drawing.Pen([System.Drawing.Color]::FromArgb(140, $ar, $ag, $ab), 1)
    $badgeRect = New-Object System.Drawing.Rectangle(24, 18, 170, 30)
    $g.DrawRectangle($badgeP, $badgeRect)
    $badgeP.Dispose()

    # Textos
    $fMarca = New-Object System.Drawing.Font("Arial", 10, [System.Drawing.FontStyle]::Bold)
    $bAccent = New-Object System.Drawing.SolidBrush($accent)
    $g.DrawString($Marca.ToUpper(), $fMarca, $bAccent, 32, 24)
    $fMarca.Dispose(); $bAccent.Dispose()

    $fPlat = New-Object System.Drawing.Font("Arial", 10, [System.Drawing.FontStyle]::Bold)
    $bGray = New-Object System.Drawing.SolidBrush($gray)
    $platSz = $g.MeasureString($Plataforma, $fPlat)
    $g.DrawString($Plataforma, $fPlat, $bGray, ($W - [int]$platSz.Width - 28), 24)
    $fPlat.Dispose(); $bGray.Dispose()

    $fNome = New-Object System.Drawing.Font("Arial", 20, [System.Drawing.FontStyle]::Bold)
    $bWhite = New-Object System.Drawing.SolidBrush($white)
    $nomeRect = New-Object System.Drawing.RectangleF(40, ($H - 98), ($W - 80), 46)
    $sf = New-Object System.Drawing.StringFormat
    $sf.Trimming = [System.Drawing.StringTrimming]::EllipsisWord
    $g.DrawString($NomeProduto, $fNome, $bWhite, $nomeRect, $sf)
    $fNome.Dispose(); $bWhite.Dispose(); $sf.Dispose()

    $fInfo = New-Object System.Drawing.Font("Arial", 12)
    $bGray2 = New-Object System.Drawing.SolidBrush($gray)
    $bAccent2 = New-Object System.Drawing.SolidBrush($accent)
    $g.DrawString($Cor, $fInfo, $bGray2, 40, ($H - 55))
    $precoSz = $g.MeasureString($Preco, $fInfo)
    $g.DrawString($Preco, $fInfo, $bAccent2, ($W - [int]$precoSz.Width - 40), ($H - 55))
    $fInfo.Dispose(); $bGray2.Dispose(); $bAccent2.Dispose()

    $g.Dispose()
    return $bmp
}

# ── 3) Upload multipart (PS 5.1 compativel) ────────────────────────────────────
function Invoke-UploadImagem {
    param([string]$Token, [long]$IdControle, [string]$FilePath, [string]$FileName)
    $client = New-Object System.Net.Http.HttpClient
    $client.DefaultRequestHeaders.Add("Authorization", "Bearer $Token")
    try {
        $mp  = New-Object System.Net.Http.MultipartFormDataContent
        $idc = New-Object System.Net.Http.StringContent ($IdControle.ToString())
        $mp.Add($idc, "idControle")
        $bytes = [System.IO.File]::ReadAllBytes($FilePath)
        $bc    = New-Object System.Net.Http.ByteArrayContent (, $bytes)
        $bc.Headers.ContentType = [System.Net.Http.Headers.MediaTypeHeaderValue]::Parse("image/jpeg")
        $mp.Add($bc, "file", $FileName)
        $meth = New-Object System.Net.Http.HttpMethod "PATCH"
        $req  = New-Object System.Net.Http.HttpRequestMessage ($meth, "$ApiUrl/controles/image/upload")
        $req.Content = $mp
        $resp = $client.SendAsync($req).GetAwaiter().GetResult()
        if (-not $resp.IsSuccessStatusCode) {
            $body = $resp.Content.ReadAsStringAsync().GetAwaiter().GetResult()
            throw "HTTP $([int]$resp.StatusCode) - $body"
        }
        return [int]$resp.StatusCode
    } finally { $client.Dispose() }
}

# ── 4) Dados dos 15 controles ─────────────────────────────────────────────────
$CONTROLES = @(
    @{ Id=1;  Nome="Xbox Wireless Controller";  Marca="Microsoft Xbox";   Plat="Xbox Series X|S";     Cor="Carbon Black";          Preco="R$ 379,90";  Accent="7FBA00" }
    @{ Id=2;  Nome="DualSense";                 Marca="Sony PlayStation"; Plat="PlayStation 5";        Cor="Galactic Purple";        Preco="R$ 469,90";  Accent="9B59B6" }
    @{ Id=3;  Nome="Switch Pro Controller";     Marca="Nintendo";         Plat="Nintendo Switch";      Cor="Smash Black Edition";    Preco="R$ 499,90";  Accent="E4000F" }
    @{ Id=4;  Nome="DualSense";                 Marca="Sony PlayStation"; Plat="PlayStation 5";        Cor="Midnight Black";         Preco="R$ 469,90";  Accent="FFE600" }
    @{ Id=5;  Nome="DualSense";                 Marca="Sony PlayStation"; Plat="PlayStation 5";        Cor="Cosmic Red";             Preco="R$ 469,90";  Accent="E74C3C" }
    @{ Id=6;  Nome="DualSense";                 Marca="Sony PlayStation"; Plat="PlayStation 5";        Cor="Stellar Blue";           Preco="R$ 469,90";  Accent="3498DB" }
    @{ Id=7;  Nome="DualSense";                 Marca="Sony PlayStation"; Plat="PlayStation 5";        Cor="Nova Pink";              Preco="R$ 489,90";  Accent="FF69B4" }
    @{ Id=8;  Nome="DualSense Edge";            Marca="Sony PlayStation"; Plat="PlayStation 5";        Cor="Midnight Black";         Preco="R$ 1.099,90";Accent="FF1A8C" }
    @{ Id=9;  Nome="DualShock 4";               Marca="Sony PlayStation"; Plat="PlayStation 4";        Cor="Glacier White";          Preco="R$ 349,90";  Accent="BDC3C7" }
    @{ Id=10; Nome="Xbox Wireless Controller";  Marca="Microsoft Xbox";   Plat="Xbox Series X|S";     Cor="Robot White";            Preco="R$ 379,90";  Accent="FFFFFF" }
    @{ Id=11; Nome="Xbox Wireless Controller";  Marca="Microsoft Xbox";   Plat="Xbox Series X|S";     Cor="Shock Blue";             Preco="R$ 379,90";  Accent="00E5FF" }
    @{ Id=12; Nome="Xbox Elite Wireless S2";    Marca="Microsoft Xbox";   Plat="Xbox Series X|S";     Cor="Carbon Black";           Preco="R$ 1.149,90";Accent="FFE600" }
    @{ Id=13; Nome="Switch Pro Controller";     Marca="Nintendo";         Plat="Nintendo Switch";      Cor="Midnight Black";         Preco="R$ 449,90";  Accent="E4000F" }
    @{ Id=14; Nome="Joy-Con (L)+(R)";           Marca="Nintendo";         Plat="Nintendo Switch";      Cor="Neon Red / Neon Blue";   Preco="R$ 389,90";  Accent="00BFFF" }
    @{ Id=15; Nome="8BitDo Pro 2";              Marca="8BitDo";           Plat="PC / Nintendo Switch"; Cor="Classic Grey";           Preco="R$ 349,90";  Accent="4FC3F7" }
)

# ── 5) Encoder JPEG (reutilizado) ─────────────────────────────────────────────
$jpegEncoder = [System.Drawing.Imaging.ImageCodecInfo]::GetImageEncoders() |
               Where-Object { $_.MimeType -eq "image/jpeg" } | Select-Object -First 1
$encParams = New-Object System.Drawing.Imaging.EncoderParameters(1)
$encParams.Param[0] = New-Object System.Drawing.Imaging.EncoderParameter(
    [System.Drawing.Imaging.Encoder]::Quality, [long]90
)

# ── 6) Gerar e enviar ─────────────────────────────────────────────────────────
Write-Host ""
Write-Inf "[2/3] Gerando imagens e enviando para SeaweedFS..."
Write-Host ""

$countOk = 0; $countFail = 0

foreach ($ctrl in $CONTROLES) {
    Write-Host "  [id=$($ctrl.Id)] " -NoNewline
    Write-Wrn "$($ctrl.Nome) | $($ctrl.Cor)"

    $tmp = [System.IO.Path]::Combine($env:TEMP, "presstart_$($ctrl.Id).jpg")
    try {
        Write-Host "    Gerando..." -NoNewline
        $bmp = New-ProductImage `
            -NomeProduto $ctrl.Nome -Marca $ctrl.Marca `
            -Plataforma  $ctrl.Plat -Cor   $ctrl.Cor `
            -Preco       $ctrl.Preco -AccentHex $ctrl.Accent
        $bmp.Save($tmp, $jpegEncoder, $encParams)
        $bmp.Dispose()
        Write-Ok " OK ($([math]::Round((Get-Item $tmp).Length/1024)) KB)"

        Write-Host "    Upload..." -NoNewline
        $st = Invoke-UploadImagem -Token $TOKEN -IdControle $ctrl.Id `
                  -FilePath $tmp -FileName "controle_$($ctrl.Id).jpg"
        Write-Ok " OK (HTTP $st)"
        $countOk++
    } catch {
        Write-Err " FALHOU: $_"
        $countFail++
    } finally {
        if (Test-Path $tmp -ErrorAction SilentlyContinue) { Remove-Item $tmp -Force -ErrorAction SilentlyContinue }
    }
    Write-Host ""
}

Write-Inf "=================================================="
if ($countFail -eq 0) {
    Write-Ok "  Concluido! $countOk/$($CONTROLES.Count) imagens enviadas."
    Write-Ok "  Acesse http://localhost:4200/loja para ver os produtos!"
} else {
    Write-Ok "  Sucesso: $countOk   Falhas: $countFail"
}
Write-Inf "=================================================="
