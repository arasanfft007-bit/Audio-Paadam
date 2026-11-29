package com.example.data.local

object SamacheerSeedData {

    fun initialAnnouncements(): List<AnnouncementEntity> = listOf(
        AnnouncementEntity(
            title = "2026–2027 புதிய சமச்சீர் பாடத்திட்டம் (சரிபார்க்கப்பட்டது)",
            message = "S.Tamilarasan வழங்கும் 10-ஆம் வகுப்பு சமச்சீர் கல்வி (2026–2027) — தமிழ் (இயல் 1–9), English (Unit 1–7), கணிதம் (இயல் 1–8), அறிவியல் (அலகு 1–23), சமூக அறிவியல் முழு பாடங்களும் வரிசைப்படி இணைக்கப்பட்டுள்ளன.",
            dateLabel = "2026–2027 புதியது",
            isPinned = true
        ),
        AnnouncementEntity(
            title = "தினமும் 15 நிமிடம் ஆடியோ திருப்புதல்!",
            message = "கடினமான திருக்குறள், கணிதச் சூத்திரங்கள் மற்றும் 7-மதிப்பெண் வினாக்களை நட்சத்திரம் (Bookmark) செய்து Loop-ல் கேட்டு மனப்பாடம் செய்யுங்கள்.",
            dateLabel = "படிப்பு குறிப்பு",
            isPinned = false
        )
    )

