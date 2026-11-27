# 🏭 OCP Intervention Manager

Application Android native (Kotlin) de gestion des interventions de maintenance et d'équipements, pensée pour un environnement industriel. Elle permet de suivre les interventions techniques, l'inventaire des équipements et d'obtenir une vue d'ensemble via un tableau de bord.

> Nom affiché : `OCP Intervention Manager` · Package : `com.ocp.app_ocp`

---

## ✨ Fonctionnalités

### 🔐 Authentification
- Écrans de connexion et d'inscription (Material Design)
- Validation du format email et de la longueur du mot de passe

### 📊 Tableau de bord
- Nombre total d'interventions
- Interventions complétées
- Interventions en attente

### 🔧 Gestion des interventions
- Création d'une intervention (titre, description, équipement, technicien, priorité, statut)
- Consultation du détail d'une intervention
- Modification d'une intervention existante
- Liste des interventions via `RecyclerView`
- Génération d'un rapport texte pour une intervention

### 🏭 Gestion des équipements
- Liste des équipements (nom, type, emplacement, statut, description)

---

## 🛠️ Stack technique

| Composant | Technologie |
|---|---|
| Langage | Kotlin |
| Plateforme | Android natif (minSdk 26 · targetSdk/compileSdk 34) |
| Architecture | MVVM (ViewModel + LiveData) |
| Asynchrone | Kotlin Coroutines (`Dispatchers.IO`) |
| UI | Material Design 3, View Binding, `ConstraintLayout`, `RecyclerView` |
| Base de données | SQLite via `SQLiteOpenHelper` (pas de Room) |
| Build | Gradle (Kotlin DSL) |

Aucune dépendance réseau, backend ou Firebase : l'application fonctionne entièrement en local.

---

## 📁 Structure du projet

```
app/src/main/java/com/ocp/app_ocp/
├── ui/
│   ├── activities/     # LoginActivity, SignUpActivity, MainActivity,
│   │                   # DashboardActivity, AddInterventionActivity,
│   │                   # InterventionDetailActivity, EditInterventionActivity,
│   │                   # EquipementActivity
│   ├── fragments/      # DashboardFragment, InterventionListFragment, EquipementFragment
│   └── adapters/       # InterventionAdapter, EquipementAdapter (RecyclerView)
├── viewmodel/          # DashboardViewModel, InterventionViewModel, EquipementViewModel
├── data/
│   ├── database/       # DatabaseHelper (SQLite)
│   └── repository/     # InterventionRepository, EquipementRepository, UserRepository
├── model/              # Intervention, Equipement, User
└── utils/              # Constants, DateUtils, SessionManager, ReportGenerator
```

---

## 🗄️ Modèle de données (SQLite — `ocp_intervention.db`)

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
);

CREATE TABLE equipements (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT,
    type TEXT,
    location TEXT,
    status TEXT,
    description TEXT
);

CREATE TABLE users (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT,
    email TEXT,
    role TEXT
);
```

---

## 🚀 Build et lancement

### Prérequis
- [Android Studio](https://developer.android.com/studio) (Giraffe ou plus récent)
- JDK 17
- Un appareil ou émulateur Android avec API 26+

### Étapes

```bash
git clone https://github.com/mohamedyassine-dotcom/ocp-intervention-manager.git
cd ocp-intervention-manager
./gradlew assembleDebug
```

Ou ouvrir le dossier directement dans Android Studio et lancer via le bouton Run.

---

## ⚠️ Limitations connues

- **L'authentification est actuellement une démonstration locale** : `LoginActivity` valide uniquement le format de l'email et la longueur du mot de passe (≥ 6 caractères), puis connecte l'utilisateur sans vérifier ses identifiants contre une base réelle. `SignUpActivity` enregistre les données dans les `SharedPreferences`, pas dans la table SQLite `users`. La table `users` et `UserRepository` existent mais ne sont pas encore reliés aux écrans de connexion/inscription.
- `ReportGenerator` produit un rapport texte simple, pas un export PDF.
- Un fichier de clé de signature (`my-release-key.jks`) est présent dans le dépôt. À ne jamais réutiliser tel quel pour une publication réelle — il devrait être retiré du suivi Git et regénéré séparément.

## 🧩 Pistes d'amélioration

- Relier `LoginActivity`/`SignUpActivity` à `UserRepository` pour une authentification réelle (avec hachage du mot de passe)
- Remplacer `SQLiteOpenHelper` par Room pour plus de sécurité de type et de maintenabilité
- Ajouter un export PDF des rapports d'intervention
- Retirer le fichier `.jks` du dépôt et le régénérer en local

---

## 📄 Licence

Projet privé — tous droits réservés.
