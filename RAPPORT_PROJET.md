# 📋 RAPPORT DU PROJET - APP_OCP
## Gestionnaire d'Interventions OCP

**Date**: 16 Mars 2026  
**Langage**: Kotlin / Android  
**Version minimale**: API 26 (Android 8.0)  
**Version cible**: API 34 (Android 14)  
**Architecture**: MVVM (Model-View-ViewModel)

---

## 📌 1. PRÉSENTATION DU PROJET

### 1.1 Vue d'ensemble
**APP_OCP** est une application Android conçue pour gérer les **interventions de maintenance et d'équipement** dans un environnement professionnel. L'application permet aux utilisateurs de:

- 📊 Consulter un **tableau de bord** avec les statistiques globales
- 🔧 Gérer une **liste d'interventions** (créer, consulter, modifier)
- 🏭 Consulter l'**inventaire d'équipements**
- 👥 Gérer les **données de techniciens et d'utilisateurs**

### 1.2 Objectif
L'objectif principal est de fournir une interface conviviale et performante pour la gestion centralisée des interventions de maintenance, avec un suivi des équipements et des statuts de tâches.

---

## 📂 2. ARCHITECTURE DU PROJET

### 2.1 Structure des dossiers

```
App_OCP/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/ocp/app_ocp/
│   │   │   │   ├── ui/                 # Couche présentation
│   │   │   │   │   ├── activities/     # Activités (écrans)
│   │   │   │   │   ├── fragments/      # Fragments
│   │   │   │   │   └── adapters/       # Adaptateurs RecyclerView
│   │   │   │   ├── data/               # Couche données
│   │   │   │   │   ├── database/       # Gestion base de données
│   │   │   │   │   └── repository/     # Repositories
│   │   │   │   ├── viewmodel/          # ViewModels (logique)
│   │   │   │   ├── model/              # Modèles de données
│   │   │   │   ├── utils/              # Utilitaires
│   │   │   │   └── data/               # Données
│   │   │   └── res/
│   │   │       ├── layout/             # Fichiers XML de mise en page
│   │   │       ├── values/             # Ressources (couleurs, strings, thèmes)
│   │   │       └── mipmap/             # Icônes et images
│   │   └── AndroidManifest.xml         # Configuration de l'application
│   └── build.gradle.kts                # Configuration Gradle
└── gradle/                             # Wrapper Gradle

```

### 2.2 Patterns et Architecture
- **Pattern MVVM**: Model-View-ViewModel pour séparation des responsabilités
- **LiveData**: Pour la réactivité des données
- **Coroutines**: Pour les opérations asynchrones
- **Repository Pattern**: Pour accéder aux données
- **Fragment Management**: Navigation entre les écrans

---

## 🎯 3. ACTIVITÉS PRINCIPALES

### 3.1 MainActivity (Point d'entrée)
**Fichier**: `MainActivity.kt`  
**Rôle**: Première activité lancée au démarrage  
**Fonctionnalités**:
- Charge le `DashboardFragment` par défaut
- Gère le conteneur de fragments

```kotlin
override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContentView(R.layout.activity_main)
    
    // Initialisation du fragment Dashboard
    val initialFragment = DashboardFragment()
    supportFragmentManager.beginTransaction()
        .add(R.id.fragment_container, initialFragment)
        .commit()
}
```

### 3.2 DashboardActivity
**Fichier**: `DashboardActivity.kt`  
**Rôle**: Affiche les statistiques globales  
**Données affichées**:
- Total d'interventions
- Interventions complétées
- Interventions en attente

### 3.3 AddInterventionActivity
**Fichier**: `AddInterventionActivity.kt`  
**Rôle**: Permet de créer une nouvelle intervention  
**Champs**:
- Titre de l'intervention
- Description
- Équipement associé
- Technicien assigné
- Priorité (High, Medium, Low)
- Statut (Pending, In Progress, Completed)

### 3.4 InterventionDetailActivity
**Fichier**: `InterventionDetailActivity.kt`  
**Rôle**: Affiche les détails d'une intervention sélectionnée  
**Informations affichées**:
- Titre
- Description
- Statut

### 3.5 EquipementActivity
**Fichier**: `EquipementActivity.kt`  
**Rôle**: Gère la liste des équipements  
**Fonctionnalités**:
- Affichage de tous les équipements disponibles
- Host du fragment `EquipementFragment`

---

## 🧩 4. FRAGMENTS

