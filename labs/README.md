# 实验模块

一个专题一个 Android library，例如 `labs/coroutines-flow`。每个模块放三样东西：一个能复现的现象、一个对照做法、一段短说明。

`labs/catalog` 只保留 `LabEntry` 和列表。专题分支把条目加进 `LabCatalog.entries`，壳读取这份列表，不在 `app` 里写死专题。

Library 约定插件会打开 Compose，并带上 Compose Runtime。没有这份依赖时，编译器会直接失败，即使这个模块里还没有 `@Composable`。

`main` 上的列表保持为空，直到某个专题合并回来。留下来的是可复现对照，不是临时试错代码。结论写在 `docs/notes/<topic>.md`。
