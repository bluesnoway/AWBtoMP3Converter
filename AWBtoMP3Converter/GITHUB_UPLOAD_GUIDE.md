# GitHub上传与APK构建指南

## 概述
本指南将帮助你通过GitHub Actions自动构建AWB to MP3 Converter的APK文件，无需在本地安装任何开发工具。

## 第一步：登录GitHub
1. 访问 https://github.com
2. 使用你的GitHub账号登录

## 第二步：创建新仓库
1. 点击页面右上角的 "+" 图标
2. 选择 "New repository"
3. 填写仓库信息：
   - **Repository name**: `AWBtoMP3Converter`
   - **Description**: `Android app to convert AWB audio to MP3 format`
   - **Visibility**: `Public` (选择公开)
4. **重要**: 不要勾选以下选项：
   - [ ] Initialize this repository with a README
   - [ ] Add .gitignore
   - [ ] Choose a license
5. 点击 "Create repository"

## 第三步：上传项目文件
创建仓库后，GitHub会显示上传指引页面。选择"上传现有文件"。

### 需要上传的文件清单
请上传以下所有文件和文件夹：

**核心代码文件**：
```
app/src/main/java/com/example/awbtomp3converter/MainActivity.kt
app/src/main/java/com/example/awbtomp3converter/FFmpegExecutor.kt
app/src/main/res/ (整个文件夹)
app/src/main/AndroidManifest.xml
app/build.gradle
```

**构建配置文件**：
```
build.gradle
settings.gradle
gradlew (文件)
gradlew.bat (文件)
gradle/wrapper/ (整个文件夹)
```

**GitHub Actions配置**：
```
.github/workflows/build.yml
```

**文档文件**（可选但建议）：
```
README.md
BUILD_AND_INSTALL.md
PROJECT_STRUCTURE.md
GITHUB_SETUP_GUIDE.md
最终交付指南.md
```

**脚本文件**（可选）：
```
build.sh
simple_build.sh
setup_and_build.sh
test_awb_conversion.py
```

### 上传步骤
1. 在GitHub上传页面，点击 "choose your files"
2. 选择本地文件系统中的项目文件夹：`/Users/zsqsy/.openclaw/workspace/AWBtoMP3Converter/`
3. 或者逐个选择上述列出的文件
4. 点击 "Commit changes"

**注意**: 如果文件较多，建议使用Git命令行或GitHub Desktop工具，但网页上传也可以。

## 第四步：触发GitHub Actions构建

### 自动触发
代码上传后，GitHub Actions会自动开始构建。等待约1-2分钟，然后：

1. 进入你的仓库页面
2. 点击顶部的 "Actions" 标签页
3. 你应该能看到 "Build Android APK" workflow正在运行或已完成

### 手动触发（如果需要）
如果自动构建没有开始：
1. 在 "Actions" 页面，点击左侧的 "Build Android APK"
2. 点击 "Run workflow" 按钮
3. 选择 "Run workflow"

## 第五步：下载APK文件

构建完成后（约5-10分钟）：

1. 在 "Actions" 页面，点击已完成的workflow运行
2. 向下滚动到 "Artifacts" 部分
3. 点击 "awb-to-mp3-converter" 下载ZIP文件
4. 解压ZIP文件，得到 `app-debug.apk`

**APK文件路径**：
- 下载的ZIP: `awb-to-mp3-converter.zip`
- 解压后: `app-debug.apk`

## 第六步：安装和测试APK

### 安装到Android设备
1. **方法A：USB传输**
   - 将APK文件复制到Android设备
   - 在文件管理器中点击APK文件安装
   - 允许安装来自未知来源的应用（设置 → 安全 → 未知来源）

2. **方法B：ADB安装**（需要开发者选项）
   ```bash
   adb install app-debug.apk
   ```

3. **方法C：使用第三方服务**
   - 上传到Google Drive或类似服务
   - 在Android设备上下载并安装

### 应用权限
安装后首次运行需要授予以下权限：
- 存储权限（读取和写入）
- 录音权限（FFmpeg需要）

## 故障排除

### 常见问题1：构建失败
**症状**: GitHub Actions显示红色×标记
**解决**：
1. 点击失败的workflow查看详细错误
2. 常见原因：
   - 缺少文件（确保上传所有必要文件）
   - 权限问题（检查文件权限）
   - 依赖下载失败（重试构建）

### 常见问题2：APK无法安装
**症状**: 安装时提示"解析包时出现问题"
**解决**：
1. 确保下载的APK完整（重新下载）
2. 检查Android版本要求（需要Android 5.0+）
3. 尝试不同的安装方法

### 常见问题3：应用崩溃
**症状**: 打开应用后立即关闭
**解决**：
1. 检查是否授予了所有必要权限
2. 查看Android Logcat日志
3. 测试不同设备

## 后续操作

### 更新代码
如果需要修改应用：
1. 修改本地代码
2. 重新上传到GitHub（覆盖或新增提交）
3. GitHub Actions会自动重新构建

### 发布版本
要创建正式发布版本：
1. 在仓库页面点击 "Releases"
2. 点击 "Create a new release"
3. 添加版本号（如v1.0.0）
4. 上传APK文件作为附件

### 分享APK
你可以：
1. 直接分享GitHub Releases链接
2. 使用GitHub Pages托管APK
3. 上传到应用商店（需要签名）

## 技术支持

如果遇到问题：
1. 检查本指南和项目中的其他文档
2. 查看GitHub Actions的详细日志
3. 在Git仓库创建Issue描述问题

## 安全提醒
- 不要分享GitHub密码或个人访问令牌
- APK为调试版本，仅用于测试
- 正式发布前应对APK进行代码签名

---
*指南生成时间：2026-03-13*
*项目位置：/Users/zsqsy/.openclaw/workspace/AWBtoMP3Converter/*