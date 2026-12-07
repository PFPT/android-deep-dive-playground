package pfpt.android.deepdive.labs.catalog

data class LabEntry(
    val id: String,
    val title: String,
    val summary: String,
)

// 注册表和壳分开：专题分支只改这份列表并带上自己的模块，app 不用跟着改导航结构。
object LabCatalog {
    val entries: List<LabEntry> = emptyList()
}
