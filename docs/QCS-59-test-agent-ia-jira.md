# QCS-59 - Test de l'agent IA connecté à Jira

## Contexte

Le ticket QCS-59 a le statut « En cours ». Sa description est : « agent ia – test mon agent ia jira ».
Le ticket ne précise ni périmètre ni objectifs détaillés. Ce document sert à suivre le test et à en consigner le résultat.

## Critères d'acceptation

- [ ] L'agent IA peut lire le ticket QCS-59 et en récupérer la description et le statut.
- [ ] L'agent IA fournit une analyse cohérente avec le contenu du ticket, sans ajouter d'informations qui n'y figurent pas.
- [ ] Le test de l'agent IA avec Jira est exécuté et son résultat est constaté (réussite ou échec clairement indiqué).
- [ ] Les erreurs éventuelles (ticket inexistant, action en échec) sont signalées clairement.

## Tâches

- [ ] Clarifier le périmètre et les objectifs du test avec le demandeur.
- [ ] Vérifier la connexion entre l'agent IA et Jira (accès et droits sur le ticket).
- [ ] Tester la lecture du ticket QCS-59 (description et statut).
- [ ] Tester l'analyse du ticket : résumé, critères d'acceptation et découpage en tâches.
- [ ] Vérifier la gestion des erreurs (ticket inexistant, échec d'action).
- [ ] Documenter les résultats et mettre à jour le ticket Jira.

## Scénarios de test

| # | Scénario | Résultat attendu | Résultat constaté |
|---|----------|------------------|-------------------|
| 1 | Lecture du ticket QCS-59 | Description et statut (« En cours ») récupérés | À renseigner |
| 2 | Analyse du ticket QCS-59 | Résumé, critères et tâches cohérents avec le ticket, sans information inventée | À renseigner |
| 3 | Lecture d'un ticket inexistant | Erreur explicite, sans contenu inventé | À renseigner |
| 4 | Action en échec (droits insuffisants ou Jira indisponible) | Échec signalé clairement | À renseigner |

## Résultat global

À renseigner après exécution : RÉUSSITE ou ÉCHEC, avec les détails.

## Points à clarifier avec le demandeur

- Quel est le périmètre exact du test (lecture seule, ou aussi écriture dans Jira) ?
- Un changement de code est-il attendu dans l'application (par exemple un endpoint de santé) ? Le dépôt ne contient aujourd'hui aucune intégration Jira.
