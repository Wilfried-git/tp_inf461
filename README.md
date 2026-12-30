
```
tp_prog
├─ data
│  └─ multi-operator-auth.mv.db
├─ docs
│  ├─ INF461_TP_2026-2027.pdf
│  ├─ analyse-user-role.md
│  ├─ analyse.md
│  ├─ objectif1.md
│  └─ role.md
├─ multi-operator-backend
│  ├─ .mvn
│  │  └─ wrapper
│  │     └─ maven-wrapper.properties
│  ├─ HELP.md
│  ├─ data
│  │  └─ multi-operator-auth.mv.db
│  ├─ docs
│  │  ├─ review-obj1.md
│  │  ├─ user-archi.puml
│  │  └─ user-architecture.puml
│  ├─ mvnw
│  ├─ mvnw.cmd
│  ├─ pom.xml
│  ├─ src
│  │  ├─ main
│  │  │  ├─ java
│  │  │  │  └─ com
│  │  │  │     └─ bank
│  │  │  │        └─ multi_operator_backend
│  │  │  │           ├─ MultiOperatorBackendApplication.java
│  │  │  │           ├─ shared
│  │  │  │           │  ├─ exeptions
│  │  │  │           │  │  ├─ ApplicationException.java
│  │  │  │           │  │  └─ EntityNotFoundException.java
│  │  │  │           │  └─ messages
│  │  │  │           │     └─ UserMessages.java
│  │  │  │           └─ user
│  │  │  │              ├─ application
│  │  │  │              │  ├─ LoginHandler.java
│  │  │  │              │  └─ RegisterHandler.java
│  │  │  │              ├─ domain
│  │  │  │              │  ├─ AuthMethod.java
│  │  │  │              │  ├─ AuthMethodRegister.java
│  │  │  │              │  ├─ User.java
│  │  │  │              │  ├─ models
│  │  │  │              │  │  ├─ AuthCredentials.java
│  │  │  │              │  │  └─ AuthResult.java
│  │  │  │              │  └─ repositories
│  │  │  │              │     ├─ UserAuthPreference.java
│  │  │  │              │     └─ UserRepository.java
│  │  │  │              └─ infrastructure
│  │  │  │                 ├─ config
│  │  │  │                 │  └─ AuthMethodConfig.java
│  │  │  │                 ├─ methods
│  │  │  │                 │  └─ PasswordAuth.java
│  │  │  │                 ├─ persistence
│  │  │  │                 │  ├─ entities
│  │  │  │                 │  │  ├─ AuthCredentialEntity.java
│  │  │  │                 │  │  ├─ AuthCredentialId.java
│  │  │  │                 │  │  ├─ UserEntity.java
│  │  │  │                 │  │  └─ UserPreferenceEntity.java
│  │  │  │                 │  └─ repositories
│  │  │  │                 │     ├─ AuthCredentialEntityJpaRepository.java
│  │  │  │                 │     ├─ UserEntityJpaRepository.java
│  │  │  │                 │     └─ UserPreferenceEntityJpaRepository.java
│  │  │  │                 ├─ repositories
│  │  │  │                 │  ├─ JpaUserAuthPreference.java
│  │  │  │                 │  └─ JpaUserRepository.java
│  │  │  │                 ├─ security
│  │  │  │                 │  └─ PasswordHashingService.java
│  │  │  │                 └─ web
│  │  │  │                    ├─ ApplicationExceptionHandler.java
│  │  │  │                    ├─ UserAuthController.java
│  │  │  │                    ├─ controllers
│  │  │  │                    │  ├─ LoginAction.java
│  │  │  │                    │  └─ RegisterAction.java
│  │  │  │                    ├─ request
│  │  │  │                    │  ├─ LoginRequest.java
│  │  │  │                    │  └─ RegisterRequest.java
│  │  │  │                    └─ response
│  │  │  │                       └─ RegisterResponse.java
│  │  │  └─ resources
│  │  │     ├─ application.properties
│  │  │     ├─ static
│  │  │     └─ templates
│  │  └─ test
│  │     └─ java
│  │        └─ com
│  │           └─ bank
│  │              └─ multi_operator_backend
│  │                 ├─ MultiOperatorBackendApplicationTests.java
│  │                 └─ user
│  │                    ├─ ApplicationExceptionHandlerTests.java
│  │                    ├─ LoginHandlerTests.java
│  │                    ├─ RegisterHandlerTests.java
│  │                    ├─ methods
│  │                    │  └─ OtpAuth.java
│  │                    └─ repositories
│  │                       ├─ InMemoryUserAuthPreference.java
│  │                       └─ InMemoryUserRepository.java
│  └─ target
│     ├─ antrun
│     │  └─ build-main.xml
│     ├─ classes
│     │  ├─ application.properties
│     │  └─ com
│     │     └─ bank
│     │        └─ multi_operator_backend
│     │           ├─ MultiOperatorBackendApplication.class
│     │           ├─ shared
│     │           │  ├─ exeptions
│     │           │  │  ├─ ApplicationException.class
│     │           │  │  └─ EntityNotFoundException.class
│     │           │  └─ messages
│     │           │     └─ UserMessages.class
│     │           └─ user
│     │              ├─ application
│     │              │  ├─ LoginHandler.class
│     │              │  ├─ RegisterHandler$RegistrationResult.class
│     │              │  └─ RegisterHandler.class
│     │              ├─ domain
│     │              │  ├─ AuthMethod.class
│     │              │  ├─ AuthMethodRegister.class
│     │              │  ├─ User$Role.class
│     │              │  ├─ User.class
│     │              │  ├─ models
│     │              │  │  ├─ AuthCredentials.class
│     │              │  │  └─ AuthResult.class
│     │              │  └─ repositories
│     │              │     ├─ UserAuthPreference.class
│     │              │     └─ UserRepository.class
│     │              └─ infrastructure
│     │                 ├─ config
│     │                 │  └─ AuthMethodConfig.class
│     │                 ├─ methods
│     │                 │  └─ PasswordAuth.class
│     │                 ├─ persistence
│     │                 │  ├─ entities
│     │                 │  │  ├─ AuthCredentialEntity.class
│     │                 │  │  ├─ AuthCredentialId.class
│     │                 │  │  ├─ UserEntity.class
│     │                 │  │  └─ UserPreferenceEntity.class
│     │                 │  └─ repositories
│     │                 │     ├─ AuthCredentialEntityJpaRepository.class
│     │                 │     ├─ UserEntityJpaRepository.class
│     │                 │     └─ UserPreferenceEntityJpaRepository.class
│     │                 ├─ repositories
│     │                 │  ├─ JpaUserAuthPreference.class
│     │                 │  └─ JpaUserRepository.class
│     │                 ├─ security
│     │                 │  └─ PasswordHashingService.class
│     │                 └─ web
│     │                    ├─ ApplicationExceptionHandler.class
│     │                    ├─ UserAuthController.class
│     │                    ├─ controllers
│     │                    │  ├─ LoginAction.class
│     │                    │  └─ RegisterAction.class
│     │                    ├─ request
│     │                    │  ├─ LoginRequest.class
│     │                    │  └─ RegisterRequest.class
│     │                    └─ response
│     │                       └─ RegisterResponse.class
│     ├─ generated-sources
│     │  └─ annotations
│     ├─ generated-test-sources
│     │  └─ test-annotations
│     ├─ maven-status
│     │  └─ maven-compiler-plugin
│     │     ├─ compile
│     │     │  └─ default-compile
│     │     │     ├─ createdFiles.lst
│     │     │     ├─ dependencies.lst
│     │     │     └─ inputFiles.lst
│     │     └─ testCompile
│     │        └─ default-testCompile
│     │           ├─ createdFiles.lst
│     │           ├─ dependencies.lst
│     │           └─ inputFiles.lst
│     ├─ surefire-reports
│     │  ├─ TEST-com.bank.multi_operator_backend.MultiOperatorBackendApplicationTests.xml
│     │  ├─ TEST-com.bank.multi_operator_backend.user.ApplicationExceptionHandlerTests.xml
│     │  ├─ TEST-com.bank.multi_operator_backend.user.LoginHandlerTests.xml
│     │  ├─ TEST-com.bank.multi_operator_backend.user.RegisterHandlerTests.xml
│     │  ├─ com.bank.multi_operator_backend.MultiOperatorBackendApplicationTests.txt
│     │  ├─ com.bank.multi_operator_backend.user.ApplicationExceptionHandlerTests.txt
│     │  ├─ com.bank.multi_operator_backend.user.LoginHandlerTests.txt
│     │  └─ com.bank.multi_operator_backend.user.RegisterHandlerTests.txt
│     └─ test-classes
│        └─ com
│           └─ bank
│              └─ multi_operator_backend
│                 ├─ MultiOperatorBackendApplicationTests.class
│                 └─ user
│                    ├─ ApplicationExceptionHandlerTests.class
│                    ├─ LoginHandlerTests.class
│                    ├─ RegisterHandlerTests$RecordingPasswordAuth.class
│                    ├─ RegisterHandlerTests.class
│                    ├─ methods
│                    │  └─ OtpAuth.class
│                    └─ repositories
│                       ├─ InMemoryUserAuthPreference.class
│                       └─ InMemoryUserRepository.class
└─ out
   └─ multi-operator-backend
      └─ docs
         └─ user-architecture
            └─ user-architecture.png

```