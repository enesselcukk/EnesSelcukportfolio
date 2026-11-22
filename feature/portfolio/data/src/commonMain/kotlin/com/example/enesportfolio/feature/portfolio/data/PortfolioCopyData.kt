package com.example.enesportfolio.feature.portfolio.data

import com.example.enesportfolio.core.model.AppLanguage
import com.example.enesportfolio.core.model.GitHubShowcase
import com.example.enesportfolio.core.model.Links
import com.example.enesportfolio.core.model.NoteItem
import com.example.enesportfolio.core.model.PortfolioContent
import com.example.enesportfolio.core.model.PortfolioCopy
import com.example.enesportfolio.core.model.ProjectItem
import com.example.enesportfolio.core.model.ShowcaseFact
import com.example.enesportfolio.core.model.SkillGroup

internal object PortfolioCopyData {
  private val englishCopy = PortfolioCopy(
    skip = "Skip to content",
    copySelection = "Copy",
    selectAll = "Select all",
    navExperience = "Experience",
    navWork = "Apps",
    navNotes = "Notes",
    heroOverline = "Android · Jetpack Compose · KMP",
    heroRole = "Android Developer",
    heroLede =
      "I've been writing Android apps and banking SDKs in Kotlin and Java for 5+ years. At Garanti BBVA I did professional development work with Jetpack Compose. I also worked on Migros İK, Hürriyet, Havaş, and İŞMER Intranet. In my personal projects I am actively interested in Kotlin Multiplatform; I also use Compose Multiplatform.",
    downloadCv = "Download CV",
    portraitCaption = "İstanbul, Türkiye",
    aboutTitle = "Expertise",
    aboutLead = "I write banking SDKs and corporate Android apps. I was also responsible for architecture, security, and store release.",
    aboutArchLabel = "Architecture",
    aboutArch = "MVI, MVVM, and server-driven UI (SDUI). Multi-module codebases.",
    aboutSecLabel = "Security",
    aboutSec = "mTLS/TLS, biometrics, KYC, and NFC. R8 obfuscation and root detection. Room with SQLCipher, Android Keystore, EncryptedSharedPreferences (AES256-SIV, AES256-GCM), and MasterKey.",
    aboutShipLabel = "Delivery",
    aboutShip = "CI/CD, unit and UI tests. Google Play and Huawei AppGallery.",
    nowLabel = "Current focus",
    nowOne = "Berberim — appointment app for barbers with Compose Multiplatform, in testing with real users (freelance)",
    nowTwo = "Spotter — shared UI on Android and iOS with Compose Multiplatform (personal project)",
    nowThree = "Technical writing on Android architecture and engineering practices on Medium",
    expOverline = "Experience",
    expTitle = "Professional experience",
    j0When = "Jun 2026 – Present",
    j0Company = "Freelance",
    j0Role = "Freelance Mobile Developer · Local businesses",
    j0a = "Building Berberim, an appointment app for barbers, with Compose Multiplatform and MVVM. Owners see the day's appointments for each chair, set open hours, approve booking requests, and check customers in with a QR code. I visit shops in person to talk with owners about what they need.",
    j0b = "The app is not on Google Play yet. It is in testing with real users through Firebase App Distribution, and I fix issues based on their feedback.",
    j0c = "Built a check-in/check-out app for the gym I go to. It records when members enter and leave; the gym used to track this by hand.",
    j1When = "Oct 2023 – Apr 2026",
    j1Role = "Senior / Mid Android Developer · Contractor at Garanti BBVA",
    j1a = "Built a modular SDUI SDK with Jetpack Compose and MVI covering 10+ screens, enabling backend-driven UI updates without app store releases.",
    j1b = "Delivered Login SDK and Approve SDK with a custom Manual DI setup for individual and corporate banking flows.",
    j1c = "Developed KYC SDKs with NFC ID scanning, OCR, and liveness checks. Onboarding time fell from 8 minutes to 3; verification success reached 92%.",
    j1d = "Built a Server Push SDK on top of a third-party library, implementing the integration end to end from vendor documentation.",
    j1e = "Implemented mTLS/TLS, certificate pinning, and secure token authentication for app-to-app banking. The first security audit returned zero critical findings.",
    j1f = "Wrote 50+ unit and Compose UI tests and set up Jenkins CI/CD. Coverage reached 80%; pipeline time dropped from 38 minutes to 14.",
    j1g =
      "At Eteration on Garanti BBVA projects, used GitHub Copilot and ChatGPT to increase development efficiency and improve code quality.",
    j1Team = "Worked in a team of 30+.",
    j2When = "Jun 2022 – Oct 2023",
    j2Role = "Android Developer",
    j2a = "Owned the architecture of İŞMER Intranet end to end and shipped the app to Google Play and Huawei AppGallery.",
    j2b = "Maintained and improved Android apps for Migros İK, Hürriyet, Havaş, OYAK, and Avivasa, serving 500K+ / 1M+ active users. Crash-free rate improved from 98.5% to 99.4%.",
    j2c = "Refactored legacy Java/Kotlin to MVVM with Coroutines and Flow. Removed 50+ obsolete modules and reduced build time by 25%.",
    j2d = "Mentored intern developers: code reviews, onboarding, and day-to-day Android delivery.",
    j2Team = "Worked in a team of 15+.",
    j3When = "Jul 2020 – Apr 2022",
    j3Company = "Osmaniye Korkut Ata University — IT Department",
    j3Role = "Part-time Android Developer",
    j3Team = "Worked in a team of 5.",
    j3a = "I developed a youth center app covering member registration, news, and auth.",
    j3b = "The first app was built in Java using MVP.",
    j3c = "I implemented the auth layer with Firebase.",
    j3d = "I was on the team that developed the official university app with Kotlin, MVVM, and Firebase, including login and a campus news feed.",
    stackOverline = "Skills",
    stackTitle = "Technical skills",
    stackLang = "Languages",
    stackAndroid = "Android & KMP",
    stackArch = "Architecture",
    stackSec = "Security",
    stackCi = "CI/CD & tests",
    stackMethod = "Methodologies",
    eduOverline = "Education",
    eduUniversity = "Sakarya University",
    eduDegree = "M.S. Management Information Systems (Thesis)",
    eduWhen = "2026 – 2027",
    edu2University = "Osmaniye Korkut Ata University",
    edu2Degree = "B.S. Management Information Systems",
    edu2When = "2018 – 2022 · GPA 3.6 / 4.0",
    freelanceOverline = "Freelance",
    freelanceTitle = "Apps for local businesses",
    appBerberim = "Appointment app for barbers. Daily calendar per chair, booking requests, customer notes, and QR check-in.",
    appGym = "Gym check-in/check-out app. Members check in with a QR code; the gym sees who is inside right now.",
    inTesting = "In testing · not on Google Play yet",
    prodOverline = "Applications",
    prodTitle = "Selected applications",
    app1 = "Banking SDKs: SDUI, Login, Approve, KYC, and Server Push.",
    app2 = "Employee portal and QR authentication.",
    app3 = "High-traffic news and media app.",
    app4 = "Enterprise transport and logistics platform.",
    app5 = "Automotive customer portal.",
    app6 = "Corporate intranet. Architecture owned end to end.",
    openPlay = "View on Google Play",
    persOverline = "Personal",
    persTitle = "KMP / CMP",
    projSpotter =
      "Compose Multiplatform app with shared UI across Android and iOS. Modular features and a cohesive Material 3 design system.",
    projNews =
      "Kotlin Multiplatform news client with shared domain, data, and presentation in commonMain.",
    projFieldFlow =
      "Multi-module Android app in Kotlin and Jetpack Compose (MVVM). Room + SQLCipher at rest; AES-GCM and Android Keystore.",
    projPortfolio =
      "Personal site in Kotlin and Compose Multiplatform (web). Responsive layout and a shared design system.",
    openRepo = "View on GitHub",
    notesOverline = "Notes",
    notesTitle = "Writing",
    note1 = "Local-first / offline-first on Android — Room, Flow, WorkManager",
    note2 = "WorkManager on modern Android — standards and practice",
    noteMoreWhen = "More",
    note3 = "Design patterns in Compose, and the rest on Medium",
    footerFocus = "Focused on architecture, server-driven UI, and mobile security.",
    footerKaroPrivacy = "Karo Privacy Policy",
  )

