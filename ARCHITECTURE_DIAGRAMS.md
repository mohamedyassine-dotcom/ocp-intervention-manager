# 📊 DIAGRAMMES D'ARCHITECTURE ET DE FLUX

## 🗺️ NAVIGATION COMPLÈTE

```
┌──────────────────────────────────────────────────────────────────┐
│                         MainActivity                              │
│                                                                   │
│                  ┌─ DashboardFragment ─┐                          │
│                  │                      │                          │
│                  │  📊 Statistics       │                          │
│                  │  ├─ Total: 42        │                          │
│                  │  ├─ Completed: 28    │                          │
│                  │  └─ Pending: 14      │                          │
│                  │                      │                          │
│                  │  ─────────────────── │                          │
│                  │  ➕ Add New          │  ──────→ AddInterventionActivity
│                  │  📋 View All         │  ──────→ DashboardActivity (InterventionListFragment)
│                  │  🏭 Equipements      │  ──────→ EquipementActivity
│                  └──────────────────────┘                          │
│                                                                   │
└──────────────────────────────────────────────────────────────────┘

         ↓                    ↓                        ↓
    ┌────────────┐    ┌──────────────┐      ┌─────────────────┐
    │   CREATE   │    │ INTERVENTION │      │    EQUIPEMENT   │
    │            │    │    LIST      │      │   MANAGEMENT    │
    │ Form with  │    │              │      │                 │
    │ Spinners   │    │ RecyclerView │      │ List of         │
    └────────────┘    │              │      │ Equipements     │
                      │ [Edit][Delete]      │                 │
                      └──────────────┘      └─────────────────┘
                         ↙        ↘
                    ┌────────┐  ┌──────────┐
                    │  EDIT  │  │  DELETE  │
                    │ FORM   │  │ CONFIRM  │
                    └────────┘  └──────────┘
                       ↓            ↓
                    UPDATE        REMOVE
                    (BD)          (BD)
```

---

## 🔄 FLUX OPÉRATIONNEL - CREATE

```
START
  ↓
Dashboard visible
  ↓
User clicks "➕ Add New Intervention"
  ↓
AddInterventionActivity launched
  ↓
Formulaire chargé
┌─────────────────────────────┐
│ Title:     [___________]    │
│ Description:[_________]     │
│ Status:    [Pending ▼]      │
│ Priority:  [High ▼]         │
│            [Save] [Cancel]  │
└─────────────────────────────┘
  ↓
User fills form & clicks "Save"
  ↓
Input validation (implicitamente)
  ↓
Create Intervention object
  ↓
Launch Coroutine (IO thread)
  ↓
InterventionRepository.add(intervention)
  ↓
SQLite INSERT query
  ↓
Success?
├─→ YES:
│    ├─ Back to Main Thread
│    ├─ Show Toast: "Added successfully"
│    ├─ finish()
│    └─ Return to Dashboard
│
└─→ NO:
     ├─ Catch exception
     ├─ Show Toast: "Error adding"
     └─ Stay in form (user can retry)

END
```

---

## 🔄 FLUX OPÉRATIONNEL - READ

```
START
  ↓
Dashboard visible
  ↓
User clicks "📋 View All Interventions"
  ↓
DashboardActivity opened
  ↓
InterventionListFragment loaded
  ↓
InterventionViewModel.loadInterventions()
  ↓
Launch Coroutine (IO thread)
  ↓
InterventionRepository.getAll()
  ↓
SQLite SELECT query
  ↓
Get List<Intervention>
  ↓
postValue(list) - Back to Main Thread
  ↓
LiveData observer triggered
  ↓
InterventionAdapter.updateList(newList)
  ↓
RecyclerView refreshed
  ↓
All interventions displayed
  ↓
User sees:
┌──────────────────────────┐
│ Intervention 1           │
│ Date | Status            │
│ [Edit] [Delete]          │
├──────────────────────────┤
│ Intervention 2           │
│ Date | Status            │
│ [Edit] [Delete]          │
└──────────────────────────┘

END
```

---

## 🔄 FLUX OPÉRATIONNEL - UPDATE

```
START
  ↓
Intervention list visible
  ↓
User clicks "Edit" on intervention
  ↓
Intent launched with intervention data
  ├─ intervention_id
  ├─ title
  ├─ description
  ├─ status
  ├─ priority
  └─ date
  ↓
EditInterventionActivity opened
  ↓
Get data from Intent
  ↓
Populate form with current values
┌──────────────────────────┐
│ Title: [ABC...]          │
│ Desc:  [XYZ...]          │
│ Status:[In Progress ▼]   │
│ Prior: [Medium ▼]        │
│ [Cancel] [Update]        │
└──────────────────────────┘
  ↓
User modifies fields
  ↓
User clicks "Update"
  ↓
Create updated Intervention object
  ↓
Launch Coroutine (IO thread)
  ↓
InterventionRepository.update(intervention)
  ↓
SQLite UPDATE query
  ↓
Success?
├─→ YES:
│    ├─ Back to Main Thread
│    ├─ Show Toast: "Updated successfully"
│    ├─ finish()
│    └─ Return to list (list auto-refreshes)
│
└─→ NO:
     ├─ Catch exception
     ├─ Show Toast: "Error updating"
     └─ Stay in form

END
```

