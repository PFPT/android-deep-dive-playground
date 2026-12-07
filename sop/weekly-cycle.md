# 一周一个专题

每次只攻一个核心专题，例如协程与背压、Compose 重组与状态、自定义 Gradle 插件、事件分发 / View 绘制 / Binder。

Cursor 负责拆解、出题、梳理链路和起草骨架。Android Studio 负责构建验证、Logcat / Profiler，以及真机或模拟器调试。

## Step 1：先建心智模型（约 30%）

- 功能 / 架构：先拆状态流转、线程与生命周期边界、异常与竞态。自己确认方案后再写骨架。提示词：[01-feature-design.md](../prompts/01-feature-design.md)
- 插件：先搭最小可运行闭环，观察 Gradle 生命周期、输入输出与缓存命中。提示词：[02-plugin-learning.md](../prompts/02-plugin-learning.md)
- 源码：先拿调用链与核心类地图，分清主干、容错分支和兼容分支。提示词：[03-source-tour.md](../prompts/03-source-tour.md)

## Step 2：带问题实操（约 40%）

在 Android Studio 里跑通、改参数、造异常，例如背压溢出、配置变更、缓存未命中、ANR 或掉帧。

遇到现象或报错时，先自己猜原因，再把上下文和观察结果交给 Cursor 做根因分析。没有观察结果时，不把记忆当成已经验证。

## Step 3：反向拷问与沉淀（约 30%）

用 [04-review-quiz.md](../prompts/04-review-quiz.md) 出 3～5 个边界问题，自己作答后再点评。

用几句话写下核心机制、关键取舍、易踩坑，存进 `docs/notes/<topic>.md`。笔记从 [docs/notes/_template.md](../docs/notes/_template.md) 复制。实验代码放在 `labs/<topic>/`，并在 `LabCatalog.entries` 注册。分支节奏见 [docs/git-workflow.md](../docs/git-workflow.md)。

关键代码用中文注释标出看不出来的取舍和边界，不逐行翻译。
