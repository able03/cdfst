# cdfst — Android Boilerplate Template Implementation Plan

> **For Claude:** REQUIRED SUB-SKILL: Use superpowers:executing-plans to implement this plan task-by-task.

**Goal:** Create a reusable Android template repository with login, register, photo picker, role-based dashboards, DBHelper, models, adapters, and common utilities — all using Activity + View Binding.

**Architecture:** Single-module Android app using Activity + View Binding, SQLite via DBHelper, static session management, RecyclerView adapters. Three configurable roles (Admin, Customer, Staff) with separate dashboard activities.

**Tech Stack:** Java 11, Android SDK 36, Material Design, ConstraintLayout, RecyclerView, CardView, SQLite, ActivityResultContracts.GetContent for photo picker.

---

### Task 1: Project Scaffold — Gradle, Manifest, and Build Config

**Files:**
- Create: `settings.gradle.kts`
- Create: `build.gradle.kts` (root)
- Create: `app/build.gradle.kts`
- Create: `gradle/libs.versions.toml`
- Create: `gradle.properties`
- Create: `.gitignore`
- Create: `gradlew`, `gradlew.bat`, `gradle/wrapper/gradle-wrapper.properties`, `gradle/wrapper/gradle-wrapper.jar`

**Step 1: Create root settings.gradle.kts**

```kotlin
pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "cdfst"
include(":app")
```

**Step 2: Create root build.gradle.kts**

```kotlin
plugins {
    alias(libs.plugins.android.application) apply false
}
```

**Step 3: Create gradle/libs.versions.toml**

```toml
[versions]
agp = "9.0.1"
junit = "4.13.2"
junitVersion = "1.3.0"
espressoCore = "3.7.0"
appcompat = "1.7.1"
material = "1.13.0"
activity = "1.13.0"
constraintlayout = "2.2.1"
cardview = "1.0.0"
recyclerview = "1.4.0"

[libraries]
junit = { group = "junit", name = "junit", version.ref = "junit" }
ext-junit = { group = "androidx.test.ext", name = "junit", version.ref = "junitVersion" }
espresso-core = { group = "androidx.test.espresso", name = "espresso-core", version.ref = "espressoCore" }
appcompat = { group = "androidx.appcompat", name = "appcompat", version.ref = "appcompat" }
material = { group = "com.google.android.material", name = "material", version.ref = "material" }
activity = { group = "androidx.activity", name = "activity", version.ref = "activity" }
constraintlayout = { group = "androidx.constraintlayout", name = "constraintlayout", version.ref = "constraintlayout" }
cardview = { group = "androidx.cardview", name = "cardview", version.ref = "cardview" }
recyclerview = { group = "androidx.recyclerview", name = "recyclerview", version.ref = "recyclerview" }

[plugins]
android-application = { id = "com.android.application", version.ref = "agp" }
```

**Step 4: Create app/build.gradle.kts**

```kotlin
plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.codefest"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.codefest"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    implementation(libs.cardview)
    implementation(libs.recyclerview)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}
```

**Step 5: Create gradle.properties**

```properties
org.gradle.jvmargs=-Xmx2048m -Dfile.encoding=UTF-8
android.useAndroidX=true
android.nonTransitiveRClass=true
```

**Step 6: Create .gitignore**

```
*.iml
.gradle
/local.properties
/.idea/caches
/.idea/libraries
/.idea/modules.xml
/.idea/workspace.xml
/.idea/navEditor.xml
/.idea/assetWizardSettings.xml
.DS_Store
/build
/captures
.externalNativeBuild
.cxx
local.properties
```

**Step 7: Copy Gradle wrapper from LostAndFound project**

```bash
cp -r "C:/Users/alice/AndroidStudioProjects/LostAndFound/gradle/wrapper" "C:/Users/alice/AndroidStudioProjects/cdfst/gradle/wrapper"
cp "C:/Users/alice/AndroidStudioProjects/LostAndFound/gradlew" "C:/Users/alice/AndroidStudioProjects/cdfst/gradlew"
cp "C:/Users/alice/AndroidStudioProjects/LostAndFound/gradlew.bat" "C:/Users/alice/AndroidStudioProjects/cdfst/gradlew.bat"
```

