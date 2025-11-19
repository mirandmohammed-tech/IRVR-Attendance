# 🪟 Multi-Window Feature - Simultaneous User Logins

## ✅ Problem Solved!

**Previous Issue:**
- Lecturer logs in and displays QR code
- Cannot log in as student without quitting the application
- Only one user could be active at a time

**Solution:**
Each login now opens in a **separate window**, allowing multiple users (lecturer + students) to be logged in simultaneously for testing and real-world usage!

---

## 🎯 How It Works Now

### **1. Login Window Stays Open**
- The main login window remains visible after you log in
- You can log in multiple times with different accounts
- Each login opens in its own window

### **2. Independent Dashboard Windows**
- **Lecturer Dashboard** opens in a new window with title: `IRVR - Lecturer Dashboard (username)`
- **Student Dashboard** opens in a new window with title: `IRVR - Student Dashboard (username)`
- Each window operates independently

### **3. Logout Closes Individual Windows**
- Clicking "Logout" only closes that specific dashboard window
- Other windows remain open and functional
- Login window stays available for more logins

---

## 📋 Testing Multiple Users Simultaneously

### **Scenario: Lecturer + 2 Students**

**Step 1:** Start the application
```bash
mvn clean javafx:run
```

**Step 2:** Login as Lecturer
- Login Window: Enter `lecturer1` / `pass123`
- Click "Login"
- ✅ New window opens: "IRVR - Lecturer Dashboard (lecturer1)"
- ✅ Login window stays open!

**Step 3:** Start a Session (Lecturer Window)
- Enter course name: "Computer Science 101"
- Click "▶ Start Session"
- ✅ QR code appears and auto-refreshes every 5 minutes

**Step 4:** Login as Student 1 (from Login Window)
- Go back to the login window (still open!)
- Enter `student1` / `pass123`
- Click "Login"
- ✅ New window opens: "IRVR - Student Dashboard (student1)"
- ✅ Lecturer window still showing QR code!

**Step 5:** Mark Attendance (Student 1 Window)
- Copy the session code from lecturer's QR
- Paste in "Session Code" field
- Click "✓ Mark Attendance"
- ✅ Success message appears!

**Step 6:** Login as Student 2 (from Login Window)
- Go back to the login window (still open!)
- Enter `student2` / `pass123`
- Click "Login"
- ✅ New window opens: "IRVR - Student Dashboard (student2)"

**Step 7:** Mark Attendance (Student 2 Window)
- Enter the session code
- Click "✓ Mark Attendance"
- ✅ Success!

**Step 8:** Check Lecturer Window
- Go to lecturer window
- ✅ See both student1 and student2 in attendance table!
- ✅ Real-time updates working across windows!

---

## 🎬 Window Management

### **Opening Windows:**
- **Login** → Opens in main window (600x500px)
- **Lecturer Dashboard** → Opens in new window (900x700px)
- **Student Dashboard** → Opens in new window (900x700px)

### **Closing Windows:**
- **X button** (window close) → Closes that window + cleanup
- **Logout button** → Closes that window + cleanup
- **Login window** → Closing it exits the entire application

### **Cleanup on Close:**
- **Lecturer Window:** Stops auto-refresh timer, releases resources
- **Student Window:** Releases resources
- **No interference** with other open windows

---

## 💡 Real-World Usage

### **In-Class Scenario:**
1. **Lecturer** logs in on projector computer, displays QR code
2. **Students** use their own devices/computers to log in
3. **Multiple students** mark attendance simultaneously
4. **Lecturer** sees real-time attendance updates
5. Everyone can logout/close windows independently

### **Testing/Demo Scenario:**
1. Login as lecturer on one monitor
2. Login as multiple students on same or different computers
3. Verify QR code scanning and attendance marking
4. All windows work independently without interference

---

## 🔧 Technical Implementation

### **Code Changes:**

**1. LoginView.java:**
```java
// OLD: Replaced login scene
stage.setScene(new Scene(lecturerView.getView()));

// NEW: Opens new window
Stage dashboardStage = new Stage();
dashboardStage.setScene(new Scene(lecturerView.getView()));
dashboardStage.show();
```

**2. LecturerView.java:**
```java
// OLD: Returned to login
public void logout() {
    LoginView loginView = new LoginView(parent.stage);
    parent.stage.setScene(new Scene(loginView.getView()));
}

// NEW: Closes window
public void logout() {
    parent.stage.close();
}
```

**3. StudentView.java:**
```java
// Same change as LecturerView
public void logout() {
    parent.stage.close();
}
```

---

## ✅ Benefits

### **For Testing:**
- ✅ Test lecturer + students on same computer
- ✅ Verify real-time updates across windows
- ✅ Quick switching between roles
- ✅ No need to restart application

### **For Real-World Use:**
- ✅ Lecturer displays QR on projector
- ✅ Students use their own devices
- ✅ Multiple concurrent attendance marking
- ✅ Independent session management

### **For Development:**
- ✅ Easier debugging
- ✅ Faster testing cycles
- ✅ Better user experience
- ✅ More realistic scenarios

---

## 🎯 Key Features Preserved

✅ **Auto-refreshing QR codes** (5-minute expiry)  
✅ **Real-time attendance updates**  
✅ **Session management**  
✅ **Fraud prevention** (one mark per session)  
✅ **Database integration**  
✅ **All UI improvements** (gradients, statistics, badges)

---

## 📝 Notes

- **Login window** is the master window - closing it exits the app
- **Dashboard windows** are independent - closing one doesn't affect others
- **Database changes** are immediately visible across all windows
- **QR code auto-refresh** continues running in lecturer window
- **No limit** on number of simultaneous logins (memory permitting)

---

## 🚀 Ready to Use!

The multi-window feature is now **fully functional** and ready for download!

Test it with multiple users and enjoy the flexibility of simultaneous logins! 🎉
