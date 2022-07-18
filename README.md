# 海康SDK封装
海康sdk为c语言开发,java需要使用jna调用,非常复杂,本项目对sdk做了一次封装,简化操作  
目前封装了卡口,客流
## 环境配置
### 开发环境  
pom中配置maven私服
```xml
<repositories>
    <repository>
        <id>nexus</id>
        <url>http://192.168.2.24:18001/repository/maven-public/</url>
        <releases>
            <enabled>true</enabled>
        </releases>
    </repository>
</repositories>
```
无法配置私服的,需要将项目libs目录下 device-config-2.0-releases.jar examples.jar jna.jar安装到本地maven仓库
```shell script
mvn install:install-file -Dfile=device-config-2.0-releases -DgroupId=com.xsy -DartifactId=device-config -Dversion=2.0-releases -Dpackaging=jar
mvn install:install-file -Dfile=jna.jar -DgroupId=jna -DartifactId=jna -Dversion=1.0 -Dpackaging=jar
mvn install:install-file -Dfile=examples.jar -DgroupId=examples -DartifactId=examples -Dversion=1.0 -Dpackaging=jar
```
或修改pom文件 指定目录(不推荐)
```xml
<groupId>com.xsy</groupId>
<artifactId>device-config</artifactId>
<version>2.0-releases</version>
<scope>system</scope>
<systemPath>/root/ideaProject/haikang-sdk/libs/device-config-2.0-releases.jar</systemPath>
```
```xml
<groupId>examples</groupId>
<artifactId>examples</artifactId>
<version>1.0</version>
<scope>system</scope>
<systemPath>/root/ideaProject/haikang-sdk/libs/examples.jar</systemPath>
```
```xml
<groupId>jna</groupId>
<artifactId>jna</artifactId>
<version>1.0</version>
<scope>system</scope>
<systemPath>/root/ideaProject/haikang-sdk/libs/jna.jar</systemPath>
```
### linux测试,生产环境:  
将项目linux64目录下sdk拷贝到/usr/lib64目录
## 使用方法
配置好环境  
本项目安装到本地或发布到私服  
maven增加依赖  
```xml
<dependency>
    <groupId>com.xsy</groupId>
    <artifactId>haikang-sdk</artifactId>
    <version>2.0-releases</version>
</dependency>
```
spring boot启动类增加注解  
```text
@ComponentScan(basePackages = {"com.xsy"})
```
### 卡口
继承com.xsy.device.haikang.service.HaiKangCarService  
实现handle方法(例如:推送省级平台,路公司平台),savePic方法(例如:保存到本地,上传FastDFS)  
将实现类注册到spring容器

如果设备信息固定,可以将设备配置写在application.yml(对应配置类com.xsy.device.haikang.config.CarDeviceConfigs),项目启动时自动登录配置文件中设备(com.xsy.device.haikang.config.InitCommandLineRunner)    
如果需要在项目启动后动态登台登录登出设备,调用DeviceConfigService接口对应实现类的login,logout  

### 客流
继承com.xsy.device.haikang.service.HaiKangPeopleService  
实现handle方法,handleSingleFrame方法(可以参考push项目)
将实现类注册到spring容器

如果设备信息固定,可以将设备配置写在application.yml(对应配置类com.xsy.device.haikang.config.PeopleDeviceConfigs),项目启动时自动登录配置文件中设备(com.xsy.device.haikang.config.InitCommandLineRunner)      
如果需要在项目启动后动态登台登录登出设备,调用DeviceConfigService接口对应实现类的login,logout  
