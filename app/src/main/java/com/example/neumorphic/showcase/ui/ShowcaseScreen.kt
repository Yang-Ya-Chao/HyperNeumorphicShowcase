package com.example.neumorphic.showcase.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.neumorphic.showcase.designsystem.component.HyperOSDialog
import com.example.neumorphic.showcase.designsystem.component.NeumorphicAvatar
import com.example.neumorphic.showcase.designsystem.component.NeumorphicBadge
import com.example.neumorphic.showcase.designsystem.component.NeumorphicBottomSheet
import com.example.neumorphic.showcase.designsystem.component.NeumorphicButton
import com.example.neumorphic.showcase.designsystem.component.NeumorphicCheckbox
import com.example.neumorphic.showcase.designsystem.component.NeumorphicChipGroup
import com.example.neumorphic.showcase.designsystem.component.NeumorphicCircularProgress
import com.example.neumorphic.showcase.designsystem.component.NeumorphicDivider
import com.example.neumorphic.showcase.designsystem.component.NeumorphicEmptyState
import com.example.neumorphic.showcase.designsystem.component.NeumorphicErrorState
import com.example.neumorphic.showcase.designsystem.component.NeumorphicFAB
import com.example.neumorphic.showcase.designsystem.component.NeumorphicIconButton
import com.example.neumorphic.showcase.designsystem.component.NeumorphicInputField
import com.example.neumorphic.showcase.designsystem.component.NeumorphicLinearProgress
import com.example.neumorphic.showcase.designsystem.component.NeumorphicListItem
import com.example.neumorphic.showcase.designsystem.component.NeumorphicLoadingSpinner
import com.example.neumorphic.showcase.designsystem.component.NeumorphicNavItem
import com.example.neumorphic.showcase.designsystem.component.NeumorphicNavigationBar
import com.example.neumorphic.showcase.designsystem.component.NeumorphicRadioGroup
import com.example.neumorphic.showcase.designsystem.component.NeumorphicRatingBar
import com.example.neumorphic.showcase.designsystem.component.NeumorphicSearchBar
import com.example.neumorphic.showcase.designsystem.component.NeumorphicSegmentedControl
import com.example.neumorphic.showcase.designsystem.component.NeumorphicSkeletonList
import com.example.neumorphic.showcase.designsystem.component.NeumorphicSlider
import com.example.neumorphic.showcase.designsystem.component.NeumorphicSnackbar
import com.example.neumorphic.showcase.designsystem.component.NeumorphicStatisticCard
import com.example.neumorphic.showcase.designsystem.component.NeumorphicStepper
import com.example.neumorphic.showcase.designsystem.component.NeumorphicSwitch
import com.example.neumorphic.showcase.designsystem.component.NeumorphicTabs
import com.example.neumorphic.showcase.designsystem.component.NeumorphicTopAppBar
import com.example.neumorphic.showcase.designsystem.theme.AppSkin
import com.example.neumorphic.showcase.designsystem.theme.LocalHyperColors
import com.example.neumorphic.showcase.designsystem.theme.neumorphicConcave
import com.example.neumorphic.showcase.designsystem.theme.neumorphicConvex

