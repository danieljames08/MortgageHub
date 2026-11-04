# Setup log: Day 1

Date: 2026-11-04
Machine: Windows, 16 GB RAM

## Versions installed

```
java -version
openjdk version "21.0.13" 2026-10-20 LTS
OpenJDK Runtime Environment Temurin-21.0.13+9 (build 21.0.13+9-LTS)
OpenJDK 64-Bit Server VM Temurin-21.0.13+9 (build 21.0.13+9-LTS, mixed mode, sharing)

javac -version
javac 21.0.13

node -v
v22.23.2

ng version
22.2.5

git --version
git version 2.55.0.windows.3

docker --version
Docker version 29.9.2, build a82e528
```

## Settings I changed
- Docker memory limit: 6 GB, set in `.wslconfig` (WSL 2 backend)
- STS: extracted to C:\tools\sts, workspace at C:\dev\sts-workspace
- STS default Java: Temurin 21 (the bundled Java 25 is only for STS itself)
- STS compiler compliance level: 21

## Problems I hit and how I fixed them
1. installation problems and fixed by following claude commands