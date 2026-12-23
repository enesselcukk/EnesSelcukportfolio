package com.example.enesportfolio.feature.portfolio.data

import com.example.enesportfolio.core.model.AppLanguage
import com.example.enesportfolio.core.model.FeaturedGame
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
    heroOverline = "Android · iOS · KMP",
    heroRole = "Mobile Software Engineer",
    heroLede =
      "I'm a mobile software engineer with 5+ years of experience building Android apps and banking SDKs. I now build apps for Android and iOS with Kotlin Multiplatform and Compose Multiplatform. At Garanti BBVA I worked on banking SDKs with Jetpack Compose. I also worked on Migros İK, Hürriyet, Havaş, and İŞMER Intranet.",
    downloadCv = "Download CV",
    portraitCaption = "İstanbul, Türkiye",
    aboutTitle = "Expertise",
    aboutLead = "I build mobile apps for Android and iOS, with a background in banking SDKs and corporate apps. I was also responsible for architecture, security, and store release.",
    aboutArchLabel = "Architecture",
    aboutArch = "MVI, MVVM, and server-driven UI (SDUI). Multi-module codebases.",
    aboutSecLabel = "Security",
    aboutSec = "mTLS/TLS, biometrics, KYC, and NFC. R8 obfuscation and root detection. Room with SQLCipher, Android Keystore, EncryptedSharedPreferences (AES256-SIV, AES256-GCM), and MasterKey.",
    aboutShipLabel = "Delivery",
    aboutShip = "CI/CD, unit and UI tests. Google Play and Huawei AppGallery.",
    nowLabel = "Current focus",
    nowOne = "Blobeat: Music Mixer, a music mixing game I'm building with Compose Multiplatform under my studio Atolye Studio (testing on Google Play)",
    nowTwo = "Spotter — shared UI on Android and iOS with Compose Multiplatform (personal project)",
    nowThree = "Technical writing on Android architecture and engineering practices on Medium",
    expOverline = "Experience",
    expTitle = "Professional experience",
    j0When = "Jun 2026 – Present",
    j0Company = "Atolye Studio",
    j0Role = "Independent Mobile Developer · Games",
    j0a = "I designed and built Karo: Block Puzzle from scratch under my own studio, Atolye Studio. It is now in closed testing on Google Play. The same code runs on Android and iOS with Compose Multiplatform, and the Android version comes first.",
    j0b = "I'm building Blobeat: Music Mixer, a music game where players drag sounds onto characters and build their own track. I wrote a real-time audio engine in Kotlin that keeps every loop in sync and starts new sounds on the next bar.",
    j0c = "I added in-app video recording so players can save and share their mix. Both games use Google Play Billing for a one-time Pro unlock and Google AdMob for ads.",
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
    eduDegree = "MSc in Management Information Systems · Coursework completed, thesis in progress",
    eduWhen = "2026 – 2027 (expected)",
    edu2University = "Osmaniye Korkut Ata University",
    edu2Degree = "BSc in Management Information Systems",
    edu2When = "2018 – 2022 · GPA 3.6 / 4.0",
    studioOverline = "Atolye Studio",
    studioTitle = "Games · Self-employed",
    blobeatTagline = "Music mixing game · Android & iOS",
    blobeatDescription = "Drag sounds onto characters to build a track that always stays on beat. Runs on a custom real-time audio engine in Kotlin, with video export of every mix.",
    blobeatPointOne = "I wrote a real-time audio engine in Kotlin. It mixes loops very precisely and starts new sounds at the start of the next bar. It uses AudioTrack on Android and AVAudioEngine on iOS.",
    blobeatPointTwo = "Players can record their mix as a video with sound and share it. On Android the stage is drawn frame by frame into a MediaCodec encoder and muxed with the audio. On iOS it uses ReplayKit.",
    blobeatPointThree = "The UI is built with Compose Multiplatform in 5 languages, including right-to-left Arabic. Pro is a one-time Google Play Billing purchase, and ads run on AdMob with a consent form for users in Europe.",
    karoTagline = "Block puzzle · Android & iOS",
    karoDescription = "An 8x8 block puzzle with three visual themes. Every tile, board and effect is drawn in Compose Canvas, with no image assets in gameplay.",
    karoPointOne = "Everything in the game is drawn with Compose Canvas, including the tiles, the board and the effects when a line is cleared. The gameplay does not use any image files.",
    karoPointTwo = "The game logic and UI are shared with Compose Multiplatform. Sound and storage are written separately for Android and iOS. The game logic has unit tests.",
    karoPointThree = "Ads run on Google AdMob with rewarded, interstitial and app open ads. Users in Europe see a consent form first, and ads never show up during a game.",
    inDevelopment = "In development",
    inTesting = "Testing on Google Play",
    squeezooTagline = "Logic puzzle for kids · iOS & Android",
    squeezooDescription = "Tap the creatures out in the right order to wake 12 animals across 96 stages. A deterministic generator verifies every level; the game ships in 8 languages.",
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
  )

  private val turkishCopy = PortfolioCopy(
    skip = "İçeriğe geç",
    copySelection = "Kopyala",
    selectAll = "Tümünü seç",
    navExperience = "Deneyim",
    navWork = "Uygulamalar",
    navNotes = "Yazılar",
    heroOverline = "Android · iOS · KMP",
    heroRole = "Mobile Software Engineer",
    heroLede =
      "Beş yılı aşkın deneyime sahip bir mobil yazılım mühendisiyim; Android uygulamaları ve bankacılık SDK'ları geliştirdim. Şimdi Kotlin Multiplatform ve Compose Multiplatform ile Android ve iOS için uygulama geliştiriyorum. Garanti BBVA'da Jetpack Compose ile bankacılık SDK'ları üzerinde çalıştım. Migros İK, Hürriyet, Havaş ve İŞMER Intranet'te de çalıştım.",
    downloadCv = "CV'yi indir",
    portraitCaption = "İstanbul, Türkiye",
    aboutTitle = "Uzmanlık",
    aboutLead = "Android ve iOS için mobil uygulamalar geliştiriyorum; bankacılık SDK'ları ve kurumsal uygulama geçmişim var. Architecture, security ve store release süreçlerinden de sorumluydum.",
    aboutArchLabel = "Mimari",
    aboutArch = "MVI, MVVM ve server-driven UI (SDUI). Multi-module.",
    aboutSecLabel = "Güvenlik",
    aboutSec = "mTLS/TLS, biometrics, KYC ve NFC. R8 obfuscation ve root detection. Room ve SQLCipher, Android Keystore, EncryptedSharedPreferences (AES256-SIV, AES256-GCM) ve MasterKey.",
    aboutShipLabel = "Teslim",
    aboutShip = "CI/CD, unit ve UI testleri. Google Play ve Huawei AppGallery.",
    nowLabel = "Güncel odak",
    nowOne = "Blobeat: Music Mixer, kendi stüdyom Atolye Studio altında Compose Multiplatform ile geliştirdiğim müzik karıştırma oyunu (Google Play'de test aşamasında)",
    nowTwo = "Spotter — Compose Multiplatform ile Android ve iOS'ta ortak arayüz (kişisel proje)",
    nowThree = "Medium'da Android mimarisi ve mühendislik pratikleri üzerine yazıyorum",
    expOverline = "Deneyim",
    expTitle = "Profesyonel deneyim",
    j0When = "Haziran 2026 – Halen",
    j0Company = "Atolye Studio",
    j0Role = "Bağımsız Mobil Geliştirici · Oyunlar",
    j0a = "Karo: Blok Bulmaca oyununu kendi stüdyom Atolye Studio altında sıfırdan tasarlayıp geliştirdim. Şu an Google Play'de kapalı test aşamasında. Aynı kod Compose Multiplatform ile Android ve iOS'ta çalışıyor, ilk sürüm Android için.",
    j0b = "Blobeat: Music Mixer'ı geliştiriyorum. Oyuncunun karakterlere ses sürükleyerek kendi parçasını yaptığı bir müzik oyunu. Kotlin ile tüm loop'ları senkron tutan ve yeni sesleri bir sonraki ölçüde başlatan gerçek zamanlı bir ses motoru yazdım.",
    j0c = "Oyuncunun miksini kaydedip paylaşabilmesi için uygulama içi video kaydı ekledim. İki oyunda da tek seferlik Pro için Google Play Billing, reklamlar için Google AdMob kullanılıyor.",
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
    eduDegree = "Yönetim Bilişim Sistemleri, Yüksek Lisans · Dersler tamamlandı, tez devam ediyor",
    eduWhen = "2026 – 2027 (beklenen)",
    edu2University = "Osmaniye Korkut Ata Üniversitesi",
    edu2Degree = "Yönetim Bilişim Sistemleri, Lisans",
    edu2When = "2018 – 2022 · GANO 3.6 / 4.0",
    studioOverline = "Atolye Studio",
    studioTitle = "Oyunlar · Kendi işim",
    blobeatTagline = "Müzik karıştırma oyunu · Android ve iOS",
    blobeatDescription = "Karakterlere ses sürükleyip ritmi hiç kaymayan parçalar yap. Kotlin ile yazdığım gerçek zamanlı ses motoru üzerinde çalışıyor; her miks videoya aktarılabiliyor.",
    blobeatPointOne = "Kotlin ile gerçek zamanlı bir ses motoru yazdım. Loop'ları çok hassas karıştırıyor ve yeni sesleri bir sonraki ölçünün başında başlatıyor. Android'de AudioTrack, iOS'ta AVAudioEngine kullanılıyor.",
    blobeatPointTwo = "Oyuncu miksini sesli video olarak kaydedip paylaşabiliyor. Android'de sahne her karede MediaCodec kodlayıcısına çiziliyor ve sesle birleştiriliyor. iOS'ta ReplayKit kullanılıyor.",
    blobeatPointThree = "Arayüz Compose Multiplatform ile yapıldı ve sağdan sola Arapça dahil 5 dili destekliyor. Pro, Google Play Billing ile tek seferlik satın alma. Reklamlar AdMob ile çalışıyor, Avrupa'daki kullanıcılar önce onay formunu görüyor.",
    karoTagline = "Blok bulmaca · Android ve iOS",
    karoDescription = "Üç görsel temalı 8x8 blok bulmaca. Karolar, tahta ve efektlerin tamamı Compose Canvas ile çiziliyor; oynanışta hiç görsel dosyası yok.",
    karoPointOne = "Oyundaki her şey Compose Canvas ile çiziliyor. Karolar, tahta ve satır patladığında çıkan efektler de buna dahil. Oynanışta hiç görsel dosyası kullanılmıyor.",
    karoPointTwo = "Oyun mantığı ve arayüz Compose Multiplatform ile ortak. Ses ve kayıt Android ve iOS için ayrı yazıldı. Oyun mantığının birim testleri var.",
    karoPointThree = "Reklamlar Google AdMob ile çalışıyor. Ödüllü, geçiş ve açılış reklamları var. Avrupa'daki kullanıcılar önce onay formunu görüyor ve oyun sırasında hiç reklam çıkmıyor.",
    inDevelopment = "Geliştirme aşamasında",
    inTesting = "Google Play'de test aşamasında",
    squeezooTagline = "Çocuklar için mantık bulmacası · iOS ve Android",
    squeezooDescription = "Yaratıkları doğru sırayla çıkarıp 96 aşamada 12 hayvanı uyandır. Deterministik bir üretici her bölümün çözülebilir olduğunu doğruluyor; oyun 8 dilde.",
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
    featuredGames = listOf(
      FeaturedGame(
        id = "squeezoo",
        title = "Squeezoo Arrow",
        tagline = copy.squeezooTagline,
        description = copy.squeezooDescription,
        highlights = emptyList(),
        tags = listOf("Compose Multiplatform", "Level generator", "8 languages", "Kids"),
      ),
      FeaturedGame(
        id = "karo",
        title = "Karo: Block Puzzle",
        tagline = copy.karoTagline,
        description = copy.karoDescription,
        highlights = listOf(copy.karoPointOne, copy.karoPointTwo, copy.karoPointThree),
        tags = listOf("Compose Multiplatform", "Compose Canvas", "AdMob"),
      ),
      FeaturedGame(
        id = "blobeat",
        title = "Blobeat: Music Mixer",
        tagline = copy.blobeatTagline,
        description = copy.blobeatDescription,
        highlights = listOf(copy.blobeatPointOne, copy.blobeatPointTwo, copy.blobeatPointThree),
        tags = listOf("Compose Multiplatform", "Real-time audio", "MediaCodec"),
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
