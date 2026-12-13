# 编码工具箱 1.031（源码还原）

> 从 `编码工具箱_1.031.apk` 反编译还原出的 Android 工程，包名、版本、应用名、图标、类名、布局、assets 均与原包保持一致（资源名已按 Android 规范重命名为英文 snake_case），可直接用 Android Studio 打开、编译、安装。

---

## ⚠️ 免责声明与版权

- 本工程**仅供学习、研究与个人备份**，请勿用于商业用途或二次分发。
- 原应用《编码工具箱》版权归原作者 **逗比滑稽** 所有（[bbs.binmt.cc uid=48894](https://bbs.binmt.cc/home.php?mod=space&uid=48894&do=profile)，QQ 群 `787323730`）。
- 本仓库与原作者无关，未获得原作者授权。若原作者认为本仓库侵犯其权益，请联系删除，本人会立即配合。
- 原始签名私钥已丢失，本工程使用**新生成的密钥**重新签名，因此无法与原版覆盖安装。
- 工程内保留的 `assets/jiagu.dex` 是原包自带的加固壳二进制文件，仅作为功能依赖保留；`jiagu-src/StubApp.java` 是其反编译源码，仅供阅读，不参与编译。

---

## 功能概览

### 编码 / 加密

- Base16 / Base32 / Base36 / Base58 / Base62 / Base64 / Base85 / Base91
- Byte、URL、Unicode 转码
- AES、DES、RC4、RSA 加解密
- Hash：MD2 / MD4 / MD5 / SHA 系列、CRC32

### 格式转换

- 简体 ↔ 繁体
- 大小写转换、字符串反转、文本替换
- 时间戳 ↔ 日期
- 字符串 ↔ ASCII
- Smali → 正则
- 浮点数 ↔ 进制
- 字符串 ↔ Hex、进制互转、ArmHex 反转

### 文件 / APK 工具

- 文件字节对比
- 文件分割 / 合并
- CRC 篡改
- DexLoader：动态加载并执行本地 dex 的静态方法
- APK Encryption：Dex 完整性加固（生成加固后的 `classes.dex`）
- APK Decryption：随风加固 2.1–2.2 / Arm 加固静态脱壳
- Dex Fix：修复 dex 文件头 checksum / SHA-1 / size

### 设置 / 个性化

- 主题颜色、夜间模式、自动切换
- 功能排序、算法排序、算法隐藏
- 猫叫、自定义 Toast、自定义挂件
- 开发者模式、自定义问候语
- 关于页、意见反馈、QQ 群入口

---

## 工程信息

| 项目 | 值 |
| --- | --- |
| 包名 | `com.doubihuaji.Tool` |
| 应用名 | 编码工具箱 |
| versionName | `1.031` |
| versionCode | `1` |
| minSdk | 19 |
| targetSdk | 28 |
| compileSdk | 33 |
| AGP | 8.7.3 |
| Gradle | 8.14.3（已内置 Wrapper） |
| JDK | 17 |
| 语言 | Java |
| 权限 | `READ_EXTERNAL_STORAGE`、`WRITE_EXTERNAL_STORAGE`、`INTERNET` |
| 入口 | `com.doubihuaji.Tool.MainActivity` |
| Application | `com.doubihuaji.Tool.App` |

---

## 目录结构

```text
CodeToolboxRestored/
├── app/
│   ├── build.gradle                 # 模块配置、release 签名
│   ├── proguard-rules.pro
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── assets/                  # Cat.mp3、简繁字典、Ciallo.txt、jiagu.dex
│       ├── java/com/doubihuaji/Tool/
│       │   ├── App.java
│       │   ├── MainActivity.java
│       │   ├── SettingsActivity.java
│       │   ├── WeiActivity.java
│       │   ├── PublicCode.java
│       │   ├── Http.java
│       │   ├── UI/                  # DragListView、DragAdapter
│       │   └── util/                # 各编码/加密/文件/APK 工具 Activity
│       └── res/
│           ├── layout/              # activity_*、item_*、view_* 等语义化布局
│           ├── drawable/            # ic_*、bg_*、selector/shape 及 view_*/dialog_* 弹窗布局
│           ├── menu/
│           └── values/ values-v21/ values-v22/
├── jiagu-src/
│   └── StubApp.java                 # 加固壳反编译源码，仅参考，不参与编译
├── keystore.jks                     # 新签名密钥（见下方安全提示）
├── build.gradle
├── settings.gradle
├── gradle.properties
└── README.md
```

> 原包资源名已按 Android 官方规范重命名为英文 snake_case（如 `activity_main.xml`、`ic_launcher.png`、`btn_encode`、`theme_orange` 等），并已同步更新工程内全部 `R.*`、`@drawable/`、`@+id/`、`?attr/` 引用；如需再次重命名，请通过 Android Studio 的 Rename 重构以保持引用一致。

---

## 构建

### 环境准备

1. 安装 JDK 17。
2. 安装 Android SDK Platform 33、Build-Tools 33.0.2 或更高版本。
3. 无需单独安装 Gradle，工程已内置 Wrapper 8.14.3。

### Android Studio

直接打开工程根目录，等待 Gradle Sync 完成，然后：

```bash
# Debug
./gradlew :app:assembleDebug

# Release（已配置签名）
./gradlew :app:assembleRelease
```

> 工程已内置 Gradle Wrapper（8.14.3），无需额外安装 Gradle；首次构建会自动下载对应发行版。

### 输出

```text
app/build/outputs/apk/release/app-release.apk
```

---

## GitHub Actions 持续集成

工作流文件：`.github/workflows/android.yml`

触发条件：

- push 到 `main` / `master`
- Pull Request
- 手动 `workflow_dispatch`
- 推送 `v*` 标签时，额外创建 GitHub Release 并上传 APK

构建流程：

```text
JDK 17 → Android SDK 33 / Build-Tools → Gradle 8.14.3
→ ./gradlew :app:assembleRelease
→ 上传 APK 工件
→ 标签构建时自动发布 Release
```

### 方式一：使用仓库内密钥

默认直接使用仓库里的 `keystore.jks`，无需额外配置。

### 方式二：使用 GitHub Secrets（公开仓库推荐）

在仓库 **Settings → Secrets and variables → Actions** 中添加：

| Secret | 说明 |
| --- | --- |
| `KEYSTORE_BASE64` | `keystore.jks` 的 Base64 内容 |
| `KEYSTORE_PASSWORD` | keystore 密码 |
| `KEY_ALIAS` | key 别名 |
| `KEY_PASSWORD` | key 密码 |

生成 Base64：

```bash
base64 -w0 keystore.jks > keystore.b64
```

工作流检测到 `KEYSTORE_BASE64` 后，会用它覆盖仓库内的 `keystore.jks`。

> 更换密钥后，必须同步更新 `UtilActivity.setHandler()` 中的签名哈希 `-1897496739`，否则“加密 / 解密”会按原逻辑闪退。

---

## 签名与签名校验

### 签名配置

`app/build.gradle` 中已配置，并支持通过环境变量覆盖：

```groovy
def keystorePath = System.getenv("KEYSTORE_PATH") ?: "../keystore.jks"

signingConfigs {
    release {
        storeFile file(keystorePath)
        storePassword System.getenv("KEYSTORE_PASSWORD") ?: "123456"
        keyAlias System.getenv("KEY_ALIAS") ?: "codetoolbox"
        keyPassword System.getenv("KEY_PASSWORD") ?: "123456"
    }
}
```

当前证书信息：

```text
CN = CodeToolboxRestored
SHA-256 = 58d5d3db6fbea2c22ea90b5d60921434941ab7013a059afb3b16c6c71d1bc689
```

> 🔐 **上传 GitHub 前请注意**：`keystore.jks` 和明文密码一起公开，意味着任何人都能用同一密钥签名。若你介意，请：
> 1. 删除仓库中的 `keystore.jks`；
> 2. 在 `build.gradle` 中改用环境变量读取；
> 3. 重新生成密钥，并同步更新下方签名校验值；
> 4. 将 `keystore.jks`、`local.properties`、`*.apk` 加入 `.gitignore`。

### 签名校验（重要）

原应用在 `UtilActivity.setHandler()` 中内置了签名校验。若签名不匹配，它会故意把内部 `Handler` 替换成未初始化的假 Activity，导致点击“加密 / 解密”时 NPE 闪退。

本工程已恢复该校验，并把校验值替换为新密钥的 `Signature.hashCode()`：

```java
if (packageManager.getPackageInfo(getPackageName(), 64)
        .signatures[0].hashCode() != -1897496739) {
    this.handler = new HandlerMessage(new UtilActivity());
}
```

当前值为 `-1897496739`。

如果你更换了签名密钥，必须同步修改这个值，否则 App 会按原逻辑闪退。计算方法：

```bash
keytool -exportcert \
  -alias codetoolbox \
  -keystore keystore.jks \
  -storepass 123456 \
  -file cert.der
```

```python
# Signature.hashCode() == Arrays.hashCode(certDer)
b = open('cert.der', 'rb').read()
h = 1
for x in b:
    if x >= 128:
        x -= 256
    h = (31 * h + x) & 0xFFFFFFFF
print(h - 2**32 if h >= 2**31 else h)
```

把输出替换 `UtilActivity.java` 中的 `-1897496739` 即可。

---

## 还原说明：相对原包做了哪些改动

### 1. 反编译伪影修复

jadx 在以下位置丢失了信息，已按原始 smali 还原：

- `UtilActivity.OpenKEYLayout` / `OpenIVLayout` 中丢失的局部变量恢复为 `this.edit`
- `CrcActivity.getAddBytes` 按 smali 重建 CRC 篡改算法
- `HexActivity.transRadix` 静态 / 实例冲突修正
- `HashActivity.MD2Digest.S` 数组改为实例字段（Java 内部类限制）
- `MainActivity.onTouch` 补回丢失的 `return false`
- `MainActivity.onItemClick` 补回原始 `try/catch`
- 框架样式常量恢复为原值

### 2. 签名校验

- 恢复 `UtilActivity.setHandler()` 的完整校验链；
- 仅将签名哈希替换为新密钥的 `-1897496739`；
- 包路径、包名、Application 类名、`mPM`、`PackageInfo.CREATOR`、`appComponentFactory` 检查保持原值。

### 3. UI 对齐调整

原包布局中首页右上角图标、设置页开关本身是居中/偏左的。按实际使用需求调整为：

- 首页“设置 / 关于”图标右上角对齐；
- 设置页 8 个开关统一靠右对齐。

相关文件：`res/layout/activity_main.xml`、`res/layout/activity_settings.xml`。

### 4. 崩溃日志

新增全局未捕获异常记录：

- `App.java` 将崩溃堆栈写入 `getFilesDir()/crash.log`；
- `MainActivity` 下次启动时弹出“上次崩溃日志”，支持一键复制。

该功能仅用于排错，不影响正常业务逻辑。

### 5. 其他

- 关于页获取版本号改为捕获所有异常；
- 保留原包的 `android:debuggable="true"`、`largeHeap="true"` 等配置；
- 保留原包 `assets/jiagu.dex` 二进制文件，确保 APK 加固功能行为一致。

---

## 已知问题 / 原包遗留

- `AndroidManifest.xml` 声明了 `TimefileActivity`，但 dex 中不存在该类，点击相关入口会崩溃。
- `ArmActivity` 有类但未在 Manifest 注册，正常无法打开。
- `targetSdk = 28`，在 Android 11+ 上 `WRITE_EXTERNAL_STORAGE` 已不可用，文件读写相关功能可能受限。
- APK 加固 / 脱壳功能依赖 `PackageParser`、`XmlBlock`、`dexdump` 等隐藏 API 或系统路径，在 Android 10+ 上可能失败。
- 应用为 `debuggable=true`，便于调试，也会降低安全性。
- 资源名已按 Android 规范重命名为可读的英文 snake_case，原有混淆短名（`a`、`b`、`aq` 等）已不再使用。

---

## 常见问题

### Q：安装时提示“签名不一致 / 应用未安装”？

原版与本工程签名不同，需先卸载原版再安装；本工程后续版本使用同一密钥，可直接覆盖升级。

### Q：点击“加密 / 解密”闪退？

通常是签名校验未通过。请确认：

1. 安装的是本工程签名的 APK；
2. `UtilActivity.setHandler()` 中的 `-1897496739` 与当前签名证书一致；
3. 未修改包名、Application 类名。

### Q：Gradle 报 vector drawable 相关错误？

工程已在 `defaultConfig` 中关闭自动生成密度：

```groovy
vectorDrawables {
    generatedDensities = []
}
```

请确认使用 AGP 8.7.3 + Gradle Wrapper 8.14.3。

### Q：文件读写功能不可用？

原包 `targetSdk = 28`，Android 11+ 对存储权限限制更严。可在系统设置中授予“所有文件访问权限”（若 ROM 支持），或仅在 Android 10 及以下使用。

---

## GitHub 上传建议

推荐 `.gitignore`：

```gitignore
*.iml
.gradle/
.idea/
local.properties
build/
app/build/
*.apk
*.idsig
# keystore.jks   # 公开仓库建议忽略，并改用 Actions Secrets
```

如果仓库定位是“可直接构建的备份”，也可以保留 `keystore.jks`（当前工程默认如此），但请充分理解密钥公开的风险。

建议在仓库描述中注明：

> 反编译自《编码工具箱》1.031，仅供学习研究，版权归原作者所有。

---

## 致谢

- 原应用作者：逗比滑稽
- 原应用交流群：787323730
- 反编译工具：jadx、apktool、aapt2
