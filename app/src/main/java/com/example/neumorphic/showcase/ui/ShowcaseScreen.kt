package com.example.neumorphic.showcase.ui

import androidx.compose.animation.*
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.neumorphic.showcase.designsystem.component.*
import com.example.neumorphic.showcase.designsystem.theme.*
import com.example.neumorphic.showcase.designsystem.token.neumorphicClickable
import com.example.neumorphic.showcase.designsystem.token.neumorphicTap

@Composable
fun ShowcaseScreen(currentSkin: AppSkin, onToggleSkin: () -> Unit) {
    val colors = LocalHyperColors.current
    val gTokens = LocalGlassTokens.current
    val isDark = colors === DarkHyperColors
    val isGlass = currentSkin == AppSkin.GLASS
    val scrollState = rememberScrollState()
    val textPri = if (isGlass) gTokens.textPrimary else colors.textPrimary
    val textSec = if (isGlass) gTokens.textSecondary else colors.textSecondary
    val textTer = if (isGlass) gTokens.textTertiary else colors.textTertiary

    // 展示用的临时状态
    var switchOn by remember { mutableStateOf(true) }
    var checked1 by remember { mutableStateOf(true) }
    var checked2 by remember { mutableStateOf(false) }
    var radioIdx by remember { mutableIntStateOf(0) }
    var chipIdx by remember { mutableIntStateOf(0) }
    var tabIdx by remember { mutableIntStateOf(0) }
    var sliderVal by remember { mutableFloatStateOf(45f) }
    var inputText by remember { mutableStateOf("") }
    var showDialog by remember { mutableStateOf(false) }
    var showSheet by remember { mutableStateOf(false) }
    var loading by remember { mutableStateOf(false) }
    var entrance by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { entrance = true }

    @Composable
    fun Modifier.entrance(idx: Int): Modifier {
        val d = idx * 60
        val a by animateFloatAsState(if (entrance) 1f else 0f, tween(600, d, FastOutSlowInEasing), label = "ea$idx")
        val y by animateFloatAsState(if (entrance) 0f else 40f, tween(600, d, FastOutSlowInEasing), label = "ey$idx")
        return this.graphicsLayer { alpha = a; translationY = y }
    }

    @Composable
    fun SectionHeader(title: String, idx: Int) {
        Spacer(Modifier.height(28.dp))
        Text(title, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = textPri, modifier = Modifier.entrance(idx).padding(start = 2.dp))
        Spacer(Modifier.height(14.dp))
    }

    // 页面背景
    val pageBg = if (isGlass) Modifier else Modifier.background(Brush.verticalGradient(listOf(colors.pageGradientTop, colors.pageGradientMid, colors.pageGradientBottom)))

    Box(modifier = Modifier.fillMaxSize().then(pageBg)) {
        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(scrollState).padding(horizontal = 24.dp).padding(top = 48.dp, bottom = 40.dp)
        ) {
            // ═══ 标题栏 ═══
            Row(Modifier.fillMaxWidth().entrance(0), verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(46.dp).neumorphicConvex(16.dp, elevation = 4.dp), contentAlignment = Alignment.Center) {
                    Text("◆", fontSize = 18.sp, color = colors.primary)
                }
                Spacer(Modifier.width(14.dp))
                Column {
                    Text("设计系统 · Design System", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = textPri)
                    Text("新拟态 / 玻璃态 双引擎组件库", fontSize = 13.sp, color = textSec)
                }
            }

            // ═══ 皮肤切换 ═══
            Spacer(Modifier.height(16.dp))
            Row(Modifier.fillMaxWidth().entrance(1), verticalAlignment = Alignment.CenterVertically) {
                Surface(shape = RoundedCornerShape(20.dp), color = if (isGlass) gTokens.textPrimary.copy(alpha = 0.08f) else colors.badgeBackground,
                    modifier = Modifier.neumorphicConvex(20.dp, 3.dp)) {
                    Text(if (isGlass) " 玻璃态 Glass " else " 新拟态 Neumorphism ", fontSize = 13.sp, fontWeight = FontWeight.Medium,
                        color = if (isGlass) gTokens.textPrimary else colors.badgeText, modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp))
                }
                Spacer(Modifier.weight(1f))
                Text("切换风格", fontSize = 14.sp, color = textSec)
                Spacer(Modifier.width(10.dp))
                NeumorphicSwitch(checked = isGlass, onCheckedChange = { onToggleSkin() })
            }

            // ═══════════ 1. 按钮 ═══════════
            SectionHeader("按钮 Button", 2)
            Column(Modifier.fillMaxWidth().entrance(2), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                NeumorphicButton("主要按钮 Primary", onClick = {}, modifier = Modifier.fillMaxWidth())
                NeumorphicButton("次要按钮 Secondary", onClick = {}, isPrimary = false, modifier = Modifier.fillMaxWidth())
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    NeumorphicButton("禁用", onClick = {}, enabled = false, modifier = Modifier.weight(1f))
                    NeumorphicButton(if (loading) "加载中…" else "加载态", onClick = { loading = true }, isLoading = loading, modifier = Modifier.weight(1f))
                }
                NeumorphicButton("带图标", onClick = {}, modifier = Modifier.fillMaxWidth(), icon = { Text("→", fontSize = 18.sp, color = colors.primary) })
                // FAB
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    NeumorphicFAB(onClick = {}, size = 56.dp)
                    NeumorphicFAB(onClick = {}, size = 48.dp) { Text("✎", fontSize = 22.sp, color = colors.success) }
                    NeumorphicFAB(onClick = {}, size = 40.dp) { Text("★", fontSize = 18.sp, color = colors.warning) }
                }
            }

            // ═══════════ 2. 输入 ═══════════
            SectionHeader("输入框 Input", 3)
            Column(Modifier.fillMaxWidth().entrance(3), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                NeumorphicInputField(value = inputText, onValueChange = { inputText = it }, placeholder = "请输入文本…", modifier = Modifier.fillMaxWidth())
                NeumorphicInputField(value = "已填充内容", onValueChange = {}, modifier = Modifier.fillMaxWidth())
                NeumorphicInputField(value = "已禁用", onValueChange = {}, modifier = Modifier.fillMaxWidth(), isFocused = false)
            }

            // ═══════════ 3. 选择 Selection ═══════════
            SectionHeader("选择 Selection", 4)
            Column(Modifier.fillMaxWidth().entrance(4), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                // Switch
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text("Switch 开关", Modifier.weight(1f), fontSize = 15.sp, color = textPri)
                    NeumorphicSwitch(checked = switchOn, onCheckedChange = { switchOn = it })
                }
                // Checkbox
                Text("Checkbox 复选框", fontSize = 13.sp, color = textSec)
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                    NeumorphicCheckbox(checked = checked1, onCheckedChange = { checked1 = it }, label = "选项 A")
                    NeumorphicCheckbox(checked = checked2, onCheckedChange = { checked2 = it }, label = "选项 B")
                }
                // Radio
                Text("Radio 单选框", fontSize = 13.sp, color = textSec)
                NeumorphicRadioGroup(options = listOf("方案 Alpha", "方案 Beta", "方案 Gamma"), selectedIndex = radioIdx, onSelect = { radioIdx = it })
                // Chips
                Text("Chip 标签组", fontSize = 13.sp, color = textSec)
                NeumorphicChipGroup(options = listOf("全部", "进行中", "已完成", "已归档"), selectedIndex = chipIdx, onSelect = { chipIdx = it })
            }

            // ═══════════ 4. 进度 Progress ═══════════
            SectionHeader("进度 Progress", 5)
            Column(Modifier.fillMaxWidth().entrance(5), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                NeumorphicLinearProgress(progress = 0.72f, modifier = Modifier.fillMaxWidth())
                NeumorphicLinearProgress(progress = 0.35f, modifier = Modifier.fillMaxWidth(), color = colors.success)
                NeumorphicLinearProgress(progress = 0.12f, modifier = Modifier.fillMaxWidth(), color = colors.error)
                Row(horizontalArrangement = Arrangement.spacedBy(20.dp), verticalAlignment = Alignment.CenterVertically) {
                    NeumorphicCircularProgress(progress = 0.78f, size = 56.dp, color = colors.primary)
                    NeumorphicCircularProgress(progress = 0.45f, size = 56.dp, color = colors.success)
                    NeumorphicLoadingSpinner(size = 56.dp, color = colors.warning)
                    Text("不定态加载", fontSize = 12.sp, color = textSec)
                }
            }

            // ═══════════ 5. 滑动器 Slider ═══════════
            SectionHeader("滑动器 Slider", 6)
            Column(Modifier.fillMaxWidth().entrance(6)) {
                Text("当前值: ${sliderVal.toInt()}%", fontSize = 13.sp, color = textSec)
                Spacer(Modifier.height(8.dp))
                NeumorphicSlider(value = sliderVal, valueRange = 0f..100f, onValueChange = { sliderVal = it }, activeColor = colors.primary, modifier = Modifier.fillMaxWidth())
            }

            // ═══════════ 6. 卡片 Cards ═══════════
            SectionHeader("卡片 Cards", 7)
            Column(Modifier.fillMaxWidth().entrance(7), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Box(Modifier.weight(1f).height(80.dp).neumorphicConvex(24.dp, 6.dp), contentAlignment = Alignment.Center) {
                        Text("凸起 · Convex", fontSize = 14.sp, fontWeight = FontWeight.Medium, color = textPri)
                    }
                    Box(Modifier.weight(1f).height(80.dp).neumorphicConcave(24.dp, 4.dp), contentAlignment = Alignment.Center) {
                        Text("凹陷 · Concave", fontSize = 14.sp, fontWeight = FontWeight.Medium, color = textSec)
                    }
                }
                // 渐变内容卡片
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Box(Modifier.weight(1f).height(72.dp).clip(RoundedCornerShape(20.dp)).background(Brush.verticalGradient(listOf(colors.rangeStart, colors.rangeEnd))).neumorphicConvex(20.dp, 4.dp).padding(14.dp)) {
                        Column { Text("数据面板", fontSize = 11.sp, color = textSec); Text("72%", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = colors.rangeAccent) }
                    }
                    Box(Modifier.weight(1f).height(72.dp).clip(RoundedCornerShape(20.dp)).background(Brush.verticalGradient(listOf(colors.tempStart, colors.tempEnd))).neumorphicConvex(20.dp, 4.dp).padding(14.dp)) {
                        Column { Text("状态监控", fontSize = 11.sp, color = textSec); Text("OK", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = colors.tempAccent) }
                    }
                }
            }

            // ═══════════ 7. 标签与徽章 ═══════════
            SectionHeader("徽章 Badge", 8)
            Row(Modifier.fillMaxWidth().entrance(8), horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                NeumorphicBadge(text = "新功能")
                NeumorphicBadge(text = "进行中", color = colors.warning)
                NeumorphicBadge(text = "已完成", color = colors.success)
                NeumorphicBadge(text = "已暂停", color = colors.error)
                NeumorphicBadge(text = "v2.0", color = colors.textSecondary)
            }

            // ═══════════ 8. 导航 Tabs ═══════════
            SectionHeader("导航标签 Tabs", 9)
            NeumorphicTabs(tabs = listOf("概览", "详情", "设置", "关于"), selectedIndex = tabIdx, onSelect = { tabIdx = it }, modifier = Modifier.fillMaxWidth().entrance(9))

            // ═══════════ 9. 列表 List ═══════════
            SectionHeader("列表 List", 10)
            Box(Modifier.fillMaxWidth().entrance(10).neumorphicConvex(20.dp, 4.dp)) {
                Column {
                    NeumorphicListItem(headline = "用户资料", supporting = "查看和编辑个人信息", onClick = {})
                    NeumorphicDivider()
                    NeumorphicListItem(headline = "通知设置", supporting = "管理消息推送偏好", onClick = {})
                    NeumorphicDivider()
                    NeumorphicListItem(headline = "隐私与安全", supporting = "密码、双重验证", onClick = {})
                    NeumorphicDivider()
                    NeumorphicListItem(headline = "帮助与反馈", supporting = "常见问题与客服", onClick = {})
                }
            }

            // ═══════════ 10. 头像 Avatar ═══════════
            SectionHeader("头像 Avatar", 11)
            Row(Modifier.fillMaxWidth().entrance(11), horizontalArrangement = Arrangement.spacedBy(14.dp), verticalAlignment = Alignment.CenterVertically) {
                listOf(44.dp, 56.dp, 72.dp).forEach { s ->
                    NeumorphicAvatar(content = { Text("U", fontSize = (s.value * 0.38f).sp, fontWeight = FontWeight.Bold, color = colors.primary) }, size = s)
                }
                NeumorphicAvatar(content = { Text("👤", fontSize = 26.sp) }, size = 56.dp)
            }

            // ═══════════ 11. 空状态 ═══════════
            SectionHeader("空状态 EmptyState", 12)
            Box(Modifier.fillMaxWidth().entrance(12).neumorphicConvex(20.dp, 4.dp)) {
                NeumorphicEmptyState(icon = "📋", title = "暂无数据", subtitle = "当前列表为空，点击下方按钮添加", action = {
                    NeumorphicButton("添加项目", onClick = {}, height = 42.dp, cornerRadius = 20.dp)
                })
            }

            // ═══════════ 12. 骨架屏 ═══════════
            SectionHeader("骨架屏 Skeleton", 13)
            Box(Modifier.fillMaxWidth().entrance(13).neumorphicConvex(20.dp, 4.dp)) {
                NeumorphicSkeletonList(lines = 3)
            }

            // ═══════════ 13. 对话框与底部面板 ═══════════
            SectionHeader("反馈 Feedback", 14)
            Row(Modifier.fillMaxWidth().entrance(14), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                NeumorphicButton("对话框", onClick = { showDialog = true }, modifier = Modifier.weight(1f), height = 46.dp, cornerRadius = 18.dp)
                NeumorphicButton("底部面板", onClick = { showSheet = true }, isPrimary = false, modifier = Modifier.weight(1f), height = 46.dp, cornerRadius = 18.dp)
            }

            // ═══════════ 尾部 ═══════════
            Spacer(Modifier.height(48.dp))
            Text("HyperNeumorphic · 通用 UI 组件库", fontSize = 12.sp, color = textTer, modifier = Modifier.fillMaxWidth().entrance(15))
            Text("Neumorphism / Glassmorphism 双引擎 · ${if (isDark) "深色" else "浅色"}模式", fontSize = 11.sp, color = textTer, modifier = Modifier.entrance(16))
            Spacer(Modifier.height(16.dp))
        }
    }

    // 对话框
    if (showDialog) HyperOSDialog(
        title = "提示", message = "这是一个通用对话框组件。24dp 圆角 + 8dp 浮雕 elevation，按钮按下时自动凹陷。",
        confirmText = "确定", cancelText = "取消",
        onConfirm = { showDialog = false }, onCancel = { showDialog = false }
    )

    // 底部面板
    NeumorphicBottomSheet(visible = showSheet, onDismiss = { showSheet = false }, title = "操作面板") {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            NeumorphicListItem(headline = "编辑", leading = { Text("✎", fontSize = 20.sp) })
            NeumorphicListItem(headline = "分享", leading = { Text("↗", fontSize = 20.sp) })
            NeumorphicListItem(headline = "删除", leading = { Text("🗑", fontSize = 20.sp) })
            Spacer(Modifier.height(8.dp))
            NeumorphicButton("取消", onClick = { showSheet = false }, isPrimary = false, modifier = Modifier.fillMaxWidth())
        }
    }
}