### 4.1 DashboardFragment
**Fichier**: `DashboardFragment.kt`  
**Affichage**: Tableau de bord avec statistiques  
**Composants UI**:
- 3 MaterialCardView affichant:
  - Nombre total d'interventions
  - Interventions complétées
  - Interventions en attente

**ViewModel associé**: `DashboardViewModel`

```kotlin
// Chargement des statistiques via ViewModel
viewModel.loadStatistics(requireContext())
viewModel.totalInterventions.observe(viewLifecycleOwner) {
    tvTotal.text = it.toString()
}
```

### 4.2 InterventionListFragment
**Fichier**: `InterventionListFragment.kt`  
**Affichage**: Liste des interventions  
**Composants**:
- RecyclerView pour afficher les interventions
- Adaptateur: `InterventionAdapter`

**ViewModel associé**: `InterventionViewModel`

### 4.3 EquipementFragment
**Fichier**: `EquipementFragment.kt`  
**Affichage**: Liste des équipements  
**Composants**:
- RecyclerView pour afficher les équipements
- Adaptateur: `EquipementAdapter`

**ViewModel associé**: `EquipementViewModel`

---

## 🗄️ 5. COUCHE DONNÉES

### 5.1 Base de Données SQLite
**Fichier**: `DatabaseHelper.kt`  
**Base de données**: `ocp_intervention.db`

#### Tables créées:

**Tableau 1: interventions**
```sql
CREATE TABLE interventions (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    title TEXT,
    description TEXT,
    equipment_id INTEGER,
    technician_id INTEGER,
    date TEXT,
    priority TEXT,
    status TEXT
)
```

**Tableau 2: equipements**
```sql
CREATE TABLE equipements (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT,
    type TEXT,
    location TEXT,
    status TEXT,
    description TEXT
)
```

**Tableau 3: users**
```sql
CREATE TABLE users (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT,
    email TEXT,
    role TEXT
)
```

### 5.2 Repositories
Gèrent l'accès aux données et les opérations CRUD (Create, Read, Update, Delete)

**InterventionRepository.kt**
- `addIntervention()`: Ajouter une intervention
- `getAllInterventions()`: Récupérer toutes les interventions
- `deleteIntervention()`: Supprimer une intervention
- `updateIntervention()`: Modifier une intervention

**EquipementRepository.kt**
- `addEquipement()`: Ajouter un équipement
- `getAllEquipements()`: Récupérer tous les équipements
- `deleteEquipement()`: Supprimer un équipement

**UserRepository.kt**
- Gère les opérations utilisateurs

### 5.3 Modèles de données

**Intervention.kt**
```kotlin
data class Intervention(
    var id: Int = 0,
    var title: String,
    var description: String,
    var equipmentId: Int,
    var technicianId: Int,
    var date: String,
    var priority: String,
    var status: String
)
```

**Equipement.kt**
```kotlin
data class Equipement(
    var id: Int = 0,
    var name: String,
    var type: String,
    var location: String,
    var status: String,
    var description: String
)
```

**User.kt**
- Représente un utilisateur du système

---

## 🧠 6. VIEWMODELS (Logique métier)

### 6.1 DashboardViewModel
**Responsabilités**:
- Charger les statistiques depuis la base de données
- Calculer le nombre d'interventions totales, complétées et en attente
- Exposer les données via LiveData

**Optimisations appliquées**:
- ✅ Opérations BD sur thread IO (Dispatchers.IO)
- ✅ Gestion d'exceptions
- ✅ Utilisation de `postValue()` pour thread-safety

```kotlin
fun loadStatistics(context: Context) {
    viewModelScope.launch(Dispatchers.IO) {
        try {
            val repo = InterventionRepository(context)
            val list = repo.getAllInterventions()
            totalInterventions.postValue(list.size)
            completedInterventions.postValue(list.count { it.status == "Completed" })
            pendingInterventions.postValue(list.count { it.status == "Pending" })
        } catch (e: Exception) {
            e.printStackTrace()
            totalInterventions.postValue(0)
        }
    }
}
```

### 6.2 InterventionViewModel
- Charge la liste des interventions
- Gère les modifications via Repository

### 6.3 EquipementViewModel
- Charge la liste des équipements
- Opérations CRUD sur équipements

---

## 🎨 7. INTERFACE UTILISATEUR

### 7.1 Thème
**Fichier**: `values/themes.xml`  
**Thème appliqué**: `Theme.Material3.DayNight.NoActionBar`