  private val turkishCopy = PortfolioCopy(
    skip = "İçeriğe geç",
    copySelection = "Kopyala",
    selectAll = "Tümünü seç",
    navExperience = "Deneyim",
    navWork = "Uygulamalar",
    navNotes = "Yazılar",
    heroOverline = "Android · Jetpack Compose · KMP",
    heroRole = "Android Developer",
    heroLede =
      "Beş yılı aşkın süredir Kotlin ve Java ile Android uygulamaları ve bankacılık SDK'ları yazıyorum. Garanti BBVA'da Jetpack Compose ile profesyonel geliştirmeler yaptım. Migros İK, Hürriyet, Havaş ve İŞMER Intranet'te de çalıştım. Kişisel projelerimde Kotlin Multiplatform ile aktif olarak ilgileniyorum; Compose Multiplatform'u da kullanıyorum.",
    downloadCv = "CV'yi indir",
    portraitCaption = "İstanbul, Türkiye",
    aboutTitle = "Uzmanlık",
    aboutLead = "Bankacılık SDK'ları ve kurumsal Android uygulamaları yazıyorum. Architecture, security ve store release süreçlerinden de sorumluydum.",
    aboutArchLabel = "Mimari",
    aboutArch = "MVI, MVVM ve server-driven UI (SDUI). Multi-module.",
    aboutSecLabel = "Güvenlik",
    aboutSec = "mTLS/TLS, biometrics, KYC ve NFC. R8 obfuscation ve root detection. Room ve SQLCipher, Android Keystore, EncryptedSharedPreferences (AES256-SIV, AES256-GCM) ve MasterKey.",
    aboutShipLabel = "Teslim",
    aboutShip = "CI/CD, unit ve UI testleri. Google Play ve Huawei AppGallery.",
    nowLabel = "Güncel odak",
    nowOne = "Berberim — Compose Multiplatform ile berberler için randevu uygulaması, gerçek kullanıcılarla test aşamasında (freelance)",
    nowTwo = "Spotter — Compose Multiplatform ile Android ve iOS'ta ortak arayüz (kişisel proje)",
    nowThree = "Medium'da Android mimarisi ve mühendislik pratikleri üzerine yazıyorum",
    expOverline = "Deneyim",
    expTitle = "Profesyonel deneyim",
    j0When = "Haziran 2026 – Halen",
    j0Company = "Freelance",
    j0Role = "Freelance Mobile Developer · Yerel işletmeler",
    j0a = "Berberler için Berberim adında bir randevu uygulamasını Compose Multiplatform ve MVVM ile geliştiriyorum. Berber her koltuğun günlük randevularını görüyor, açık saatlerini ayarlıyor, gelen talepleri onaylıyor ve müşteriyi QR kodla karşılıyor. Esnafı tek tek gezip neye ihtiyaç duyduklarını dinliyorum.",
    j0b = "Uygulama henüz Google Play'de değil. Firebase App Distribution üzerinden gerçek kullanıcılarla test ediliyor; gelen geri bildirimlere göre düzeltmeler yapıyorum.",
    j0c = "Üyesi olduğum spor salonu için giriş-çıkış uygulaması yaptım. Üyelerin salona giriş ve çıkışlarını kaydediyor; salon bunu daha önce elle takip ediyordu.",
    j1When = "Ekim 2023 – Nisan 2026",
    j1Role = "Senior / Mid Android Developer · Garanti BBVA (contractor)",
    j1a = "Jetpack Compose ve MVI ile 10'dan fazla ekranı kapsayan modüler bir SDUI SDK yazdım. Arayüz, mağaza sürümü çıkmadan backend'den güncellenebiliyor.",
    j1b = "Bireysel ve kurumsal bankacılık için Login SDK ve Approve SDK geliştirdim. Bağımlılıkları Manual DI ile yönettim.",
    j1c = "NFC ile kimlik okuma, OCR ve canlılık kontrolü olan KYC SDK'ları yazdım. Onboarding 8 dakikadan 3 dakikaya indi, doğrulama başarı oranı %92 oldu.",
    j1d = "Hazır bir kütüphane üzerine Server Push SDK yazdım. Entegrasyonu dokümantasyondan okuyup baştan sona ben kurdum.",
    j1e = "Uygulamalar arası bankacılık için mTLS/TLS, sertifika sabitleme ve güvenli token doğrulaması ekledim. İlk güvenlik denetiminde kritik açık çıkmadı.",
    j1f = "50'den fazla unit ve Compose UI testi yazdım; Jenkins üzerinde CI/CD kurdum. Test kapsamı %80'e çıktı, pipeline 38 dakikadan 14 dakikaya indi.",
    j1g =
      "Garanti işlerinde GitHub Copilot ve ChatGPT'yi günlük kullandım; tekrarlayan işleri ve kod taramasını hızlandırmak için.",
    j1Team = "30+ kişilik bir takımda çalıştım.",
    j2When = "Haziran 2022 – Ekim 2023",
    j2Role = "Android Developer",
    j2a = "İŞMER İntranet'in mimarisini ben kurguladım. Uygulamayı Google Play ve Huawei AppGallery'ye çıkardım.",
    j2b = "Migros İK, Hürriyet, Havaş, OYAK ve Avivasa uygulamalarını geliştirdim ve canlıda tuttum. Kullanıcı sayısı 500 bin–1 milyon bandında; çökmesiz oran %98,5'ten %99,4'e çıktı.",
    j2c = "Eski Java/Kotlin kodunu Coroutines ve Flow ile MVVM'e taşıdım. 50'den fazla kullanılmayan modülü kaldırdım; derleme süresi %25 kısaldı.",
    j2d = "Stajyer geliştiricilere mentorluk yaptım: kod incelemesi, oryantasyon ve günlük Android teslim süreçleri.",
    j2Team = "15+ kişilik bir takımda çalıştık.",
    j3When = "Temmuz 2020 – Nisan 2022",
    j3Company = "Osmaniye Korkut Ata Üniversitesi — Bilgi İşlem",
    j3Role = "Yarı zamanlı Android Developer",
    j3Team = "5 kişilik bir ekipte çalıştık.",
    j3a = "Gençlik merkezi için üye kayıt, haber ve auth süreçlerini kapsayan bir uygulama geliştirdim.",
    j3b = "İlk uygulamayı Java ile geliştirdik; mimari olarak MVP kullandık.",
    j3c = "Auth katmanını Firebase üzerinde ben geliştirdim.",
    j3d = "Üniversitenin resmi uygulamasını Kotlin, MVVM ve Firebase ile geliştiren ekipte yer aldım; giriş ve kampüs haberleri bu kapsamdaydı.",
    stackOverline = "Yetkinlikler",
    stackTitle = "Teknik yetkinlikler",
    stackLang = "Diller",
    stackAndroid = "Android & KMP",
    stackArch = "Mimari",
    stackSec = "Güvenlik",
    stackCi = "CI/CD & test",
    stackMethod = "Metodolojiler",
    eduOverline = "Eğitim",
    eduUniversity = "Sakarya Üniversitesi",
    eduDegree = "Yönetim Bilişim Sistemleri, Yüksek Lisans (Tezli)",
    eduWhen = "2026 – 2027",
    edu2University = "Osmaniye Korkut Ata Üniversitesi",
    edu2Degree = "Yönetim Bilişim Sistemleri, Lisans",
    edu2When = "2018 – 2022 · GANO 3.6 / 4.0",
    freelanceOverline = "Freelance",
    freelanceTitle = "Yerel işletmeler için uygulamalar",
    appBerberim = "Berberler için randevu uygulaması. Koltuk bazlı günlük takvim, randevu talepleri, müşteri notları ve QR ile giriş.",
    appGym = "Spor salonu giriş-çıkış uygulaması. Üye QR kodla giriş yapıyor, salon o an içeride kimlerin olduğunu görüyor.",
    inTesting = "Test aşamasında · henüz Google Play'de değil",
    prodOverline = "Uygulamalar",
    prodTitle = "Çalıştığım uygulamalar",
    app1 = "Bankacılık SDK'ları: SDUI, Login, Approve, KYC ve Server Push.",
    app2 = "Çalışan portalı ve QR ile kimlik doğrulama.",
    app3 = "Yoğun trafikli haber uygulaması.",
    app4 = "Kurumsal ulaşım ve lojistik uygulaması.",
    app5 = "Otomotiv müşteri portalı.",
    app6 = "Kurumsal intranet. Mimariyi ben kurguladım.",
    openPlay = "Google Play'de görüntüle",
    persOverline = "Kişisel",
    persTitle = "KMP / CMP",
    projSpotter =
      "Android ve iOS için ortak arayüzlü Compose Multiplatform uygulaması. Modüler yapı, Material 3.",
    projNews =
      "Kotlin Multiplatform haber uygulaması. Domain, data ve presentation commonMain'de.",
    projFieldFlow =
      "Kotlin ve Jetpack Compose ile multi-module Android uygulaması (MVVM). Room ve SQLCipher ile at-rest encryption; AES-GCM ve Android Keystore.",
    projPortfolio =
      "Kotlin ve Compose Multiplatform (web) ile kişisel site. Responsive yerleşim, ortak tasarım sistemi.",
    openRepo = "GitHub'da görüntüle",
    notesOverline = "Yazılar",
    notesTitle = "Teknik yazılar",
    note1 = "Android'de local-first / offline-first mimari — Room, Flow, WorkManager",
    note2 = "Modern Android'de WorkManager: mimari standartlar ve uygulama",
    noteMoreWhen = "Diğer",
    note3 = "Jetpack Compose'da tasarım kalıpları ve Medium'daki diğer yazılar",
    footerFocus = "Mimari, sunucu güdümlü arayüz ve mobil güvenlik üzerine production iş.",
    footerKaroPrivacy = "Karo Gizlilik Politikası",
  )

