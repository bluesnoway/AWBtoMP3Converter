# GitHub仓库设置指南 - AWB转MP3转换器

## 第一步：创建GitHub仓库

### 1. 登录GitHub
访问 https://github.com 并使用以下账号登录：
- 用户名：bluesnoway
- 密码：fyjzak-9wyzvu-mIppov

### 2. 创建新仓库
1. 点击右上角 "+" 图标
2. 选择 "New repository"
3. 填写仓库信息：
   - Repository name: `AWBtoMP3Converter`
   - Description: `Android app to convert AWB audio to MP3 format`
   - Visibility: **Public** (重要！否则Actions可能无法工作)
4. **不要**勾选 "Initialize this repository with:"
5. 点击 "Create repository"

## 第二步：上传项目文件

### 方法A：使用Git命令行（推荐）
```bash
# 1. 下载项目文件
# 我已经为你准备好了项目文件，在 AWBtoMP3Converter 文件夹中

# 2. 初始化Git仓库
cd AWBtoMP3Converter
git init
git add .
git commit -m "Initial commit: AWB to MP3 Converter"

# 3. 连接到GitHub
git remote add origin https://github.com/bluesnoway/AWBtoMP3Converter.git

# 4. 推送代码
git branch -M main
git push -u origin main
```

### 方法B：使用GitHub网页上传
1. 在仓库页面，点击 "Add file" → "Upload files"
2. 将 `AWBtoMP3Converter` 文件夹中的所有文件拖到上传区域
3. 点击 "Commit changes"

## 第三步：触发自动构建

### 1. 检查Actions
1. 进入仓库页面
2. 点击 "Actions" 标签页
3. 你应该能看到一个工作流正在运行（build.yml）

### 2. 等待构建完成
- 构建通常需要5-10分钟
- 你可以实时查看构建日志

### 3. 下载APK
构建完成后：
1. 在Actions页面点击完成的构建
2. 在 "Artifacts" 部分找到 `awb-to-mp3-converter`
3. 下载并解压zip文件
4. 里面包含 `app-debug.apk`

## 第四步：安装和使用APK

### 安装APK
1. 将APK文件传输到Android设备
2. 在设备上打开文件管理器
3. 找到APK文件并点击安装
4. 如果提示"禁止安装未知来源应用"，请开启相应权限

### 应用权限
首次运行时需要授予以下权限：
- 存储权限（读取和写入）
- 录音权限（FFmpeg需要）

## 故障排除

### 问题1：Actions没有自动运行
**解决**：
1. 检查仓库是否为Public
2. 检查 `.github/workflows/build.yml` 文件是否存在
3. 手动触发：Actions → build workflow → "Run workflow"

### 问题2：构建失败
**常见原因**：
1. Gradle依赖下载失败 - 重试即可
2. Android SDK版本问题 - 会自动处理

### 问题3：无法下载APK
**解决**：
1. 使用Direct Download链接：`https://nightly.link/bluesnoway/AWBtoMP3Converter/workflows/build/main/awb-to-mp3-converter.zip`
2. 或从Actions页面手动下载

## 安全注意事项

### 账号安全
1. 建议在完成后修改密码
2. 不要在其他地方使用相同密码
3. 考虑启用双重验证

### APK安全
1. 该APK只会在你的设备上运行
2. 不收集任何用户数据
3. 所有转换在本地完成

## 后续维护

### 更新应用
如果需要更新应用：
1. 修改代码
2. 提交到GitHub
3. Actions会自动构建新APK

### 问题反馈
1. 在GitHub Issues中报告问题
2. 我会帮你解决

## 联系方式

如果有任何问题：
1. 通过当前聊天渠道联系我
2. 或在GitHub仓库创建Issue

---

**现在请按照第一步开始创建仓库！完成后告诉我，我会指导后续步骤。**