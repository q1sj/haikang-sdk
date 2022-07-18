FROM openjdk:8u332-jre
ENV LANG=C.UTF-8 LC_ALL=C.UTF-8
RUN ln -sf /usr/share/zoneinfo/Asia/Shanghai /etc/localtime
RUN echo 'Asia/Shanghai' >/etc/timezone
ADD *.jar  /app.jar
ADD *.yml  /
ADD linux64/* /usr/lib64/
ADD linux64/HCNetSDKCom/* /usr/lib64/HCNetSDKCom/
ENTRYPOINT ["java","-jar","/app.jar"]