  private val skillGroups = listOf(
    SkillGroup("Languages", listOf("Kotlin", "Java", "C#", "SQL")),
    SkillGroup("Android & KMP", listOf("Jetpack Compose", "CMP", "KMP", "Coroutines", "Flow", "Room", "Retrofit", "Hilt", "Koin")),
    SkillGroup("Architecture", listOf("Clean Architecture", "MVI", "MVVM", "Multi-module", "SDUI")),
    SkillGroup(
      "Security",
      listOf(
        "mTLS/TLS",
        "Certificate pinning",
        "Biometrics",
        "NFC",
        "OCR",
        "Liveness",
        "R8 obfuscation",
        "Root detection",
        "SQLCipher",
        "Android Keystore",
        "EncryptedSharedPreferences",
        "AES256-SIV",
        "AES256-GCM",
        "MasterKey",
      ),
    ),
    SkillGroup("CI/CD & tests", listOf("Jenkins", "GitHub Actions", "Gradle", "JUnit", "Espresso", "Mockito", "Firebase")),
    SkillGroup("Methodologies", listOf("Agile", "Scrum", "Kanban")),
  )

  fun contentFor(language: AppLanguage): PortfolioContent {
    val copy = when (language) {
      AppLanguage.EN -> englishCopy
      AppLanguage.TR -> turkishCopy
    }
    val localizedSkillGroups = skillGroups.mapIndexed { index, group ->
      val title = when (index) {
        0 -> copy.stackLang
        1 -> copy.stackAndroid
        2 -> copy.stackArch
        3 -> copy.stackSec
        4 -> copy.stackCi
        5 -> copy.stackMethod
        else -> group.title
      }
      group.copy(title = title)
    }
  return PortfolioContent(
    copy = copy,
    skillGroups = localizedSkillGroups,
    productionProjects = listOf(
      ProjectItem("01", "Garanti BBVA Mobile", copy.app1, Links.GarantiPlay, copy.openPlay),
      ProjectItem("02", "Migros İK", copy.app2, Links.MigrosPlay, copy.openPlay),
      ProjectItem("03", "Hürriyet", copy.app3, Links.HurriyetPlay, copy.openPlay),
      ProjectItem("04", "Havaş Mobile", copy.app4, Links.HavasPlay, copy.openPlay),
      ProjectItem("05", "Renault PORT", copy.app5, Links.RenaultPlay, copy.openPlay),
      ProjectItem("06", "İŞMER İntranet", copy.app6, Links.IsmerPlay, copy.openPlay),
    ),
    freelanceProjects = listOf(
      ProjectItem(
        index = "F1",
        title = "Berberim",
        description = copy.appBerberim,
        url = "",
        linkLabel = copy.inTesting,
        tags = listOf("Compose Multiplatform", "MVVM", "QR Code", "Firebase App Distribution"),
      ),
      ProjectItem(
        index = "F2",
        title = "GymIn",
        description = copy.appGym,
        url = "",
        linkLabel = copy.inTesting,
        tags = listOf("Compose Multiplatform", "MVVM", "QR Code", "Check-in / Check-out"),
      ),
    ),
    personalProjects = listOf(
      ProjectItem(
        index = "07",
        title = "Spotter",
        description = copy.projSpotter,
        url = Links.SpotterRepo,
        linkLabel = copy.openRepo,
        tags = listOf("Kotlin", "Compose Multiplatform", "Material 3", "KMP"),
      ),
      ProjectItem(
        index = "08",
        title = "KMPNews",
        description = copy.projNews,
        url = Links.KmpNewsRepo,
        linkLabel = copy.openRepo,
        tags = listOf("Kotlin", "Kotlin Multiplatform", "Coroutines", "Clean Architecture"),
      ),
      ProjectItem(
        index = "09",
        title = "FieldFlow",
        description = copy.projFieldFlow,
        url = Links.FieldFlowRepo,
        linkLabel = copy.openRepo,
        tags = listOf("Kotlin", "Jetpack Compose", "Multi-module", "SQLCipher"),
      ),
      ProjectItem(
        index = "10",
        title = "CMP (WEB)",
        description = copy.projPortfolio,
        url = Links.PortfolioRepo,
        linkLabel = copy.openRepo,
        tags = listOf("Kotlin", "Compose Multiplatform", "WASM", "Gradle"),
      ),
    ),
    notes = listOf(
      NoteItem("2026", copy.note1, Links.Note1),
      NoteItem("2026", copy.note2, Links.Note2),
      NoteItem(copy.noteMoreWhen, copy.note3, Links.Note3),
    ),
    github = githubShowcase(language),
  )
  }