**Step 8: Commit**

```bash
git init
git add -A
git commit -m "feat: project scaffold with Gradle build config"
```

---

### Task 2: Resource Files — Colors, Themes, Strings, Drawables

**Files:**
- Create: `app/src/main/res/values/colors.xml`
- Create: `app/src/main/res/values/strings.xml`
- Create: `app/src/main/res/values/themes.xml`
- Create: `app/src/main/res/drawable/` (backgrounds and icons)
- Create: `app/src/main/res/xml/data_extraction_rules.xml`
- Create: `app/src/main/res/xml/backup_rules.xml`

**Step 1: Create colors.xml** — neutral blue primary palette with card colors, text colors, status colors. Based on LostAndFound's color scheme.

**Step 2: Create strings.xml** — app_name = "cdfst"

**Step 3: Create themes.xml** — Material3 DayNight NoActionBar theme

**Step 4: Create drawable XMLs:**
- `bg_auth_gradient.xml` — blue gradient for login/register background
- `bg_auth_card.xml` — white rounded card for auth forms
- `bg_auth_button.xml` — gradient button with ripple
- `bg_logo_circle.xml` — circular logo container
- `bg_category_pill.xml` — pill-shaped tag background
- `bg_toast_success.xml`, `bg_toast_error.xml`, `bg_toast_info.xml`, `bg_toast_warning.xml` — toast icon backgrounds
- `bg_custom_toast.xml` — toast container background
- `bg_dashboard_header.xml` — gradient header for dashboards
- `bg_icon_circle_blue.xml`, `bg_icon_circle_green.xml`, `bg_icon_circle_red.xml`, `bg_icon_circle_orange.xml` — dashboard stat icon circles
- `ic_mail.xml`, `ic_lock.xml`, `ic_person.xml`, `ic_phone.xml` — Material icons as vector drawables

**Step 5: Create xml/data_extraction_rules.xml and xml/backup_rules.xml** — standard Android backup config

**Step 6: Commit**

```bash
git add -A
git commit -m "feat: add resource files — colors, themes, drawables"
```

---

### Task 3: Models — UserModel, UserStaticModel, ItemModel

**Files:**
- Create: `app/src/main/java/com/example/codefest/models/UserModel.java`
- Create: `app/src/main/java/com/example/codefest/models/UserStaticModel.java`
- Create: `app/src/main/java/com/example/codefest/models/ItemModel.java`

**Step 1: Create UserModel.java**

```java
package com.example.codefest.models;

public class UserModel {
    private int user_id;
    private String first_name;
    private String last_name;
    private String contact;
    private String email;
    private String password;
    private String role;
    private String status;
    private String image;

    public UserModel(int user_id, String first_name, String last_name, String contact,
                     String email, String password, String role, String status, String image) {
        this.user_id = user_id;
        this.first_name = first_name;
        this.last_name = last_name;
        this.contact = contact;
        this.email = email;
        this.password = password;
        this.role = role;
        this.status = status;
        this.image = image;
    }

    public int getUser_id() { return user_id; }
    public String getFirst_name() { return first_name; }
    public String getLast_name() { return last_name; }
    public String getContact() { return contact; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getRole() { return role; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getImage() { return image; }
}
```

**Step 2: Create UserStaticModel.java**

```java
package com.example.codefest.models;

public class UserStaticModel {
    private static int user_id;
    private static String first_name;
    private static String last_name;
    private static String contact;
    private static String email;
    private static String password;
    private static String role;
    private static String status;
    private static String image;

    public UserStaticModel(int user_id, String first_name, String last_name, String contact,
                           String email, String password, String role, String status, String image) {
        UserStaticModel.user_id = user_id;
        UserStaticModel.first_name = first_name;
        UserStaticModel.last_name = last_name;
        UserStaticModel.contact = contact;
        UserStaticModel.email = email;
        UserStaticModel.password = password;
        UserStaticModel.role = role;
        UserStaticModel.status = status;
        UserStaticModel.image = image;
    }

    public static int getUser_id() { return user_id; }
    public static String getFirst_name() { return first_name; }
    public static String getLast_name() { return last_name; }
    public static String getContact() { return contact; }
    public static String getEmail() { return email; }
    public static String getPassword() { return password; }
    public static String getRole() { return role; }
    public static String getStatus() { return status; }
    public static String getImage() { return image; }

    public static void clear() {
        user_id = 0;
        first_name = null;
        last_name = null;
        contact = null;
        email = null;
        password = null;
        role = null;
        status = null;
        image = null;
    }
}
```

