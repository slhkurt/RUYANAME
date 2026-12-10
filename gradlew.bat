@echo off
set VERSION=8.13
set BASE=%USERPROFILE%\.gradle\wrapper\dists\ruyaname\gradle-%VERSION%
set BIN=%BASE%\gradle-%VERSION%\bin\gradle.bat
if not exist "%BIN%" (
 if not exist "%BASE%" mkdir "%BASE%"
 powershell -NoProfile -ExecutionPolicy Bypass -Command "$u='https://services.gradle.org/distributions/gradle-%VERSION%-bin.zip';$z='%BASE%\gradle.zip';Invoke-WebRequest $u -OutFile $z;Expand-Archive -Force $z '%BASE%'"
)
call "%BIN%" %*
