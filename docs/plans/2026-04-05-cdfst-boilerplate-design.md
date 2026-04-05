# cdfst — Android Boilerplate Template Design

**Date:** 2026-04-05
**Package:** `com.example.codefest`
**Repo:** `cdfst` (GitHub Template Repository)
**Architecture:** Activity + View Binding, Java, SQLite

## Overview

A reusable Android project template hosted on GitHub as a template repository. Developers click "Use this template" to scaffold a new project, then rename the package via Android Studio's Refactor > Rename.

## What's Included

### Auth
- **LoginActivity** — email/password fields, validates against DBHelper.getUser(), role-based routing (Admin → AdminDashboard, Customer → CustomerDashboard, Staff → StaffDashboard), stores session in UserStaticModel
- **RegisterActivity** — first_name, last_name, contact, email, password, confirm_password, profile image picker using `ActivityResultContracts.GetContent()` with `image/*` filter, validates all fields + password match, inserts user with role "Customer" and status "Pending"

### Screens
- **SplashScreenActivity** — 2-second delay, checks SharedPreferences `onboarding_done` flag, routes to OnboardingActivity or LoginActivity
- **OnboardingActivity** — "Get Started" button (→ RegisterActivity, sets onboarding_done=true) + "Login" button (→ LoginActivity)

### Dashboards (button grid layout)
- **AdminDashboardActivity** — placeholder buttons + logout
- **CustomerDashboardActivity** — placeholder buttons + logout
- **StaffDashboardActivity** — placeholder buttons + logout

All dashboards display welcome message with UserStaticModel.getFirst_name() and have a logout button that calls UserStaticModel.clear() and navigates to LoginActivity.

### Database (DBHelper)
SQLiteOpenHelper with two tables:

**users_tbl:**
| Column | Type | Notes |
|--------|------|-------|
| user_id | INTEGER | PRIMARY KEY AUTOINCREMENT |
| first_name | TEXT | |
| last_name | TEXT | |
| contact | TEXT | |
| email | TEXT | UNIQUE |
| password | TEXT | |
| role | TEXT | Admin, Customer, Staff |
| status | TEXT | Active, Pending, Inactive |
| image | TEXT | URI string |

**items_tbl (sample):**
| Column | Type | Notes |
|--------|------|-------|
| item_id | INTEGER | PRIMARY KEY AUTOINCREMENT |
| name | TEXT | |
| description | TEXT | |
| image | TEXT | URI string |
| status | TEXT | |
| created_by | INTEGER | FK to user_id |
| date_created | TEXT | |

**Default admin seed:** admin@gmail.com / admin1234 / role=Admin / status=Active

**DBHelper methods:**
- insertUser(), getUser(email, password), checkEmailExists(), getAllUsers(), getAllUsersByRole(), updateUserStatus()
- insertItem(), getAllItems(), getItemsByUser(), updateItemStatus(), deleteItem()

### Models
- **UserModel** — POJO with all user fields, getters, status setter
- **UserStaticModel** — static fields for session, constructor populates statics, static getters, clear() method
- **ItemModel** — sample POJO with all item fields, getters

### Adapters
- **UserAdapter** — RecyclerView adapter for UserModel list, ViewHolder with name/email/role/status/image, CardView item layout
- **ItemAdapter** — RecyclerView adapter for ItemModel list, sample reference implementation

### Utilities
- **CustomToast** — static methods for success/error/info toast with icons

### Folder Structure
```
com.example.codefest/
├── auth/
│   ├── LoginActivity.java
│   └── RegisterActivity.java
├── activities/
│   ├── admin/
│   │   └── AdminDashboardActivity.java
│   ├── customer/
│   │   └── CustomerDashboardActivity.java
│   ├── staff/
│   │   └── StaffDashboardActivity.java
│   └── general/
│       ├── SplashScreenActivity.java
│       └── OnboardingActivity.java
├── adapters/
│   ├── UserAdapter.java
│   └── ItemAdapter.java
├── db/
│   └── DBHelper.java
└── models/
    ├── UserModel.java
    ├── UserStaticModel.java
    └── ItemModel.java
```

### Build Config
- compileSdk: 36
- minSdk: 24
- targetSdk: 36
- Java: VERSION_11
- viewBinding: true
- Dependencies: appcompat, material, activity, constraintlayout, recyclerview, cardview

### XML Layouts Needed
- activity_splash_screen.xml
- activity_onboarding.xml
- activity_login.xml
- activity_register.xml
- activity_admin_dashboard.xml
- activity_customer_dashboard.xml
- activity_staff_dashboard.xml
- rv_user_layout.xml (RecyclerView item)
- rv_item_layout.xml (RecyclerView item)
- custom_toast.xml