**Step 3: Create ItemModel.java**

```java
package com.example.codefest.models;

public class ItemModel {
    private int item_id;
    private String name;
    private String description;
    private String image;
    private String status;
    private int created_by;
    private String date_created;

    public ItemModel(int item_id, String name, String description, String image,
                     String status, int created_by, String date_created) {
        this.item_id = item_id;
        this.name = name;
        this.description = description;
        this.image = image;
        this.status = status;
        this.created_by = created_by;
        this.date_created = date_created;
    }

    public int getItem_id() { return item_id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getImage() { return image; }
    public String getStatus() { return status; }
    public int getCreated_by() { return created_by; }
    public String getDate_created() { return date_created; }
}
```

**Step 4: Commit**

```bash
git add -A
git commit -m "feat: add models — UserModel, UserStaticModel, ItemModel"
```

---

### Task 4: Database — DBHelper with users_tbl and items_tbl

**Files:**
- Create: `app/src/main/java/com/example/codefest/db/DBHelper.java`

**Step 1: Create DBHelper.java**

Extends SQLiteOpenHelper. Database name: `codefest.db`, version 1.

Tables:
- `users_tbl` — user_id (PK AUTO), first_name, last_name, contact, email (UNIQUE), password, role, status, image
- `items_tbl` — item_id (PK AUTO), name, description, image, status, created_by (INT), date_created

Seeds default admin: admin@gmail.com / admin1234 / Admin / Active

Methods:
- `insertUser(first_name, last_name, contact, email, password, role, status, image)` → boolean
- `getUser(email, password)` → Cursor (for login)
- `checkEmailExists(email)` → boolean
- `getAllUsers()` → ArrayList<UserModel>
- `getAllUsersByRole(role)` → ArrayList<UserModel>
- `updateUserStatus(user_id, status)` → boolean
- `insertItem(name, description, image, status, created_by, date_created)` → boolean
- `getAllItems()` → ArrayList<ItemModel>
- `getItemsByUser(user_id)` → ArrayList<ItemModel>
- `updateItemStatus(item_id, status)` → boolean
- `deleteItem(item_id)` → boolean

**Step 2: Commit**

```bash
git add -A
git commit -m "feat: add DBHelper with users_tbl and items_tbl"
```

---

### Task 5: Utilities — CustomToast

**Files:**
- Create: `app/src/main/java/com/example/codefest/activities/general/CustomToast.java`
- Create: `app/src/main/res/layout/custom_toast.xml`

**Step 1: Create custom_toast.xml** — CardView with icon container + title + message TextViews

**Step 2: Create CustomToast.java** — static methods: `showSuccess(context, message)`, `showError(context, message)`, `showInfo(context, message)`, `showWarning(context, message)`. Each inflates custom_toast layout, sets appropriate background color and icon, shows Toast with custom view.

**Step 3: Commit**

```bash
git add -A
git commit -m "feat: add CustomToast utility"
```

---

### Task 6: Auth — LoginActivity

**Files:**
- Create: `app/src/main/java/com/example/codefest/auth/LoginActivity.java`
- Create: `app/src/main/res/layout/activity_login.xml`

**Step 1: Create activity_login.xml**

ConstraintLayout with:
- Top branding section (logo circle + app name + tagline)
- Bottom card section with:
  - TextInputLayout for email (with ic_mail icon)
  - TextInputLayout for password (with ic_lock icon, password toggle)
  - Sign In button
  - "Don't have an account? Register" link

Background: `bg_auth_gradient`

**Step 2: Create LoginActivity.java**

```java
package com.example.codefest.auth;

// Activity + View Binding
// - Validates email/password not empty
// - Queries DBHelper.getUser(email, password)
// - Checks user status == "Active"
// - Creates UserStaticModel from cursor
// - Routes based on role:
//   "Admin" → AdminDashboardActivity
//   "Customer" → CustomerDashboardActivity
//   "Staff" → StaffDashboardActivity
// - Shows CustomToast errors for invalid credentials / inactive account
// - btnRegister navigates to RegisterActivity
```

