# GSI Terrain Plugin

Minecraft Java Edition用の地形生成プラグイン。国土地理院の標高タイルを使用してリアルな地形をMinecraftに再現します。

## 特徴

- 🗺️ **国土地理院の標高データを使用** - 日本全国の実際の地形データ
- 📊 **大規模生成対応** - 50000×50000ブロック以上の生成に対応
- 💾 **自動保存機能** - チャンク単位で自動保存、途中から再開可能
- ⚡ **高速処理** - タイル単位での効率的な処理
- 🎮 **シンプルなGUI** - 直感的な設定画面
- 📈 **詳細な進捗表示** - リアルタイム進捗、ETA、処理速度表示

## 必要要件

- **Minecraft Server**: Paper 1.21.8以上
- **Java**: Java 21以上
- **権限**: OP (管理者)のみ使用可能

## インストール

1. `GSITerrainPlugin-1.0.0.jar` をサーバーの `plugins/` フォルダに配置
2. サーバーを再起動
3. `config.yml` で設定を調整（オプション）

## 使い方

### コマンド一覧

| コマンド | 説明 | 権限 |
|---------|------|-----|
| `/gsi gui` | 設定GUIを開く | OP |
| `/gsi generate [width] [length]` | 地形生成を開始 | OP |
| `/gsi preview` | 生成前確認 | OP |
| `/gsi cancel` | 現在の生成を中断 | OP |
| `/gsi reload` | 設定を再読込 | OP |
| `/gsi info` | プラグイン情報を表示 | OP |

### 基本的な使い方

1. `/gsi gui` で設定GUIを開く
2. 生成範囲（幅×長さ）を設定
3. 高さスケール、基準海面などを調整
4. 「GENERATE」ボタンをクリック
5. 進捗が `chat` に表示されます

## 設定ファイル

`config.yml` でカスタマイズ可能：

```yaml
generation:
  default-width: 16        # デフォルト生成幅（チャンク数）
  default-length: 16       # デフォルト生成長さ（チャンク数）
  zoom-level: 15           # タイルズームレベル（15推奨）
  height-scale: 1.0        # 高さスケール（1.0 = 1:1）
  sea-level: 64            # 基準海面（Y座標）
  auto-save-interval: 10   # 自動保存間隔（チャンク数）
  use-fawe: true           # FAWE使用（インストール時のみ）
  enable-cache: true       # タイルキャッシュ有効化

performance:
  target-tps: 18.0         # 目標TPS（低下時は自動スロットル）
  blocks-per-tick: 10000   # ティックあたりのブロック処理数
```

## 生成範囲の目安

| 範囲 | チャンク数 | 処理時間 | メモリ使用 |
|------|-----------|--------|----------|
| 16×16 | 256 | 数秒～数十秒 | 低 |
| 64×64 | 4,096 | 数分 | 中 |
| 128×128 | 16,384 | 10分～20分 | 高 |
| 256×256 | 65,536 | 数十分 | 非常に高 |
| 512×512 | 262,144 | 1時間以上 | サーバー警告 |

**推奨**: 初回は16×16から試して、安定性を確認してから拡大してください。

## トラブルシューティング

### 「標高タイルが取得できません」
- インターネット接続を確認
- ファイアウォール設定を確認
- GSI APIのステータスを確認

### 処理が遅い
- `blocks-per-tick` を減らす
- 生成範囲を小さくする
- サーバーの他のプラグインを確認

### メモリ不足エラー
- Java ヒープサイズを増やす
- 生成範囲を小さくする
- キャッシュサイズを減らす

## クレジット

- **標高データ**: 国土地理院（Geospatial Information Authority of Japan, GSI）
  - 出典: https://cyberjapandata.gsi.go.jp/
  - ライセンス: CC BY 4.0
- **開発**: GSI Terrain Plugin Contributors

## ライセンス

MIT License

## 情報出典

本プラグインで使用する標高データは、国土地理院が提供する標高タイルサービスより取得しています。

```
Geospatial Information Authority of Japan (GSI)
https://cyberjapandata.gsi.go.jp/
標高タイル（DEM_PNG）
License: CC BY 4.0
```

生成されたワールドをサーバーで公開・配布する場合は、上記出典をワールド説明やREADMEに記載してください。

## サポート

問題が発生した場合：
1. ログを確認（`logs/latest.log`）
2. `/gsi info` でバージョンを確認
3. GitHubのIssuesで報告

---

**Version**: 1.0.0  
**Compatible**: Paper 1.21.8+, Java 21+