---

## 🔄 FLUX OPÉRATIONNEL - DELETE

```
START
  ↓
Intervention list visible
  ↓
User clicks "Delete" on intervention
  ↓
AlertDialog shown:
┌──────────────────────────┐
│ Delete Intervention?     │
│ Are you sure?            │
│                          │
│ [Delete]  [Cancel]       │
└──────────────────────────┘
  ↓
User choice?
├─→ CANCEL:
│    ├─ Dialog dismissed
│    ├─ Stay on list
│    └─ No changes
│
└─→ DELETE:
     ├─ Dialog dismissed
     ├─ Launch Coroutine (IO thread)
     ├─ InterventionRepository.delete(id)
     ├─ SQLite DELETE query
     ├─ Back to Main Thread
     ├─ Show Toast: "Deleted successfully"
     ├─ InterventionViewModel.loadInterventions()
     ├─ List refreshed automatically
     └─ Intervention removed

END
```

---

## 📦 ARCHITECTURE LAYERS

```
┌─────────────────────────────────────────────────┐
│          PRESENTATION LAYER (UI)                │
├─────────────────────────────────────────────────┤
│                                                 │
│  Activities:                                    │
│  ├─ MainActivity                                │
│  ├─ AddInterventionActivity                     │
│  ├─ EditInterventionActivity                    │
│  └─ DashboardActivity                           │
│                                                 │
│  Fragments:                                     │
│  ├─ DashboardFragment                           │
│  ├─ InterventionListFragment                    │
│  └─ EquipementFragment                          │
│                                                 │
│  Adapters:                                      │
│  ├─ InterventionAdapter                         │
│  └─ EquipementAdapter                           │
│                                                 │
└─────────────────────────────────────────────────┘
                      ↓
┌─────────────────────────────────────────────────┐
│        VIEWMODEL LAYER (Business Logic)         │
├─────────────────────────────────────────────────┤
│                                                 │
│  ├─ DashboardViewModel                          │
│  │  ├─ loadStatistics(context)                  │
│  │  └─ totalInterventions: LiveData<Int>        │
│  │                                              │
│  ├─ InterventionViewModel                       │
│  │  ├─ loadInterventions(context)               │
│  │  └─ interventions: LiveData<List>            │
│  │                                              │
│  └─ EquipementViewModel                         │
│     ├─ loadEquipements(context)                 │
│     └─ equipements: LiveData<List>              │
│                                                 │
│  Features:                                      │
│  ├─ Coroutines (Dispatchers.IO/Main)           │
│  ├─ LiveData observers                          │
│  ├─ Exception handling                          │
│  └─ Thread management                           │
│                                                 │
└─────────────────────────────────────────────────┘
                      ↓
┌─────────────────────────────────────────────────┐
│        REPOSITORY LAYER (Data Access)           │
├─────────────────────────────────────────────────┤
│                                                 │
│  ├─ InterventionRepository                      │
│  │  ├─ addIntervention()                        │
│  │  ├─ getAllInterventions()                    │
│  │  ├─ updateIntervention()                     │
│  │  └─ deleteIntervention()                     │
│  │                                              │
│  ├─ EquipementRepository                        │
│  │  ├─ addEquipement()                          │
│  │  ├─ getAllEquipements()                      │
│  │  ├─ updateEquipement()                       │
│  │  └─ deleteEquipement()                       │
│  │                                              │
│  └─ UserRepository                              │
│     ├─ addUser()                                │
│     ├─ getAllUsers()                            │
│     └─ ...                                      │
│                                                 │
└─────────────────────────────────────────────────┘
                      ↓
┌─────────────────────────────────────────────────┐
│        DATABASE LAYER (Data Storage)            │
├─────────────────────────────────────────────────┤
│                                                 │
│  DatabaseHelper (SQLite)                        │
│                                                 │
│  Tables:                                        │
│  ├─ interventions                               │
│  │  ├─ id, title, description                   │
│  │  ├─ equipment_id, technician_id              │
│  │  ├─ date, priority, status                   │
│  │  └─ (PRIMARY KEY on id)                      │
│  │                                              │
│  ├─ equipements                                 │
│  │  ├─ id, name, type                           │
│  │  ├─ location, status, description            │
│  │  └─ (PRIMARY KEY on id)                      │
│  │                                              │
│  └─ users                                       │
│     ├─ id, name, email, role                    │
│     └─ (PRIMARY KEY on id)                      │
│                                                 │
│  File: ocp_intervention.db                      │
│                                                 │
└─────────────────────────────────────────────────┘
```

