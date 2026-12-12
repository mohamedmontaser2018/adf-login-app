# Oracle ADF – Login, Security & HR Application

An **Oracle ADF 12c** (JDeveloper) application that implements a custom login with users and roles stored in the database, then opens HR pages built on **ADF Business Components**.

![Oracle ADF](https://img.shields.io/badge/Oracle_ADF-F80000?logo=oracle&logoColor=white) ![Java](https://img.shields.io/badge/Java-007396?logo=openjdk&logoColor=white) ![Oracle Database](https://img.shields.io/badge/Oracle_DB-F80000?logo=oracle&logoColor=white)

## Highlights
- **Model layer (ADF BC):** entity objects for users, roles, user details, departments and employees; view objects, view links and associations; two application modules (`HRAppModuleAM`, `SecurityAppModuleAM`) with custom Java methods
- **Login bean:** validates credentials through the security application module and stores the user in session scope
- **View layer:** `Login.jsf` and `Home.jsf` pages, with ADF Faces components and an Arabic resource bundle
- **Bilingual resources:** English and Arabic resource bundles (`ModelResources_ar.properties`)

## Structure
```
Model/            ADF Business Components (EO, VO, AM, associations, view links)
ViewController/   JSF pages, managed beans, task flows, images
```

## Run
Open `ADFLoginApp.jws` in JDeveloper 12c, create a database connection named in `.adf/META-INF/connections.xml` to a schema with the HR tables, then run `Login.jsf` on the integrated WebLogic server.
