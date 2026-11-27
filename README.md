# RunForMoney3API

这是逃走中插件第三代的公开 API ，提供给第三方插件与脚本引擎，用于基于 Java 的插件扩展或基于脚本语言的游戏脚本包编写。

**!!EOL!!** 第三代逃走中插件已进入生命周期末期，我们不再提供任何功能更新，仅在出现安全问题时提供必要的最少更新。第四代引擎没有通过实现本版本 API 提供向下兼容的计划。

## 导入

你可以使用 Maven/Gradle 导入此 API 以调用逃走中插件的内容。

此仓库的工件在 JitPack 编译，因此需要添加 JitPack 仓库:
```groovy
repositories {
    maven {
        name = 'JitPack'
        url = 'https://jitpack.io'
    }
}
```

工件坐标: `com.github.SNWCreations:RunForMoney3API:main-SNAPSHOT`

如对于 Gradle 的完整示例:
```groovy
repositories {
    maven {
        name = 'JitPack'
        url = 'https://jitpack.io'
    }
}

dependencies {
    compileOnly 'com.github.SNWCreations:RunForMoney3API:main-SNAPSHOT'
}
```

## 许可

RunForMoney3 API - 逃走中插件第三代的编程接口

Copyright (C) 2024, 2025, 2026 SNWCreations, 使用 Apache License 2.0 。

关于许可条款，详见 `LICENSE` 文件。