---

## 🎯 DATA FLOW - CREATE

```
User Input (Form)
     ↓
Intervention Object
     ↓
AddInterventionActivity
     ↓
Coroutine (IO Thread)
     ↓
InterventionRepository.add()
     ↓
DatabaseHelper
     ↓
SQLite INSERT
     ↓
Success: Back to Main
     ↓
Toast Notification
     ↓
finish() → Dashboard
```

---

## 🎯 DATA FLOW - READ

```
InterventionViewModel.load()
     ↓
Coroutine (IO Thread)
     ↓
InterventionRepository.getAll()
     ↓
DatabaseHelper
     ↓
SQLite SELECT
     ↓
List<Intervention>
     ↓
postValue() → Main Thread
     ↓
LiveData Observer
     ↓
InterventionAdapter.update()
     ↓
RecyclerView Display
```

---

## 🎯 DATA FLOW - UPDATE

```
Edit Button Click
     ↓
EditInterventionActivity
     ↓
Intent Data (Intervention details)
     ↓
User Edits Form
     ↓
Update Button Click
     ↓
Coroutine (IO Thread)
     ↓
InterventionRepository.update()
     ↓
DatabaseHelper
     ↓
SQLite UPDATE
     ↓
Success: Back to Main
     ↓
finish() → List
     ↓
Auto-refresh triggered
```

---

## 🎯 DATA FLOW - DELETE

```
Delete Button Click
     ↓
AlertDialog Confirm
     ↓
User Clicks YES
     ↓
Coroutine (IO Thread)
     ↓
InterventionRepository.delete()
     ↓
DatabaseHelper
     ↓
SQLite DELETE
     ↓
Success: Back to Main
     ↓
Toast "Deleted"
     ↓
ViewModel.loadInterventions()
     ↓
List Auto-refreshed
```

---

## 🔌 COMPONENT INTERACTIONS

```
Dashboard Fragment
    │
    ├── Button Click
    │   ├─→ Add New → AddInterventionActivity
    │   ├─→ View All → DashboardActivity (with InterventionListFragment)
    │   └─→ Equipements → EquipementActivity
    │
    └── LiveData Observer
        ├─ totalInterventions
        ├─ completedInterventions
        └─ pendingInterventions

InterventionListFragment
    │
    ├── RecyclerView
    │   └─ InterventionAdapter
    │       ├─ onEdit() callback
    │       │   └─ Launch EditInterventionActivity
    │       │
    │       └─ onDelete() callback
    │           └─ Show AlertDialog
    │               └─ Confirm deletion
    │
    └── ViewModel
        └─ loadInterventions()
            └─ Update LiveData

EditInterventionActivity
    │
    ├── Get Intent Data
    ├── Populate Form
    └─ Update Button
        └─ Save to DB
            └─ Toast & finish()
```

---

## 📊 STATE DIAGRAM

```
                         ┌─────────────────┐
                         │   APP STARTED   │
                         └────────┬────────┘
                                  ↓
                      ┌──────────────────────┐
                      │  MainActivity        │
                      │ (DashboardFragment)  │
                      └──────┬───────┬───────┘
                             │       │
                    ┌────────┘       └────────┐
                    ↓                         ↓
        ┌──────────────────────┐  ┌──────────────────┐
        │  Add Intervention    │  │ View List        │
        │  Activity            │  │ Activity         │
        └─────────┬────────────┘  └────────┬─────────┘
                  ↓                        ↓
        ┌──────────────────────┐  ┌──────────────────┐
        │  Form Filled         │  │ Item Selected    │
        │  Save Button         │  │ (Edit/Delete)    │
        └─────────┬────────────┘  └────────┬─────────┘
                  ↓                        ↓
        ┌──────────────────────┐  ┌──────────────────┐
        │  Save to DB          │  │ Edit Activity    │
        │  Toast Confirmation  │  │ or Delete Dialog │
        └─────────┬────────────┘  └────────┬─────────┘
                  ↓                        ↓
        ┌──────────────────────┐  ┌──────────────────┐
        │  Return to Dashboard │  │ Update/Delete    │
        │  List Auto-Refresh   │  │ Confirm/Cancel   │
        └─────────┬────────────┘  └────────┬─────────┘
                  │                        │
                  └────────────┬───────────┘
                               ↓
                    ┌──────────────────────┐
                    │  Dashboard Updated   │
                    │  Statistics Changed  │
                    └──────────────────────┘
```

---

**Diagrammes créés le**: 16 Mars 2026  
**Status**: ✅ Architecture Complète

