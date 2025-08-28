FROM openjdk:17-slim

ENV JMETER_VERSION=5.6.3
ENV JMETER_HOME=/opt/apache-jmeter-${JMETER_VERSION}
ENV PATH=$JMETER_HOME/bin:$PATH

RUN apt-get update && apt-get install -y wget unzip && \
    wget https://downloads.apache.org/jmeter/binaries/apache-jmeter-${JMETER_VERSION}.zip && \
    unzip apache-jmeter-${JMETER_VERSION}.zip -d /opt && \
    rm apache-jmeter-${JMETER_VERSION}.zip

WORKDIR /jmeter

COPY test-plan.jmx .
COPY jmeter.properties $JMETER_HOME/bin/jmeter.properties

CMD ["sh", "-c", "sleep 10 && jmeter -n -t test-plan.jmx -l resultados.jtl -q /opt/apache-jmeter-5.6.3/bin/jmeter.properties -e -o report"]
#CMD ["jmeter", "-n", "-t", "test-plan.jmx", "-l", "resultados.jtl", "-q", "/opt/apache-jmeter-5.6.3/bin/jmeter.properties", "-e", "-o", "report"]
