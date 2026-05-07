# 修复HTML文件编码和语法错误
$files = Get-ChildItem -Path "E:\JAVAEE\毕设\Catering_System\src\main\resources\templates" -Recurse -Filter "*.html"

foreach ($file in $files) {
    Write-Host "Processing: $($file.Name)"
    
    # 读取文件内容
    $content = Get-Content $file.FullName -Raw -Encoding UTF8
    
    # 修复常见的乱码字符
    $content = $content -replace '', ''
    
    # 修复JavaScript注释后紧跟代码的问题
    $content = $content -replace '// ([\u4e00-\u9fa5]+)\s+([a-zA-Z])', "// `$1`r`n            `$2"
    
    # 保存文件（使用UTF-8编码，不带BOM）
    $utf8NoBom = New-Object System.Text.UTF8Encoding $false
    [System.IO.File]::WriteAllText($file.FullName, $content, $utf8NoBom)
    
    Write-Host "Fixed: $($file.Name)" -ForegroundColor Green
}

Write-Host "`nAll files processed!" -ForegroundColor Cyan
