# Build and Run Script for Student Management System
# Make sure PostgreSQL is running with database 'student_management' created.

$DriverUrl = "https://jdbc.postgresql.org/download/postgresql-42.7.4.jar"
$DriverFile = "postgresql-42.7.4.jar"

# Download JDBC driver if not present
if (-not (Test-Path $DriverFile)) {
    Write-Host "Downloading PostgreSQL JDBC Driver..." -ForegroundColor Green
    Invoke-WebRequest -Uri $DriverUrl -OutFile $DriverFile
}

# Compile Java files
Write-Host "Compiling Java source files..." -ForegroundColor Green
javac -cp ".;$DriverFile" src\*.java -d .

# Run the program
Write-Host "Running Student Management System..." -ForegroundColor Green
java -cp ".;$DriverFile" Main