@Composable
fun ShowcaseScreen(currentSkin: AppSkin, onToggleSkin: () -> Unit) {
    val colors = LocalHyperColors.current
    val isGlass = currentSkin == AppSkin.GLASS
    val scrollState = rememberScrollState()
    var entered by remember { mutableStateOf(false) }

    var switchOn by remember { mutableStateOf(true) }
    var checkedA by remember { mutableStateOf(true) }
    var checkedB by remember { mutableStateOf(false) }
    var radioIndex by remember { mutableIntStateOf(0) }
    var chipIndex by remember { mutableIntStateOf(0) }
    var tabIndex by remember { mutableIntStateOf(0) }
    var segmentIndex by remember { mutableIntStateOf(0) }
    var navIndex by remember { mutableIntStateOf(0) }
    var sliderValue by remember { mutableFloatStateOf(62f) }
    var stepperValue by remember { mutableIntStateOf(3) }
    var rating by remember { mutableIntStateOf(4) }
    var searchQuery by remember { mutableStateOf("") }
    var inputText by remember { mutableStateOf("") }
    var passwordText by remember { mutableStateOf("hyper") }
    var textArea by remember { mutableStateOf("设计备注在两种皮肤下都保持清晰可读。") }
    var showAdvanced by remember { mutableStateOf(true) }
    var showDialog by remember { mutableStateOf(false) }
    var showSheet by remember { mutableStateOf(false) }
    var showSnackbar by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) { entered = true }

    @Composable
    fun Modifier.entrance(index: Int): Modifier {
        val delay = index * 45
        val alpha by animateFloatAsState(if (entered) 1f else 0f, tween(420, delay, FastOutSlowInEasing), label = "alpha$index")
        val y by animateFloatAsState(if (entered) 0f else 28f, tween(420, delay, FastOutSlowInEasing), label = "y$index")
        return graphicsLayer { this.alpha = alpha; translationY = y }
    }

    @Composable
    fun Section(title: String, index: Int, content: @Composable ColumnScope.() -> Unit) {
        Spacer(Modifier.height(26.dp))
        Text(title, fontSize = 19.sp, fontWeight = FontWeight.Bold, color = colors.textPrimary, modifier = Modifier.entrance(index))
        Spacer(Modifier.height(12.dp))
        Column(Modifier.fillMaxWidth().entrance(index), verticalArrangement = Arrangement.spacedBy(12.dp), content = content)
    }

    val pageBg = if (isGlass) {
        Modifier
    } else {
        Modifier.background(Brush.verticalGradient(listOf(colors.pageGradientTop, colors.pageGradientMid, colors.pageGradientBottom)))
    }

    Box(Modifier.fillMaxSize().then(pageBg)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = 22.dp)
                .padding(top = 42.dp, bottom = 96.dp)
        ) {
            NeumorphicTopAppBar(
                title = "HyperNeumorphic 展示",
                subtitle = if (isGlass) "玻璃态皮肤，浮层控件独立渲染" else "新拟态皮肤，柔和浮雕控件",
                modifier = Modifier.entrance(0)
            ) {
                NeumorphicIconButton(label = if (isGlass) "玻" else "拟", selected = isGlass, onClick = onToggleSkin)
                NeumorphicIconButton(label = "?", onClick = { showDialog = true })
            }

            Section("操作控件", 1) {
                NeumorphicButton("主要按钮", onClick = {}, modifier = Modifier.fillMaxWidth())
                NeumorphicButton("次要按钮", onClick = {}, isPrimary = false, modifier = Modifier.fillMaxWidth())
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    NeumorphicButton("禁用状态", onClick = {}, enabled = false, modifier = Modifier.weight(1f))
                    NeumorphicButton("打开面板", onClick = { showSheet = true }, modifier = Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    NeumorphicIconButton(label = "主", selected = true, onClick = {})
                    NeumorphicIconButton(label = "次", onClick = {})
                    NeumorphicIconButton(label = "禁", enabled = false, onClick = {})
                    Spacer(Modifier.weight(1f))
                    NeumorphicFAB(onClick = {}) { Text("+", fontSize = 26.sp, color = colors.primary) }
                }
                NeumorphicSegmentedControl(
                    options = listOf("今日", "本周", "本月"),
                    selectedIndex = segmentIndex,
                    onSelect = { segmentIndex = it }
                )
            }

            Section("输入控件", 2) {
                NeumorphicSearchBar(query = searchQuery, onQueryChange = { searchQuery = it })
                NeumorphicInputField(value = inputText, onValueChange = { inputText = it }, placeholder = "项目名称", modifier = Modifier.fillMaxWidth(), isFocused = inputText.isNotEmpty())
                NeumorphicInputField(value = passwordText, onValueChange = { passwordText = it }, placeholder = "密码", modifier = Modifier.fillMaxWidth(), trailingContent = {
                    Text("隐藏", color = colors.primary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                })
                NeumorphicInputField(value = textArea, onValueChange = { textArea = it }, placeholder = "备注", modifier = Modifier.fillMaxWidth().height(84.dp), isFocused = true)
            }

            Section("选择控件", 3) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("皮肤切换", modifier = Modifier.weight(1f), color = colors.textPrimary)
                    NeumorphicSwitch(checked = isGlass, onCheckedChange = { onToggleSkin() })
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(18.dp)) {
                    NeumorphicCheckbox(checked = checkedA, onCheckedChange = { checkedA = it }, label = "提醒")
                    NeumorphicCheckbox(checked = checkedB, onCheckedChange = { checkedB = it }, label = "同步")
                }
                NeumorphicRadioGroup(options = listOf("方案一", "方案二", "方案三"), selectedIndex = radioIndex, onSelect = { radioIndex = it })
                NeumorphicChipGroup(options = listOf("全部", "进行中", "已完成", "已归档"), selectedIndex = chipIndex, onSelect = { chipIndex = it })
                NeumorphicRatingBar(value = rating, onValueChange = { rating = it })
            }

            Section("数值控件", 4) {
                Text("滑动值 ${sliderValue.toInt()}%", fontSize = 13.sp, color = colors.textSecondary)
                NeumorphicSlider(value = sliderValue, valueRange = 0f..100f, onValueChange = { sliderValue = it }, activeColor = colors.primary)
                NeumorphicStepper(value = stepperValue, onValueChange = { stepperValue = it }, range = 0..9, label = "数量")
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    NeumorphicStatisticCard("在线率", "99.8%", "+2.4%", modifier = Modifier.weight(1f), color = colors.success)
                    NeumorphicStatisticCard("延迟", "42ms", "-8ms", modifier = Modifier.weight(1f), color = colors.warning)
                }
            }

            Section("导航控件", 5) {
                NeumorphicTabs(tabs = listOf("概览", "详情", "设置"), selectedIndex = tabIndex, onSelect = { tabIndex = it })
                NeumorphicNavigationBar(
                    items = listOf(
                        NeumorphicNavItem("首页", "首"),
                        NeumorphicNavItem("统计", "统"),
                        NeumorphicNavItem("任务", "任"),
                        NeumorphicNavItem("我的", "我")
                    ),
                    selectedIndex = navIndex,
                    onSelect = { navIndex = it }
                )
            }

            Section("数据展示", 6) {
                Box(Modifier.fillMaxWidth().neumorphicConvex(22.dp, 4.dp)) {
                    Column {
                        NeumorphicListItem(headline = "用户资料", supporting = "头像、徽章和尾部操作", leading = {
                            NeumorphicAvatar(size = 42.dp, content = { Text("用", color = colors.primary, fontWeight = FontWeight.Bold) })
                        }, trailing = { NeumorphicBadge("新") }, onClick = {})
                        NeumorphicDivider()
                        NeumorphicListItem(headline = "系统状态", supporting = "所有服务运行正常", leading = {
                            NeumorphicIconButton(label = "好", selected = true, onClick = {}, size = 40.dp)
                        }, trailing = { Text("在线", color = colors.success, fontSize = 12.sp) }, onClick = {})
                    }
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Box(Modifier.weight(1f).height(76.dp).neumorphicConvex(20.dp, 4.dp), contentAlignment = Alignment.Center) {
                        Text("凸起面", color = colors.textPrimary, fontWeight = FontWeight.SemiBold)
                    }
                    Box(Modifier.weight(1f).height(76.dp).neumorphicConcave(20.dp, 3.dp), contentAlignment = Alignment.Center) {
                        Text("凹陷面", color = colors.textSecondary, fontWeight = FontWeight.SemiBold)
                    }
                }
            }

            Section("反馈状态", 7) {
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    NeumorphicLinearProgress(progress = 0.74f, modifier = Modifier.weight(1f))
                    NeumorphicCircularProgress(progress = 0.68f, size = 58.dp, color = colors.success)
                    NeumorphicLoadingSpinner(size = 54.dp, color = colors.warning)
                }
                Box(Modifier.fillMaxWidth().neumorphicConvex(20.dp, 4.dp)) {
                    NeumorphicEmptyState(
                        icon = "0",
                        title = "空状态",
                        subtitle = "当列表暂无内容时使用这个状态。",
                        action = { NeumorphicButton("创建项目", onClick = {}, height = 42.dp, cornerRadius = 20.dp) }
                    )
                }
                Box(Modifier.fillMaxWidth().neumorphicConvex(20.dp, 4.dp)) {
                    NeumorphicErrorState(title = "错误状态", subtitle = "重试按钮让用户留在当前流程中。", onRetry = {})
                }
                Box(Modifier.fillMaxWidth().neumorphicConvex(20.dp, 4.dp)) {
                    NeumorphicSkeletonList(lines = 3)
                }
                NeumorphicButton(if (showAdvanced) "收起高级面板" else "展开高级面板", onClick = { showAdvanced = !showAdvanced }, isPrimary = false)
                AnimatedVisibility(showAdvanced) {
                    Column(Modifier.fillMaxWidth().neumorphicConcave(20.dp, 3.dp).padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("可展开面板", color = colors.textPrimary, fontWeight = FontWeight.SemiBold)
                        Text("用于承载密集设置或高级选项，展开后仍保持清晰层级。", color = colors.textSecondary, fontSize = 13.sp)
                    }
                }
            }
        }

        AnimatedVisibility(showSnackbar, modifier = Modifier.align(Alignment.BottomCenter).padding(18.dp)) {
            NeumorphicSnackbar(message = "组件覆盖已更新", actionText = "知道了", onAction = { showSnackbar = false })
        }
    }

    if (showDialog) {
        HyperOSDialog(
            title = "浮层对话框",
            message = "对话框、底部面板、下拉菜单和提示条在玻璃态下使用独立浮层渲染。",
            confirmText = "完成",
            cancelText = "取消",
            onConfirm = { showDialog = false },
            onCancel = { showDialog = false }
        )
    }

    NeumorphicBottomSheet(visible = showSheet, onDismiss = { showSheet = false }, title = "底部面板") {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            NeumorphicListItem(headline = "编辑", supporting = "主要操作", leading = { Text("编", color = colors.primary) }, onClick = {})
            NeumorphicListItem(headline = "分享", supporting = "次要操作", leading = { Text("享", color = colors.primary) }, onClick = {})
            NeumorphicListItem(headline = "删除", supporting = "危险操作", leading = { Text("删", color = colors.error) }, onClick = {})
            Spacer(Modifier.height(8.dp))
            NeumorphicButton("关闭", onClick = { showSheet = false }, isPrimary = false, modifier = Modifier.fillMaxWidth())
        }
    }
}
