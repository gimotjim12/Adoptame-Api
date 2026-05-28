param([string]$Port = "8182")
$base = "http://localhost:$Port"
$results = @()

function Step($name, [scriptblock]$sb) {
    try {
        $out = & $sb
        $script:results += [PSCustomObject]@{ Prueba = $name; Resultado = "OK"; Detalle = "$out" }
    } catch {
        $m = $_.Exception.Message
        if ($_.ErrorDetails.Message) { $m = $_.ErrorDetails.Message }
        $script:results += [PSCustomObject]@{ Prueba = $name; Resultado = "FAIL"; Detalle = $m }
    }
}

$email = "crud.$(Get-Random)@test.com"
$uid = $null; $tid = $null; $mid = $null; $iid = $null; $uid2 = $null; $sid = $null; $aid = $null

Step "Usuario CREATE" {
    $r = Invoke-RestMethod -Uri "$base/usuarios" -Method Post -ContentType "application/json" -Body (@{
        nombre = "Test"; apellidoPaterno = "CRUD"; email = $email; password = "123456"; activo = $true
    } | ConvertTo-Json)
    $script:uid = $r.idUsuario
    $script:uid
}

Step "Usuario READ (lista)" { @(Invoke-RestMethod -Uri "$base/usuarios" -Method Get).Count }
Step "Usuario READ (id)" { (Invoke-RestMethod -Uri "$base/usuarios/$uid" -Method Get).nombre }

Step "Usuario UPDATE" {
    (Invoke-RestMethod -Uri "$base/usuarios/$uid" -Method Put -ContentType "application/json" -Body (@{
        nombre = "TestUpd"; apellidoPaterno = "CRUD"; email = $email; password = "123456"; activo = $true
    } | ConvertTo-Json)).nombre
}

Step "TipoMascota CREATE" {
    $r = Invoke-RestMethod -Uri "$base/tipos-mascota" -Method Post -ContentType "application/json" -Body '{"descripcion":"PerroCRUD","activo":true}'
    $script:tid = $r.idTipoMascota
    $script:tid
}

Step "TipoMascota READ" { (Invoke-RestMethod -Uri "$base/tipos-mascota/$tid" -Method Get).descripcion }
Step "TipoMascota UPDATE" {
    (Invoke-RestMethod -Uri "$base/tipos-mascota/$tid" -Method Put -ContentType "application/json" -Body '{"descripcion":"GatoCRUD","activo":true}').descripcion
}

Step "Mascota CREATE" {
    $r = Invoke-RestMethod -Uri "$base/mascotas" -Method Post -ContentType "application/json" -Body (@{
        idUsuarioDonador = $uid; idTipoMascota = $tid; nombre = "Max"; sexo = "MACHO"; estadoAdopcion = "DISPONIBLE"; activo = $true
    } | ConvertTo-Json)
    $script:mid = $r.idMascota
    $script:mid
}

Step "Mascota READ" { (Invoke-RestMethod -Uri "$base/mascotas/$mid" -Method Get).nombre }
Step "Mascota UPDATE" {
    (Invoke-RestMethod -Uri "$base/mascotas/$mid" -Method Put -ContentType "application/json" -Body (@{
        idUsuarioDonador = $uid; idTipoMascota = $tid; nombre = "Max2"; sexo = "HEMBRA"; estadoAdopcion = "EN_PROCESO"; activo = $true
    } | ConvertTo-Json)).nombre
}

Step "Imagen CREATE" {
    $r = Invoke-RestMethod -Uri "$base/imagenes-mascota" -Method Post -ContentType "application/json" -Body (@{
        idMascota = $mid; urlImagen = "https://example.com/foto.jpg"; imagenPrincipal = $true
    } | ConvertTo-Json)
    $script:iid = $r.idImagen
    $script:iid
}

Step "Imagen READ" { (Invoke-RestMethod -Uri "$base/imagenes-mascota/$iid" -Method Get).urlImagen }
Step "Imagen UPDATE" {
    (Invoke-RestMethod -Uri "$base/imagenes-mascota/$iid" -Method Put -ContentType "application/json" -Body (@{
        idMascota = $mid; urlImagen = "https://example.com/foto2.jpg"; imagenPrincipal = $false
    } | ConvertTo-Json)).urlImagen
}

