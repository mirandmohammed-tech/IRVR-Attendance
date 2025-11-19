# 📦 Export & Setup Guide - IRVR Attendance System

## ✅ What You're Exporting

A complete **Java JavaFX desktop application** with:
- ✅ **JDK 11 compatible** Maven project
- ✅ **HTML-based UI** (easy to understand!)
- ✅ **Auto-refreshing IRVR codes** (5-minute expiry)
- ✅ **MySQL database integration** (XAMPP)
- ✅ **QR code generation** with ZXing
- ✅ **14 Java source files** + 4 HTML UI pages
- ✅ **Complete documentation** (6 guides)

---

## 🚀 Quick Export & Setup (3 Steps)

### Step 1: Download This Folder 📥

**Option A: Download from Replit (Easiest)**
1. Right-click the **`java-attendance-app`** folder
2. Click **"Download"** or **"Download as ZIP"**
3. Extract the ZIP file to your computer

**Option B: Clone with Git**
```bash
git clone <your-replit-url>
cd java-attendance-app
```

**What's Inside:**
```
java-attendance-app/
├── 📄 pom.xml                    # Maven configuration (JDK 11)
├── 📚 README.md                  # Full documentation
├── 🚀 QUICK_START_JDK11.md       # Fastest setup guide
├── 🔧 JDK_11_COMPATIBILITY.md    # JDK 11 specifics
├── 💡 HTML_UI_GUIDE.md           # HTML UI explanation
├── 📋 SETUP_GUIDE.txt            # Step-by-step setup
├── 📦 PROJECT_SUMMARY.md         # Project overview
├── 🗄️ database/schema.sql       # MySQL database setup
└── src/main/
    ├── java/ (14 files)          # Java source code
    │   ├── Main.java
    │   ├── model/
    │   ├── dao/
    │   ├── service/
    │   ├── view/
    │   ├── database/
    │   └── util/
    └── resources/
        ├── database.properties   # MySQL config
        └── html/ (4 files)       # HTML UI pages
```

---

### Step 2: Install Prerequisites 🔧

#### A) Install JDK 11
Choose one:

**Oracle JDK 11** (Official)
- Download: https://www.oracle.com/java/technologies/javase/jdk11-archive-downloads.html
- Select your OS → Install

**OpenJDK 11** (Free, Open Source)
- Download: https://adoptium.net/temurin/releases/?version=11
- Select your OS → Install

**Verify Installation:**
```bash
java -version
# Should show: java version "11.0.x"
```

#### B) Install IntelliJ IDEA
- Download: https://www.jetbrains.com/idea/download/
- Choose: Community Edition (Free) or Ultimate Edition
- Install and launch

#### C) Install XAMPP (for MySQL)
- Download: https://www.apachefriends.org/
- Install and launch XAMPP Control Panel
- Click **Start** next to **MySQL**

---

### Step 3: Setup & Run 🎯

#### A) Setup Database
1. Open browser: http://localhost/phpmyadmin
2. Click **SQL** tab
3. Open file: `java-attendance-app/database/schema.sql`
4. Copy entire contents
5. Paste into SQL tab
6. Click **Go** button

✅ Database created with demo accounts!

#### B) Open Project in IntelliJ
1. Launch IntelliJ IDEA
2. **File → Open**
3. Navigate to extracted `java-attendance-app` folder
4. Click **OK**
5. Wait for Maven to download dependencies (progress bar at bottom)

#### C) Configure JDK in IntelliJ
1. **File → Project Structure** (Ctrl+Alt+Shift+S)
2. **Project Settings → Project**
3. **SDK**: Select JDK 11 (or click **Add SDK → Download JDK → Version 11**)
4. **Language Level**: "11 - Local variable syntax..."
5. Click **OK**

#### D) Run the Application
1. Navigate to: `src/main/java/com/irvr/attendance/Main.java`
2. Right-click on the file
3. Select **Run 'Main.main()'**

🎉 **Application launches!**

---

## 🧪 Test with Demo Accounts

The database comes pre-loaded with test accounts:

| Username  | Password | Role     |
|-----------|----------|----------|
| lecturer1 | pass123  | Lecturer |
| student1  | pass123  | Student  |
| student2  | pass123  | Student  |

### For Lecturers:
1. Login with lecturer1 / pass123
2. Enter course name (e.g., "Computer Science 101")
3. Click **Start New Session**
4. QR code appears and auto-refreshes every 5 minutes!
5. Students scan to mark attendance

### For Students:
1. Login with student1 / pass123
2. Click **View My Attendance** to see records
3. To mark attendance: Scan lecturer's QR code
4. Enter student ID and submit

---

## 💡 HTML-Based UI (Easy to Customize!)

Instead of complex FXML, this app uses simple HTML/CSS/JavaScript!

### Example: Change Login Button Color

1. Open: `src/main/resources/html/login.html`
2. Find the CSS section:
```css
button {
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    color: white;
}
```
3. Change to red:
```css
button {
    background: linear-gradient(135deg, #ff6b6b 0%, #ee5a6f 100%);
    color: white;
}
```
4. Save and run → Button is now red! 🔴

**See HTML_UI_GUIDE.md for complete customization guide!**

---

## 🛠️ Maven Commands

