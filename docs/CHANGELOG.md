# 变更记录

本项目从公开预览版开始遵循语义化版本号。

## [0.13.1] - 2026-12-03

### 通知适配

- Android 声明为效率办公类；通知渠道明确为待办与日程提醒。
- 统一任务与测试通知入口，使用 `CATEGORY_REMINDER`，标题包含「待办提醒」与具体事项。
- 保留原通知渠道 ID 和用户设置；鸿蒙 7 / 卓易通分类与耳机播报尚待真机验证。
- Android `versionCode` 提升至 24，Windows 与 HarmonyOS 工程版本号同步提升。

## [0.12.0] - 2026-09-20

### 新功能

- 重复任务改用独立设置区域，集中设置开始日期、可选结束日期、执行安排、提醒方式与未来计划预览，不再与普通任务节点混用
- 同一重复任务可继续添加多条“规则 + 执行时间”，并在保存前预览接下来的三次执行及对应提醒时刻
- 重复提醒新增“不提醒”“每次执行时提醒一次”“每次执行前后提醒多次”三种模式；多次模式可设置起止偏移与提醒间隔

### 改进

- Windows 与 Android 原生调度器同步支持每个执行时间的前后多次提醒，并兼容旧版重复任务数据
- 支持为重复计划设置结束日期；应用卡片展示下一次执行或下一次提醒，不再将开始日期持续显示为逾期节点

### 发布

- Android `versionCode` 提升至 22，HarmonyOS 工程版本同步提升
- 同步发布 Windows、Android 安装包和应用内更新清单

## [0.11.1] - 2026-09-20

### 修复

- Windows 和 Android 客户端现在会读取重复任务的每条“规则 + 执行时间”，在选择“单次提醒”时按规则持续提醒；任务节点作为重复规则的起始日期
- 重复任务未填写额外提醒时间时，不再错误地只使用任务节点进行一次性提醒
- Windows 客户端补充读取日程模块的提醒

### 发布

- Android/HarmonyOS `versionCode` 提升至 21
- 同步发布 Windows、Android 安装包和应用内更新清单；HarmonyOS NEXT 原生工程同步版本号

## [0.11.0] - 2026-09-13

### 新功能

- 重复任务可添加多条独立的“重复规则 + 执行时间”，例如每天 09:00 与每天 18:00；规则可混合每天、工作日、每周、每月与每两周
- 新增 HarmonyOS NEXT 原生客户端工程：复用共享网页界面，并提供可滚动、可完成任务的 Form Kit 桌面服务卡片

### 发布

- Android/HarmonyOS `versionCode` 提升至 20
- 同步发布 Windows、Android/HarmonyOS 安装包和应用内更新清单；HarmonyOS NEXT 原生 HAP 工程随源码提供

## [0.10.0] - 2026-09-12

### 新功能

- 在“日程”后新增“随笔”模块，可记录不属于任务的小事情，并为每篇随笔添加独立备注
- 随笔按当前显示顺序自动编号，支持置顶、取消置顶，以及置顶组和普通组内分别排序
- 任务、项目和随笔卡片支持长按后拖动排序，原“...”菜单中的上移、下移方式继续保留
- 手机桌面组件新增“随笔”分类，参与顶部左右循环切换

### 改进

- 手机桌面组件改用原生可滚动列表，不再限制为固定行数，向下滑动即可查看全部内容
- 日程的菜单排序与长按排序现在会正确保存，并同步反映到手机组件

### 发布

- Android/HarmonyOS `versionCode` 提升至 19
- 同步发布 Windows、Android/HarmonyOS 安装包和应用内更新清单

## [0.9.1] - 2026-09-04

### 改进

- 手机桌面组件在待办和重复任务名称前显示重要程度色点：红色表示重要、黄色表示普通、灰色表示随后
- 点击任务或项目“...”菜单之外的任意位置即可关闭菜单，按 Esc 也会统一关闭两类菜单

### 发布

