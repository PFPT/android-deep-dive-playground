# Android 深潜实验仓库

一周一个专题。这个仓库只负责把学习流程固定下来：规则、提示词、笔记和以后的实验代码。构建、Logcat 和 Profiler 在 Android Studio 里做。

## 开一轮

1. 选定一个专题，在 `experiments/` 下建子目录，在 `notes/` 里从 [`notes/_template.md`](notes/_template.md) 复制一篇笔记。
2. 按阶段复制提示词，整段贴进 Cursor：
   - 功能或架构：[prompts/01-feature-design.md](prompts/01-feature-design.md)
   - Gradle / AGP / Lint：[prompts/02-plugin-learning.md](prompts/02-plugin-learning.md)
   - 源码链路：[prompts/03-source-tour.md](prompts/03-source-tour.md)
   - 做完后的拷问：[prompts/04-review-quiz.md](prompts/04-review-quiz.md)
3. 时间分配和每一步做什么见 [sop/weekly-cycle.md](sop/weekly-cycle.md)。

## 这个仓库里的约定

[`.cursor/rules/learning.mdc`](.cursor/rules/learning.mdc) 每次对话都会生效：

- 先讲原理、权衡和边界，明确要求完整实现之前只给最小骨架。
- SDK、AGP、Kotlin、Compose 或三方库的版本行为要标明不确定，并回到 Android Studio 核对。
- 实验代码在关键位置写中文注释，解释取舍和边界，不逐行翻译。
