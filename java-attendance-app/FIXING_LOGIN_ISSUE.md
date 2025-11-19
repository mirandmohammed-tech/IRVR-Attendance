# 🔧 Fixing: Login Button Not Working

## Problem
The login interface loads, but clicking "Login" doesn't open the next screen.

---

## ✅ Solution Steps

### Step 1: Check if XAMPP MySQL is Running

The most common cause is **MySQL not running**.

1. **Open XAMPP Control Panel**
2. **Check MySQL status**:
   - If it shows **"Running"** in green ✅ → Good!
   - If it shows **"Stopped"** ❌ → Click **"Start"** button

3. **Verify MySQL is working**:
   - Open browser: http://localhost/phpmyadmin
   - You should see phpMyAdmin interface
   - If you see "Cannot connect to MySQL" → MySQL isn't running

---

### Step 2: Verify Database Exists

1. **Open phpMyAdmin**: http://localhost/phpmyadmin

2. **Check for `attendance_db`**:
   - Look in the left sidebar for a database named **`attendance_db`**
   - If you see it ✅ → Skip to Step 3
   - If you DON'T see it ❌ → Continue below

3. **Create the database**:
   - Click **SQL** tab at the top
   - Open file: `java-attendance-app/database/schema.sql`
   - Copy **entire contents**
   - Paste into SQL tab
   - Click **Go** button
   - You should see: "Database created successfully"

4. **Verify demo accounts exist**:
   - Click **`attendance_db`** in left sidebar
   - Click **`users`** table
   - Click **Browse** tab
   - You should see 3 users:
     - lecturer1
     - student1
     - student2
   - If you see them ✅ → Great!
   - If table is empty ❌ → Re-run schema.sql

---

### Step 3: Run App and Check Console Output

I've added detailed logging to help debug the issue.

1. **Run the application in IntelliJ:**
   ```bash
   mvn clean javafx:run
   ```

2. **Watch the console/terminal** - You should see:
   ```
   ✅ Connected to MySQL database successfully!
   ```

   **If you see this instead:**
   ```
   ❌ Database connection failed: Communications link failure
   ```
   → MySQL isn't running! Go back to Step 1

3. **Try logging in** with demo account:
   - Username: `lecturer1`
   - Password: `pass123`

4. **Check console output** - You should see:
   ```
   === LOGIN ATTEMPT ===
   Username: lecturer1
   Attempting authentication...
   ✅ Authentication successful!
   User role: lecturer
   Opening dashboard for role: lecturer
   Loading Lecturer View...
   ✅ Lecturer View loaded successfully!
   ```

---

## 🔍 Diagnosing the Issue

### Case 1: "Database connection failed"
**Problem:** XAMPP MySQL isn't running

**Fix:**
1. Open XAMPP Control Panel
2. Click **Start** next to MySQL
3. Restart the app

---

### Case 2: "Authentication failed - Invalid credentials"
**Problem:** User doesn't exist in database OR database is empty

**Fix:**
1. Open phpMyAdmin
2. Check if `attendance_db` database exists
3. Check if `users` table has demo accounts
4. If empty, re-run `database/schema.sql`

---

### Case 3: No console output at all
**Problem:** JavaScript bridge not working

**Fix:**
1. Make sure you're running the UPDATED code (with new logging)
2. Rebuild the project:
   ```bash
   mvn clean install
   mvn javafx:run
   ```

---

### Case 4: "Error loading dashboard"
**Problem:** LecturerView or StudentView has an error

**Fix:**
1. Check console for full error message
2. Make sure all HTML files exist:
   - `src/main/resources/html/lecturer.html`
   - `src/main/resources/html/student.html`

---

## 🧪 Test with Console Logging

Run this test:

1. **Start app**:
   ```bash
   mvn clean javafx:run
   ```

2. **Expected console output on startup**:
   ```
   ✅ Connected to MySQL database successfully!
   ```

3. **Click Login** with:
   - Username: lecturer1
   - Password: pass123

4. **Expected console output**:
   ```
   === LOGIN ATTEMPT ===
   Username: lecturer1
   Attempting authentication...
   ✅ Authentication successful!
   User role: lecturer
   Opening dashboard for role: lecturer
   Loading Lecturer View...
   ✅ Lecturer View loaded successfully!
   ```

5. **Lecturer dashboard should appear!**

---

## 📋 Quick Checklist

Before running the app, verify:

- [ ] XAMPP is installed
- [ ] XAMPP Control Panel shows MySQL as "Running" (green)
- [ ] phpMyAdmin is accessible at http://localhost/phpmyadmin
- [ ] Database `attendance_db` exists
- [ ] Table `users` has 3 demo accounts
- [ ] App shows "✅ Connected to MySQL" on startup
- [ ] Console shows login attempt messages when clicking Login

---

## 🔧 Quick Fix Commands

**Restart XAMPP MySQL:**
- Windows: Open XAMPP Control Panel → Click "Stop" → Click "Start"
- Mac/Linux: Run `sudo /Applications/XAMPP/xamppfiles/xampp restart`

**Rebuild and run app:**
```bash
cd java-attendance-app
mvn clean install
mvn javafx:run
```

**Re-create database:**
1. Open phpMyAdmin
2. Drop old database: `DROP DATABASE IF EXISTS attendance_db;`
3. Run entire `schema.sql` file

---

## ✅ Expected Behavior

**When login works correctly:**

1. Type username: `lecturer1`, password: `pass123`
2. Click **Login** button
3. Console shows login messages
4. Status message: "Login successful!" (green)
5. **Window transitions to Lecturer Dashboard**
6. Lecturer dashboard shows:
   - Welcome message
   - "Start New Session" button
   - Attendance records section

**For students (student1/student2):**
- Student dashboard appears instead
- Shows attendance history
- Has "Mark Attendance" option

---

## 🆘 Still Not Working?

**Copy console output and check:**

1. Run the app
2. Try logging in
3. Copy **entire console output**
4. Look for lines starting with ❌
5. These show the exact error

**Common errors and fixes:**

```
❌ Unable to find database.properties
```
→ File missing. Check: `src/main/resources/database.properties`

```
❌ Communications link failure
```
→ MySQL not running. Start XAMPP MySQL.

```
❌ Access denied for user 'root'
```
→ Wrong MySQL password. Edit `database.properties`, change `db.password=`

```
Table 'attendance_db.users' doesn't exist
```
→ Database not set up. Run `schema.sql` in phpMyAdmin.

---

## 📝 Summary

**Most likely cause:** MySQL not running or database not created

**Quick fix:**
1. Start XAMPP MySQL
2. Run `schema.sql` in phpMyAdmin
3. Restart app with `mvn javafx:run`
4. Watch console for connection success
5. Try logging in - console will show what's happening!

---

**With the new logging, you'll see exactly what's happening!** Check the console output and it will tell you the issue.

Good luck! 🚀