**Step 3: Commit**

```bash
git add -A
git commit -m "feat: add LoginActivity with role-based routing"
```

---

### Task 7: Auth — RegisterActivity with Photo Picker

**Files:**
- Create: `app/src/main/java/com/example/codefest/auth/RegisterActivity.java`
- Create: `app/src/main/res/layout/activity_register.xml`

**Step 1: Create activity_register.xml**

ScrollView > ConstraintLayout with:
- Top branding section (smaller)
- Card section with:
  - Profile image (ImageButton, circular) — clickable to pick image
  - TextInputLayout: first_name, last_name, contact, email, password, confirm_password
  - Register button
  - "Already have an account? Login" link

**Step 2: Create RegisterActivity.java**

```java
package com.example.codefest.auth;

// Activity + View Binding
// - ActivityResultLauncher<String> imagePickerLauncher using GetContent()
//   On result: stores URI string, sets ImageButton image, takes persistable permission
// - ibProfileImage click → imagePickerLauncher.launch("image/*")
// - Validates all fields not empty + password match
// - Checks email doesn't already exist via DBHelper.checkEmailExists()
// - Inserts user with role="Customer", status="Pending"
// - Shows success toast, navigates to LoginActivity
// - btnLogin navigates to LoginActivity
```

**Step 3: Commit**

```bash
git add -A
git commit -m "feat: add RegisterActivity with photo picker"
```

---

### Task 8: Screens — SplashScreenActivity and OnboardingActivity

**Files:**
- Create: `app/src/main/java/com/example/codefest/activities/general/SplashScreenActivity.java`
- Create: `app/src/main/res/layout/activity_splash_screen.xml`
- Create: `app/src/main/java/com/example/codefest/activities/general/OnboardingActivity.java`
- Create: `app/src/main/res/layout/activity_onboarding.xml`

**Step 1: Create activity_splash_screen.xml** — centered logo + app name + circular progress indicator

**Step 2: Create SplashScreenActivity.java**

```java
// - 2 second Handler delay
// - Checks SharedPreferences "onboarding_done"
// - If true → LoginActivity
// - If false → OnboardingActivity
// - finish() after navigation
```

**Step 3: Create activity_onboarding.xml** — welcome illustration area + title + subtitle + "Get Started" button + "Login" link

**Step 4: Create OnboardingActivity.java**

```java
// - btnGetStarted: sets SharedPreferences "onboarding_done" = true, navigates to RegisterActivity
// - btnLogin: navigates to LoginActivity
```

**Step 5: Commit**

```bash
git add -A
git commit -m "feat: add SplashScreen and Onboarding activities"
```

---

### Task 9: Dashboards — Admin, Customer, Staff

**Files:**
- Create: `app/src/main/java/com/example/codefest/activities/admin/AdminDashboardActivity.java`
- Create: `app/src/main/res/layout/activity_admin_dashboard.xml`
- Create: `app/src/main/java/com/example/codefest/activities/customer/CustomerDashboardActivity.java`
- Create: `app/src/main/res/layout/activity_customer_dashboard.xml`
- Create: `app/src/main/java/com/example/codefest/activities/staff/StaffDashboardActivity.java`
- Create: `app/src/main/res/layout/activity_staff_dashboard.xml`

**Step 1: Create activity_admin_dashboard.xml**

LinearLayout (vertical) with:
- Header section: gradient background, welcome message (tvWelcome), role label
- Grid of 4 placeholder CardView buttons (2 columns): "Manage Users", "Manage Items", "Placeholder 3", "Placeholder 4"
- Logout button at bottom

**Step 2: Create AdminDashboardActivity.java**

```java
// - Sets tvWelcome text: "Welcome, " + UserStaticModel.getFirst_name()
// - Placeholder button clicks show CustomToast.showInfo("Coming soon")
// - Logout: UserStaticModel.clear(), navigate to LoginActivity with FLAG_ACTIVITY_CLEAR_TASK | FLAG_ACTIVITY_NEW_TASK
```

**Step 3: Create activity_customer_dashboard.xml** — same layout pattern as admin, different placeholder labels: "Browse Items", "My Profile", "Placeholder 3", "Placeholder 4"