- Android/HarmonyOS `versionCode` 提升至 18
- 同步发布 Windows、Android/HarmonyOS 安装包和应用内更新清单

## [0.9.0] - 2026-08-31

### 新功能

- 手机桌面组件的标题行新增左右切换按钮，可在待办、重复、项目、日程之间双向循环
- 重复页可直接完成本次，项目页可直接结束整个项目，日程页可直接完成今天的行程

### 改进

- 分类标题位于两个等宽按钮之间，始终居中，不额外占用下方任务列表空间
- 项目页只列出进行中的顶层大项目，日程页只列出今天进行中的行程
- 每个桌面组件会独立记住当前显示的分类

### 发布

- Android/HarmonyOS `versionCode` 提升至 17
- 同步发布 Windows、Android/HarmonyOS 安装包和应用内更新清单

## [0.8.0] - 2026-08-31

### 新功能

- 日程新增“总览”，按日期分组显示今天及未来所有未完成行程
- 总览中的行程可直接完成、编辑、延期、取消或删除

### 保持不变

- 顶部日程角标仍只统计今天进行中的行程
- 行程、已完成、已取消三个状态仍只显示当前选择日期的数量和内容

### 发布

- Android/HarmonyOS `versionCode` 提升至 16
- 同步发布 Windows、Android/HarmonyOS 安装包和应用内更新清单

## [0.7.1] - 2026-08-31

### 修复

- 不再依赖桌面启动器上报的组件高度限制待办行数，解决组件拉高后仍只显示三项的问题
- 组件始终提供最多七项待办，由实际桌面尺寸自然裁切

### 改进

- 主模块顺序调整为“待办、重复、项目、日程”
- 日程顶部角标只统计今天的进行中行程；日程页三个状态的数量和内容都只显示所选日期

### 发布

- Android/HarmonyOS `versionCode` 提升至 15
- 同步发布 Windows、Android/HarmonyOS 安装包和应用内更新清单

## [0.7.0] - 2026-08-31

### 新功能

- 新增独立“日程”模块，可按日期查看当天行程，并使用单次或多时间段循环提醒
- 手机桌面组件可直接勾选完成待办，点击标题、任务或组件空白区域可打开应用

### 改进

- 已完成待办按重要、普通、随后分栏展示
- 组件根据实际高度显示更多待办，2×4 等较高尺寸最多显示七项
- 组件直接完成的数据会在打开应用时与 Web 界面正确合并

### 发布

- Android/HarmonyOS `versionCode` 提升至 14
- 同步发布 Windows、Android/HarmonyOS 安装包和应用内更新清单

## [0.6.2] - 2026-08-29

### 修复

- 使用 Android 官方 2×2 组件尺寸的 dp 回退值，兼容不采用 `targetCellHeight` 的桌面启动器
- 旧组件需移除后重新添加，桌面才会读取新的尺寸规格

### 发布

- Android/HarmonyOS `versionCode` 提升至 13
- 同步发布 Windows、Android/HarmonyOS 安装包和应用内更新清单

## [0.6.1] - 2026-08-29

### 改进

- Android/HarmonyOS 桌面小组件最小尺寸缩小为 2×2，并采用更紧凑的两条待办布局
- 小组件背景改为圆角卡片，改善桌面视觉融合度

### 发布

- Android/HarmonyOS `versionCode` 提升至 12
- 同步发布 Windows、Android/HarmonyOS 安装包和应用内更新清单

## [0.6.0] - 2026-08-29

### 改进

- 项目拥有独立的完成状态，可直接完成大项目而不改变其子项目和任务的状态
- 点击项目名称可进入项目详情，查看该项目及其子项目的完整内容
- 项目频道的“进行中 / 已完成 / 已取消”只统计和展示顶层大项目
- 已完成的小任务保留在所属项目或子项目底部，默认收起，可按需展开查看和恢复

### 发布

- Android/HarmonyOS `versionCode` 提升至 11
- 同步发布 Windows、Android/HarmonyOS 安装包和应用内更新清单

## [0.5.5] - 2026-08-24

### 修复

