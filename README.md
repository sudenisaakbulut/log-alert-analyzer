# 🛡️ Log Alert Analyzer — Mini SIEM & Security Telemetry Engine

> *"Her sunucu iz bırakır; önemli olan gürültünün içindeki tehdit sinyalini yakalamaktır."*

**Log Alert Analyzer**, ham HTTP erişim kayıtlarını (access logs) ayrıştıran, şüpheli davranış kalıplarını tespit eden ve olayları ciddiyet seviyelerine göre sınıflandıran hafif, modüler ve genişletilebilir bir **Java tabanlı Mini SIEM** motorudur.

---

## 🎯 Neden Bu Proje?

Gerçek dünyadaki güvenlik operasyon merkezlerinde (SOC) analistler her gün binlerce satırlık erişim kaydıyla karşılaşır. Bu proje, ham log satırlarından anlamlı güvenlik telemetrisi üretmenin temel taşlarını sade ve temiz bir nesne yönelimli mimariyle uygular:

* **Gürültüyü Filtreleme:** Normal trafik ile yetkisiz erişim denemelerini birbirinden ayırır.
* **Anında Tehdit Önceliklendirmesi:** Kritik dosyaları hedefleyen keşif (reconnaissance) girişimlerini ve sunucu hatalarını anında işaretler.
* **Sıfır Bağımlılık (Zero-Dependency):** Harici kütüphanelere ihtiyaç duymadan saf Java (`java.nio`, `java.util`) gücüyle çalışır.

---

## 🧠 Alarm Motoru ve Tehdit Matrisi (`AlertEngine`)

Her ayrıştırılan kayıt (`LogEntry`), kural tabanlı karar motorundan geçerek üç seviyeden birine atanır:

| Seviye | Tetikleyici Koşul | Güvenlik Anlamı |
| :--- | :--- | :--- |
| 🔴 **`[KRITIK]`** | `status >= 500` veya hedef yol `/.env` | Sunucu tarafında kritik hata ya da hassas yapılandırma dosyası sızdırma/keşif girişimi. |
| 🟡 **`[UYARI]`** | `status` = `401`, `403` veya `404` | Başarısız kimlik doğrulama denemeleri, yetkisiz erişim veya var olmayan dizin taramaları. |
| 🟢 **`[BILGI]`** | Diğer tüm durumlar (örn. `200 OK`) | Beklenen, normal kullanıcı ve sistem trafiği. |

---

## Ekran Görüntüleri

<img width="1920" height="1080" alt="screenshot1" src="https://github.com/user-attachments/assets/4cd799bf-a513-4e61-8ad4-693c39f04bf7" />
<img width="1920" height="1080" alt="screenshot2" src="https://github.com/user-attachments/assets/a69de503-9025-478b-b198-ea280833a4a5" />


---

## 🏗️ Mimari Yapı

```text
log-alert-analyzer/
├── sample.log                                  # Test ve simülasyon için örnek erişim kayıtları
└── src/com/security/loganalyzer/
    ├── Main.java                               # Uygulama giriş noktası ve log akış orkestrasyonu
    ├── LogParser.java                          # Ham log satırlarını yapılandırılmış nesnelere dönüştürür
    ├── LogEntry.java                           # Ayrıştırılmış tek bir log kaydının veri modeli (IP, Yol, Durum)
    └── AlertEngine.java                        # Kural tabanlı tehdit ve ciddiyet değerlendirme motoru