$email2 = "crud2.$(Get-Random)@test.com"
Step "Usuario solicitante CREATE" {
    $r = Invoke-RestMethod -Uri "$base/usuarios" -Method Post -ContentType "application/json" -Body (@{
        nombre = "Sol"; apellidoPaterno = "X"; email = $email2; password = "123456"; activo = $true
    } | ConvertTo-Json)
    $script:uid2 = $r.idUsuario
    $script:uid2
}

Step "Solicitud CREATE" {
    $r = Invoke-RestMethod -Uri "$base/solicitudes-adopcion" -Method Post -ContentType "application/json" -Body (@{
        idMascota = $mid; idUsuarioSolicitante = $uid2; mensaje = "Quiero adoptar"; estadoSolicitud = "PENDIENTE"
    } | ConvertTo-Json)
    $script:sid = $r.idSolicitud
    $script:sid
}

Step "Solicitud READ" { (Invoke-RestMethod -Uri "$base/solicitudes-adopcion/$sid" -Method Get).estadoSolicitud }
Step "Solicitud UPDATE" {
    (Invoke-RestMethod -Uri "$base/solicitudes-adopcion/$sid" -Method Put -ContentType "application/json" -Body (@{
        idMascota = $mid; idUsuarioSolicitante = $uid2; mensaje = "Actualizado"; estadoSolicitud = "APROBADA"
    } | ConvertTo-Json)).estadoSolicitud
}

Step "Adopcion CREATE" {
    $r = Invoke-RestMethod -Uri "$base/adopciones" -Method Post -ContentType "application/json" -Body (@{
        idSolicitud = $sid; idMascota = $mid; idUsuarioAdoptante = $uid2; observaciones = "Test adopcion"
    } | ConvertTo-Json)
    $script:aid = $r.idAdopcion
    $script:aid
}

Step "Adopcion READ" { (Invoke-RestMethod -Uri "$base/adopciones/$aid" -Method Get).observaciones }
Step "Adopcion UPDATE" {
    (Invoke-RestMethod -Uri "$base/adopciones/$aid" -Method Put -ContentType "application/json" -Body (@{
        idSolicitud = $sid; idMascota = $mid; idUsuarioAdoptante = $uid2; observaciones = "Adopcion upd"
    } | ConvertTo-Json)).observaciones
}

Step "Adopcion DELETE" { (Invoke-WebRequest -Uri "$base/adopciones/$aid" -Method Delete).StatusCode }
Step "Solicitud DELETE" { (Invoke-WebRequest -Uri "$base/solicitudes-adopcion/$sid" -Method Delete).StatusCode }
Step "Imagen DELETE" { (Invoke-WebRequest -Uri "$base/imagenes-mascota/$iid" -Method Delete).StatusCode }
Step "Mascota DELETE" { (Invoke-WebRequest -Uri "$base/mascotas/$mid" -Method Delete).StatusCode }
Step "TipoMascota DELETE" { (Invoke-WebRequest -Uri "$base/tipos-mascota/$tid" -Method Delete).StatusCode }
Step "Usuario solicitante DELETE" { (Invoke-WebRequest -Uri "$base/usuarios/$uid2" -Method Delete).StatusCode }
Step "Usuario DELETE" { (Invoke-WebRequest -Uri "$base/usuarios/$uid" -Method Delete).StatusCode }

Step "Usuario DELETE verificado (404)" {
    try {
        Invoke-RestMethod -Uri "$base/usuarios/$uid" -Method Get | Out-Null
        "ERROR: usuario aun existe"
    } catch {
        if ($_.Exception.Response.StatusCode.value__ -eq 404) { "404 correcto" } else { throw }
    }
}

$results | Format-Table -AutoSize -Wrap
$ok = @($results | Where-Object { $_.Resultado -eq "OK" }).Count
$fail = @($results | Where-Object { $_.Resultado -eq "FAIL" }).Count
Write-Host ""
Write-Host "RESUMEN: $ok OK / $fail FAIL (total $($results.Count))"
