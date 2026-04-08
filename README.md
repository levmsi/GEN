Quentin LE GUERANNIC              
Lotyé NASSOURY 
Lucas YVIN                
Enzo ROLANDIN 
Célestin ROY                                   
Igore KOUAMEN


# 📊 Projet Génie Logiciel : Moteur Géométrique SVG & Visualisation de Données

---

## Fonctionnalités Principales

Le projet est divisé en deux packages principaux :

### 1. Moteur Géométrique (`fr.univrennes.istic.l2gen.geometrie`)
Une API robuste pour créer et manipuler des formes géométriques.
Formes supportées :** Point, Ligne, Triangle, Rectangle, Carre, Cercle, Polygone, Secteur, Pentagone.
Transformations (Immutabilité) :** Déplacement (`deplacer`), redimensionnement (`redimensionner`), rotation (`tourner`), alignement et colorisation .
Pattern Composite :** La classe `Groupe` permet d'assembler des formes et d'appliquer des transformations à l'ensemble de manière transparente.
Rendu SVG :** Chaque forme implémente le contrat `enSVG()` pour générer sa propre balise XML polymorphique.

### 2. Visualisation de Données (`fr.univrennes.istic.l2gen.visustats`)
Un outil de génération de graphiques reposant sur le moteur géométrique.
Types de diagrammes :** Diagramme en Barres (`DiagBarres`), Diagramme en Colonnes (`DiagColonnes`), et Diagramme en Camembert (`DiagCamemberts`) .
Agencement intelligent :** Utilisation de la classe `Faisceau` pour empiler ou aligner les données.
Génération dynamique :** Lecture de données depuis un fichier CSV (ex: Émissions de CO2) pour produire une page HTML/SVG prête à être affichée dans un navigateur .

---

## Concepts de Génie Logiciel Appliqués

