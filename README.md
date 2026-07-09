# SevenDays UI - 高仿 七天学堂

这是一个可直接导入到 Android Studio 的示例项目骨架，包含：
- 启动页 (MainActivity 的 splash)
- 带底部导航的主界面（首页/学堂/小助手/我的）
- 首页 UI：年级选择、三个彩色按钮、六个横向图标、广告占位、成绩小列表（从网络 exams.txt 读取并解析）
- 点击考试项打开 BrowserActivity（WebView）
- 我的 -> 登录（空壳）

修改 BASE_URL：
app/src/main/java/com/example/sevendays/network/ApiConfig.kt

运行说明：
1. 在 Android Studio 中打开项目并同步。
2. 确保能从 ApiConfig.BASE_URL + "/WZJ/exams.txt" 获取 exams.txt（例如你在本地搭建静态服务器）。
3. 运行应用。
