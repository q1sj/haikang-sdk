# 海康SDK封装
海康sdk为c语言开发,java需要使用jna调用,非常复杂,本项目对sdk做了一次封装,简化操作  
目前封装了卡口,客流
windows环境 布防失败 原因未知 NET_DVR_LOAD_HCALARM_SDK_ERROR 109 报警组件加载失败
## 环境配置
pom中配置maven私服
```xml
<repositories>
    <repository>
        <id>nexus</id>
        <url>http://192.168.2.6:8081/repository/maven-public/</url>
        <releases>
            <enabled>true</enabled>
        </releases>
    </repository>
</repositories>
```
## 使用方法
maven增加依赖  
```xml
<dependency>
    <groupId>com.xsy</groupId>
    <artifactId>haikang-sdk</artifactId>
    <version>2.1-releases</version>
</dependency>
```
spring boot启动类增加注解  
```text
@ComponentScan(basePackages = {"com.xsy"})
```
### 卡口
继承com.xsy.device.haikang.service.HaiKangCarService  
实现抽象方法:handle方法(例如:推送省级平台,路公司平台),savePic方法(例如:保存到本地,上传FastDFS)  
将实现类注册到spring容器

如果设备信息固定,可以将设备配置写在application.yml(对应配置类com.xsy.device.haikang.config.CarDeviceConfigs),项目启动时自动登录配置文件中设备(com.xsy.device.haikang.config.InitCommandLineRunner)    
如果需要在项目启动后动态登台登录登出设备,调用DeviceConfigService接口对应实现类的login,logout  

### 客流
在摄像机后台配置推送  
![](./people.png)
继承com.xsy.device.haikang.service.HaiKangPeopleService  
实现抽象方法:handle方法,handleSingleFrame方法(可以参考push项目)  
将实现类注册到spring容器

如果设备信息固定,可以将设备配置写在application.yml(对应配置类com.xsy.device.haikang.config.PeopleDeviceConfigs),项目启动时自动登录配置文件中设备(com.xsy.device.haikang.config.InitCommandLineRunner)      
如果需要在项目启动后动态登台登录登出设备,调用DeviceConfigService接口对应实现类的login,logout  
### 统一入口
从spring容器中获取DeviceConfigContext对象,调用getService方法传入配置类class(即DeviceConfigService接口getConfigClass方法的返回值)获取service对象,调用login,logout方法

## 类图
![](./DeviceConfigService.png)
