# Cactus, Sand & String Utility Mods (Minecraft 26.3 - Fabric)

Kaktüs farmı yapımını kolaylaştıran 3 adet istemci taraflı (client-side) Minecraft **26.3** Fabric modu paketi.

## İçindeki Modlar

| Mod | Sürüm | Varsayılan Tuş | Açıklama |
| :--- | :---: | :---: | :--- |
| **No Sand On Cactus** (`no-sand-on-cactus`) | `1.0.0` | `"` (`KEY_GRAVE`) | Kaktüsün tam üstüne (veya yan bloktan üstüne gelecek şekilde) kum koymayı engeller. Kaktüsün yanına koymaya izin verir. |
| **No Adjacent Sand & String** (`no-adjacent-sand-string`) | `1.1.0` | `"` (`KEY_GRAVE`) | Kumları ve ipleri kendi içlerinde yan yana ve üst üste koymayı engeller; çaprazlamasına yerleştirmeye izin verir. |
| **Cactus On Any Sand Face** (`cactus-on-any-sand-face`) | `1.1.0` | `"` (`KEY_GRAVE`) | Kaktüsle kumun herhangi bir yüzüne (yan/alt dahil) sağ tıkladığınızda kaktüsü doğrudan kumun üstüne eker. |

> Tüm modların aç/kapat tuşları **Seçenekler → Kontroller → Tuş Atamaları** menüsünden değiştirilebilir.

## Kurulum
1. Minecraft **26.3** için **Fabric Loader (>= 0.20.1)** ve **Fabric API (`0.169.0+26.3`)** kurun.
2. `releases/` klasöründeki `.jar` dosyalarını `%appdata%\.minecraft\mods` klasörüne kopyalayın.
3. Tüm modlar `client` ortamında çalışır; tek oyunculu ve sunucularda kullanılabilir.

## Kendin Derlemek İstersen
Herhangi bir mod klasörünün içinde **Java 25** ile:
```bash
./gradlew build
```
Derlenen `.jar` dosyası `<mod>/build/libs/` içinde oluşur.

## Lisans
CC0-1.0
