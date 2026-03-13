#!/bin/bash

echo "========================================="
echo "AWB转MP3转换器 - 一键设置脚本"
echo "========================================="
echo ""

# 检查Git
if ! command -v git &> /dev/null; then
    echo "错误: Git未安装"
    echo "请先安装Git: https://git-scm.com/downloads"
    exit 1
fi

echo "✓ Git已安装"
echo ""

# 显示步骤
echo "请按照以下步骤操作："
echo ""
echo "第一步：登录GitHub"
echo "1. 访问 https://github.com"
echo "2. 使用以下账号登录："
echo "   用户名: bluesnoway"
echo "   密码: fyjzak-9wyzvu-mIppov"
echo ""
echo "第二步：创建仓库"
echo "1. 点击右上角 '+' → 'New repository'"
echo "2. 仓库名: AWBtoMP3Converter"
echo "3. 描述: Android app to convert AWB audio to MP3 format"
echo "4. 选择: Public"
echo "5. 不要初始化README"
echo "6. 点击 'Create repository'"
echo ""
read -p "按回车键继续，或按Ctrl+C取消..." </dev/tty

echo ""
echo "第三步：上传代码"
echo "正在准备上传文件..."
echo ""

# 检查当前目录
if [ ! -f "build.gradle" ]; then
    echo "错误: 请在项目根目录运行此脚本"
    echo "当前目录: $(pwd)"
    exit 1
fi

echo "项目文件清单："
find . -type f -name "*.kt" -o -name "*.xml" -o -name "*.gradle" -o -name "*.md" -o -name "*.sh" -o -name "*.yml" | head -15
echo ""

echo "第四步：选择上传方式"
echo ""
echo "选项1: 使用Git命令行（推荐）"
echo "选项2: 使用GitHub网页上传"
echo ""
read -p "请选择(1或2): " choice </dev/tty

case $choice in
    1)
        echo ""
        echo "执行Git上传命令："
        echo "-------------------"
        echo "git init"
        echo "git add ."
        echo "git commit -m 'Initial commit: AWB to MP3 Converter'"
        echo "git branch -M main"
        echo "git remote add origin https://github.com/bluesnoway/AWBtoMP3Converter.git"
        echo "git push -u origin main"
        echo ""
        echo "请手动执行以上命令，或按回车键让我尝试自动执行..."
        read </dev/tty
        
        # 尝试自动执行
        echo "正在初始化Git仓库..."
        git init
        git add .
        git commit -m "Initial commit: AWB to MP3 Converter"
        
        echo "正在连接到GitHub..."
        git remote add origin https://github.com/bluesnoway/AWBtoMP3Converter.git 2>/dev/null || {
            echo "警告: 远程仓库已存在或URL错误"
            echo "请手动设置远程仓库"
        }
        
        echo "正在推送代码..."
        git branch -M main
        git push -u origin main 2>/dev/null || {
            echo "错误: 推送失败"
            echo "请手动执行: git push -u origin main"
        }
        ;;
    2)
        echo ""
        echo "请使用GitHub网页上传："
        echo "1. 打开仓库页面: https://github.com/bluesnoway/AWBtoMP3Converter"
        echo "2. 点击 'Add file' → 'Upload files'"
        echo "3. 将所有文件拖到上传区域"
        echo "4. 点击 'Commit changes'"
        echo ""
        echo "文件已准备好，请按上述步骤操作。"
        ;;
    *)
        echo "无效选择，退出脚本。"
        exit 1
        ;;
esac

echo ""
echo "========================================="
echo "设置完成！"
echo "========================================="
echo ""
echo "接下来："
echo "1. 访问 https://github.com/bluesnoway/AWBtoMP3Converter/actions"
echo "2. 等待构建完成（约5-10分钟）"
echo "3. 下载APK文件"
echo ""
echo "APK下载链接："
echo "https://nightly.link/bluesnoway/AWBtoMP3Converter/workflows/build/main/awb-to-mp3-converter.zip"
echo ""
echo "安装说明："
echo "1. 下载并解压zip文件"
echo "2. 将APK传输到Android设备"
echo "3. 安装并授予必要权限"
echo ""
echo "如有问题，请查看 GITHUB_SETUP_GUIDE.md 文件"
echo "========================================="