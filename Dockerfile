FROM eclipse-temurin:17-jdk
# Set environment variables
VOLUME /tmp
#ARG JAR_FILE
RUN mkdir -p /usr/src/app/

WORKDIR /usr/src/app/
COPY entrypoint.sh /entrypoint.sh
COPY [".", "./"]

RUN chmod +x /entrypoint.sh
RUN ls

RUN ./investment-service/mvnw package

EXPOSE 9091

ENTRYPOINT ["/entrypoint.sh"]

#ENTRYPOINT ["java","-jar","investment-service/target/Investment-0.0.1-SNAPSHOT.jar"]


#FROM eclipse-temurin:17-jdk
#
#VOLUME /tmp
##ARG JAR_FILE
#RUN mkdir -p /usr/src/app/
#
#WORKDIR /usr/src/app/
#COPY [".", "./"]
#RUN ls
##RUN ./investment-service/mvnw package
#
#EXPOSE 9091
#
#ENTRYPOINT ["java","-jar","investment-service/target/Investment-0.0.1-SNAPSHOT.jar"]