Open **Terminal** in IntelliJ (bottom panel):

### Run Application:
```bash
mvn clean javafx:run
```

### Build JAR File:
```bash
mvn clean package
```
Output: `target/attendance-system-1.0.0.jar`

### Reload Dependencies:
```bash
mvn clean install
```

### Clean Build Files:
```bash
mvn clean
```

---

## ❓ Troubleshooting

### ❌ "Release version 11 not supported"
**Fix:** Update compiler settings
1. **File → Settings → Build, Execution, Deployment → Compiler → Java Compiler**
2. Set **Project bytecode version** to **11**
3. Click **OK** and rebuild

### ❌ "JavaFX runtime components are missing"
**Fix:** Run with Maven
```bash
mvn clean javafx:run
```

### ❌ "package javafx.application does not exist"
**Fix:** Reload Maven dependencies
1. Right-click `pom.xml`
2. **Maven → Reload Project**
3. **File → Invalidate Caches → Invalidate and Restart**

### ❌ "Cannot connect to database"
**Fix:** Check XAMPP MySQL
1. Open XAMPP Control Panel
2. Make sure **MySQL** shows "Running"
3. If not, click **Start** next to MySQL

### ❌ "Communications link failure"
**Fix:** Update database config
1. Open: `src/main/resources/database.properties`
2. Verify:
```properties
db.url=jdbc:mysql://localhost:3306/attendance_db
db.username=root
db.password=
```
3. If XAMPP MySQL uses different port/password, update accordingly

### ❌ Dependencies not downloading
**Fix:** Check internet connection, then:
1. Right-click `pom.xml` → **Maven → Reload Project**
2. Or run: `mvn clean install -U`

---

## 📚 Documentation Overview

| File | What's Inside |
|------|---------------|
| **QUICK_START_JDK11.md** | Fastest way to get started (this guide!) |
| **README.md** | Complete documentation + features |
| **SETUP_GUIDE.txt** | Detailed step-by-step instructions |
| **JDK_11_COMPATIBILITY.md** | JDK 11 specific information |
| **HTML_UI_GUIDE.md** | How the HTML UI works + customization |
| **PROJECT_SUMMARY.md** | Project overview and architecture |

---

## 🎓 Learning Resources

### Students Learn:
- ✅ Java desktop development with JavaFX
- ✅ MySQL database integration with JDBC
- ✅ HTML/CSS/JavaScript in desktop apps
- ✅ Maven project structure
- ✅ JavaFX WebView bridge pattern
- ✅ QR code generation
- ✅ Time-sensitive validation systems

### Project Features to Explore:
- **Auto-refreshing codes** - See `SessionService.java`
- **JavaScript bridge** - See `LoginView.java` + `login.html`
- **Database operations** - See `dao/` package
- **QR generation** - See `QRCodeGenerator.java`

---

## 🔧 System Requirements

- **Java**: JDK 11 or higher
- **IDE**: IntelliJ IDEA (recommended) or Eclipse
- **Database**: XAMPP with MySQL
- **OS**: Windows 10+, macOS 10.10+, or Linux
- **RAM**: 4GB minimum, 8GB recommended
- **Disk**: 500MB for dependencies + IDE

---

## 🚀 Next Steps After Export

### 1. Basic Setup (Today):
- ✅ Download and extract folder
- ✅ Install JDK 11, IntelliJ, XAMPP
- ✅ Setup database with `schema.sql`
- ✅ Open project and run
- ✅ Test with demo accounts

### 2. Customize (This Week):
- 🎨 Edit HTML files to change UI
- 🎨 Modify CSS for branding
- 📝 Add new features or fields
- 🧪 Create your own test accounts

### 3. Enhance (Advanced):
- 🔐 Add password hashing (bcrypt)
- 📊 Create attendance reports
- 📧 Email notifications
- 📱 Export attendance to CSV/PDF
- 🌍 Add geolocation verification

---

## ✅ Pre-Export Checklist

Before you download, verify:

- ✅ `pom.xml` has JDK 11 settings
- ✅ `database/schema.sql` exists
- ✅ All 4 HTML files in `src/main/resources/html/`
- ✅ All 14 Java source files present
- ✅ `database.properties` configured for localhost
- ✅ Documentation files included

**Everything is ready!** 🎉

---

## 📞 Support

If you encounter issues:

1. **Check documentation**:
   - README.md (troubleshooting section)
   - SETUP_GUIDE.txt (step-by-step)
   - JDK_11_COMPATIBILITY.md (JDK issues)

2. **Verify setup**:
   - JDK 11 installed: `java -version`
   - XAMPP MySQL running
   - Database created in phpMyAdmin

3. **Common fixes**:
   - Reload Maven project
   - Invalidate IntelliJ caches
   - Rebuild project
   - Restart IntelliJ

---

## 🎯 Summary

**You're exporting:** A complete JDK 11 JavaFX desktop application with HTML-based UI

**You'll need:** JDK 11 + IntelliJ IDEA + XAMPP MySQL

**Time to setup:** 15-30 minutes

**Result:** Fully functional IRVR attendance tracking system!

---

**Ready to export? Download the `java-attendance-app` folder and follow Step 2 above!** 🚀

Good luck with your project! 🎓
