
$baseUrl = "http://localhost:8080/api"
$username = "admin"
$password = "123456"

# 1. Login
Write-Host "1. Testing Login..." -ForegroundColor Cyan
try {
    $loginBody = @{
        username = $username
        password = $password
    } | ConvertTo-Json

    $loginResponse = Invoke-RestMethod -Method Post -Uri "$baseUrl/auth/login" -Body $loginBody -ContentType "application/json"
    
    if ($loginResponse.code -eq 200) {
        $token = $loginResponse.data.token
        Write-Host "   Login Success! Token: $token" -ForegroundColor Green
    } else {
        Write-Host "   Login Failed: $($loginResponse.msg)" -ForegroundColor Red
        exit
    }
} catch {
    Write-Host "   Error: $_" -ForegroundColor Red
    exit
}

$headers = @{
    "Authorization" = "Bearer $token"
}

# 2. Get User Info
Write-Host "`n2. Testing Get User Info..." -ForegroundColor Cyan
try {
    $infoResponse = Invoke-RestMethod -Method Get -Uri "$baseUrl/auth/user-info" -Headers $headers
    if ($infoResponse.code -eq 200) {
        Write-Host "   User Info: $($infoResponse.data.user.username) (Role: $($infoResponse.data.roles[0]))" -ForegroundColor Green
    } else {
        Write-Host "   Failed: $($infoResponse.msg)" -ForegroundColor Red
    }
} catch {
    Write-Host "   Error: $_" -ForegroundColor Red
}

# 3. Get Menu Tree
Write-Host "`n3. Testing Get Menu Tree..." -ForegroundColor Cyan
try {
    $menuResponse = Invoke-RestMethod -Method Get -Uri "$baseUrl/system/menus/tree" -Headers $headers
    if ($menuResponse.code -eq 200) {
        $menuCount = $menuResponse.data.Count
        Write-Host "   Success! Retrieved $menuCount root menu items." -ForegroundColor Green
        foreach ($menu in $menuResponse.data) {
            Write-Host "   - $($menu.menuName) ($($menu.path))"
        }
    } else {
        Write-Host "   Failed: $($menuResponse.msg)" -ForegroundColor Red
    }
} catch {
    Write-Host "   Error: $_" -ForegroundColor Red
}

# 4. Get User List
Write-Host "`n4. Testing Get User List..." -ForegroundColor Cyan
try {
    $userResponse = Invoke-RestMethod -Method Get -Uri "$baseUrl/system/users/page?pageNum=1&pageSize=10" -Headers $headers
    if ($userResponse.code -eq 200) {
        $total = $userResponse.data.total
        Write-Host "   Success! Total users: $total" -ForegroundColor Green
    } else {
        Write-Host "   Failed: $($userResponse.msg)" -ForegroundColor Red
    }
} catch {
    Write-Host "   Error: $_" -ForegroundColor Red
}
