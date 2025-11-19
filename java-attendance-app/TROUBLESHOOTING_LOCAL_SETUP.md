# 🔧 Troubleshooting: "package javafx.application does not exist"

## Problem

When trying to run `Main.java` in IntelliJ, you get:
```
java: package javafx.application does not exist
```

## Root Cause

IntelliJ hasn't downloaded the JavaFX Maven dependencies yet, or the project isn't recognized as a Maven project.

---

## ✅ Solution (Choose Method 1 First)

### Method 1: Reload Maven Project (Easiest)

1. **Open the Maven panel in IntelliJ:**
   - Click **View → Tool Windows → Maven** (or press `Ctrl+Shift+A` and type "Maven")

2. **Reload the project:**
   - In the Maven panel, click the **🔄 Reload All Maven Projects** button (circular arrow icon at top-left)
   - OR right-click on `pom.xml` → **Maven → Reload Project**

3. **Wait for dependencies to download:**
   - Watch the progress bar at the bottom of IntelliJ
   - This may take 2-5 minutes depending on your internet speed

4. **Verify JavaFX dependencies:**
   - In the Maven panel, expand: `attendance-system → Dependencies`
   - You should see:
     - `javafx-controls-11.0.2.jar`
     - `javafx-web-11.0.2.jar`
     - `javafx-fxml-11.0.2.jar`
     - `javafx-swing-11.0.2.jar`

5. **Try running again:**
   - Navigate to `src/main/java/com/irvr/attendance/Main.java`
   - Right-click → **Run 'Main.main()'**

---

### Method 2: Use Maven Command (If Method 1 Doesn't Work)

1. **Open Terminal in IntelliJ:**
   - Click **View → Tool Windows → Terminal** (or press `Alt+F12`)

2. **Navigate to project root:**
   ```bash
   cd java-attendance-app
   ```

3. **Clean and install dependencies:**
   ```bash
   mvn clean install
   ```

4. **Run with Maven:**
   ```bash
   mvn clean javafx:run
   ```

   This should download all dependencies and run the application!

---

### Method 3: Configure Project SDK (If JavaFX Still Not Found)

1. **Open Project Structure:**
   - **File → Project Structure** (or press `Ctrl+Alt+Shift+S`)

2. **Check Project SDK:**
   - Under **Project Settings → Project**
   - **SDK**: Should be set to **JDK 11**
   - If not listed:
     - Click **Add SDK → Download JDK**
     - Version: **11**
     - Vendor: **Oracle OpenJDK** or **Eclipse Temurin**
     - Click **Download**

3. **Set Language Level:**
   - **Language level**: Select **11 - Local variable syntax for lambda parameters**

4. **Apply and reload Maven:**
   - Click **OK**
   - Right-click `pom.xml` → **Maven → Reload Project**

---

### Method 4: Invalidate Caches (Nuclear Option)

If nothing above works:

1. **Invalidate caches and restart:**
   - **File → Invalidate Caches...**
   - Check **both boxes**:
     - ✅ Clear file system cache and Local History
     - ✅ Clear downloaded shared indexes
   - Click **Invalidate and Restart**

2. **After restart:**
   - Right-click `pom.xml` → **Maven → Reload Project**
   - Wait for indexing to complete
   - Try running again

---

## 🎯 Alternative: Always Use Maven to Run

Instead of running `Main.java` directly, you can always use Maven:

**Terminal command:**
```bash
mvn clean javafx:run
```

This bypasses IntelliJ's runner and uses Maven's JavaFX plugin directly. It's the most reliable way to run JavaFX applications!

---

## ✅ Verification Checklist

After trying the solutions, verify:

- [ ] Maven panel shows all JavaFX dependencies downloaded
- [ ] Project SDK is set to JDK 11
- [ ] No red underlines in `Main.java` on `import javafx.application.Application;`
- [ ] Command `mvn clean javafx:run` works in terminal
- [ ] Application window opens when running

---

## 🔍 Common Mistakes

### ❌ Wrong: Running with JRE instead of JDK
Make sure you installed **JDK 11**, not **JRE 11**. JRE doesn't include development tools.

**Check:**
```bash
java -version
javac -version  # ← This should work! If not, you have JRE, not JDK
```

### ❌ Wrong: JavaFX not in classpath
If you see "JavaFX runtime components are missing", run with Maven:
```bash
mvn clean javafx:run
```

### ❌ Wrong: Using IntelliJ's built-in runner without JavaFX
IntelliJ's default runner may not include JavaFX modules. Solution:
- Always use: `mvn javafx:run`
- OR configure VM options in IntelliJ (see below)

---

## 🚀 Advanced: Configure IntelliJ Run Configuration

If you want to run directly from IntelliJ without Maven:

1. **Edit Run Configuration:**
   - **Run → Edit Configurations...**
   - Click the **Main** configuration

2. **Add VM options:**
   ```
   --module-path "path/to/javafx-sdk-11/lib" --add-modules javafx.controls,javafx.fxml,javafx.web,javafx.swing
   ```

   **OR** let Maven handle it (easier):
   - Just use: `mvn javafx:run`

---

## 📝 Quick Fix Summary

**Fastest solution (90% of cases):**

1. Open Maven panel in IntelliJ
2. Click **🔄 Reload All Maven Projects**
3. Wait for download to complete
4. Run `mvn javafx:run` in terminal

**Done!** ✅

---

## 🆘 Still Not Working?

If you're still having issues:

1. **Verify JDK 11 installation:**
   ```bash
   java -version
   javac -version
   echo $JAVA_HOME  # Should point to JDK 11
   ```

2. **Check Maven installation:**
   ```bash
   mvn -version
   ```

3. **Delete and reimport:**
   - Close IntelliJ
   - Delete `.idea` folder in `java-attendance-app/`
   - Reopen IntelliJ
   - **File → Open** → Select `java-attendance-app` folder
   - Wait for Maven import

4. **Use Maven command line:**
   ```bash
   cd java-attendance-app
   mvn clean install
   mvn javafx:run
   ```

   If this works, the issue is with IntelliJ's configuration, not your project!

---

## ✅ Expected Result

After fixing, you should see:

```
[INFO] --- javafx-maven-plugin:0.0.8:run (default-cli) @ attendance-system ---
[INFO] Changes detected - recompiling the module!
[INFO] Compiling 14 source files to target/classes
```

Then the **IRVR Attendance System login window** opens! 🎉

---

**Bottom line:** Use `mvn clean javafx:run` for the most reliable experience!
