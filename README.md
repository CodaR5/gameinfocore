

# GameInfoCore

GameInfoCore is a lightweight library mod that provides the shared foundation for [GameInfo](https://modrinth.com/mod/gameinfo). It contains no gameplay content, adds nothing visible to the game, and does nothing on its own — it only exists so that GameInfo (and any future mod built on the same framework) does not have to ship the same code twice.

> **Copyright and Source Notice**
> This project is extracted and refactored from the GUI and configuration code of GameInfo by basketikun and ifcifc. The copyright of the original code belongs to the original authors. **The refactored code in this project is open-sourced under the GNU LGPL-3.0 license.** If you are the original author and do not wish this project to continue being distributed, please contact me via GitHub and I will immediately delete the relevant code and releases.

**This is a required dependency. GameInfo will refuse to load if GameInfoCore is not installed.**

## What It Provides

- **Ponder framework**: the hold-a-key-to-explain interaction, including the progress indicator, the sliding explanation panel, and the topic/page data structure.
- **Scrollable configuration screen**: a single-page scrolling container that keeps widget positions consistent while scrolling and handles mouse wheel events.
- **Color picker**: an ARGB palette with a hex input field and click-to-confirm swatches.
- **GUI helpers**: toggle buttons, number fields, validated text fields, and option buttons built on vanilla widgets.
- **Configuration I/O**: a properties-based reader and writer with typed getters, so mods can persist settings without depending on a serialization library.
- **Utilities**: hex color conversion between string, decimal, and integer forms.

## Installation

Place the matching `.jar` into `.minecraft/mods/` alongside GameInfo. No configuration is required, and the mod produces no log spam or visible output.

- **Client**: required.
- **Server**: not required. GameInfoCore contains only client-side rendering and configuration code.

## Compatibility

- Minecraft 26.4
- Fabric Loader 0.20.1 and above
- Fabric API

## License

The refactored code in this project is licensed under **GNU LGPL-3.0**. The copyright of the original GameInfo code remains with its original authors.

Source: [GitHub](https://github.com/CodaR5/gameinfocore)

---

# GameInfoCore

GameInfoCore 是一个轻量级的前置库，为 [GameInfo](https://modrinth.com/mod/gameinfo) 提供共用的底层框架。它不包含任何游戏内容，不会在游戏里显示任何东西，单独安装也不会产生任何效果——它的作用只是让 GameInfo（以及未来基于同一套框架的模组）不必重复实现同一份代码。

> **版权与来源声明**
> 本项目抽取并重构自 basketikun、ifcifc 的 GameInfo 中的 GUI 与配置相关代码，原始代码版权归原作者所有。**本项目重构后的代码依据 GNU LGPL-3.0 许可证开源。** 如您是原作者且不希望此项目继续分发，请通过 GitHub 联系我，我将立即删除相关代码及发布物。

**这是必需的前置。未安装 GameInfoCore 时，GameInfo 将拒绝加载。**

## 提供内容

- **思索框架**：长按按键查看说明的整套交互，包含进度指示、上滑说明面板以及主题/分页数据结构。
- **滚动配置界面**：单页滚动容器，滚动时控件位置保持一致，并统一处理滚轮事件。
- **颜色选择器**：ARGB 色板，支持十六进制输入框与点击取色。
- **GUI 辅助方法**：开关按钮、数字输入框、带校验的文本框、选项按钮，均基于原版控件构建。
- **配置读写**：基于 properties 的读写封装，提供带类型的取值方法，模组无需再引入序列化库即可保存配置。
- **工具方法**：十六进制颜色在字符串、十进制与整数之间的相互转换。

## 安装说明

将对应版本的 `.jar` 与 GameInfo 一同放入 `.minecraft/mods/` 即可。无需任何额外配置，也不会产生多余的日志输出或界面元素。

- **客户端**：必需。
- **服务端**：不需要。GameInfoCore 只包含客户端渲染与配置相关代码。

## 兼容性

- Minecraft 26.4
- Fabric Loader 0.20.1 及以上
- Fabric API

## 许可证

本项目重构后的代码依据 **GNU LGPL-3.0** 许可证开源。GameInfo 原始代码的版权仍归原作者所有。

源码：[GitHub](https://github.com/CodaR5/gameinfocore)

---

两点提醒：

1. GameInfo 的描述里也应该加一句“需要安装 GameInfoCore”，否则玩家下载后会看到缺少前置的报错。
2. Modrinth 上 GameInfoCore 的**环境标记**建议勾选 Client 和 Server 都要，或者只勾 Client。因为它的 `fabric.mod.json` 目前是 `"environment": "*"`，但代码只涉及客户端。
