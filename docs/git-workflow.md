# 分支

- `main`：可构建的基线。放工程骨架、约定插件和已经沉淀的笔记。`./gradlew :app:assembleDebug` 必须能过。
- `lab/<topic>`：动手验证。可以故意制造泄漏、改坏构建或试错源码。分支名全小写，用短横线，例如 `lab/coroutines-flow`。
- `notes/<topic>`：可选。源码阅读不想和试错代码混在一起时用，整理完再合并回 `main`。

## 一个专题怎么走

1. 切到 `main` 并拉取最新提交，然后 `git switch -c lab/coroutines-flow`。
2. 在 `labs/<topic>` 写对照实验，把条目加进 `labs/catalog` 的 `LabCatalog.entries`。配合 Cursor 做拷问。
3. 结论写入 `docs/notes/<topic>.md`，从 [`docs/notes/_template.md`](notes/_template.md) 复制。删掉只为试错而存在的临时文件。
4. 回到 `main`，用 `git merge --no-ff lab/coroutines-flow` 合并，保留这条专题的历史。需要里程碑时打 tag，例如 `v0.1-coroutines`。

合并回 `main` 的代码仍然要能编过。破坏性实验留在 `lab/<topic>` 上，不进基线。