    fun initialLessons(): List<LessonEntity> = listOf(
        // ==================== 1. தமிழ் (ஒரே பிரிவு - இயல் 1 முதல் 9 வரை வரிசைப்படி) ====================
        LessonEntity(
            subjectId = "tamil",
            category = "இயல் 1 – 9 (அனைத்தும்)",
            unitLabel = "இயல் 1",
            title = "அன்னை மொழியே, தமிழ்ச்சொல் வளம் & எழுத்து-சொல்",
            subtitle = "அன்னை மொழியே • இரட்டுறமொழிதல் • உரைநடையின் அணிநலன்கள்",
            durationMinutes = 5,
            contentText = """
இயல் ஒன்று, அமுதஊற்று.
செய்யுள் 1, அன்னை மொழியே: பாவலரேறு பெருஞ்சித்திரனார் (கனிச்சாறு). அன்னை மொழியே, அழகார்ந்த செந்தமிழே, முன்னைக்கும் முன்னை முகிழ்த்த நறுங்கனியே! தென்னன் மகளே, திருக்குறளின் மாண்புகழே, இன்னறும் பாப்பத்தே, எண்தொகையே, நற்கணக்கே!
செய்யுள் 2, இரட்டுறமொழிதல்: சந்தக்கவிமணி தமிழழகனார், தமிழையும் கடலையும் ஒப்பிட்டுப் பாடியுள்ளார். தமிழ் இயல், இசை, நாடகம் என முத்தமிழாய் வளர்ந்தது; கடல் முத்தினையும் அமிழ்தினையும் தருகிறது.
உரைநடை, தமிழ்ச்சொல் வளம்: மொழிஞாயிறு தேவநேயப் பாவாணர், தாவரங்களின் அடிப்பகுதி, கிளை, இலை, பூ, காய், பழம் ஆகியவற்றின் தனித்தமிழ் பெயர்களை விளக்குகிறார்.
விரிவானம், உரைநடையின் அணிநலன்கள்: எழில் முதல்வன் (ம. இராமலிங்கம்). உவமை, உருவகம், இலக்கணை, மோனை, எதுகை ஆகியவை உரைநடையை அழகுபடுத்துகின்றன.
இலக்கணம், எழுத்து-சொல்: சார்பெழுத்துகள் பத்து வகைப்படும். உயிரளபெடை 3 வகை: செய்யுளிசை, இன்னிசை, சொல்லிசை அளபெடை. சொல் 3 வகை: தனிமொழி, தொடர்மொழி, பொதுமொழி.
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "tamil",
            category = "இயல் 1 – 9 (அனைத்தும்)",
            unitLabel = "இயல் 2",
            title = "கேட்கிறதா என் குரல், காற்றே வா, முல்லைப்பாட்டு & புயலிலே ஒரு தோணி",
            subtitle = "பாரதியார் • நப்பூதனார் • ப. சிங்காரம் • தொகைநிலைத் தொடர்கள்",
            durationMinutes = 5,
            contentText = """
இயல் இரண்டு, உயிரின் ஓசை.
உரைநடை, கேட்கிறதா என் குரல்: உயிரினங்களின் மூச்சாகவும், பருவமழை தரும் தூதுவனாகவும் காற்று தன் கதையைக் கூறுகிறது. பழங்காலத் தமிழர்கள் கிப்பாலஸ் பருவக்காற்றின் திசையை அறிந்து பாய்மரக் கப்பல்களைச் செலுத்தினர்.
செய்யுள் 1, காற்றே வா: மகாகவி சுப்பிரமணிய பாரதியார், மகரந்தத் தூளைச் சுமந்துகொண்டு மனதை மயக்கும் இனிய வாசனையுடன் வா எனக் காற்றை அழைக்கிறார்.
செய்யுள் 2, முல்லைப்பாட்டு: பத்துப்பாட்டு நூல்களுள் மிகச்சிறிய நூல், 103 அடிகள். ஆசிரியர் காவிரிப்பூம்பட்டினத்துப் பொன்வணிகனார் மகனார் நப்பூதனார். மனப்பாடப் பகுதி: சிறுதாம்பு தொடுத்த பசலைக் கன்றின் உறுதுயர் அலமரல் நோக்கி.
விரிவானம், புயலிலே ஒரு தோணி: ப. சிங்காரம் எழுதிய புதினம், இந்தோனேசியாவில் பாண்டியன் கடற்பயணத்தில் புயலை எதிர்கொண்டதைக் கூறுகிறது.
இலக்கணம், தொகைநிலைத் தொடர்கள் ஆறு வகைப்படும்: வேற்றுமைத் தொகை, வினைத்தொகை, பண்புத்தொகை, உவமைத்தொகை, உம்மைத்தொகை, அன்மொழித்தொகை.
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "tamil",
            category = "இயல் 1 – 9 (அனைத்தும்)",
            unitLabel = "இயல் 3",
            title = "விருந்து போற்றுதும், காசிக்காண்டம், மலைபடுகடாம் & திருக்குறள்",
            subtitle = "அதிவீரராம பாண்டியர் • பெருங்கௌசிகனார் • கி. ராஜநாராயணன் • திருக்குறள்",
            durationMinutes = 6,
            contentText = """
இயல் மூன்று, கூட்டாஞ்சோறு.
உரைநடை, விருந்து போற்றுதும்: விருந்தே புதுமை என்பது தொல்காப்பியர் கூற்று. அல்லில் ஆயினும் விருந்து வரின் உவக்கும் என நற்றிணை போற்றுகிறது.
செய்யுள் 1, காசிக்காண்டம்: அதிவீரராம பாண்டியர், விருந்தினரை முகமலர்ச்சியுடன் வரவேற்று உபசரிக்கும் ஒழுக்க நெறிகளைப் பாடியுள்ளார்.
செய்யுள் 2, மலைபடுகடாம்: பெருங்கௌசிகனார் பாடிய கூத்தராற்றுப்படை (583 அடிகள்), மலைவளமும் கூத்தர்கள் விருந்து உண்ட சிறப்பும் கூறப்பட்டுள்ளது.
விரிவானம், கோபல்லபுரத்து மக்கள்: கி. ராஜநாராயணன் எழுதிய சாகித்திய அகாதெமி விருது பெற்ற கதை, இடைச்செவல் மக்களின் விருந்தோம்பலைக் கூறுகிறது.
இலக்கணம்: தொகாநிலைத் தொடர் ஒன்பது வகைப்படும் (எழுவாய், விளி, வினைமுற்று, பெயரெச்சம், வினையெச்சம், வேற்றுமை, இடைச்சொல், உரிச்சொல், அடுக்குத்தொடர்).
திருக்குறள் (இயல் 3): ஒழுக்கம் விழுப்பம் தரலான் ஒழுக்கம் உயிரினும் ஓம்பப் படும். எப்பொருள் எத்தன்மைத் தாயினும் அப்பொருள் மெய்ப்பொருள் காண்பது அறிவு. முயற்சி திருவினை ஆக்கும் முயற்றின்மை இன்மை புகுத்தி விடும்.
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "tamil",
            category = "இயல் 1 – 9 (அனைத்தும்)",
            unitLabel = "இயல் 4",
            title = "செயற்கை நுண்ணறிவு, பெருமாள் திருமொழி, பரிபாடல் & ஸ்டீபன் ஹாக்கிங்",
            subtitle = "குலசேகராழ்வார் • கீரந்தையார் • விண்ணைத் தாண்டிய தன்னம்பிக்கை",
            durationMinutes = 5,
            contentText = """
இயல் நான்கு, நான்காம் தமிழ்.
உரைநடை, செயற்கை நுண்ணறிவு: மனிதனின் சிந்தனைக்கும் கற்றலுக்கும் உதவும் செயற்கை நுண்ணறிவு (AI), பெப்பர் ரோபோ மற்றும் மருத்துவம், கல்வித் துறைகளில் ஏற்படுத்தும் மாற்றங்களை விளக்குகிறது.
செய்யுள் 1, பெருமாள் திருமொழி: வாளால் அறுத்துச் சுடினும் மருத்துவன்பால் மாளாத காதல் நோயாளன் போல், வித்துவக்கோட்டம்மா, நீ ஆளா உனதருளே பார்ப்பன் அடியேனே எனக் குலசேகராழ்வார் பாடுகிறார்.
செய்யுள் 2, பரிபாடல்: விசும்பில் ஊழி ஊழ் ஊழ் செல்ல என அண்டத்தின் தோற்றமும் பெருவெடிப்புக் கொள்கையும் கீரந்தையாரால் பாடப்பட்டுள்ளது.
விரிவானம், விண்ணைத் தாண்டிய தன்னம்பிக்கை: இயற்பியல் அறிஞர் ஸ்டீபன் ஹாக்கிங் கருந்துளைகள் குறித்து ஆய்வு செய்ததும், உடல் இயக்கமின்மையை வென்று சாதனை படைத்ததும் கூறப்பட்டுள்ளது.
இலக்கணம், பொது: திணை 2 (உயர்திணை, அஃறிணை), பால் 5, இடம் 3 (தன்மை, முன்னிலை, படர்க்கை), வழு, வழாநிலை, வழுவமைதி.
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "tamil",
            category = "இயல் 1 – 9 (அனைத்தும்)",
            unitLabel = "இயல் 5",
            title = "மொழிபெயர்ப்புக் கல்வி, நீதி வெண்பா & திருவிளையாடற்புராணம்",
            subtitle = "செய்குதம்பிப் பாவலர் • பரஞ்சோதி முனிவர் • புதிய நம்பிக்கை • வினா-விடை",
            durationMinutes = 5,
            contentText = """
இயல் ஐந்து, மணற்கேணி.
உரைநடை, மொழிபெயர்ப்புக் கல்வி: பிற மொழி இலக்கியங்களையும் அறிவியல் நூல்களையும் தமிழில் மொழிபெயர்ப்பதன் தேவையையும், செம்மொழித் தமிழின் வளர்ச்சியையும் விளக்குகிறது.
செய்யுள் 1, நீதி வெண்பா: அருளைப் பெருக்கி அறிவைத் திருத்தி மருளை அகற்றி மதிக்கும் தெருளை! சதாவதானம் நிகழ்த்திய கா.ப. செய்குதம்பிப் பாவலர் பாடிய மனப்பாடப் பாடல்.
செய்யுள் 2, திருவிளையாடற்புராணம்: பரஞ்சோதி முனிவர் இயற்றிய இடைக்காடனார் பிணக்குத் தீர்த்த படலத்தில், மன்னனின் அவையில் புலவருக்கு உரிய மரியாதை அளிக்கப்பட்டதைப் பாடுகிறார்.
விரிவானம், புதிய நம்பிக்கை: கமலாலயன் மொழிபெயர்த்த மேரி மெக்லியோட் பெத்யூன் வாழ்க்கை வரலாறு, கல்வியே அடிமைத்தளையை உடைக்கும் கருவி என்பதைக் கூறுகிறது.
இலக்கணம்: வினா 6 வகைப்படும் (அறிவினா, அறியாவினா, ஐயவினா, கொளல்வினா, கொடைவினா, ஏவல்வினா). விடை 8 வகைப்படும். பொருள்கோள் 8 வகைப்படும்.
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "tamil",
            category = "இயல் 1 – 9 (அனைத்தும்)",
            unitLabel = "இயல் 6",
            title = "நிகழ்கலை, பூத்தொடுத்தல், பிள்ளைத்தமிழ், கம்பராமாயணம் & திருக்குறள்",
            subtitle = "உமா மகேஸ்வரி • குமரகுருபரர் • கம்பர் • பாய்ச்சல் • அகப்பொருள்",
            durationMinutes = 6,
            contentText = """
இயல் ஆறு, நிலா முற்றம்.
உரைநடை, நிகழ்கலை: கரகாட்டம், மயிலாட்டம், காவடியாட்டம், ஒயிலாட்டம், தேவராட்டம், பொய்க்கால் குதிரையாட்டம், தப்பாட்டம் மற்றும் தெருக்கூத்து போன்ற தமிழர் நாட்டுப்புறக் கலைகளை விவரிக்கிறது.
செய்யுள் 1, பூத்தொடுத்தல்: சாந்தமானதொரு பிரபஞ்சத்தைச் சுமக்கின்றன ஒல்லித் தண்டுகள் என உமா மகேஸ்வரி பாடுகிறார்.
செய்யுள் 2, முத்துக்குமாரசாமி பிள்ளைத்தமிழ்: குமரகுருபரர் செங்கீரைப் பருவத்தில் குழந்தையின் அழகைப் பாடியுள்ளார்.
செய்யுள் 3, கம்பராமாயணம்: கம்பர், கோசல நாட்டின் வளத்தையும் அயோத்தி நகரச் சிறப்பையும், தண்டலை மயில்களாட எனப் பாடியுள்ளார்.
விரிவானம், பாய்ச்சல்: சா. கந்தசாமி எழுதிய சிறுகதை, அனுமார் வேடமிடும் கலைஞனின் கலையார்வத்தைக் கூறுகிறது.
இலக்கணம்: அகப்பொருள் இலக்கணம் (முதற்பொருள், கருப்பொருள், உரிப்பொருள்).
திருக்குறள் (இயல் 6): குணம்நாடிக் குற்றமும் நாடி அவற்றுள் மிகைநாடி மிக்க கொளல். செய்க பொருளைச் செறுநர் செருக்கறுக்கும் எஃகதனிற் கூரிய தில்.
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "tamil",
            category = "இயல் 1 – 9 (அனைத்தும்)",
            unitLabel = "இயல் 7",
            title = "சிற்றகல் ஒளி, ஏர் புதிதா?, மெய்க்கீர்த்தி & சிலப்பதிகாரம்",
            subtitle = "ம.பொ.சி • கு.ப.ரா • இளங்கோவடிகள் • மங்கையராய்ப் பிறப்பதற்கே",
            durationMinutes = 5,
            contentText = """
இயல் ஏழு, விதை நெல்.
உரைநடை, சிற்றகல் ஒளி: சிலம்புச் செல்வர் ம.பொ. சிவஞானம் அவர்களின் வாழ்க்கை வரலாறு, திருத்தணி மற்றும் சென்னை மீட்புப் போராட்டங்கள் இடம்பெற்றுள்ளன.
செய்யுள் 1, ஏர் புதிதா?: கு.ப. ராஜகோபாலன், மழை பெய்ததும் உழவுத் தொழிலைத் தொடங்கும் உழவனின் மகிழ்ச்சியைப் பாடியுள்ளார்.
செய்யுள் 2, மெய்க்கீர்த்தி: இரண்டாம் இராஜராஜ சோழனின் ஆட்சிச் சிறப்பைப் போற்றும் கல்வெட்டுப் பாடல்.
செய்யுள் 3, சிலப்பதிகாரம் (இந்திரவிழா ஊரெடுத்த காதை): இளங்கோவடிகள், காவிரிப்பூம்பட்டினத்தின் மருவூர்ப்பாக்கம் மற்றும் பட்டினப்பாக்கம் பகுதிகளின் வணிகச் சிறப்பைப் பாடியுள்ளார்.
விரிவானம், மங்கையராய்ப் பிறப்பதற்கே: எம்.எஸ். சுப்புலட்சுமி, பாலசரஸ்வதி, ராஜம் கிருஷ்ணன், கிருஷ்ணம்மாள் ஜெகந்நாதன், சின்னப்பிள்ளை ஆகிய சாதனைப் பெண்களைப் போற்றுகிறது.
இலக்கணம், புறப்பொருள்: புறத்திணைகள் 12 வகைப்படும் (வெட்சி முதல் பெருந்திணை வரை).
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "tamil",
            category = "இயல் 1 – 9 (அனைத்தும்)",
            unitLabel = "இயல் 8",
            title = "சங்க இலக்கியத்தில் அறம், ஞானம், காலக்கணிதம் & இராமானுசர்",
            subtitle = "தி.சோ. வேணுகோபாலன் • கண்ணதாசன் • பா வகை, அலகிடுதல்",
            durationMinutes = 5,
            contentText = """
இயல் எட்டு, பெருவழி.
உரைநடை, சங்க இலக்கியத்தில் அறம்: ஈதல், வாய்மை, வணிக அறம், அறநெறி முதற்றே அரசின் கொற்றம் என்ற சங்க கால அறக்கோட்பாடுகளை விளக்குகிறது.
செய்யுள் 1, ஞானம்: தி.சோ. வேணுகோபாலன், சாளரத்தின் கதவுகளைத் திறப்போம் என அறிவின் ஒளியையும் தன்னம்பிக்கையையும் பாடுகிறார்.
செய்யுள் 2, காலக்கணிதம்: கவியரசு கண்ணதாசன், மாற்றம் எனது மானிடத் தத்துவம்; மாறும் உலகின் மகத்துவம் அறிவேன் எனப் பாடும் மனப்பாடப் பாடல்.
விரிவானம், இராமானுசர் நாடகம்: பல்லாயிரம் மக்களுக்குத் திருக்கோட்டியூர் கோபுரத்தின் மேலிருந்து சமத்துவ மந்திரத்தை உபதேசித்த இராமானுசரின் வரலாறு.
இலக்கணம், பா வகை மற்றும் அலகிடுதல்: வெண்பா (செப்பலோசை), ஆசிரியப்பா (அகவலோசை), கலிப்பா (துள்ளலோசை), வஞ்சிப்பா (தூங்கலோசை).
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "tamil",
            category = "இயல் 1 – 9 (அனைத்தும்)",
            unitLabel = "இயல் 9",
            title = "ஜெயகாந்தம், சித்தாளு, தேம்பாவணி & ஒருவன் இருக்கிறான்",
            subtitle = "நாகூர் ரூமி • வீரமாமுனிவர் • கு. அழகிரிசாமி • அணி இலக்கணம்",
            durationMinutes = 5,
            contentText = """
இயல் ஒன்பது, அன்பின் மொழி.
உரைநடை, ஜெயகாந்தம்: சிறுகதை மன்னன் ஜெயகாந்தனின் எழுத்துப் பணியும், சாகித்திய அகாதெமி மற்றும் ஞானபீட விருதுப் பெருமையும் விவரிக்கப்பட்டுள்ளன.
செய்யுள் 1, சித்தாளு: நாகூர் ரூமி, கட்டிடத் தொழிலாளர்களின் உழைப்பையும் வாழ்க்கைப் போராட்டத்தையும் கவிதையாகப் பாடியுள்ளார்.
செய்யுள் 2, தேம்பாவணி: வீரமாமுனிவர் (கான்ஸ்டான்டைன் ஜோசப் பெஸ்கி) இயற்றியது. மனப்பாடப் பாடல்: காய்மணி யாகு முன்னர்க் காய்ந்தெனக் காய்ந்தேன் அந்தோ!
விரிவானம், ஒருவன் இருக்கிறான்: கு. அழகிரிசாமி எழுதிய சிறுகதை, குப்புசாமி மற்றும் வீரப்பன் ஆகியோரின் மனிதநேய நட்பைக் கூறுகிறது.
இலக்கணம், அணி இலக்கணம்: தற்குறிப்பேற்ற அணி, தீவக அணி, நிரல்நிறை அணி, தன்மை அணி ஆகிய நான்கு அணிகளின் இலக்கணமும் எடுத்துக்காட்டுகளும் இடம்பெற்றுள்ளன.
            """.trimIndent()
        ),

        // ==================== 2. ஆங்கிலம் (Strict Order-wise Unit 1 to Unit 7 + Grammar) ====================
        LessonEntity(
            subjectId = "english",
            category = "Prose & Poem",
            unitLabel = "Unit 1",
            title = "Unit 1: His First Flight, Life & The Tempest",
            subtitle = "Prose (Liam O'Flaherty) • Poem (Henry Van Dyke) • Supplementary",
            durationMinutes = 5,
            isTamilPrimary = false,
            contentText = """
Unit One, Prose: His First Flight by Liam O'Flaherty.
A young seagull was afraid to fly because he doubted his wings would support him.
His parents scolded him and left him alone on the ledge without food for twenty-four hours.
Finally, his mother tempted him with a piece of fish just out of reach. Driven mad by hunger, he dived, spread his wings, and soared joyfully over the sea.
Unit One, Poem: Life by Henry Van Dyke.
Let me but live my life from year to year, with forward face and unreluctant soul. Not hurrying to, nor turning from the goal; not mourning for the things that disappear.
My heart will keep the courage of the quest, and hope the road's last turn will be the best.
Unit One, Supplementary: The Tempest (Tales from Shakespeare).
Prospero, the rightful Duke of Milan, and his daughter Miranda live on a magical island with the spirit Ariel. Prospero raises a storm to bring his brother Antonio and King Alonso to the island, forgives them, and returns to Milan.
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "english",
            category = "Prose & Poem",
            unitLabel = "Unit 2",
            title = "Unit 2: The Night the Ghost Got In, The Grumble Family & Zigzag",
            subtitle = "Prose (James Thurber) • Poem (Lucy Maud Montgomery) • Supplementary",
            durationMinutes = 5,
            isTamilPrimary = false,
            contentText = """
Unit Two, Prose: The Night the Ghost Got In by James Thurber.
After midnight, the narrator hears rhythmic footsteps around the dining table and wakes his brother Herman.
Their mother panics and throws a shoe through the neighbour's window to call the police.
Police search the attic, where grandfather shoots thinking they are army deserters. Next morning, they realize grandfather himself had made the footsteps.
Unit Two, Poem: The Grumble Family by Lucy Maud Montgomery.
The Grumble Family lives on Complaining Street in the city of Never-Are-Satisfied, complaining about both rain and sun. The poet advises us to stay cheerful and never complain.
Unit Two, Supplementary: Zigzag by Asha Nehemiah.
Dr. Somu leaves his multilingual pet bird Zigzag with Dr. Krishnan's family. Zigzag initially creates chaos at home with snoring and scattered fruit, but later brings peace and laughter to Dr. Krishnan's busy clinic.
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "english",
            category = "Prose & Poem",
            unitLabel = "Unit 3",
            title = "Unit 3: Empowered Women, I Am Every Woman & The Story of Mulan",
            subtitle = "Prose (INSV Tarini) • Poem (Rakhi Nariani Shirke) • Supplementary",
            durationMinutes = 5,
            isTamilPrimary = false,
            contentText = """
Unit Three, Prose: Empowered Women Navigating the World.
Six Indian Navy women officers led by Lt. Commander Vartika Joshi sailed around the world aboard INSV Tarini under Navika Sagar Parikrama.
They completed the 254-day expedition across three oceans, proving courage, teamwork, and women's empowerment.
Unit Three, Poem: I Am Every Woman by Rakhi Nariani Shirke.
A woman is beauty innate, a symbol of power and strength. She is real, persistent, and resilient; she is a lioness, don't mess with her!
Unit Three, Supplementary: The Story of Mulan.
When the Chinese Emperor calls one man from each family to war, brave Mulan disguises herself as a man to save her aging father. Through intelligence and bravery, she rises to General, wins the war, and earns the Emperor's honour.
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "english",
            category = "Prose & Poem",
            unitLabel = "Unit 4",
            title = "Unit 4: The Attic, The Ant and the Cricket & The Aged Mother",
            subtitle = "Prose (Satyajit Ray) • Poem (Aesop's Fables) • Supplementary (Matsuo Basho)",
            durationMinutes = 5,
            isTamilPrimary = false,
            contentText = """
Unit Four, Prose: The Attic by Satyajit Ray.
Aditya visits his native village Bramhapur after twenty-nine years and meets his old classmate Sasanka Sanyal at Nagen Uncle's tea shop.
Remembering how he had falsely claimed Sanyal's silver medal in school, Aditya retrieves the antique medal from his ruined house's attic and returns it with compensation, seeking forgiveness.
Unit Four, Poem: The Ant and the Cricket.
A careless cricket sings throughout summer without saving food. In winter, starving, he begs the hardworking ant for grain, who refuses—teaching us to plan and work ahead.
Unit Four, Supplementary: The Aged Mother by Matsuo Basho.
A cruel governor orders all aged people to be abandoned on Obatsuyama mountain. A loving farmer hides his mother beneath his house; her wisdom solves the governor's impossible riddle of making a rope of ashes, ending the cruel law forever.
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "english",
            category = "Prose & Poem",
            unitLabel = "Unit 5",
            title = "Unit 5: Tech Bloomers, The Secret of the Machines & A Day in 2889",
            subtitle = "Prose • Poem (Rudyard Kipling) • Supplementary (Jules Verne)",
            durationMinutes = 5,
            isTamilPrimary = false,
            contentText = """
Unit Five, Prose: Tech Bloomers.
Assistive technology helps differently-abled people live independently. Alisha uses Dragon Dictate speech-to-text software for her GCSE exams, while David uses Liberator Communication Device and eye-gaze ECO2 technology to communicate and control appliances.
Unit Five, Poem: The Secret of the Machines by Rudyard Kipling.
Machines mined from ore and shaped in furnaces serve humans by pulling, lifting, printing, and flying—needing only water, coal, and oil. Yet machines have no pity and cannot forgive a careless mistake.
Unit Five, Supplementary: A Day in 2889 of an American Journalist by Jules Verne.
Set in the year 2889, Francis Bennett runs the Earth Herald using videophones (phonotelephote), aero-cars, sky-advertising, and pneumatic food tubes—predicting modern digital communication.
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "english",
            category = "Prose & Poem",
            unitLabel = "Unit 6",
            title = "Unit 6: The Last Lesson, No Men Are Foreign & The Little Hero of Holland",
            subtitle = "Prose (Alphonse Daudet) • Poem (James Kirkup) • Supplementary",
            durationMinutes = 5,
            isTamilPrimary = false,
            contentText = """
Unit Six, Prose: The Last Lesson by Alphonse Daudet.
After Prussia defeats France, Berlin bans French in Alsace and Lorraine schools. Little Franz arrives late and sees village elders seated quietly at the back.
M. Hamel delivers his final French lesson with deep emotion, urging them to hold fast to their mother tongue as the key to freedom, and writes "Vive La France!" on the board.
Unit Six, Poem: No Men Are Foreign by James Falconer Kirkup.
No men are strange and no countries foreign; beneath all uniforms, a single human body breathes. Hating others means betraying ourselves and defiling our shared earth.
Unit Six, Supplementary: The Little Hero of Holland by Mary Mapes Dodge.
Eight-year-old Peter discovers a tiny leak in the dike protecting Holland from the sea. He plugs the hole with his bare finger all through the freezing night until villagers rescue him at dawn.
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "english",
            category = "Prose & Poem",
            unitLabel = "Unit 7",
            title = "Unit 7: The Dying Detective, The House on Elm Street & A Dilemma",
            subtitle = "Prose (Arthur Conan Doyle) • Poem (Nadia Bush) • Supplementary",
            durationMinutes = 5,
            isTamilPrimary = false,
            contentText = """
Unit Seven, Prose: The Dying Detective by Arthur Conan Doyle.
Sherlock Holmes pretends to be fatally ill with a contagious Sumatran fever to trap Culverton Smith, who murdered his nephew Victor Savage with an infected ivory box.
Holmes tricks Smith into confessing while Dr. Watson hides behind the bed, and Inspector Morton arrests Smith.
Unit Seven, Poem: The House on Elm Street by Nadia Bush.
The poem describes a lonely, mysterious house on Elm Street with flickering lights at night and a leafless tree that neither grows nor shrinks, leaving passersby wondering what happens inside.
Unit Seven, Supplementary: A Dilemma by Silas Weir Mitchell.
Uncle Philip leaves Tom an iron box full of precious rubies—with a letter warning that opening it will detonate sensitive dynamite inside, putting Tom into a comical lifelong dilemma.
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "english",
            category = "Grammar",
            unitLabel = "Grammar",
            title = "10th Grammar: Voice, Speech, Modals, Clauses & Punctuation",
            subtitle = "2026–2027 Public Exam Part II & III Grammar Rules",
            durationMinutes = 5,
            isTamilPrimary = false,
            contentText = """
Active to Passive Voice: Object becomes Subject, followed by be-verb, plus Past Participle V3, plus by Agent.
Example: She writes a letter becomes A letter is written by her. Open the door becomes Let the door be opened.
Direct to Indirect Speech: Remove quotation marks, adjust pronouns and time words (now to then, today to that day), and backshift past tense verbs.
Modals: Can for ability, May for permission or possibility, Must for strong obligation, Ought to for moral duty.
Sentence Transformation: Simple (one finite verb), Compound (coordinating conjunctions: and, but, or, so, yet), Complex (subordinating conjunctions: though, because, when, if, as soon as).
Relative Pronouns: Who for people, Which for things, Whose for possession, Where for places.
            """.trimIndent()
        ),

        // ==================== 3. கணிதம் (இயல் 1 முதல் 8 வரை 8 தனிப் பாடங்களாக வரிசைப்படி) ====================
        LessonEntity(
            subjectId = "maths",
            category = "சூத்திரங்கள்",
            unitLabel = "இயல் 1",
            title = "உறவுகளும் சார்புகளும் (Relations & Functions)",
            subtitle = "கார்டீசியன் பெருக்கல், சார்பு வகைகள் & சார்புகளின் சேர்ப்பு",
            durationMinutes = 4,
            contentText = """
இயல் 1, உறவுகளும் சார்புகளும்.
n(A) சமம் p மற்றும் n(B) சமம் q எனில், n(A × B) சமம் p × q ஆகும்.
A-லிருந்து B-க்கு உள்ள மொத்த உறவுகளின் எண்ணிக்கை 2^(pq).
A-லிருந்து B-க்கு உள்ள மொத்த சார்புகளின் எண்ணிக்கை q^p.
சார்புகளின் வகைகள்: ஒன்றுக்கொன்றான சார்பு, பலவற்றிற்கொன்றான சார்பு, மேல்சார்பு, உட்சார்பு, இருபுறச் சார்பு.
சார்புகளின் சேர்ப்பு: (f ∘ g)(x) சமம் f(g(x)). பொதுவாக f ∘ g சமமல்ல g ∘ f; ஆனால் சேர்ப்பு விதி (f ∘ g) ∘ h சமம் f ∘ (g ∘ h) எப்போதும் உண்மையாகும்.
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "maths",
            category = "சூத்திரங்கள்",
            unitLabel = "இயல் 2",
            title = "எண்களும் தொடர்வரிசைகளும் (Numbers & Sequences)",
            subtitle = "யூக்ளிட் துணைத்தேற்றம், AP, GP & சிறப்புத் தொடர்கள்",
            durationMinutes = 5,
            contentText = """
இயல் 2, எண்களும் தொடர்வரிசைகளும்.
யூக்ளிட்டின் வகுத்தல் துணைத்தேற்றம்: a சமம் bq + r, இங்கு 0 ≤ r < |b|.
கூட்டுத்தொடர் வரிசை (AP): பொது வடிவம் a, a+d, a+2d. n-ஆம் உறுப்பு tn சமம் a + (n - 1)d.
உறுப்புகளின் எண்ணிக்கை n சமம் ((l - a) / d) + 1.
முதல் n உறுப்புகளின் கூடுதல் Sn சமம் (n/2)[2a + (n - 1)d] அல்லது (n/2)(a + l).
பெருக்குத்தொடர் வரிசை (GP): n-ஆம் உறுப்பு tn சமம் a × r^(n - 1).
முதல் n உறுப்புகளின் கூடுதல் Sn சமம் a(r^n - 1) / (r - 1). முடிவுறா GP கூடுதல் S∞ சமம் a / (1 - r), இங்கு |r| < 1.
சிறப்புத் தொடர்கள்: முதல் n இயல் எண்களின் கூடுதல் n(n+1)/2; வர்க்கங்களின் கூடுதல் n(n+1)(2n+1)/6; கனங்களின் கூடுதல் [n(n+1)/2]^2.
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "maths",
            category = "சூத்திரங்கள்",
            unitLabel = "இயல் 3",
            title = "இயற்கணிதம் (Algebra Formulas & Matrices)",
            subtitle = "மீ.பொ.வ, மீ.பொ.ம, இருபடிச் சமன்பாடுகள் & அணிகள்",
            durationMinutes = 5,
            contentText = """
இயல் 3, இயற்கணிதம்.
இரு பல்லுறுப்புக் கோவைகளின் பெருக்கற்பலன் f(x) × g(x) சமம் மீ.பொ.வ × மீ.பொ.ம.
இருபடிச் சமன்பாடு ax^2 + bx + c சமம் 0-ன் மூலங்கள் x சமம் (-b ± √(b^2 - 4ac)) / 2a.
மூலங்களின் கூடுதல் α + β சமம் -b / a; மூலங்களின் பெருக்கற்பலன் αβ சமம் c / a.
தன்மைக்காட்டி Δ சமம் b^2 - 4ac. Δ > 0 எனில் மெய் மற்றும் சமமற்ற மூலங்கள்; Δ சமம் 0 எனில் சம மூலங்கள்; Δ < 0 எனில் மெய் மூலங்கள் இல்லை.
அணிகள்: A அணியின் வரிசை m × n மற்றும் B அணியின் வரிசை n × p எனில், AB பெருக்கல் அணியின் வரிசை m × p ஆகும். (AB)^T சமம் B^T × A^T.
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "maths",
            category = "தேற்றங்கள்",
            unitLabel = "இயல் 4",
            title = "வடிவியல் (Geometry Theorems)",
            subtitle = "தேல்ஸ், கோண இருசமவெட்டி, பிதாகரஸ் & மாற்று வட்டத்துண்டுத் தேற்றங்கள்",
            durationMinutes = 5,
            contentText = """
இயல் 4, வடிவியல் முக்கியத் தேற்றங்கள்.
தேல்ஸ் தேற்றம் (அடிப்படை விகிதசமத் தேற்றம்): ஒரு முக்கோணத்தின் ஒரு பக்கத்திற்கு இணையாக வரையப்படும் நேர்க்கோடு மற்ற இரு பக்கங்களைச் சம விகிதத்தில் பிரிக்கும், AD/DB சமம் AE/EC.
கோண இருசமவெட்டித் தேற்றம்: முக்கோணத்தின் ஒரு கோணத்தின் உட்புற இருசமவெட்டியானது எதிர்ப் பக்கத்தை உட்புறமாக மற்ற இரு பக்கங்களின் விகிதத்தில் பிரிக்கும், AB/AC சமம் BD/DC.
பிதாகரஸ் தேற்றம்: ஒரு செங்கோண முக்கோணத்தில் கர்ணத்தின் வர்க்கம் மற்ற இரு பக்கங்களின் வர்க்கங்களின் கூடுதலுக்குச் சமம், AC^2 சமம் AB^2 + BC^2.
மாற்று வட்டத்துண்டுத் தேற்றம் (Alternate Segment Theorem): வட்டத்தின் தொடுகோட்டிற்கும் நாணுக்கும் இடைப்பட்ட கோணம், ஒன்றுவிட்ட வட்டத்துண்டில் அமையும் கோணத்திற்குச் சமம்.
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "maths",
            category = "சூத்திரங்கள்",
            unitLabel = "இயல் 5",
            title = "ஆயத்தொலை வடிவியல் (Coordinate Geometry)",
            subtitle = "முக்கோணம் & நாற்கரப் பரப்பு, சாய்வு, நேர்க்கோட்டின் சமன்பாடுகள்",
            durationMinutes = 4,
            contentText = """
இயல் 5, ஆயத்தொலை வடிவியல்.
முக்கோணத்தின் பரப்பு: அரை பெருக்கல் | (x1y2 + x2y3 + x3y1) - (x2y1 + x3y2 + x1y3) |. மூன்று புள்ளிகள் ஒரே நேர்க்கோட்டில் அமையின் பரப்பு 0 ஆகும்.
நாற்கரத்தின் பரப்பு: அரை பெருக்கல் | (x1y2 + x2y3 + x3y4 + x4y1) - (x2y1 + x3y2 + x4y3 + x1y4) |.
(x1, y1), (x2, y2) புள்ளிகளை இணைக்கும் கோட்டின் சாய்வு m சமம் (y2 - y1) / (x2 - x1).
ax + by + c சமம் 0-ன் சாய்வு m சமம் -a / b.
இரு கோடுகள் இணை எனில் m1 சமம் m2; செங்குத்து எனில் m1 × m2 சமம் -1.
புள்ளி-சாய்வு வடிவம்: y - y1 சமம் m(x - x1). வெட்டுத்துண்டு வடிவம்: (x/a) + (y/b) சமம் 1.
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "maths",
            category = "சூத்திரங்கள்",
            unitLabel = "இயல் 6",
            title = "முக்கோணவியல் (Trigonometry)",
            subtitle = "முக்கோணவியல் முற்றொருமைகள் & உயரங்களும் தொலைவுகளும்",
            durationMinutes = 4,
            contentText = """
இயல் 6, முக்கோணவியல்.
மூன்று அடிப்படை முற்றொருமைகள்:
1. sin^2 θ + cos^2 θ சமம் 1.
2. 1 + tan^2 θ சமம் sec^2 θ.
3. 1 + cot^2 θ சமம் cosec^2 θ.
அடிப்படை விகிதங்கள்: tan θ சமம் sin θ / cos θ; cot θ சமம் cos θ / sin θ; cosec θ சமம் 1 / sin θ; sec θ சமம் 1 / cos θ.
கணக்குகளில் ஏற்றக்கோணம் மற்றும் இறக்கக்கோணம் எப்போதும் கிடைமட்டக் கோட்டிற்கு இடையே அளக்கப்படுகிறது; சம அளவுடைய ஒன்றுவிட்ட கோணங்கள் சமமாகும்.
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "maths",
            category = "சூத்திரங்கள்",
            unitLabel = "இயல் 7",
            title = "அளவியல் (Mensuration Formulas)",
            subtitle = "உருளை, கூம்பு, கோளம், அரைக்கோளம் & இடைக்கண்டம்",
            durationMinutes = 5,
            contentText = """
இயல் 7, அளவியல் அனைத்து சூத்திரங்கள்.
நேர்வட்ட உருளை: CSA சமம் 2πrh; TSA சமம் 2πr(h + r); கனஅளவு πr^2 h.
உள்ளீடற்ற உருளை: CSA சமம் 2π(R + r)h; கனஅளவு π(R^2 - r^2)h.
நேர்வட்டக் கூம்பு: சாய்வுயரம் l சமம் √(r^2 + h^2); CSA சமம் πrl; TSA சமம் πr(l + r); கனஅளவு (1/3) πr^2 h.
கோளம்: புறப்பரப்பு 4πr^2; கனஅளவு (4/3) πr^3.
அரைக்கோளம்: CSA சமம் 2πr^2; TSA சமம் 3πr^2; கனஅளவு (2/3) πr^3.
கூம்பின் இடைக்கண்டம் (Frustum): l சமம் √(h^2 + (R - r)^2); CSA சமம் π(R + r)l; கனஅளவு (1/3) πh(R^2 + Rr + r^2).
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "maths",
            category = "சூத்திரங்கள்",
            unitLabel = "இயல் 8",
            title = "புள்ளியியலும் நிகழ்தகவும் (Statistics & Probability)",
            subtitle = "வீச்சு, திட்டவிலக்கம், மாறுபாட்டுக் கெழு & நிகழ்தகவு கூட்டல் தேற்றம்",
            durationMinutes = 4,
            contentText = """
இயல் 8, புள்ளியியலும் நிகழ்தகவும்.
வீச்சு R சமம் L - S; வீச்சுக் கெழு (L - S) / (L + S).
திட்டவிலக்கம் σ சமம் √[ (Σd^2 / n) - (Σd / n)^2 ], விலக்க வர்க்கச் சராசரி σ^2 ஆகும்.
முதல் n இயல் எண்களின் திட்டவிலக்கம் σ சமம் √((n^2 - 1) / 12).
மாறுபாட்டுக் கெழு C.V சமம் (σ / x̄) × 100%. C.V குறைவாக உள்ள தரவு அதிக நிலைப்புத்தன்மை கொண்டது.
நிகழ்தகவு P(A) சமம் n(A) / n(S). 0 ≤ P(A) ≤ 1.
நிகழ்தகவு கூட்டல் தேற்றம்: P(A ∪ B) சமம் P(A) + P(B) - P(A ∩ B).
            """.trimIndent()
        ),

        // ==================== 4. அறிவியல் (இயற்பியல் 1–6, வேதியியல் 7–11, உயிரியல் 12–23) ====================
        LessonEntity(
            subjectId = "science",
            category = "இயற்பியல்",
            unitLabel = "அலகு 1 & 2",
            title = "இயக்க விதிகள் & ஒளியியல்",
            subtitle = "நியூட்டன் 3 விதிகள், உந்த அழிவின்மை, ஸ்நெல் விதி & பார்வைக் குறைபாடுகள்",
            durationMinutes = 5,
            contentText = """
அலகு 1, இயக்க விதிகள்:
நியூட்டனின் முதல் விதி (நிலைம விதி): புறவிசை செயல்படாத வரை ஒவ்வொரு பொருளும் தனது ஓய்வு நிலையிலோ அல்லது நேர்க்கோட்டு சீரான இயக்க நிலையிலோ தொடர்ந்து இருக்கும்.
நியூட்டனின் இரண்டாம் விதி: பொருளின் உந்த மாறுபாட்டு வீதம் அதன் மீது செயல்படும் சமன் செய்யப்படாத புறவிசைக்கு நேர்த்தகவில் இருக்கும், F சமம் m × a.
நியூட்டனின் மூன்றாம் விதி: ஒவ்வொரு வினைக்கும் சமமான எதிர் வினை உண்டு.
நிறை மற்றும் எடை வேறுபாடு (4 மதிப்பெண்): நிறை மாறிலி, அலகு கிலோகிராம்; எடை இடத்திற்கு இடம் மாறும் (W சமம் mg), அலகு நியூட்டன்.
அலகு 2, ஒளியியல்:
ஸ்நெல் விதி: sin i / sin r சமம் μ2 / μ1. லென்ஸ் சமன்பாடு 1/f சமம் 1/v - 1/u.
கிட்டப்பார்வை (மையோபியா) குழிலென்ஸ் கொண்டும், தூரப்பார்வை (ஹைப்பர் மெட்ரோபியா) குவிலென்ஸ் கொண்டும் சரி செய்யப்படுகிறது.
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "science",
            category = "இயற்பியல்",
            unitLabel = "அலகு 3 & 4",
            title = "வெப்ப இயற்பியல் & மின்னோட்டவியல்",
            subtitle = "பாயில் விதி, சார்லஸ் விதி, ஓம் விதி & ஜூல் வெப்ப விளைவு",
            durationMinutes = 5,
            contentText = """
அலகு 3, வெப்ப இயற்பியல்:
பாயில் விதி: மாறா வெப்பநிலையில் ஒரு குறிப்பிட்ட நிறையுள்ள வாயுவின் அழுத்தம் அதன் பருமனுக்கு எதிர்த்தகவில் இருக்கும் (PV சமம் மாறிலி).
சார்லஸ் விதி (பரும விதி): மாறா அழுத்தத்தில் வாயுவின் பருமன் அதன் தனிவெப்பநிலைக்கு நேர்த்தகவில் இருக்கும் (V / T சமம் மாறிலி).
நல்லியல்பு வாயு சமன்பாடு: PV சமம் RT (ஒரு மோலுக்கு).
அலகு 4, மின்னோட்டவியல்:
ஓம் விதி (2 மதிப்பெண்): மாறா வெப்பநிலையில், கடத்தியின் வழியே பாயும் மின்னோட்டம் I அதன் முனைகளுக்கு இடையேயுள்ள மின்னழுத்த வேறுபாட்டிற்கு V நேர்த்தகவில் இருக்கும். V சமம் IR.
ஜூல் வெப்ப விளைவு விதி (4 மதிப்பெண்): H சமம் I^2 R t. மின்சலவைப் பெட்டி மற்றும் மின்சூடேற்றியில் பயன்படுகிறது.
வீட்டு மின்சுற்றில் பக்க இணைப்பு முறை பயன்படுத்தப்படுவதால் அனைத்து சாதனங்களுக்கும் 220 வோல்ட் சம மின்னழுத்தம் கிடைக்கும்.
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "science",
            category = "இயற்பியல்",
            unitLabel = "அலகு 5 & 6",
            title = "ஒலியியல் & அணுக்கரு இயற்பியல்",
            subtitle = "டாப்ளர் விளைவு, எதிரொலி, α β γ கதிர்கள் & அணுக்கரு பிளவு/இணைவு",
            durationMinutes = 5,
            contentText = """
அலகு 5, ஒலியியல்:
ஒலியின் திசைவேகம் v சமம் n × λ. எதிரொலி கேட்க குறைந்தபட்ச தொலைவு 17.2 மீட்டர் மற்றும் கால இடைவெளி 0.1 விநாடி இருக்க வேண்டும்.
டாப்ளர் விளைவு: ஒலி மூலத்திற்கும் கேட்பவருக்கும் இடையே சார்பு இயக்கம் உள்ளபோது, கேட்கப்படும் ஒலியின் அதிர்வெண்ணில் ஏற்படும் தோற்ற மாற்றம் டாப்ளர் விளைவு ஆகும்.
அலகு 6, அணுக்கரு இயற்பியல் (7 மதிப்பெண்):
ஆல்பா (α - ஹீலியம் உட்கரு, +2 மின்சுமை), பீட்டா (β - எலக்ட்ரான், -1 மின்சுமை), காமா (γ - மின்காந்த அலை, மின்சுமையற்றது) கதிர்களின் பண்புகள்.
அணுக்கரு பிளவு: யுரேனியம்-235 நியூட்ரானால் தாக்கப்பட்டு பேரியம் மற்றும் கிரிப்டானாகப் பிளந்து ஆற்றலை வெளியிடுகிறது (அணு உலை).
அணுக்கரு இணைவு: சூரியனில் 4 ஹைட்ரஜன் அணுக்கருக்கள் இணைந்து ஹீலியமாக மாறிப் பெருமளவு ஆற்றலைத் தருகிறது.
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "science",
            category = "வேதியியல்",
            unitLabel = "அலகு 7 & 8",
            title = "அணுக்களும் மூலக்கூறுகளும் & தனிமங்களின் ஆவர்த்தன வகைப்பாடு",
            subtitle = "அவகேட்ரோ விதி, மோல், உலோகவியல் & அரிமானம் தடுத்தல்",
            durationMinutes = 5,
            contentText = """
அலகு 7, அணுக்களும் மூலக்கூறுகளும்:
அவகேட்ரோ விதி: மாறா வெப்ப மற்றும் அழுத்த நிலையில் சம பருமனுள்ள அனைத்து வாயுக்களும் சம எண்ணிக்கையிலான மூலக்கூறுகளைக் கொண்டிருக்கும்.
ஒப்பு மூலக்கூறு நிறை சமம் 2 × ஆவி அடர்த்தி. ஒரு மோல் சமம் 6.023 × 10^23 துகள்கள்.
திட்ட வெப்ப அழுத்த நிலையில் (STP) ஒரு மோல் வாயுவின் பருமன் 22.4 லிட்டர் ஆகும்.
அலகு 8, தனிமங்களின் ஆவர்த்தன வகைப்பாடு:
நவீன ஆவர்த்தன விதி: தனிமங்களின் இயற்பியல் மற்றும் வேதியியல் பண்புகள் அவற்றின் அணு எண்களின் ஆவர்த்தன சார்புகளாகும்.
உலோகவியல்: பாக்சைட் தாதுவிலிருந்து பேயர் மற்றும் ஹால் முறையில் அலுமினியம் பிரித்தெடுக்கப்படுகிறது.
அரிமானம் தடுத்தல்: உலோகப் பூச்சு, நாகமுலாம் பூசுதல் (Galvanization) மற்றும் வண்ணம் பூசுதல் மூலம் இரும்பு துருப்பிடிப்பதைத் தடுக்கலாம்.
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "science",
            category = "வேதியியல்",
            unitLabel = "அலகு 9, 10 & 11",
            title = "கரைசல்கள், வேதிவினைகளின் வகைகள் & கார்பன் சேர்மங்கள்",
            subtitle = "pH அளவீடு, எத்தனால், எத்தனாயிக் அமிலம் & சோப்பு vs டிடர்ஜென்ட்",
            durationMinutes = 5,
            contentText = """
அலகு 9, கரைசல்கள்: கரைபொருள் + கரைப்பான் சமம் கரைசல். தெவிட்டிய, தெவிட்டாத மற்றும் அதிதெவிட்டிய கரைசல்கள். ஈரம் உறிஞ்சும் சேர்மங்கள் (CaCl2) மற்றும் ஈரம் உறிஞ்சிக் கரையும் சேர்மங்கள் (NaOH).
அலகு 10, வேதிவினைகளின் வகைகள்: சேர்க்கை வினை, சிதைவு வினை, ஒற்றை இடப்பெயர்ச்சி, இரட்டை இடப்பெயர்ச்சி மற்றும் நடுநிலையாக்கல் வினை.
pH அளவீடு: pH சமம் -log10[H+]. 0 முதல் 6.9 வரை அமிலம்; 7 நடுநிலை; 7.1 முதல் 14 வரை காரம்.
அலகு 11, கார்பனும் அதன் சேர்மங்களும்:
எத்தனால் (C2H5OH) மற்றும் எத்தனாயிக் அமிலம் (CH3COOH) வினைபுரிந்து பழ மணமுடைய எஸ்டர் (எத்தில் எத்தனோயேட்) தருவது எஸ்டராக்குதல் வினை ஆகும்.
டிடர்ஜென்ட்டுகள் கடின நீரிலும் நன்றாக நுரை தரும்; ஆனால் சோப்புகள் கடின நீரில் நுரை தராது (ஸ்கம் படிவை உருவாக்கும்).
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "science",
            category = "உயிரியல்",
            unitLabel = "அலகு 12–15",
            title = "தாவர உள்ளமைப்பியல், சுவாசம், சுற்றோட்டம் & நரம்பு மண்டலம்",
            subtitle = "ஒளிச்சேர்க்கை, மனித இதயம், இரத்த அணுக்கள் & நியூரான்",
            durationMinutes = 5,
            contentText = """
அலகு 12, தாவர உள்ளமைப்பியல்: ஒளிச்சேர்க்கை சமன்பாடு: 6CO2 + 12H2O → C6H12O6 + 6H2O + 6O2. காற்றுள்ள சுவாசம் (36 ATP) மற்றும் காற்றில்லா சுவாசம் (2 ATP) முக்கிய 4 மதிப்பெண் வினா.
அலகு 13, உயிரினங்களின் அமைப்பு நிலைகள்: முயலின் சுவாச மற்றும் செரிமான மண்டலம்; அட்டையின் (Hirudinaria) ஒட்டுண்ணித் தகவமைப்புகள்.
அலகு 14, சுற்றோட்டம்: மனித இதயம் 4 அறைகளைக் கொண்டது. RBC ஆக்சிஜனைக் கடத்துகிறது; WBC நோய் எதிர்ப்பு சக்தி தருகிறது; இரத்தத் தட்டுகள் இரத்தம் உறைதலுக்கு உதவுகின்றன.
அலகு 15, நரம்பு மண்டலம்: நரம்பு மண்டலத்தின் அமைப்பு மற்றும் செயல் அலகு நியூரான் ஆகும். மனித மூளை பெருமூளை, சிறுமூளை, முகுளம் ஆகிய பகுதிகளைக் கொண்டது.
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "science",
            category = "உயிரியல்",
            unitLabel = "அலகு 16–23",
            title = "ஹார்மோன்கள், இனப்பெருக்கம், மரபியல் & சுற்றுச்சூழல்",
            subtitle = "தாவர ஹார்மோன்கள், மெண்டல் விதிகள், DNA & மழைநீர் சேகரிப்பு",
            durationMinutes = 5,
            contentText = """
அலகு 16, ஹார்மோன்கள்: தாவர ஹார்மோன்கள்: ஆக்சின், ஜிப்ரல்லின், சைட்டோகைனின், அப்சிசிக் அமிலம், எத்திலின். கணையம் சுரக்கும் இன்சுலின் குறைந்தால் டயாபடீஸ் மெலிடஸ் ஏற்படுகிறது.
அலகு 17 & 18, இனப்பெருக்கம் மற்றும் மரபியல்: மெண்டலின் ஒரு பண்புக் கலப்பு (3:1), இரு பண்புக் கலப்பு (9:3:3:1). வாட்சன் மற்றும் கிரிக் DNA இரட்டைச் சுருள் மாதிரி (7 மதிப்பெண்).
அலகு 19 & 20, உயிரின் தோற்றமும் பரிணாமமும்: ஆர்க்கியாப்டெரிக்ஸ் ஊர்வனவற்றுக்கும் பறவைகளுக்கும் இடையேயான இணைப்பு உயிரி ஆகும்.
அலகு 21, 22 & 23, உடல்நலம் மற்றும் சுற்றுச்சூழல்: புற்றுநோய், எய்ட்ஸ் (HIV), காடுகள் பாதுகாப்பு, சிப்கோ இயக்கம், மழைநீர் சேகரிப்பு மற்றும் மின்னணுக் கழிவு மேலாண்மை.
            """.trimIndent()
        ),

        // ==================== 5. சமூக அறிவியல் (வரலாறு, புவியியல், குடிமையியல், பொருளியல்) ====================
        LessonEntity(
            subjectId = "social",
            category = "வரலாறு",
            unitLabel = "அலகு 1–4",
            title = "முதல் & இரண்டாம் உலகப்போர் முக்கிய ஆண்டுகள் (1914–1945)",
            subtitle = "பன்னாட்டுச் சங்கம், உலகப் பெருமந்தம் & ஐக்கிய நாடுகள் சபை",
            durationMinutes = 5,
            contentText = """
1914: முதல் உலகப்போர் தொடக்கம் (மைய நாடுகள் vs நேச நாடுகள்).
1917: ரஷ்யப் புரட்சி, லெனின் தலைமையில் நடைபெற்றது.
1918: முதல் உலகப்போர் முடிவு; 1919: வெர்செய்ல்ஸ் உடன்படிக்கை கையெழுத்தானது.
1920: பன்னாட்டுச் சங்கம் (League of Nations) தொடங்கப்பட்டது.
1929: உலகப் பெருமந்தம் (Great Depression) அமெரிக்கப் பங்குச்சந்தை வீழ்ச்சியால் ஏற்பட்டது.
1939: இரண்டாம் உலகப்போர் தொடக்கம் (ஜெர்மனி போலந்தின் மீது படையெடுப்பு).
1945: ஹிரோஷிமா (ஆகஸ்ட் 6) மற்றும் நாகசாகி (ஆகஸ்ட் 9) அணுகுண்டு வீச்சு; போர் முடிவு; அக்டோபர் 24-ல் ஐக்கிய நாடுகள் சபை (UNO) உதயம்.
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "social",
            category = "வரலாறு",
            unitLabel = "அலகு 5–10",
            title = "சமூக சீர்திருத்தம், இந்திய தேசிய இயக்கம் & தமிழ்நாடு வரலாறு",
            subtitle = "1806 வேலூர் புரட்சி, 1857 கழகம், 1885–1947 & பெரியார், அண்ணா",
            durationMinutes = 5,
            contentText = """
1806: வேலூர் புரட்சி — ஆங்கிலேயருக்கு எதிரான முதல் பெரிய சிப்பாய் எழுச்சி.
1828: ராஜாராம் மோகன் ராய் பிரம்ம சமாஜத்தை நிறுவினார்; 1829 சதி ஒழிப்புச் சட்டம்.
1857: பெரும் புரட்சி; 1885: இந்திய தேசிய காங்கிரஸ் தோற்றம்.
1906: வ.உ. சிதம்பரனார் தூத்துக்குடியில் சுதேசி நீராவி கப்பல் கழகத்தைத் தொடங்கினார் ("கப்பலோட்டிய தமிழன்").
1930: காந்தியடிகள் தண்டி யாத்திரை; இராஜாஜி தலைமையில் திருச்சியிலிருந்து வேதாரண்யம் உப்பு சத்தியாகிரகம்.
1942: வெள்ளையனே வெளியேறு இயக்கம்; 1947 ஆகஸ்ட் 15: இந்திய விடுதலை.
தமிழ்நாட்டில் நீதிக்கட்சி (1916), தந்தை பெரியாரின் சுயமரியாதை இயக்கம் (1925), மற்றும் பேரறிஞர் அண்ணாவின் சமூக நீதிக் கொள்கைகள்.
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "social",
            category = "புவியியல்",
            unitLabel = "அலகு 1–7",
            title = "இந்தியா மற்றும் தமிழ்நாடு புவியியல் (முழு குறிப்புகள்)",
            subtitle = "இமயமலை, பருவக்காற்று, வேளாண்மை, கனிமங்கள் & தமிழ்நாடு பிரிவுகள்",
            durationMinutes = 5,
            contentText = """
இந்தியா பரப்பளவில் உலகின் 7-வது பெரிய நாடு; ஆசியாவின் 2-வது பெரிய நாடு.
இந்தியாவின் தென்கோடி முனை இந்திரா முனை; நிலப்பகுதி தென்கோடி கன்னியாகுமரி. இந்தியத் திட்ட நேரம் 82°30' கிழக்கு தீர்க்கரேகை.
இந்திய வேளாண்மைப் பருவங்கள்: காரிஃப் (ஜூன்–செப்டம்பர்), ராபி (அக்டோபர்–மார்ச்), சையத் (ஏப்ரல்–ஜூன்).
தமிழ்நாட்டின் 5 இயற்கைப் பிரிவுகள்: மேற்குத் தொடர்ச்சி மலை, கிழக்குத் தொடர்ச்சி மலை, பீடபூமி, கடற்கரைச் சமவெளி, உள்நாட்டுச் சமவெளி.
தென்னிந்தியாவின் மான்செஸ்டர் கோயம்புத்தூர்; தமிழ்நாட்டின் நெற்களஞ்சியம் தஞ்சாவூர்; மேட்டூர் அணை காவிரி ஆற்றின் குறுக்கே கட்டப்பட்டுள்ளது.
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "social",
            category = "குடிமையியல்",
            unitLabel = "அலகு 1–5",
            title = "இந்திய அரசியலமைப்பு, மத்திய-மாநில அரசுகள் & வெளியுறவுக் கொள்கை",
            subtitle = "அடிப்படை உரிமைகள், சரத்து 32, 352, 356, 360 & பஞ்சசீலம்",
            durationMinutes = 5,
            contentText = """
இந்திய அரசியலமைப்பு 1949 நவம்பர் 26-ல் ஏற்றுக்கொள்ளப்பட்டு, 1950 ஜனவரி 26-ல் நடைமுறைக்கு வந்தது. சிற்பி டாக்டர் பி.ஆர். அம்பேத்கர்.
சரத்து 32 அரசியலமைப்பின் இதயம் மற்றும் ஆன்மா ஆகும். 6 அடிப்படை உரிமைகள் பகுதி III-ல் (சரத்து 12–35) உள்ளன.
அவசர நிலைச் சரத்துகள்: சரத்து 352 தேசிய அவசர நிலை, சரத்து 356 மாநில அவசர நிலை, சரத்து 360 நிதி நெருக்கடி.
மத்திய அரசு: குடியரசுத் தலைவர் (முப்படைத் தளபதி), பிரதமர் மற்றும் நாடாளுமன்றம் (மக்களவை, மாநிலங்களவை).
மாநில அரசு: ஆளுநர் (மாநிலத்தின் பெயரளவுத் தலைவர்), முதலமைச்சர் (உண்மையான நிர்வாகத் தலைவர்).
வெளியுறவுக் கொள்கை: ஜவஹர்லால் நேருவின் பஞ்சசீலக் கொள்கை (1954), அணிசேரா இயக்கம் (NAM), SAARC மற்றும் BRICS கூட்டமைப்புகள்.
            """.trimIndent()
        ),
        LessonEntity(
            subjectId = "social",
            category = "பொருளியல்",
            unitLabel = "அலகு 1–5",
            title = "GDP, உலகமயமாக்கல், உணவுப் பாதுகாப்பு, வரி & தொழில்துறை",
            subtitle = "GNP, பசுமைப் புரட்சி, GST & தமிழ்நாடு தொழில்துறைத் தொகுப்புகள்",
            durationMinutes = 5,
            contentText = """
மொத்த உள்நாட்டு உற்பத்தி (GDP) என்பது ஒரு நாட்டின் புவியியல் எல்லைக்குள் ஒரு ஆண்டில் உற்பத்தி செய்யப்படும் இறுதிப் பண்டங்கள் மற்றும் பணிகளின் சந்தை மதிப்பாகும்.
உலகமயமாக்கல்: 1991 புதிய பொருளாதாரக் கொள்கை; WTO 1995-ல் தொடங்கப்பட்டது.
உணவுப் பாதுகாப்பு மற்றும் ஊட்டச்சத்து: பசுமைப் புரட்சியின் தந்தை டாக்டர் எம்.எஸ். சுவாமிநாதன்; பொது விநியோகத் திட்டம் (PDS).
அரசாங்கமும் வரிகளும்: நேர்முக வரி (வருமான வரி) மற்றும் மறைமுக வரி (சரக்கு மற்றும் சேவை வரி - GST 2017 ஜூலை 1-ல் அறிமுகம்).
தமிழ்நாடு தொழில்துறை: சென்னை (ஆசியாவின் டெட்ராய்ட் - ஆட்டோமொபைல்), திருப்பூர் (பின்னலாடை நகரம்), சிவகாசி (குட்டி ஜப்பான் - பட்டாசு & அச்சுத் தொழில்), ஈரோடு (மஞ்சள் சந்தை).
            """.trimIndent()
        )
    )

    fun initialQuizQuestions(): List<QuizQuestionEntity> = listOf(
        // Tamil (5)
        QuizQuestionEntity(
            subjectId = "tamil",
            question = "‘மெத்த வணிகலன்’ என்னும் தொடரில் தமிழழகனார் குறிப்பிடுவது எது?",
            optionA = "வணிகக் கப்பல்களும் ஐம்பெருங் காப்பியங்களும்",
            optionB = "பெரும் வணிகமும் பெரும் கலன்களும்",
            optionC = "ஐம்பெருங் காப்பியங்களும் அணிகலன்களும்",
            optionD = "வணிகக் கப்பல்களும் அணிகலன்களும்",
            correctIndex = 0,
            explanation = "இரட்டுறமொழிதலில் 'மெத்த வணிகலன்' என்பது கடலுக்கு வணிகக் கப்பல்களையும், தமிழுக்கு ஐம்பெருங் காப்பியங்களையும் குறிக்கிறது."
        ),
        QuizQuestionEntity(
            subjectId = "tamil",
            question = "சார்பெழுத்துகள் மொத்தம் எத்தனை வகைப்படும்?",
            optionA = "6",
            optionB = "8",
            optionC = "10",
            optionD = "12",
            correctIndex = 2,
            explanation = "உயிர்மெய், ஆய்தம் முதலாக சார்பெழுத்துகள் மொத்தம் 10 வகைப்படும்."
        ),
        QuizQuestionEntity(
            subjectId = "tamil",
            question = "‘உரனசைஇ’ என்பதில் அமைந்துள்ள அளபெடை எது?",
            optionA = "இன்னிசை அளபெடை",
            optionB = "சொல்லிசை அளபெடை",
            optionC = "செய்யுளிசை அளபெடை",
            optionD = "ஒற்றளபெடை",
            correctIndex = 1,
            explanation = "பெயர்ச்சொல்லை வினையெச்சப் பொருளாக மாற்ற ஈற்றில் 'இ' சேர்ந்து வருவது சொல்லிசை அளபெடை ஆகும்."
        ),
        QuizQuestionEntity(
            subjectId = "tamil",
            question = "‘சதாவதானம்’ என்ற கலையில் சிறந்து விளங்கியவர் யார்?",
            optionA = "பாவலரேறு பெருஞ்சித்திரனார்",
            optionB = "கா.ப. செய்குதம்பிப் பாவலர்",
            optionC = "உமா மகேஸ்வரி",
            optionD = "வீரமாமுனிவர்",
            correctIndex = 1,
            explanation = "ஒரே நேரத்தில் நூறு செயல்களைச் செய்து காட்டும் சதாவதானம் கலையில் கா.ப. செய்குதம்பிப் பாவலர் சிறந்து விளங்கினார்."
        ),
        QuizQuestionEntity(
            subjectId = "tamil",
            question = "முல்லைப்பாட்டு மொத்தம் எத்தனை அடிகளைக் கொண்டது?",
            optionA = "103 அடிகள்",
            optionB = "138 அடிகள்",
            optionC = "269 அடிகள்",
            optionD = "583 அடிகள்",
            correctIndex = 0,
            explanation = "பத்துப்பாட்டு நூல்களுள் மிகச்சிறிய நூலான முல்லைப்பாட்டு 103 அடிகளைக் கொண்டது."
        ),

        // English (5)
        QuizQuestionEntity(
            subjectId = "english",
            question = "What tempted the young seagull to make his first flight?",
            optionA = "A piece of bread",
            optionB = "A piece of fish",
            optionC = "Warm sunlight",
            optionD = "His brother's call",
            correctIndex = 1,
            explanation = "Maddened by hunger, the young seagull dived at the piece of fish held in his mother's beak."
        ),
        QuizQuestionEntity(
            subjectId = "english",
            question = "Who is the author of the poem 'Life'?",
            optionA = "Rudyard Kipling",
            optionB = "Henry Van Dyke",
            optionC = "William Blake",
            optionD = "Liam O'Flaherty",
            correctIndex = 1,
            explanation = "The Unit 1 poem 'Life' ('Let me but live my life from year to year') was written by Henry Van Dyke."
        ),
        QuizQuestionEntity(
            subjectId = "english",
            question = "How many Indian Navy women officers sailed around the globe on INSV Tarini?",
            optionA = "Four",
            optionB = "Five",
            optionC = "Six",
            optionD = "Eight",
            correctIndex = 2,
            explanation = "An all-women Indian Navy crew of six officers led by Lt. Commander Vartika Joshi completed the voyage in 254 days."
        ),
        QuizQuestionEntity(
            subjectId = "english",
            question = "In 'The Last Lesson', which two districts were ordered to teach only German?",
            optionA = "Paris and Lyon",
            optionB = "Alsace and Lorraine",
            optionC = "Bramhapur and Milan",
            optionD = "Sumatra and Holland",
            correctIndex = 1,
            explanation = "An order came from Berlin to teach only German in the schools of Alsace and Lorraine."
        ),
        QuizQuestionEntity(
            subjectId = "english",
            question = "Choose the correct Passive Voice for: 'She writes a letter.'",
            optionA = "A letter was written by her.",
            optionB = "A letter is written by her.",
            optionC = "A letter is writing by her.",
            optionD = "A letter has written by her.",
            correctIndex = 1,
            explanation = "Simple Present active ('writes') converts to 'is + past participle (written)' in Passive Voice."
        ),

        // Maths (5)
        QuizQuestionEntity(
            subjectId = "maths",
            question = "n(A) = p மற்றும் n(B) = q எனில், A-லிருந்து B-க்கு உள்ள மொத்த உறவுகளின் எண்ணிக்கை?",
            optionA = "p × q",
            optionB = "2^(p+q)",
            optionC = "2^(pq)",
            optionD = "pq - 1",
            correctIndex = 2,
            explanation = "n(A × B) = pq என்பதால், அதன் உட்கணங்களின் எண்ணிக்கை 2^(pq) மொத்த உறவுகளாகும்."
        ),
        QuizQuestionEntity(
            subjectId = "maths",
            question = "நேர்வட்டக் கூம்பின் கனஅளவு சூத்திரம் என்ன?",
            optionA = "πr^2 h",
            optionB = "1/3 πr^2 h",
            optionC = "4/3 πr^3",
            optionD = "2πr(h + r)",
            correctIndex = 1,
            explanation = "உருளையின் கனஅளவில் மூன்றில் ஒரு பங்கு (1/3 πr^2 h) கூம்பின் கனஅளவாகும்."
        ),
        QuizQuestionEntity(
            subjectId = "maths",
            question = "இரு நேர்க்கோடுகள் ஒன்றுக்கொன்று செங்குத்தாக இருந்தால், அவற்றின் சாய்வுகளின் பெருக்கற்பலன்?",
            optionA = "0",
            optionB = "1",
            optionC = "-1",
            optionD = "2",
            correctIndex = 2,
            explanation = "இரு கோடுகள் செங்குத்து எனில் m1 × m2 = -1; இணை எனில் m1 = m2."
        ),
        QuizQuestionEntity(
            subjectId = "maths",
            question = "முதல் n இயல் எண்களின் கனங்களின் கூடுதல் சூத்திரம் எது?",
            optionA = "n(n+1)/2",
            optionB = "n(n+1)(2n+1)/6",
            optionC = "[n(n+1)/2]^2",
            optionD = "n^2",
            correctIndex = 2,
            explanation = "1^3 + 2^3 + ... + n^3 = [n(n+1)/2]^2 ஆகும்."
        ),
        QuizQuestionEntity(
            subjectId = "maths",
            question = "sec^2 θ - tan^2 θ இன் மதிப்பு என்ன?",
            optionA = "0",
            optionB = "1",
            optionC = "-1",
            optionD = "2",
            correctIndex = 1,
            explanation = "1 + tan^2 θ = sec^2 θ என்பதால் sec^2 θ - tan^2 θ = 1 ஆகும்."
        ),

        // Science (5)
        QuizQuestionEntity(
            subjectId = "science",
            question = "விசையின் SI அலகு என்ன?",
            optionA = "ஜூல்",
            optionB = "நியூட்டன்",
            optionC = "வாட்",
            optionD = "ஓம்",
            correctIndex = 1,
            explanation = "நியூட்டனின் இரண்டாம் விதிப்படி F = ma; இதன் SI அலகு நியூட்டன் (N)."
        ),
        QuizQuestionEntity(
            subjectId = "science",
            question = "கிட்டப்பார்வை (மையோபியா) குறைபாட்டைச் சரி செய்யப் பயன்படும் லென்ஸ் எது?",
            optionA = "குவிலென்ஸ்",
            optionB = "குழிலென்ஸ்",
            optionC = "இருகுவிய லென்ஸ்",
            optionD = "சமதள ஆடி",
            correctIndex = 1,
            explanation = "கிட்டப்பார்வைக் குறைபாட்டைத் தகுந்த குவியத்தொலைவு கொண்ட குழிலென்ஸ் மூலம் சரி செய்யலாம்."
        ),
        QuizQuestionEntity(
            subjectId = "science",
            question = "தூய நீரின் pH மதிப்பு என்ன?",
            optionA = "0",
            optionB = "5.5",
            optionC = "7",
            optionD = "14",
            correctIndex = 2,
            explanation = "நடுநிலைத் தன்மையுடைய தூய நீரின் pH மதிப்பு 7 ஆகும்."
        ),
        QuizQuestionEntity(
            subjectId = "science",
            question = "கனிகளைப் பழுக்க வைக்கப் பயன்படும் தாவர ஹார்மோன் எது?",
            optionA = "ஆக்சின்",
            optionB = "எத்திலின்",
            optionC = "சைட்டோகைனின்",
            optionD = "இன்சுலின்",
            correctIndex = 1,
            explanation = "எத்திலின் என்ற வாயு நிலைத் தாவர ஹார்மோன் கனிகளைப் பழுக்க வைக்க உதவுகிறது."
        ),
        QuizQuestionEntity(
            subjectId = "science",
            question = "திட்ட வெப்ப அழுத்த நிலையில் (STP) ஒரு மோல் வாயுவின் பருமன் எவ்வளவு?",
            optionA = "11.2 லிட்டர்",
            optionB = "22.4 லிட்டர்",
            optionC = "44.8 லிட்டர்",
            optionD = "6.023 லிட்டர்",
            correctIndex = 1,
            explanation = "STP-ல் எந்தவொரு வாயுவின் 1 மோலும் 22.4 லிட்டர் பருமனை அடைத்துக் கொள்ளும்."
        ),

        // Social Science (5)
        QuizQuestionEntity(
            subjectId = "social",
            question = "ஐக்கிய நாடுகள் சபை (UNO) எந்த ஆண்டு தொடங்கப்பட்டது?",
            optionA = "1919",
            optionB = "1939",
            optionC = "1945",
            optionD = "1950",
            correctIndex = 2,
            explanation = "இரண்டாம் உலகப்போருக்குப் பிறகு 1945 அக்டோபர் 24-ஆம் நாள் ஐ.நா. சபை தொடங்கப்பட்டது."
        ),
        QuizQuestionEntity(
            subjectId = "social",
            question = "‘கப்பலோட்டிய தமிழன்’ என அழைக்கப்படுபவர் யார்?",
            optionA = "பாரதியார்",
            optionB = "வ.உ. சிதம்பரனார்",
            optionC = "இராஜாஜி",
            optionD = "காமராஜர்",
            correctIndex = 1,
            explanation = "1906-ல் சுதேசி நீராவி கப்பல் கழகத்தைத் தொடங்கிய வ.உ. சிதம்பரனார் 'கப்பலோட்டிய தமிழன்' எனப் போற்றப்படுகிறார்."
        ),
        QuizQuestionEntity(
            subjectId = "social",
            question = "இந்திய அரசியலமைப்பின் 'இதயம் மற்றும் ஆன்மா' என அம்பேத்கர் கூறிய சரத்து எது?",
            optionA = "சரத்து 14",
            optionB = "சரத்து 21",
            optionC = "சரத்து 32",
            optionD = "சரத்து 356",
            correctIndex = 2,
            explanation = "அரசியலமைப்புக்குட்பட்டுத் தீர்வு காணும் உரிமையான சரத்து 32-ஐ அம்பேத்கர் அரசியலமைப்பின் இதயம் என்றார்."
        ),
        QuizQuestionEntity(
            subjectId = "social",
            question = "‘தென்னிந்தியாவின் மான்செஸ்டர்’ என அழைக்கப்படும் நகரம் எது?",
            optionA = "மதுரை",
            optionB = "திருச்சி",
            optionC = "கோயம்புத்தூர்",
            optionD = "சேலம்",
            correctIndex = 2,
            explanation = "நெசவு மற்றும் பஞ்சாலைத் தொழில்கள் நிறைந்த கோயம்புத்தூர் தென்னிந்தியாவின் மான்செஸ்டர் என அழைக்கப்படுகிறது."
        ),
        QuizQuestionEntity(
            subjectId = "social",
            question = "சரக்கு மற்றும் சேவை வரி (GST) இந்தியாவில் எப்போது நடைமுறைக்கு வந்தது?",
            optionA = "2016 நவம்பர் 8",
            optionB = "2017 ஜூலை 1",
            optionC = "2018 ஜனவரி 1",
            optionD = "2015 ஏப்ரல் 1",
            correctIndex = 1,
            explanation = "இந்தியாவில் சரக்கு மற்றும் சேவை வரி (GST) 2017 ஜூலை 1 முதல் நடைமுறைக்கு வந்தது."
        )
    )
}
