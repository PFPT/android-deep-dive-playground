# 第一轮学习路线

大约 6～8 周。顺序是高频排障，然后构建与插件，然后核心源码。`main` 只留可编译的对照和笔记，试错放在 `lab/<topic>`。

每个专题都做三件事：写出错误用法和对照，用 Logcat、Profiler 或 Gradle 日志看真实结果，把结论写进 `docs/notes/<topic>.md`。

## P0，第 1～2 周：高阶工程与稳定性

和日常崩溃、卡顿、内存问题直接相关，学完就能回到现有项目里用。

1. 协程、Flow、结构化并发、异常和背压。分支 `lab/coroutines-flow`。
2. UI 状态与渲染性能。分支 `lab/compose-recomposition`。这一支做 Compose 重组，或改做 View 绘制和掉帧，在分支说明里写清楚选了哪一个。
3. 内存泄漏、生命周期、缓存和数据一致性。分支 `lab/memory-leaks`。

## P1，第 3～5 周：Gradle 构建与插件

从改配置走到能搭工程底座。

4. Gradle / AGP 生命周期、Task 输入输出和构建缓存。分支 `lab/gradle-task-cache`。
5. 自定义 Gradle 插件和 Convention Plugin。分支 `lab/custom-convention-plugin`。
6. 自定义 Lint。分支 `lab/custom-lint-rules`。Kotlin 编译器插件只作了解，不单独立项。

## P2，第 6～8 周：核心源码

用来看清系统约束。遇到疑难 ANR、输入异常或跨进程问题，能顺着调用链往下找。

7. 主线程消息循环：Looper、MessageQueue、Handler，以及启动和调度。分支 `lab/looper-handler`。
8. 输入事件分发，以及 ViewRootImpl 和窗口的关系。分支 `lab/touch-dispatch`。
9. Binder 跨进程通信，以及常见事务坑。分支 `lab/binder-ipc`。
