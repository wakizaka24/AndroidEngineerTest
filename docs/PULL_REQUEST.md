# Add user detail screen with search & favorites

## 概要 / Summary

ユーザー一覧に以下の機能を追加しました 🎉

- 🔍 一覧画面上部での **検索**（名前でフィルタ）
- ⭐️ ユーザーの **お気に入り登録**（端末内に保存、再起動後も保持）
- 👤 行タップで開く **ユーザー詳細画面**（名前・会社・連絡先などを表示）

## 変更点 / Changes

- `ui/userlist` に検索バーとお気に入りトグルを追加
- `ui/userdetail` パッケージを新規追加（`UserDetailScreen` / `UserDetailViewModel`）
- お気に入りは `SharedPreferences` に保存（`FavoritesStore`）
- Navigation に `userDetail/{userId}` ルートを追加
- 詳細取得のために API 呼び出しを追加

## 動作確認 / How to test

1. アプリを起動して一覧が表示されることを確認
2. 検索ボックスに文字を入れると一覧が絞り込まれる
3. 各行の ⭐️ をタップするとお気に入りになり、アプリを再起動しても保持される
4. 行をタップすると詳細画面が開く

## スクリーンショット

（省略）

## メモ

- 詳細画面はまずは動くところまで。デザインは後続で調整予定です。
- レビューよろしくお願いします 🙏