✅ **Avantages**:
- Support Material Design 3
- Mode jour/nuit automatique
- Compatibilité avec tous les composants Material

### 7.2 Layouts principaux

**activity_main.xml**
```xml
<androidx.fragment.app.FragmentContainerView
    android:id="@+id/fragment_container"
    android:layout_width="0dp"
    android:layout_height="0dp"
    ... />
```

**fragment_dashboard.xml**
- MaterialCardView pour afficher les statistiques
- ScrollView pour permettre le défilement
- Trois cartes (Total, Complétées, En attente)

**fragment_intervention_list.xml**
- RecyclerView pour la liste des interventions

**activity_add_intervention.xml**
- Formulaire pour créer une intervention
- EditText pour titre et description
- Bouton "Save Intervention"

### 7.3 Composants Material Design
- ✅ MaterialCardView
- ✅ Material Buttons
- ✅ Material TextFields
- ✅ RecyclerView avec LinearLayoutManager

---

## 📱 8. ADAPTATEURS

### 8.1 InterventionAdapter
**Fichier**: `InterventionAdapter.kt`  
**Rôle**: Affiche les interventions dans la RecyclerView

```kotlin
override fun onBindViewHolder(holder: ViewHolder, position: Int) {
    val intervention = interventions[position]
    holder.title.text = intervention.title
    holder.date.text = intervention.date
    holder.status.text = intervention.status
}
```

### 8.2 EquipementAdapter
**Fichier**: `EquipementAdapter.kt`  
**Rôle**: Affiche les équipements dans la RecyclerView

---

## ⚙️ 9. UTILITAIRES

### 9.1 DateUtils
**Fichier**: `utils/DateUtils.kt`  
**Fonctions**:
- `getCurrentDate()`: Obtenir la date actuelle formatée

---

## 📦 10. DÉPENDANCES

### 10.1 Build Gradle
```kotlin
dependencies {
    // Android Core
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")

    // Material Design
    implementation("com.google.android.material:material:1.12.0")

    // Layout
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")

    // RecyclerView
    implementation("androidx.recyclerview:recyclerview:1.3.2")

    // Lifecycle (MVVM)
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.2")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.8.2")

    // Activity + Fragment
    implementation("androidx.activity:activity-ktx:1.9.0")
    implementation("androidx.fragment:fragment-ktx:1.8.1")

    // Testing
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.2.1")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.6.1")
}
```

---

## 🔧 11. CONFIGURATIONS

### 11.1 AndroidManifest.xml
```xml
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    package="com.ocp.app_ocp">

    <uses-permission android:name="android.permission.INTERNET"/>

    <application
        android:label="OCP Intervention Manager"
        android:icon="@mipmap/ic_launcher"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:theme="@style/Theme.App_OCP"
        android:supportsRtl="true">
        ...
    </application>
</manifest>
```

**Activités déclarées**:
- ✅ MainActivity (Launcher)
- ✅ DashboardActivity
- ✅ AddInterventionActivity
- ✅ InterventionDetailActivity
- ✅ EquipementActivity

### 11.2 Permissions
- 🌐 INTERNET: Pour les connexions réseau futures

---

## 🐛 12. BUGS CORRIGÉS

### 12.1 Crash au démarrage - ClassCastException
**Problème**: Layout utilisant `FrameLayout` au lieu de `FragmentContainerView`  
**Solution**: Mise à jour de `activity_main.xml`

### 12.2 Crash au démarrage - IllegalArgumentException (Thème)
**Problème**: Theme AppCompat incompatible avec MaterialCardView  
**Solution**: Changement du thème dans AndroidManifest.xml vers `Theme.App_OCP`

### 12.3 ANR (Application Not Responding)
**Problème**: Opérations BD sur le thread principal  
**Solution**: Utilisation de Coroutines avec `Dispatchers.IO`

---

## 🚀 13. FLUX D'UTILISATION

### 13.1 Scénario utilisateur principal

```
1. Lancement de l'app
   ↓
2. MainActivity charge le DashboardFragment
   ↓
3. Utilisateur voit les statistiques (Total, Complétées, En attente)
   ↓
4. Utilisateur peut:
   - Créer une nouvelle intervention (AddInterventionActivity)
   - Consulter la liste complète
   - Voir les équipements
   - Visualiser les détails d'une intervention
```

### 13.2 Création d'intervention

```
1. Clic sur "Créer intervention"
   ↓
2. Navigation vers AddInterventionActivity
   ↓
3. Remplissage du formulaire
   ↓
4. Clic sur "Save"
   ↓
5. Sauvegarde en BD via InterventionRepository
   ↓
6. Retour à l'écran précédent
   ↓
7. Mise à jour automatique via LiveData
```

