# Android 深潜实验仓库

`main` 是可编译底座和笔记主线。专题实验在 `lab/<topic>` 上做，结论合并回来。构建、Logcat 和 Profiler 在 Android Studio 里做。

## 工程

- [`app/`](app)：演示壳，列出已注册的专题。
- [`labs/`](labs/README.md)：每个专题一个模块。`labs/catalog` 是注册表。
- [`build-logic/`](build-logic)：application 和 library 的约定插件。
- [`docs/roadmap.md`](docs/roadmap.md)：大约 6～8 周的顺序。
- [`docs/git-workflow.md`](docs/git-workflow.md)：分支和合并。
- [`docs/notes/`](docs/notes/README.md)：复盘笔记。

## 开一轮

1. 按 [docs/git-workflow.md](docs/git-workflow.md) 从 `main` 切出 `lab/<topic>`。
2. 按阶段复制提示词，整段贴进 Cursor：
   - 功能或架构：[prompts/01-feature-design.md](prompts/01-feature-design.md)
   - Gradle / AGP / Lint：[prompts/02-plugin-learning.md](prompts/02-plugin-learning.md)
   - 源码链路：[prompts/03-source-tour.md](prompts/03-source-tour.md)
   - 做完后的拷问：[prompts/04-review-quiz.md](prompts/04-review-quiz.md)
3. 时间分配见 [sop/weekly-cycle.md](sop/weekly-cycle.md)。
4. 笔记从 [docs/notes/_template.md](docs/notes/_template.md) 复制。

本地确认能编：`./gradlew :app:assembleDebug`。

## 这个仓库里的约定

[`.cursor/rules/learning.mdc`](.cursor/rules/learning.mdc) 每次对话都会生效：

- 先讲原理、权衡和边界，明确要求完整实现之前只给最小骨架。
- SDK、AGP、Kotlin、Compose 或三方库的版本行为要标明不确定，并回到 Android Studio 核对。
- 实验代码在关键位置写中文注释，解释取舍和边界，不逐行翻译。
- 破坏性改动只留在 `lab/<topic>`。`main` 必须能编过。
