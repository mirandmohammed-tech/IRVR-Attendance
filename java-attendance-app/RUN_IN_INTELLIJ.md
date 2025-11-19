# 🚀 Running from IntelliJ (Without Maven Command)

## Problem
- ✅ Works: `mvn clean javafx:run`
- ❌ Doesn't work: Right-click `Main.java` → Run

## Solution: Configure IntelliJ Run Settings

### Method 1: Add VM Options to Run Configuration (Easiest)

1. **Open Main.java** in IntelliJ

2. **Right-click Main.java** → **Run 'Main.main()'** (it will fail)

3. **Edit the Run Configuration:**
   - Click **Run** menu → **Edit Configurations...**
   - You should see a configuration named **"Main"**

4. **Add VM options:**
   - Click **Modify options** → Check **Add VM options**
   - In the **VM options** field, paste this:
   ```
   --module-path "C:\Users\YourUsername\.m2\repository\org\openjfx\javafx-controls\11.0.2;C:\Users\YourUsername\.m2\repository\org\openjfx\javafx-web\11.0.2;C:\Users\YourUsername\.m2\repository\org\openjfx\javafx-fxml\11.0.2;C:\Users\YourUsername\.m2\repository\org\openjfx\javafx-swing\11.0.2" --add-modules javafx.controls,javafx.web,javafx.fxml,javafx.swing
   ```
   
   **Note:** Replace `YourUsername` with your actual Windows username.

5. **Click OK** and **Run** again

---

### Method 2: Just Use Maven (Recommended)

Honestly, **using Maven is easier and more reliable** for JavaFX apps:

**Create a Windows batch file** for quick access:

1. **Create file:** `run.bat` in `java-attendance-app/` folder

2. **Add this content:**
   ```batch
   @echo off
   echo Starting IRVR Attendance System...
   mvn clean javafx:run
   ```

3. **Double-click run.bat** anytime to launch the app!

---

### Method 3: IntelliJ Maven Tool Window

Even easier - use IntelliJ's Maven panel:

1. **Open Maven panel:** View → Tool Windows → Maven
2. **Expand:** attendance-system → Plugins → javafx
3. **Double-click:** javafx:run
4. **App launches!**

You can also create a **keyboard shortcut** for this!

---

## 🎯 Recommended Approach

**Use Maven command:** `mvn clean javafx:run`

**Why?**
- ✅ Always works
- ✅ No complex VM options needed
- ✅ Portable across different computers
- ✅ Automatically handles JavaFX module path
- ✅ Official way to run JavaFX applications

---

## 🔍 Understanding the Issue

**Why Main.java doesn't run directly:**

JavaFX 11+ uses Java modules. When you run `Main.java` directly, IntelliJ doesn't know where the JavaFX modules are.

**Maven plugin solution:**
The `javafx-maven-plugin` automatically:
- Finds JavaFX JARs
- Sets up module path
- Adds required modules
- Runs your application

**That's why Maven works perfectly!**

---

## ✅ Quick Reference

### To run the app:

**Option 1: Command line** (Recommended)
```bash
cd java-attendance-app
mvn clean javafx:run
```

**Option 2: IntelliJ Maven panel**
- Maven → attendance-system → Plugins → javafx → javafx:run (double-click)

**Option 3: Batch file**
- Double-click `run.bat` (if you created it)

---

## 📝 Summary

- **Maven works** because it handles JavaFX modules automatically ✅
- **Main.java fails** because it needs VM options configured ❌
- **Best solution:** Just use `mvn javafx:run` - it's the standard way! ✅

---

**Bottom line:** Using Maven is the recommended way to run JavaFX applications. Don't worry about running Main.java directly - `mvn javafx:run` is actually better! 🚀
