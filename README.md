# User Directory — Android テックリード採用 コードレビュー課題

このリポジトリは **Android テックリード採用面接** で使用するサンプルプロジェクトです。
小さな Android アプリ（ユーザー一覧を表示するアプリ）に、新機能を追加する **1 本の Pull Request** を用意しています。

候補者の方には、この PR を **事前にレビュー** していただき、面接当日にレビュー内容（指摘事項）を共有・議論していただきます。

---

## 🎯 この課題で見たいこと

コードを書く速さではなく、**テックリードとしてのレビュー力と技術的判断力** を確認します。具体的には:

- 変更の中に潜む **バグ・設計上の問題・リスク** に気づけるか
- 指摘に **優先度（致命的 / 重要 / 軽微）** を付けられるか
- 「なぜ問題なのか」「どう直すべきか」を **根拠を持って説明** できるか
- チームの PR として、どう **建設的にフィードバック** するか

> 完璧に全部を見つけることは目的ではありません。**気づいた点をどう言語化し、どう優先順位を付けるか** を重視します。

---

## 📋 事前準備のお願い（面接前にやってきてほしいこと）

1. このリポジトリを clone し、対象の Pull Request を確認してください。
   - 対象 PR: **「Add user detail screen with search & favorites」**
   - PR の説明は [`docs/PULL_REQUEST.md`](docs/PULL_REQUEST.md) にもあります。
2. PR の差分（diff）をレビューし、**気づいた指摘事項をメモ** にまとめてきてください。
   - 形式は自由です（テキスト、スプレッドシート等、普段の進め方で構いません。ただ、GitHub のレビューコメントには追記しないでください）。
   - 各指摘に **優先度** と **簡単な理由** を添えていただけると議論がスムーズです。
3. 余裕があれば「自分ならどう設計・実装するか」も考えてきてください。

所要時間の目安: **事前レビュー 30〜60 分程度**。全部を完璧に洗い出す必要はありません。

---

## 🗓 当日の流れ（面接 90 分 / うちレビュー議論 30〜60 分）

| 時間 | 内容 |
|------|------|
| 〜5 分 | アイスブレイク・課題の前提共有 |
| 30〜45 分 | **事前レビュー内容の共有と議論**（本課題のメイン）|
| 10〜15 分 | 設計の深掘り・「自分ならどう作り変えるか」の議論 |
| 〜10 分 | 逆質問・クロージング |

---

## 🧱 アプリ構成

シンプルな MVVM + 単方向データフロー構成です。

```
app/src/main/java/com/example/userdirectory/
├── UserDirectoryApp.kt        # Application (Hilt)
├── MainActivity.kt
├── core/                      # ApiResult など共通型
├── data/
│   ├── remote/                # Retrofit API・DTO
│   └── repository/            # Repository（interface + impl）
├── di/                        # Hilt モジュール
├── domain/model/              # ドメインモデル
└── ui/
    ├── navigation/            # Navigation Compose
    ├── userlist/              # 一覧画面（ViewModel / Screen / UiState）
    └── theme/
```

### 技術スタック

- Kotlin / Jetpack Compose (Material 3)
- MVVM + `StateFlow` による単方向データフロー
- Coroutines / Flow
- Hilt（DI）
- Retrofit + OkHttp + kotlinx.serialization
- API: [JSONPlaceholder](https://jsonplaceholder.typicode.com/)（ネットワーク接続が必要です）

---

## 🛠 ビルド・実行方法

Android Studio（Ladybug 以降推奨）で開くか、CLI で以下を実行します。

```bash
./gradlew :app:assembleDebug
```

- JDK: **17**（AGP 8.6 系のため。JDK 21+ ではビルドが通りません）
- `compileSdk` / `targetSdk`: 35、`minSdk`: 24
- 実行にはインターネット接続が必要です（ユーザー情報を API から取得します）

ユニットテスト:

```bash
./gradlew :app:testDebugUnitTest
```

---

## ❗ 注意

- **このリポジトリのコードには、レビュー課題として意図的に作り込まれた問題が含まれています。**
  本番プロダクトの参考実装ではありません。
- `main` ブランチのベース実装も「模範解答」ではなく、あくまで PR のレビュー対象を引き立てるための土台です。ベース側への指摘も歓迎します。