  private fun githubShowcase(language: AppLanguage): GitHubShowcase {
    val localized = when (language) {
      AppLanguage.EN -> GitHubShowcaseCopy(
        title = "FieldFlow",
        badge = "Personal project",
        description = "Multi-module Android app in Kotlin and Jetpack Compose (MVVM). Room + SQLCipher at rest; AES-GCM and Android Keystore.",
        cta = "View on GitHub",
        facts = listOf(
          ShowcaseFact("SQLCipher", "Room database encrypted at rest."),
          ShowcaseFact("AES-GCM", "Keystore-backed keys; EncryptedSharedPreferences for the passphrase."),
          ShowcaseFact("Biometric", "Fingerprint and face unlock."),
        ),
      )
      AppLanguage.TR -> GitHubShowcaseCopy(
        title = "FieldFlow",
        badge = "Kişisel proje",
        description = "Kotlin ve Jetpack Compose ile multi-module Android uygulaması (MVVM). Room ve SQLCipher ile at-rest encryption; AES-GCM ve Android Keystore.",
        cta = "GitHub'da görüntüle",
        facts = listOf(
          ShowcaseFact("SQLCipher", "Room veritabanı at-rest encryption."),
          ShowcaseFact("AES-GCM", "Keystore destekli anahtar; passphrase EncryptedSharedPreferences'te."),
          ShowcaseFact("Biometric", "Fingerprint ve face unlock."),
        ),
      )
    }
    return GitHubShowcase(
      title = localized.title,
      badge = localized.badge,
      description = localized.description,
      cta = localized.cta,
      facts = localized.facts,
      url = Links.FieldFlowRepo,
    )
  }

  private data class GitHubShowcaseCopy(
    val title: String,
    val badge: String,
    val description: String,
    val cta: String,
    val facts: List<ShowcaseFact>,
  )
}
