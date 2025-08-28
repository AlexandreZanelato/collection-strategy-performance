#!/bin/bash

echo "Limpando arquivos antigos..."
rm -rf jmeter/resultados.jtl

echo "Limpando pasta de relatório no host..."
find jmeter/report -mindepth 1 -exec rm -rf {} +

echo "Executando JMeter via Docker..."
docker-compose up --build --abort-on-container-exit

echo "Verificando relatório..."
if [ -f jmeter/report/index.html ]; then
    echo "Abrindo relatório no navegador do Windows..."
    cmd.exe /C start $(wslpath -w ./jmeter/report/index.html)
else
    echo "❌ Relatório não encontrado. Verifique se o teste foi executado corretamente."
fi