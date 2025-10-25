# Blinders - English Course Application for the Blind

تطبيق Spring Boot مخصص لتعليم اللغة الإنجليزية للمكفوفين مع دعم كامل لإمكانية الوصول.

## المميزات

- **دعم كامل للمكفوفين**: واجهة صوتية وبرايل
- **محتوى صوتي**: دروس صوتية عالية الجودة
- **تقييمات تفاعلية**: اختبارات صوتية ومكتوبة
- **خطط تعلم مخصصة**: مسارات تعلم شخصية
- **إعدادات إمكانية الوصول**: تخصيص كامل للواجهة

## التقنيات المستخدمة

- **Java 17**
- **Spring Boot 3.5.7**
- **Spring Data JPA**
- **MySQL Database**
- **Lombok**
- **Maven**

## متطلبات النظام

- Java 17 أو أحدث
- MySQL 8.0 أو أحدث
- Maven 3.6 أو أحدث

## التثبيت والتشغيل

### 1. إعداد قاعدة البيانات

```sql
-- إنشاء قاعدة البيانات
CREATE DATABASE blinders_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- تشغيل ملف إعداد قاعدة البيانات
mysql -u root -p blinders_db < database_setup.sql
```

### 2. تحديث إعدادات قاعدة البيانات

قم بتحديث ملف `src/main/resources/application.properties`:

```properties
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 3. تشغيل التطبيق

```bash
# بناء المشروع
mvn clean install

# تشغيل التطبيق
mvn spring-boot:run
```

أو باستخدام Maven Wrapper:

```bash
# Windows
mvnw.cmd spring-boot:run

# Linux/Mac
./mvnw spring-boot:run
```

## هيكل قاعدة البيانات

### الكيانات الرئيسية

1. **User** - المستخدمون
2. **BlindAccessModule** - وحدة إمكانية الوصول للمكفوفين
3. **AccessibilitySettings** - إعدادات إمكانية الوصول
4. **AudioResource** - الموارد الصوتية
5. **Content** - المحتوى التعليمي
6. **Assessment** - الاختبارات والتقييمات
7. **Roadmap** - مسارات التعلم
8. **Feedback** - آراء المستخدمين
9. **LearningPlan** - خطط التعلم الشخصية

### العلاقات

- **User** ←→ **AccessibilitySettings** (One-to-One)
- **User** ←→ **BlindAccessModule** (Many-to-One)
- **User** ←→ **Feedback** (One-to-Many)
- **User** ←→ **Assessment** (Many-to-Many)
- **User** ←→ **LearningPlan** (One-to-Many)
- **Content** ←→ **AudioResource** (Many-to-Many)
- **Content** ←→ **Roadmap** (Many-to-One)
- **Roadmap** ←→ **LearningPlan** (One-to-Many)

## API Endpoints

سيتم إضافة REST API endpoints في المرحلة التالية.

## إعدادات إمكانية الوصول

### BlindAccessModule
- سرعة الصوت
- التوجيه الصوتي
- تحويل النص إلى كلام
- الوضع عالي التباين
- دعم قارئ الشاشة
- دعم برايل
- الأوصاف الصوتية

### AccessibilitySettings
- حجم الخط
- نظام الألوان
- التنقل بلوحة المفاتيح
- الأوامر الصوتية
- التغذية الراجعة الصوتية
- التغذية الراجعة اللمسية
- تقليل الحركة
- تكبير الشاشة
- معدل الكلام
- نبرة الصوت

## التطوير

### إضافة كيان جديد

1. أنشئ ملف Java في مجلد `entity`
2. استخدم annotations JPA المناسبة
3. أضف العلاقات مع الكيانات الأخرى
4. قم بتشغيل التطبيق لإنشاء الجداول تلقائياً

### إضافة API endpoint

1. أنشئ Controller في مجلد `controller`
2. أنشئ Service في مجلد `service`
3. أنشئ Repository في مجلد `repository`

## المساهمة

1. Fork المشروع
2. أنشئ branch جديد (`git checkout -b feature/AmazingFeature`)
3. Commit التغييرات (`git commit -m 'Add some AmazingFeature'`)
4. Push إلى Branch (`git push origin feature/AmazingFeature`)
5. افتح Pull Request

## الترخيص

هذا المشروع مرخص تحت رخصة MIT - راجع ملف [LICENSE](LICENSE) للتفاصيل.

## الدعم

للدعم والمساعدة، يرجى:
- فتح issue في GitHub
- التواصل مع فريق التطوير
- مراجعة [SUPPORT.md](SUPPORT.md) للحصول على دعم شامل

## الإصدارات

- **v1.0.0** - الإصدار الأولي مع الكيانات الأساسية
