# Stratégie Fetch et Cascade - AutoLoc

Ce document présente les choix de chargement (FetchType) et de propagation (CascadeType)
utilisés pour les associations JPA du projet AutoLoc.

## 1. Contrat → Paiement

| Élément | Choix |
|---|---|
| Association | @OneToMany / @ManyToOne |
| Fetch | LAZY |
| Cascade | ALL |
| orphanRemoval | true |

### Justification

Un paiement n'existe que s'il est rattaché à un contrat.

Le chargement est configuré en LAZY afin d'éviter de charger automatiquement tous les paiements
à chaque fois qu'un contrat est récupéré.

CascadeType.ALL permet de propager les opérations de sauvegarde, modification et suppression
du contrat vers ses paiements.

orphanRemoval = true permet également de supprimer automatiquement un paiement de la base
lorsqu'il est retiré de la collection des paiements du contrat.

---

## 2. Agence → Vehicule

| Élément | Choix |
|---|---|
| Association | @OneToMany / @ManyToOne |
| Fetch | LAZY |
| Cascade | Aucune |

### Justification

Une agence peut gérer plusieurs véhicules, tandis qu'un véhicule appartient à une agence.

Le chargement est configuré en LAZY afin de ne pas charger automatiquement tous les véhicules
lors de la récupération d'une agence.

Aucune cascade n'est utilisée car un véhicule peut continuer à exister indépendamment
de l'agence.

---

## 3. Agence → Employe

| Élément | Choix |
|---|---|
| Association | @OneToMany / @ManyToOne |
| Fetch | LAZY |
| Cascade | Aucune |

### Justification

Une agence peut contenir plusieurs employés et chaque employé est rattaché à une agence.

Le chargement est réalisé en LAZY afin d'éviter de charger automatiquement tous les employés
lors de la lecture d'une agence.

Aucune cascade n'est appliquée.

---

## 4. Vehicule ↔ Equipement

| Élément | Choix |
|---|---|
| Association | @ManyToMany |
| Fetch | LAZY |
| Cascade | Aucune |
| Collection | Set |

### Justification

Un véhicule peut posséder plusieurs équipements et un équipement peut être utilisé
par plusieurs véhicules.

Le chargement est configuré en LAZY afin de ne charger les équipements que lorsqu'ils sont nécessaires.

Aucune cascade n'est utilisée car les équipements sont partagés entre plusieurs véhicules
et peuvent exister indépendamment d'un véhicule particulier.

Un Set est utilisé afin d'éviter les doublons dans la collection.

La relation est matérialisée en base par la table de jointure :

vehicule_equipement

---

## 5. Client → Reservation

| Élément | Choix |
|---|---|
| Association | @OneToMany / @ManyToOne |
| Fetch | LAZY |
| Cascade | PERSIST |

### Justification

Un client peut effectuer plusieurs réservations et une réservation appartient à un seul client.

Le chargement est configuré en LAZY afin de ne pas charger automatiquement toutes les réservations
d'un client.

CascadeType.PERSIST permet d'enregistrer automatiquement les nouvelles réservations
lors de l'enregistrement d'un client.

---

## 6. Reservation → Vehicule

| Élément | Choix |
|---|---|
| Association | @ManyToOne |
| Fetch | LAZY |
| Cascade | Aucune |

### Justification

Plusieurs réservations peuvent concerner le même véhicule.

Le chargement est configuré en LAZY afin d'éviter de charger systématiquement
les informations du véhicule avec chaque réservation.

Aucune cascade n'est appliquée car le cycle de vie du véhicule est indépendant
de celui d'une réservation.

---

## 7. Reservation ↔ Contrat

| Élément | Choix |
|---|---|
| Association | @OneToOne |
| Fetch | LAZY |
| Cascade | ALL côté Reservation |
| Côté propriétaire | Contrat |

### Justification

Une réservation possède un contrat associé.

Le chargement est configuré en LAZY afin de ne charger le contrat que lorsqu'il est nécessaire.

CascadeType.ALL est appliqué du côté Reservation afin de propager les opérations
de cycle de vie vers le contrat.

Le côté propriétaire de la relation est Contrat, car la clé étrangère de la réservation
est portée par la table contrat.

---

## 8. Vehicule → Maintenance

| Élément | Choix |
|---|---|
| Association | @OneToMany / @ManyToOne |
| Fetch | LAZY |
| Cascade | PERSIST |

### Justification

Un véhicule peut avoir plusieurs opérations de maintenance.

Le chargement est configuré en LAZY afin de ne pas charger automatiquement tout l'historique
des maintenances lors de la récupération d'un véhicule.

CascadeType.PERSIST permet d'enregistrer automatiquement une nouvelle maintenance
lorsqu'elle est ajoutée au véhicule.

---

# Synthèse

| Association | Fetch | Cascade |
|---|---|---|
| Contrat → Paiement | LAZY | ALL + orphanRemoval |
| Agence → Vehicule | LAZY | Aucune |
| Agence → Employe | LAZY | Aucune |
| Vehicule ↔ Equipement | LAZY | Aucune |
| Client → Reservation | LAZY | PERSIST |
| Reservation → Vehicule | LAZY | Aucune |
| Reservation ↔ Contrat | LAZY | ALL côté Reservation |
| Vehicule → Maintenance | LAZY | PERSIST |

L'utilisation majoritaire de FetchType.LAZY permet de limiter les chargements inutiles
et d'améliorer les performances de l'application.

Les stratégies de cascade ont été choisies en fonction du cycle de vie des entités
et des dépendances métier entre les objets.