Ce projet met en pratique des concepts fondamentaux d'architecture et de qualité logicielle :
Développement Orienté Objet :** Encapsulation, Polymorphisme (via l'interface `IForme`), et Immutabilité.
Test Driven Development (TDD) :** Développement piloté par les tests avec JUnit 4. Les tests ont été écrits avant le code pour garantir l'absence de régression .
Conception par Contrat (DbC) :** Utilisation stricte des préconditions (`@requires`) et postconditions (`@ensures`) dans la Javadoc. Implémentation de programmation défensive (`IllegalArgumentException`) validée par des tests aux limites .
Travail Collaboratif :** Gestion de version avancée avec Git et GitLab (Branches, Merge, résolution de conflits).

---

## 📁 Structure du Projet

📂 tp-gen
 ┣ 📂 lib
 ┣ 📂 src/fr/univrennes/istic/l2gen
 ┃ ┣ 📂 geometrie      # Classes du moteur 2D (IForme, Triangle, Groupe...)
 ┃ ┣ 📂 visustats      # Classes des graphiques (IDataVisualiseur, Camembert...)
 ┃ ┗ 📜 App.java         # Démonstrateur principal (Lecture CSV -> SVG)
 ┣ 📂 test/fr/univrennes/istic/l2gen
 ┃ ┣ 📂 geometrie      # Tests unitaires JUnit (TDD)
 ┃ ┣ 📂 visustats      # Tests unitaires JUnit (TDD)
 ┃ ┗ 📜 Test.java      # Tests unitaires
 ┣ 📜 Camembert.svg    # Rendu SVG Camembert
 ┣ 📜 Formes.svg       # Rendu SVG Formes
 ┣ 📜 README.md        # README
 ┗ 📜 README.txt       # README

 DIAGRAMME UML :

https://mermaid.live/edit#pako:eNrtW_1u2zgSfxXBuN7ZWzvYfF0bo1dAsZ2Pwo4N2ym6dzkUtMTY7EmilpICZ7vN82yeIy92Q4qSKImynaQpstjkD0cSfySHw98MhyPqa82iNq61a5aDgqBL0Jwh98Iz4O_VK-NfG_-lVczRyPi7cX764DaEIIbp-8bX-AH_e-0i4tUnISPe_D__NRCbB42_GVeU2DHm24Wn1j7CHg4ZHgHcIj5ysNpWq0MdyozOsD8cfz48_gwSVxSOzLNeHyAVxSc9s9sbV9Udnw7M8S9V3Z5Pp8Oz6qanvU_TzwPz9Gxl-fm0163qYDjOy_ZhjGxCD6MwpJ7B-PVH4jh4JaKL_XAlYIznhHoqZIqX4RHBjm2Ey7BPLeSQAIUAmiASELW7eDIN30EWXlDHxsy0wgg7la3BbC4HxFtdjpZqeYe6M3pIlzdxZzeGxR9Mr318SLC3HjmJ2CWId4JmG2BDGGcQkl8jvJkIxwz5iyK8j2bYMRz-O8ZB5OKT0HUqAKcummPTx8yKFEQfhLiZMuQFyOKKvzFs6nkYB8cOnYEpBIpVleyk3lBashZgZ5h14-qnHgkJr19vKIYngHNohmE2Rr5PWXgyHfTLmEvKLMyG0RVmYcTwGboicxTiiNWPCNjnAobJL0r1LIYxGyEPOx2AzykjWPoBIyQge8P4IEqLVYSeUiTwhCPFwyJSsDqHbBozSh2MPCPADhZa9Hh1hf_FRlImwsgzWhZRCRkyT0ZC7AZQpUgTpWaAw8gfZWbSp3NilRUsYH1yhc99GzTFacCnRTNdLg5BceYHGrERw1ckiFIrrev1L5jWQS52ZzB9XexSAB5Gl5cw7bYofLCrPuZCCiJMPh7nXL5kVdptYrb1MsPD7IZ3Fne-oinQ5hwH3GF8t8akq7h_ey0bODaPwP1FH-VUcKsYIF9yoWn0KXccDPuIAeehnaZBvNAIaYicQouV2uVWqVNvLwSbZESUrxG-aaiGB9YKv-kzIBXjzqyzoNzR66f8YSHFcW846E3Hp71HxhSnR5S5uVDg3TvQIxYT9_69ohsLezA24PiIAkAt4EsswSzjt0UjB9QLNhw3r4BtLBY3VrdpNAMfZy-bRnJ5rcUHFiO-sEM-v16jTD478h2uZlbXNIA9sKG6ptYCRcLVNmT_SpHDfby-CGybuNgLhPtLR-Fno_B1owjBrXA4HwHy5tylq5gCQYWCc9GZbHtZfnSt9CLqJSJlEl03VHX8CtYU1IezL-DDDTprJG5dwfhOFNRjIfzydItSTScl4FKnv-vCw8LQTYfMPQwKDvOUxB4s-0y4Y5WUJ-b5NLs7NCfZTXc8PJ32svtj87xz0tN22kGM5aPhePAx48s6t2ioCdok6SsLwIUQNXJMuaBoR0hSV3tPFcw7bZSg5XmorPA87Jd4NsghJvIvYMkdiEOd-1CLoetcHPUwbr2O-13FDtYow6XJ6zH3oA8sycjdhDw59_Gnp87q0dyPOH3uBnO8EWGI0P2NIZzkaldSyZzXomkpM0yWrU4y-kJBH2xCXQhdsiUgH_4WULrRFyrMcRiDeeCtDCQPMfkIAFCg1_NwW3-JsMO5ntMC7UwGLknlns__BY93UUlvGROD58HElzj3RxFuDCGoQN1jgZQilwvkMJ8mLkslXbWkStHSeylRQ9uONsbboIWXKO7H83QCswbd__AwLmmtuLQnj5mlDEkKuTLm41Kld6LV7I5ZDU1rpZBw8yaUFb00a7yMWRUlnVgZOo68sP9J2G_aNokTus5KQ-A5XJ2z9mkg6pc5ekm9cEJ-0wSmIqm8iYno_LEQZBXVk36z9JzIdpeayMu_efUWUAL5-NOgrybJdZnRl3DiR7npKSNV0YS_XX60U360-zTRQyJYwrbtppHIkF7tNnQVEoZvZxTPLpc72dPscrmbPc01qlLixbU-C8YeMxr5mm1-XOUG3BD8U99NxhXqcTnMRAzQ7JskxLjU7YBEUboBkp0pkCti61WMROKB1ZUsLUovs8QjmRXHHU-Q6xMHs54j4MEmraR3AX_PI2lRavjFxT49YV-9gu2aI2YAeHt3S927W5BbwiTb3v2-tSWz6W2DuL5zd8vnVAeKE6NrUNI-1qDiXNkaUJrcWIPL9qRrgMmmYA0sDpnWgZKVS4OLf6UmLmrbFzXjp1YLrn6CK9lIG3jthQQn5I-noNV6L1eXNo9wgrs_bNmm1H41INNCNSZRQDUiHnt1eTxxxTEl2CDO08TQdPo2Qqf6VNG7OvRjXsF2Px498uVrbxkyJLTYNadm7k20PGdyRKxF5sAMa4Fd4kGYWXopnZprxpkkKkpBuQ5ki_xYxCCKV9xyqYf4uZTq8ivEvekR9SwQEpfLLdBz5GkKwmsfi5NQ5aIgPjQwxQxCKy_nqmJEwWUW1tQB5fqMX8QHuREjXzpjWVivPBWUnXUhgTgRlu4DPOrmH_gD4ik3aJltGeTRjPQBH9hg1ezFo-QLllKmE9Ph51iaRocRWOoxsN2w4stMcItREgTIC3OHDuLTK9TjB44I63ln1J2x9OxQPJtQobi2ZFW6QJcR5WEvqSsMAlMon7koMlERd5N3u6Px6afsbnI-PjI7vc_T3nicOwLYGQ4G52fKi14wpV6lDNLiTM_mJMDsQecpC2bL3YtqZdy9REFLdCiVmCclr6Aoo21EIeEnXHTYra33hcZT8GN818fTyflkak4njz0-AoRAyhGdTQ6SoDn2rDgkKtQux7HynF3CNSyOEoZhGhjCPMWsDVa25mDo01YDQflkdbUAh0M_NsK0Io0fVNUreCN-ePiQr8Y5V9RSzwwVg__kTGQ61qCISIZ-A2ExeIvyyxhlfOkBQS0qRDOZbVN3GZnQ-VOFz2167hXeb8K6lgfC02uBKmybHkCFlTsADU_4UWVQ5-ZMWcGDldvI78KS9WR9rQ7qeTNpI5dUuV-7787xXrxdseNbsU-s3BKv2e99n53tQ43l3ltYnRUlR1C_ix2VaLRxqiYvywv9X-j_5PRP6faIN5Uy0TAX_3Sv34P4rZ72iIhMCXA7EhdB7ryiFE7_6lvI0dDi173R1B0bka8v87n6TI-M8o8yRDYx7eeeDHja3OKfPW9YaYXFj9IQCSyMok18dcazrhDshm890Xruvk46yTlhxbMGyPWdQhpdesTk1fYSf8recy_xL5VHNrC1wCI_kGzExb7ZQnHSuxRWvqSunz51XdqjipyrsjPTZF0lld79Dlv1HHJxd8t37utaTmN5Xea3ulYWu1RmgvOp9sThr0kwp2ZWwMXIQtfFFGuW6bao69Pg7tZIE8mpAPeolAqj1uFXabo_V-VRKdreqHfWNc86vYlx3B8emv3ewzMe_PNbno4ppH8K6ZsEVf7ctg3OApyKVEKpWNt0nAaGKC4Qucm72yTG1NfP547axqW42rh64cuotjG_u_Xu_hAtGAziSPlNZQGXr8o_WWvDzLkI4k7R9Tz5qDMoVudYXrtEfqlSw_kHYtYCDM7iiWiDzr5gflwDiAU-LCDQTq1ZmzNi19ohi3Cz5mLmIn5bEyvKRS1cgOe9qLXh0kbsfxe1C-8b1PGR929K3aQaMG--qLUvkRPAXSS-FpQffqcQEVnDRtgLa-3t_Z9FG7X219qy1m5t7-7vbh3sbb892Nvf3d7Zb9au4enBwd7Wz3sHB2_fvDnYOfjn27ffmrXfRK87W2_ebO_t722_2dnb294_2Pv2f1ZineI