# cdfst — Android Boilerplate Template

A ready-to-use Android project template with authentication, role-based dashboards, SQLite database, photo picker, and common utilities. Built with Activity + View Binding pattern.

## Features

- **Authentication** — Login & Register with email/password validation
- **Photo Picker** — Profile image selection using ActivityResultContracts.GetContent
- **Role-Based Dashboards** — Admin, Customer, and Staff dashboards with button grid layout
- **SQLite Database** — DBHelper with users and items tables, full CRUD operations
- **Session Management** — UserStaticModel for static session storage
- **Custom Toast** — Success, Error, Info, Warning toast notifications
- **Splash Screen** — 2-second splash with onboarding flow
- **Onboarding** — First-launch onboarding with "Get Started" and "Login" options
- **RecyclerView Adapters** — UserAdapter and ItemAdapter with CardView layouts
- **View Binding** — All activities use View Binding pattern
- **Material Design** — Material 3 theme with consistent color palette

## Default Credentials

- **Email:** admin@gmail.com
- **Password:** admin1234
- **Role:** Admin

## Roles

| Role | Dashboard | Default Status |
|------|-----------|----------------|
| Admin | AdminDashboardActivity | Active |
| Customer | CustomerDashboardActivity | Pending (requires admin approval) |
| Staff | StaffDashboardActivity | Pending (requires admin approval) |

## Project Structure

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
│       ├── OnboardingActivity.java
│       └── CustomToast.java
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

## How to Use

1. Click **"Use this template"** on GitHub to create a new repository
2. Clone your new repository
3. Open in Android Studio
4. Rename the package: **Refactor > Rename** on `com.example.codefest`
5. Update `applicationId` in `app/build.gradle.kts`
6. Update `namespace` in `app/build.gradle.kts`
7. Update theme name in `themes.xml` and `AndroidManifest.xml`
8. Start building your app!

## Build Configuration

- **compileSdk:** 36
- **minSdk:** 24
- **targetSdk:** 36
- **Java:** 11
- **View Binding:** Enabled

## Database Schema

### users_tbl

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

### items_tbl (Sample)

| Column | Type | Notes |
|--------|------|-------|
| item_id | INTEGER | PRIMARY KEY AUTOINCREMENT |
| name | TEXT | |
| description | TEXT | |
| image | TEXT | URI string |
| status | TEXT | |
| created_by | INTEGER | FK to user_id |
| date_created | TEXT | |