**Step 4: Create CustomerDashboardActivity.java** — same pattern as admin

**Step 5: Create activity_staff_dashboard.xml** — same layout pattern, labels: "Manage Items", "Reports", "Placeholder 3", "Placeholder 4"

**Step 6: Create StaffDashboardActivity.java** — same pattern as admin

**Step 7: Commit**

```bash
git add -A
git commit -m "feat: add Admin, Customer, Staff dashboard activities"
```

---

### Task 10: Adapters — UserAdapter and ItemAdapter

**Files:**
- Create: `app/src/main/java/com/example/codefest/adapters/UserAdapter.java`
- Create: `app/src/main/res/layout/rv_user_layout.xml`
- Create: `app/src/main/java/com/example/codefest/adapters/ItemAdapter.java`
- Create: `app/src/main/res/layout/rv_item_layout.xml`

**Step 1: Create rv_user_layout.xml**

CardView with horizontal LinearLayout:
- CircleImageView (or ImageView with rounded clip) for profile image
- Vertical LinearLayout: tvName, tvEmail, tvRole (pill background), tvStatus

**Step 2: Create UserAdapter.java**

```java
package com.example.codefest.adapters;

// RecyclerView.Adapter<UserAdapter.ViewHolder>
// - Constructor takes ArrayList<UserModel>
// - ViewHolder binds: name (first + last), email, role, status, image
// - Image handling: try Uri.parse(model.getImage()), fallback to default drawable
// - CardView click listener via interface or direct intent (left as placeholder)
```

**Step 3: Create rv_item_layout.xml**

CardView with horizontal LinearLayout:
- ImageView for item image (rounded corners)
- Vertical LinearLayout: tvItemName, tvDescription (maxLines=2), tvStatus, tvDate

**Step 4: Create ItemAdapter.java**

```java
package com.example.codefest.adapters;

// RecyclerView.Adapter<ItemAdapter.ViewHolder>
// - Constructor takes ArrayList<ItemModel>
// - ViewHolder binds: name, description, status, date_created, image
// - Image handling: try Uri.parse, fallback to default
// - CardView click listener placeholder
```

**Step 5: Commit**

```bash
git add -A
git commit -m "feat: add UserAdapter and ItemAdapter with layouts"
```

---

### Task 11: AndroidManifest and Final Wiring

**Files:**
- Create: `app/src/main/AndroidManifest.xml`

**Step 1: Create AndroidManifest.xml**

```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools">

    <application
        android:allowBackup="true"
        android:dataExtractionRules="@xml/data_extraction_rules"
        android:fullBackupContent="@xml/backup_rules"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:supportsRtl="true"
        android:theme="@style/Theme.Cdfst">

        <activity android:name=".activities.staff.StaffDashboardActivity" android:exported="false" />
        <activity android:name=".activities.customer.CustomerDashboardActivity" android:exported="false" />
        <activity android:name=".activities.admin.AdminDashboardActivity" android:exported="false" />
        <activity android:name=".activities.general.OnboardingActivity" android:exported="false" />
        <activity android:name=".auth.RegisterActivity" android:exported="false" />
        <activity android:name=".auth.LoginActivity" android:exported="false" />
        <activity
            android:name=".activities.general.SplashScreenActivity"
            android:exported="true">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
    </application>

</manifest>
```

**Step 2: Verify all activity class names match manifest entries**

**Step 3: Commit**

```bash
git add -A
git commit -m "feat: add AndroidManifest with all activities registered"
```

---

### Task 12: README and GitHub Template Setup

**Files:**
- Create: `README.md`

**Step 1: Create README.md** with:
- Project name and description
- What's included (features list)
- Folder structure diagram
- How to use (click "Use this template", clone, rename package)
- Default credentials (admin@gmail.com / admin1234)
- Roles explanation

**Step 2: Final commit**

```bash
git add -A
git commit -m "feat: add README for GitHub template"
```

**Step 3: Push to GitHub and enable "Template repository" in repo settings**

```bash
git remote add origin https://github.com/<username>/cdfst.git
git branch -M main
git push -u origin main
```

Then go to GitHub repo → Settings → check "Template repository"
