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

## التنزيل
آخر APK:
https://raw.githubusercontent.com/locagogps-dev/agentrooms-app/main/releases/agentrooms-v3.apk

## إعادة البناء
كل push على `main` (أو تشغيل workflow يدويًا من تبويب Actions) يبني الـ APK
بـ GitHub Actions وينشره في `releases/agentrooms-v3.apk`.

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
