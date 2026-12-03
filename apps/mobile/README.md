# 清单手机端

当前手机端采用轻量 Android APK 兼容路线，目标设备为华为 Pura 70 Pro（HarmonyOS 4.2）。

## 已建立

- 复用现有清单界面和 Supabase 云同步
- 手机本地数据保存与离线使用
- 系统高优先级通知：通知栏消息 + 横幅弹窗
- 单次提醒和循环提醒调度
- 重启手机后恢复提醒
- 桌面小组件最小尺寸为 2×2，可在待办、重复、项目、日程和随笔之间切换，并向下滚动查看全部内容；点击任务行圆圈可直接完成
- 使用与电脑端一致的“清”字图标
- 0.5.0 起支持应用内自动检查、下载、校验并安装正式更新

## 发布手机更新

维护者可在 `apps/web/src/release-config.js` 中填写 GitHub Releases 或其他可信 HTTPS 更新清单。需要自建 Supabase 发布通道时，在 SQL Editor 运行 `infra/supabase/migrations/002_mobile_releases.sql`，创建公开读取的 `qingdan-releases` 存储桶。

之后运行 `powershell -File tools/publish-mobile.ps1`：脚本会同时构建电脑更新包和正式签名 APK，生成带 SHA-256 的版本清单，再依次上传安装包和版本清单。发布时需要 Supabase Project URL 和 `service_role` key；密钥只在当前进程中使用，不会写入项目文件。不要把该密钥发送给其他人或放入应用。

手机每 6 小时在启动或回到前台时自动检查一次，也可以在“设置 → 数据与同步 → 检查手机更新”中手动检查。系统安全策略仍会保留最后一次安装确认；首次应用内更新还需允许“清单”安装未知应用。

## 构建环境

需要 JDK 17、Android SDK 35、Android Build Tools 和 Gradle。开发工具只安装在电脑上，不进入手机安装包。

首次真机安装后需要允许：通知、提醒/闹钟（如系统询问）以及后台运行。华为手机还应在应用启动管理中允许清单后台活动，避免系统省电策略推迟提醒。

## 华为通知分类与耳机播报

Android 安装包声明为效率办公类（`android:appCategory="productivity"`），本地通知使用事项提醒类别（`Notification.CATEGORY_REMINDER`），通知渠道为「待办与日程提醒」。沿用原渠道 ID，以保留用户设置的声音、振动和开关。

这些是应用提供给系统的分类信息，不代表华为已经认可该分类，也不能保证耳机会播报。[华为消息分类标准](https://developer.huawei.com/consumer/cn/doc/hmscore-guides/message-classification-0000001149358835/)将待办、会议和日程归入「工作事项提醒」，并要求相应本地通知自分类权益获批后适配。仅修改应用声明或渠道名称不能替代华为侧审核。

安装后可用「设置 → 测试提醒通知」检查通知显示，再创建一分钟后的真实待办提醒，佩戴耳机、锁屏测试播报。[华为智慧播报说明](https://consumer.huawei.com/cn/support/content/zh-cn16050593/)提供应用选择及播报范围设置；具体可用选项取决于手机系统和智慧音频版本。「高优先级通知」与智慧播报的「重要通知」不是同一项设置。

若在 HarmonyOS 5/6/7 的卓易通中运行 APK，还需核实宿主是否透传应用及通知分类；本工程的 Android 声明不能保证改变宿主在鸿蒙系统中的分类。[华为优先通知常见问题](https://consumer.huawei.com/cn/support/content/zh-cn16085150/)明确说明卓易通应用暂不支持系统「优先通知」功能；这与耳机播报范围仍是不同设置，不能互相等同。以上调整未覆盖 `apps/harmony` 原生客户端。
