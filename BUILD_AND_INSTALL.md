# AWB to MP3 Converter - Build and Installation Guide

## 快速开始

### 方法一：使用Android Studio（推荐）

1. **安装Android Studio**
   - 下载地址：https://developer.android.com/studio
   - 安装并启动Android Studio

2. **导入项目**
   - 打开Android Studio
   - 选择 "Open" 或 "Import Project"
   - 选择 `AWBtoMP3Converter` 文件夹
   - 等待Gradle同步完成

3. **连接设备或启动模拟器**
   - 连接Android手机（开启USB调试）
   - 或创建Android模拟器：
     - Tools > Device Manager
     - 点击 "Create device"
     - 选择设备类型（推荐Pixel 5）
     - 下载系统镜像（API 34）
     - 启动模拟器

4. **运行应用**
   - 点击工具栏的 "Run" 按钮（绿色三角形）
   - 或按 Shift+F10
   - 选择目标设备
   - 等待应用安装和启动

### 方法二：命令行构建

1. **安装必要工具**
   ```bash
   # 安装Java JDK 11+
   brew install openjdk@11  # macOS
   # 或从官网下载：https://www.oracle.com/java/technologies/downloads/
   
   # 安装Android SDK
   # 通过Android Studio安装，或使用命令行工具
   ```

2. **设置环境变量**
   ```bash
   # 在 ~/.bashrc 或 ~/.zshrc 中添加：
   export JAVA_HOME=/path/to/jdk
   export ANDROID_HOME=/path/to/android/sdk
   export PATH=$PATH:$ANDROID_HOME/tools:$ANDROID_HOME/platform-tools
   ```

3. **构建APK**
   ```bash
   cd AWBtoMP3Converter
   
   # 赋予执行权限
   chmod +x gradlew
   
   # 构建调试版APK
   ./gradlew assembleDebug
   
   # 或使用构建脚本
   ./build.sh
   ```

4. **安装APK**
   ```bash
   # 找到生成的APK
   # 调试版：app/build/outputs/apk/debug/app-debug.apk
   
   # 使用adb安装
   adb install app/build/outputs/apk/debug/app-debug.apk
   
   # 如果已安装，先卸载
   adb uninstall com.example.awbtomp3converter
   adb install app/build/outputs/apk/debug/app-debug.apk
   ```

## 详细步骤

### 1. 环境准备

#### Windows系统
1. 安装Java JDK 11或更高版本
2. 安装Android Studio
3. 安装Android SDK
4. 配置环境变量：
   - JAVA_HOME: C:\Program Files\Java\jdk-11.0.xx
   - ANDROID_HOME: C:\Users\用户名\AppData\Local\Android\Sdk
   - 将 %ANDROID_HOME%\tools 和 %ANDROID_HOME%\platform-tools 添加到PATH

#### macOS系统
```bash
# 使用Homebrew安装
brew install --cask android-studio
brew install openjdk@11

# 或手动下载安装
# Java: https://www.oracle.com/java/technologies/downloads/
# Android Studio: https://developer.android.com/studio
```

#### Linux系统
```bash
# Ubuntu/Debian
sudo apt update
sudo apt install openjdk-11-jdk
sudo apt install android-sdk

# 或下载Android Studio
wget https://redirector.gvt1.com/edgedl/android/studio/ide-zips/2023.3.1.20/android-studio-2023.3.1.20-linux.tar.gz
tar -xzf android-studio-*.tar.gz
cd android-studio/bin
./studio.sh
```

### 2. 项目配置

#### 检查项目结构
确保项目结构如下：
```
AWBtoMP3Converter/
├── app/
├── gradle/
├── build.gradle
├── settings.gradle
└── gradlew
```

#### 同步Gradle依赖
在Android Studio中：
- 打开项目后等待Gradle同步
- 或点击 "Sync Project with Gradle Files" 按钮
- 或执行：`./gradlew build`

### 3. 构建选项

#### 调试版本（开发测试）
```bash
./gradlew assembleDebug
```
- 包含调试信息
- 未签名
- 可调试

