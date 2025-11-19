package com.irvr.attendance.view;

import com.irvr.attendance.dao.UserDAO;
import com.irvr.attendance.model.User;
import javafx.concurrent.Worker;
import javafx.scene.Scene;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import javafx.stage.Stage;
import netscape.javascript.JSObject;

public class LoginView {
    private WebView webView;
    private WebEngine webEngine;
    private Stage stage;
    private final UserDAO userDAO;

    public LoginView(Stage stage) {
        this.stage = stage;
        this.userDAO = new UserDAO();
        
        webView = new WebView();
        webEngine = webView.getEngine();
        
        String htmlPath = getClass().getResource("/html/login.html").toExternalForm();
        webEngine.load(htmlPath);
        
        webEngine.getLoadWorker().stateProperty().addListener((obs, oldState, newState) -> {
            if (newState == Worker.State.SUCCEEDED) {
                System.out.println("=== WebEngine Loaded Successfully ===");
                try {
                    JSObject window = (JSObject) webEngine.executeScript("window");
                    JavaScriptBridge bridge = new JavaScriptBridge(LoginView.this);
                    window.setMember("javaApp", bridge);
                    System.out.println("✅ JavaScript bridge installed successfully!");
                    
                    // Verify bridge is accessible
                    Object testBridge = webEngine.executeScript("typeof window.javaApp");
                    System.out.println("Bridge type in JavaScript: " + testBridge);
                } catch (Exception e) {
                    System.err.println("❌ ERROR setting up JavaScript bridge:");
                    e.printStackTrace();
                }
            }
        });
    }

    public WebView getView() {
        return webView;
    }

    public static class JavaScriptBridge {
        private LoginView parent;
        
        public JavaScriptBridge(LoginView parent) {
            this.parent = parent;
        }
        
        public void login(String username, String password) {
            System.out.println("=== LOGIN ATTEMPT ===");
            System.out.println("Username: " + username);
            System.out.println("Attempting authentication...");
            
            try {
                User user = parent.userDAO.authenticate(username, password);
                if (user != null) {
                    System.out.println("✅ Authentication successful!");
                    System.out.println("User role: " + user.getRole());
                    parent.webEngine.executeScript("showStatus('Login successful!', 'success')");
                    parent.openDashboard(user);
                } else {
                    System.out.println("❌ Authentication failed - Invalid credentials");
                    parent.webEngine.executeScript("showStatus('Invalid username or password', 'error')");
                }
            } catch (Exception e) {
                System.err.println("❌ LOGIN ERROR: " + e.getMessage());
                e.printStackTrace();
                parent.webEngine.executeScript("showStatus('Database error - Check console', 'error')");
            }
        }

        public void goToRegister() {
            RegisterView registerView = new RegisterView(parent.stage);
            Scene scene = new Scene(registerView.getView(), 600, 500);
            parent.stage.setScene(scene);
        }
    }

    private void openDashboard(User user) {
        javafx.application.Platform.runLater(() -> {
            try {
                System.out.println("Opening dashboard for role: " + user.getRole());
                Stage dashboardStage = new Stage();
                
                if (user.getRole().equals("lecturer")) {
                    System.out.println("Loading Lecturer View...");
                    LecturerView lecturerView = new LecturerView(dashboardStage, user);
                    Scene scene = new Scene(lecturerView.getView(), 900, 700);
                    dashboardStage.setScene(scene);
                    dashboardStage.setTitle("IRVR - Lecturer Dashboard (" + user.getUsername() + ")");
                    dashboardStage.setOnCloseRequest(event -> lecturerView.cleanup());
                    dashboardStage.show();
                    System.out.println("✅ Lecturer View loaded successfully in new window!");
                } else {
                    System.out.println("Loading Student View...");
                    StudentView studentView = new StudentView(dashboardStage, user);
                    Scene scene = new Scene(studentView.getView(), 900, 700);
                    dashboardStage.setScene(scene);
                    dashboardStage.setTitle("IRVR - Student Dashboard (" + user.getUsername() + ")");
                    dashboardStage.show();
                    System.out.println("✅ Student View loaded successfully in new window!");
                }
            } catch (Exception e) {
                System.err.println("❌ ERROR loading dashboard: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }
}