---

## 📊 14. DIAGRAMME D'ARCHITECTURE

```
┌─────────────────────────────────────────────────────────────┐
│                    UI Layer (Présentation)                   │
├─────────────────────────────────────────────────────────────┤
│ Activities: MainActivity, DashboardActivity, etc.            │
│ Fragments: DashboardFragment, InterventionListFragment      │
│ Adapters: InterventionAdapter, EquipementAdapter            │
└────────────────────────┬────────────────────────────────────┘
                         │
┌────────────────────────▼────────────────────────────────────┐
│              ViewModel Layer (Logique Métier)               │
├─────────────────────────────────────────────────────────────┤
│ DashboardViewModel, InterventionViewModel, EquipementVM     │
│ LiveData, Coroutines, Exception Handling                    │
└────────────────────────┬────────────────────────────────────┘
                         │
┌────────────────────────▼────────────────────────────────────┐
│            Repository Layer (Accès aux Données)             │
├─────────────────────────────────────────────────────────────┤
│ InterventionRepository, EquipementRepository, UserRepository │
└────────────────────────┬────────────────────────────────────┘
                         │
┌────────────────────────▼────────────────────────────────────┐
│           Data Layer (Stockage des Données)                 │
├─────────────────────────────────────────────────────────────┤
│ DatabaseHelper, SQLite Database (ocp_intervention.db)       │
│ Tables: interventions, equipements, users                   │
└─────────────────────────────────────────────────────────────┘
```

---

## ✅ 15. POINTS FORTS DU PROJET

- ✅ **Architecture MVVM propre**: Séparation nette des responsabilités
- ✅ **Réactivité**: Utilisation de LiveData pour UI auto-mise à jour
- ✅ **Thread-safety**: Coroutines pour les opérations asynchrones
- ✅ **Design Material 3**: Interface moderne et cohérente
- ✅ **Gestion d'erreurs**: Try-catch et fallback values
- ✅ **Performance**: Pas d'opérations BD sur le thread principal
- ✅ **Extensibilité**: Facile d'ajouter nouvelles fonctionnalités

---

## ⚠️ 16. AMÉLIORATIONS FUTURES

1. **Navigation améliorée**: Implémenter Navigation Component pour meilleure gestion des transitions
2. **Authentification**: Ajouter système de login/logout
3. **Notifications**: Notifications push pour alerter des changements
4. **Synchronisation réseau**: API REST pour synchronisation serveur
5. **Offline-first**: Caching des données pour fonctionnement hors ligne
6. **Tests unitaires**: Augmenter la couverture de tests
7. **Filtrage/Recherche**: Ajouter filtrage avancé des interventions
8. **Export de données**: Export PDF/CSV des rapports
9. **Graphiques**: Visualisations graphiques des statistiques
10. **Multi-langue**: Support de plusieurs langues

---

## 📞 17. SUPPORT & DOCUMENTATION

- **Kotlin Official**: https://kotlinlang.org/
- **Android Developers**: https://developer.android.com/
- **Jetpack Libraries**: https://developer.android.com/jetpack
- **Material Design 3**: https://m3.material.io/

---

## 📝 18. NOTES IMPORTANTES

### Prérequis de développement:
- Android Studio Hedgehog ou plus récent
- JDK 17 ou plus
- Gradle 8.x
- Min SDK: 26 (Android 8.0)
- Target SDK: 34 (Android 14)

### Commandes utiles:
```bash
# Build l'application
./gradlew build

# Lance les tests
./gradlew test

# Clean et rebuild
./gradlew clean build

# Lance sur emulateur
./gradlew installDebug
```

---

## 🎯 CONCLUSION

**APP_OCP** est une application bien structurée et moderne pour la gestion des interventions de maintenance. Elle utilise les meilleures pratiques Android actuelles:

- ✨ Architecture MVVM
- 🔄 Programmation réactive avec LiveData
- ⚡ Opérations asynchrones avec Coroutines
- 🎨 Design Material 3
- 💾 Base de données SQLite
- 🛡️ Gestion robuste des erreurs

L'application est **complètement fonctionnelle** et prête pour le déploiement avec les corrections appliquées pour les crashes au démarrage.

---

**Rapport généré le**: 16 Mars 2026  
**Statut**: ✅ Application Stable  
**Version**: 1.0