#### 发布版本（分发）
```bash
./gradlew assembleRelease
```
- 需要签名配置
- 优化大小
- 移除调试信息

#### 自定义构建
编辑 `app/build.gradle`：
```gradle
android {
    // 修改应用ID
    defaultConfig {
        applicationId "com.yourcompany.awbtomp3"
    }
    
    // 修改版本
    defaultConfig {
        versionCode 2
        versionName "1.1"
    }
}
```

### 4. 签名APK

#### 创建密钥库
```bash
keytool -genkey -v -keystore my-release-key.jks \
  -keyalg RSA -keysize 2048 -validity 10000 \
  -alias my-alias
```

#### 配置签名
在 `app/build.gradle` 中添加：
```gradle
android {
    signingConfigs {
        release {
            storeFile file("my-release-key.jks")
            storePassword "your_password"
            keyAlias "my-alias"
            keyPassword "your_password"
        }
    }
    
    buildTypes {
        release {
            signingConfig signingConfigs.release
        }
    }
}
```

### 5. 测试应用

#### 在模拟器上测试
1. 启动Android Studio
2. Tools > Device Manager
3. 创建或选择模拟器
4. 运行应用

#### 在真机上测试
1. 开启开发者选项
   - 设置 > 关于手机 > 多次点击"版本号"
2. 开启USB调试
   - 设置 > 开发者选项 > USB调试
3. 连接电脑
4. 运行应用

#### 功能测试清单
- [ ] 应用正常启动
- [ ] 权限请求正常
- [ ] 文件选择器能打开
- [ ] 能选择AWB文件
- [ ] 转换按钮可用
- [ ] 转换过程显示进度
- [ ] 转换成功生成MP3
- [ ] 分享功能正常
- [ ] 错误处理正常

### 6. 问题解决

#### 常见问题

**问题1：Gradle同步失败**
```bash
# 清理Gradle缓存
./gradlew clean
rm -rf ~/.gradle/caches/

# 重新同步
./gradlew build --refresh-dependencies
```

**问题2：找不到SDK**
- 检查ANDROID_HOME环境变量
- 在Android Studio中：File > Project Structure > SDK Location

**问题3：权限被拒绝**
```bash
# 检查adb设备
adb devices

# 重新连接设备
adb kill-server
adb start-server
```

**问题4：APK安装失败**
```bash
# 卸载旧版本
adb uninstall com.example.awbtomp3converter

# 重新安装
adb install -r app-debug.apk
```

#### 日志查看
```bash
# 查看应用日志
adb logcat -s "AWBtoMP3Converter"

# 查看FFmpeg日志
adb logcat -s "FFmpeg"

# 查看所有日志
adb logcat
```

### 7. 分发应用

#### 通过APK文件
1. 构建发布版APK
2. 将APK文件发送给用户
3. 用户需要开启"允许安装未知来源应用"

#### 通过应用商店
1. 注册开发者账号
   - Google Play: https://play.google.com/console
   - 华为应用市场: https://developer.huawei.com
   - 小米应用商店: https://dev.mi.com
2. 准备应用材料
   - 应用图标
   - 截图
   - 描述
   - 隐私政策
3. 上传APK
4. 提交审核

### 8. 更新维护

#### 版本更新
1. 修改版本号
2. 更新变更日志
3. 构建新版本
4. 测试
5. 发布

#### 依赖更新
定期检查并更新依赖：
```bash
./gradlew dependencyUpdates
```

## 技术支持

### 获取帮助
1. 查看日志文件
2. 检查错误信息
3. 搜索相关问题
4. 提交问题报告

### 联系信息
- 项目文档：README.md
- 问题反馈：创建Issue
- 功能请求：提交Pull Request

## 注意事项

1. **法律合规**：确保遵守相关法律法规
2. **用户隐私**：不收集用户数据
3. **版权问题**：使用开源库需遵守相应许可证
4. **测试充分**：在不同设备上充分测试
5. **备份代码**：定期备份项目代码

---

**祝您构建顺利！如有问题，请参考文档或寻求社区帮助。**