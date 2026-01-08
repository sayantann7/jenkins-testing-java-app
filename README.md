# Task Manager - Java Maven Application

A simple but functional Task Manager CLI application built for learning **Jenkins CI/CD**.

## 📋 Project Overview

This project demonstrates a well-structured Java Maven application with:
- Multiple packages (model, service, util)
- Unit tests with JUnit 5
- Maven build lifecycle
- Executable JAR generation

## 🏗️ Project Structure

```
jenkins-testing/
├── pom.xml                          # Maven configuration
├── Jenkinsfile                      # Sample Jenkins pipeline
├── README.md
└── src/
    ├── main/java/com/jenkins/demo/
    │   ├── App.java                 # Main application entry point
    │   ├── model/
    │   │   ├── Task.java            # Task model class
    │   │   └── Priority.java        # Priority enum
    │   ├── service/
    │   │   └── TaskService.java     # Business logic
    │   └── util/
    │       ├── DateUtils.java       # Date utilities
    │       └── StringUtils.java     # String utilities
    └── test/java/com/jenkins/demo/
        ├── model/
        │   ├── TaskTest.java
        │   └── PriorityTest.java
        ├── service/
        │   └── TaskServiceTest.java
        └── util/
            ├── DateUtilsTest.java
            └── StringUtilsTest.java
```

## 🚀 Prerequisites

- **Java 11** or higher
- **Maven 3.6+**

### Check installations:
```bash
java -version
mvn -version
```

## 🔨 Build Commands

### Compile the project
```bash
mvn compile
```

### Run tests
```bash
mvn test
```

### Package as JAR (includes running tests)
```bash
mvn package
```

### Clean and build everything
```bash
mvn clean package
```

### Skip tests during build
```bash
mvn package -DskipTests
```

## ▶️ Running the Application

After building, run the JAR file:

```bash
# Interactive mode
java -jar target/task-manager-1.0.0.jar

# Demo mode (creates sample tasks)
java -jar target/task-manager-1.0.0.jar demo

# Show help
java -jar target/task-manager-1.0.0.jar help

# Show version
java -jar target/task-manager-1.0.0.jar version
```

## 🧪 Test Coverage

The project includes **40+ unit tests** covering:
- Task creation and management
- Priority handling
- Service layer operations
- Utility functions

Run tests and see report:
```bash
mvn test
```

Test reports are generated in `target/surefire-reports/`

## 🔧 Jenkins CI/CD Setup

### Basic Jenkins Pipeline Steps:

1. **Install Jenkins** and required plugins:
   - Git Plugin
   - Maven Integration Plugin
   - Pipeline Plugin

2. **Create a new Pipeline job** in Jenkins

3. **Configure Git repository** (use your repo URL)

4. **Use the provided Jenkinsfile** or create a pipeline with these stages:
   - Checkout
   - Build
   - Test
   - Package
   - Archive Artifacts

### Sample Jenkins Pipeline Script

```groovy
pipeline {
    agent any
    
    tools {
        maven 'Maven3'  // Configure this in Jenkins Global Tool Configuration
        jdk 'JDK11'     // Configure this in Jenkins Global Tool Configuration
    }
    
    stages {
        stage('Checkout') {
            steps {
                git branch: 'main', url: 'YOUR_REPO_URL'
            }
        }
        
        stage('Build') {
            steps {
                sh 'mvn clean compile'
            }
        }
        
        stage('Test') {
            steps {
                sh 'mvn test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }
        
        stage('Package') {
            steps {
                sh 'mvn package -DskipTests'
            }
        }
        
        stage('Archive') {
            steps {
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
        }
    }
    
    post {
        success {
            echo 'Build successful!'
        }
        failure {
            echo 'Build failed!'
        }
    }
}
```

## 📝 Maven Goals Reference

| Command | Description |
|---------|-------------|
| `mvn clean` | Remove target directory |
| `mvn compile` | Compile source code |
| `mvn test` | Run unit tests |
| `mvn package` | Create JAR file |
| `mvn install` | Install to local repository |
| `mvn verify` | Run integration tests |

## 🎯 Learning Jenkins with this Project

This project is ideal for learning Jenkins because:

1. **Multiple Stages**: Build → Test → Package workflow
2. **Unit Tests**: Tests that can pass or fail to trigger build status
3. **Artifacts**: JAR file that can be archived and deployed
4. **Standard Structure**: Follows Maven conventions Jenkins understands

### Suggested Learning Path:

1. Set up a basic Freestyle job that runs `mvn clean package`
2. Create a Pipeline job using the Jenkinsfile
3. Add post-build actions (archive JARs, publish test results)
4. Configure build triggers (webhook, polling)
5. Add notifications (email, Slack)
6. Set up parameterized builds

## 📜 License

This project is for educational purposes.
