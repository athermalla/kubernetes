FROM amazoncorretto:17
LABEL authors="ATHER"

WORKDIR /mydir

ADD target/k8s-app.jar /mydir/k8s-app.jar

CMD ["java", "-jar", "k8s-app.jar"]