- 修复顶部“项目”数量把大项目和子项目合并统计的问题
- 项目数量现在只统计顶层大项目，子项目不再单独计数
- 增加项目和任务的“上移一项/下移一项”手动排序操作
- 循环提醒支持在一个任务中添加多个独立提醒时间段，并兼容旧版单时间段数据

### 发布

- Android/HarmonyOS `versionCode` 提升至 10
- 同步发布 Windows、Android/HarmonyOS 安装包和应用内更新清单

## [0.5.3] - 2026-08-23

### 修复

- 修复手机和窄屏布局右下角“＋”始终只能添加待办的问题
- 在重复页面通过“＋”添加重复任务，在项目页面通过“＋”新建项目

### 发布

- Android/HarmonyOS `versionCode` 提升至 8
- 同步发布 Windows、Android/HarmonyOS 安装包和应用内更新清单

## [0.5.2] - 2026-08-15

### 改进

- 手机更新优先使用 Supabase 直连发布通道，失败时自动尝试 GitHub
- 更新失败时记录具体通道异常，便于区分网络与发布配置问题
- 保持 Windows 更新使用 GitHub Release，不改变现有桌面更新流程

### 发布

- Android/HarmonyOS `versionCode` 提升至 7
- 手机 APK 和更新清单同步发布到 Supabase 与 GitHub

## [0.5.1] - 2026-08-15

### 修复

- 修复 Windows Script Host 无法解析无 BOM UTF-8 启动脚本的问题
- 兼容正式发布目录、Windows x64 构建目录和既有数据目录

### 发布

- 重新生成 Windows x64 自包含更新包和已签名 Android/HarmonyOS APK
- 更新应用内更新清单，使 0.5.0 客户端可以检测并升级到 0.5.1

## [0.5.0] - 2026-08-14

### 新增

- Windows 与 Android/HarmonyOS 应用内更新通道
- Windows 桌面稳定快捷方式创建脚本
- 多级子项目与项目内部任务
- 开源许可证、隐私、安全、贡献和架构文档
- 独立于数据同步服务的官方更新清单配置

### 改进

- 统一 Web、Windows 和手机版本号
- 加强跨端提醒可靠性和同步后调度
- 更新公开发布说明和自托管步骤

### 已知限制

- 分实体增量同步和复杂冲突合并仍在开发中
- Windows 发布包尚未提供可信代码签名

[0.5.5]: https://github.com/mmcc65/qingdan/releases/tag/v0.5.5
[0.6.0]: https://github.com/mmcc65/qingdan/releases/tag/v0.6.0
[0.6.1]: https://github.com/mmcc65/qingdan/releases/tag/v0.6.1
[0.6.2]: https://github.com/mmcc65/qingdan/releases/tag/v0.6.2
[0.7.0]: https://github.com/mmcc65/qingdan/releases/tag/v0.7.0
[0.7.1]: https://github.com/mmcc65/qingdan/releases/tag/v0.7.1
[0.12.0]: https://github.com/mmcc65/qingdan/releases/tag/v0.12.0
[0.11.1]: https://github.com/mmcc65/qingdan/releases/tag/v0.11.1
[0.11.0]: https://github.com/mmcc65/qingdan/releases/tag/v0.11.0
[0.10.0]: https://github.com/mmcc65/qingdan/releases/tag/v0.10.0
[0.9.1]: https://github.com/mmcc65/qingdan/releases/tag/v0.9.1
[0.9.0]: https://github.com/mmcc65/qingdan/releases/tag/v0.9.0
[0.8.0]: https://github.com/mmcc65/qingdan/releases/tag/v0.8.0
[0.5.3]: https://github.com/mmcc65/qingdan/releases/tag/v0.5.3
[0.5.2]: https://github.com/mmcc65/qingdan/releases/tag/v0.5.2
[0.5.1]: https://github.com/mmcc65/qingdan/releases/tag/v0.5.1
[0.5.0]: https://github.com/mmcc65/qingdan/releases/tag/v0.5.0
