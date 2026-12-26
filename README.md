# AgentRooms Android

تطبيق Android خفيف (Kotlin + WebView) يفتح موقع AgentRooms:
https://agentrooms.onrender.com

## الميزات
- فتح الموقع داخل التطبيق مع حفظ تسجيل الدخول (cookies + DOM storage)
- رفع الملفات والصور والفيديو من التليفون (file chooser، اختيار متعدد)
- تنزيل الملفات إلى مجلد Downloads مع إشعار
- زر الرجوع يرجع في تاريخ الصفحة قبل الخروج
- روابط دعوة AgentRooms تفتح داخل التطبيق، والروابط الخارجية تفتح في المتصفح
- أيقونة واسم AgentRooms، ألوان داكنة/ذهبية كيف الموقع
- Full screen: الـ WebView يعمّر الشاشة الكل، أشرطة النظام مخفية (مسح من الحافة يبينها لحظة)
- تحديث داخلي: عند الفتح يثبّت في `version.json` على GitHub، وكان فما
  `versionCode` أحدث يعرض زر «تحديث» داخل التطبيق، ينزّل الـ APK ويفتح
  التثبيت مباشرة. محتوى الموقع يتحدث وحدو خاطر WebView، من غير APK جديد.

## التنزيل
آخر APK:
https://raw.githubusercontent.com/locagogps-dev/agentrooms-app/main/releases/agentrooms-v3.apk

## إعادة البناء ونشر نسخة جديدة
كل push على `main` (أو تشغيل workflow يدويًا من تبويب Actions) يبني الـ APK
بـ GitHub Actions وينشره في `releases/agentrooms-v3.apk`.

باش النسخ المثبتة تقترح التحديث وحدها: زيد `versionCode` في
`app/build.gradle.kts`، وبدّل اسم ملف الـ APK في
`.github/workflows/build-apk.yml` (مثلا `agentrooms-v4.apk`)، وحدّث
`version.json` في جذر الـ repo بنفس `versionCode` الجديد ورابط الـ APK
الجديد. التطبيق يقرا:
https://raw.githubusercontent.com/locagogps-dev/agentrooms-app/main/version.json

محليًا (يحتاج JDK 17 وAndroid SDK):
```
./gradlew assembleRelease
```
الناتج: `app/build/outputs/apk/release/app-release.apk`

## التوقيع
`agentrooms.keystore` في جذر المشروع هو مفتاح توقيع خاص بهذا التطبيق
(وُلّد تلقائيًا في أول بناء وارتفع للـ repo حتى تبقى التحديثات قابلة
للتثبيت فوق النسخة السابقة). alias: `agentrooms`،
store/key password: `agentrooms123`. هذا تطبيق شخصي؛ لا تستعمل نفس
المفتاح لتطبيقات منشورة للعموم.

## حدود
- التطبيق يحتاج إنترنت؛ الموقع على Render المجاني قد يستغرق وقتًا للاستيقاظ.
- لا إشعارات push في هذه النسخة.
