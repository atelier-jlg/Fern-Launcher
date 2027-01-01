# CLAUDE.md — Interface Fairphone (Jules)

Tu reprends un projet en cours. Lis tout avant de proposer quoi que ce soit.

**Important : tous les designs décrits ici sont encore expérimentaux.** Rien n'est figé. Couleurs, mises en page, widgets et organisation des apps sont des pistes de travail validées « pour l'instant », pas une version finale. Tu peux les remettre en question si tu as une meilleure idée, en expliquant pourquoi.

## Façon de travailler
- On parle en français, ton décontracté. Réponses concises, structurées, avec le raisonnement.
- J'avance par itérations : tu proposes, je réagis, on ajuste.
- J'apprécie qu'on me contredise franchement si une idée ne tient pas (lisibilité, faisabilité technique, cohérence).
- Pose-moi des questions quand un choix m'appartient.

## Matériel et outils
- **Téléphone** : Fairphone 6 sous /e/OS (sans Google, avec microG). Écran 6,31", 1116 × 2484 px, environ 412 × 916 dp.
- **Personnalisable** : écran d'accueil, tiroir d'apps, widgets, icônes, fond d'écran. Pas l'écran de verrouillage, les notifications ni les réglages rapides.
- **Outils actuels** :
  - **Total Launcher** : placement libre, textes dynamiques pour l'heure, la date et la météo, polices TTF.
  - **Renkin** : pack d'icônes généré à partir d'Arcticons. Plaques de couleur rondes, une couleur par app.
  - **Material Photo Widget** : photos et stickers PNG.
  - **Widgets perso** : prévus en Jetpack Glance. **Réflexion en cours** : coder plutôt mon propre lanceur en Kotlin + Compose. Les widgets deviendraient des composants natifs, sans les limites de Glance (pas de police perso, pas d'animation).
- **Agenda** : j'utilise Proton Calendar, qui ne se synchronise pas avec l'agenda Android. Piste retenue : lien de partage ICS de Proton + ICSx⁵ (lecture seule).

## Mes goûts
- Ambiance botanique, nocturne et chaleureuse : verts profonds, crème, touches de rouge carmin, détails mignons.
- Rendu illustré. Mon fond d'écran actuel est en **pixel art** : jungle de nuit, cascade, ruines, fleurs bordeaux. Le style de départ était plutôt estampe ou sérigraphie.
- Formes douces : cartes arrondies, pilules, plaques d'icônes rondes, découpe en vague.
- Ton sur ton, contraste maîtrisé, rien de criard. Lisible d'un coup d'œil, y compris en extérieur.
- J'aime l'aération : peu d'apps par zone, et de la place pour des **stickers de ce qui me tient à cœur** (mon chat, mes proches).
- J'aime bien l'**orange / ocre**, mais il ne fonctionnait pas dans ce thème : je l'ai remplacé ici par un **vert pistache** clair et mignon. (L'orange reste possible dans d'autres thèmes.)

## Ce qu'on a fait jusqu'ici
1. **Pistes de départ** : plusieurs essais (nuancier sombre, taupe cosy, estampe claire). J'ai retenu une **fusion « nuancier + estampe »**, déclinée en sombre. C'est la piste de travail actuelle.
2. **Fonds d'écran** : deux couches.
   - Dessous, un fond topographique vert-bleu très sombre (lignes de niveau, léger vignettage).
   - Dessus, un PNG transparent en pixel art, détouré par une vague. Il prend environ 29 % de la hauteur sur l'accueil et 21 % sur les autres pages.
3. **Organisation en pages** :
   - **Accueil** : horloge « 09:41 » avec les minutes en rose, date et météo, widget Contexte, widget Musique, 4 favoris (WhatsApp, Instagram, Curve, dossier Proton), un sticker du chat posé sur la vague.
   - **Page 2 · Journée** : packs Organisation, Travail, Études.
   - **Page 3 · Pratique** : packs Argent, Déplacements, Courses, Urgence.
   - **Page 4 · Les miens** : un mur de stickers (chat, proches) et le widget Carnet.
   - **Dans chaque pack** : 4 apps maximum en grille 2×2, sur une carte arrondie. Les stickers sont disposés en quinconce entre les packs.
   - **Dock fixe** : Appels (Fil), SMS (Fil), Signal, Appareil photo, bouton du tiroir.
   - **Tiroir** : toutes les apps rangées par sections. Le dossier « Perso & système » reste discret en bas.
4. **Guide des icônes (Renkin)** : plaque ronde pleine, picto à 70 %, sans contour ni ombre, une couleur par famille :
   - Communication & mail : vert forêt #186348, trait crème
   - Social : carmin #8E2733, trait crème
   - Urgence : rose #EC9AA0, trait bordeaux #5A1520
   - Organisation, travail & fichiers : crème #EFE5CF, trait vert nuit
   - Argent & courses : pistache #BFE3A3, trait vert nuit #14241B
   - Admin & sécurité : vert sombre #35553F, trait crème
   - Photo, musique & loisirs : sauge #9DB384, trait vert nuit
   - Dehors, maison & web : olive #56633C, trait crème
5. **Widgets perso imaginés** (avec plusieurs états chacun) :
   - **Contexte** : matin, journée et soir (cours, révisions, coucher du soleil, note du jour).
   - **Alternance** : compte à rebours école ESB ou entreprise VINCI, frise des semaines.
   - **Révisions** : cartes AnkiDroid à réviser ; un lotus s'ouvre quand tout est fait.
   - **Ciel** : arc du soleil le jour, phase de lune et lien vers Stellarium la nuit.
   - **Carnet du jour** : humeur de la graine à la fleur, 3 habitudes, note vers Obsidian.
   - **Musique en estampe** : pochette recolorée en deux tons carmin et rose.
6. **Charte « Estampe nuit »** (provisoire) :
   - Fonds : Nuit #14241B, cartes Mousse #1E3427.
   - Textes : Crème #EFE5CF, Lichen #B5C2A5 pour le secondaire.
   - Accents : rose carmin #EC9AA0, carmin #8E2733, vert forêt #186348, pistache #BFE3A3.
   - Police unique : **Bricolage Grotesque**, étroite et ExtraBold pour les chiffres et titres, normale pour le texte.
   - Grille 4 dp, marges 20 dp, rayon des cartes 28 dp, cibles tactiles ≥ 44 dp.
   - Textes : tutoiement, libellés en capitales, point médian « · » comme séparateur.

## Points ouverts
- **Couleurs à recaler sur le fond pixel art** : les surfaces de la charte tirent vers le vert-jaune alors que le fond tire vers le vert-bleu. Proposition non encore validée : Nuit #0E1A1A, cartes #12201F à 85 %, séparateurs #2C4441.
- **Trait de la vague** : actuellement gris-bleu #98A0A8, à passer peut-être en crème ou en Lichen.
- **Charte à mettre à jour** : elle parle encore d'« estampe », alors que les visuels sont en pixel art.
- ~~**Réalisation**~~ : tranché, on code notre propre lanceur (voir « Projet Fern Launcher » plus bas).
- ~~**Rotation dans Total Launcher**~~ : sans objet (Compose gère la rotation des éléments).

## Ce que j'attends de toi
Voir les issues ou la demande de la session. Les couleurs, tailles et polices de référence sont dans `design/design-tokens.json`, et les fonds d'écran dans `design/assets/`.

---

# Projet Fern Launcher

## Décisions prises
- **Lanceur maison** en Kotlin + Jetpack Compose. On abandonne Total Launcher et Glance.
- **Priorité absolue : la logique.** Au minimum toutes les fonctions gratuites de Phi Launcher, sans accroc.
  Ce que Jules utilise vraiment dans Phi : **glisser ↓ = recherche**, **glisser ↑ = tiroir**, et les **widgets**.
- **Pour Jules seulement**, mais avec des **thèmes** modifiables dans un onglet **Paramètres** (obligatoire),
  exportables en fichier pour les **partager avec des proches**.
- **Stickers** : PNG faits maison par Jules, importés dans l'appli.
- **Installation** : APK téléchargé sur un Drive puis installé à la main. Les versions doivent être clairement numérotées.
- **iOS** : impossible (Apple interdit les lanceurs tiers). Pas de compromis d'architecture pour ça.
- **Nom** : « Fern Launcher ». Identifiant Android : `com.atelierjlg.fern` (ne doit plus jamais changer).

## Niveau de Jules
Débutant complet en Kotlin/Android. Connaît Python, HTML/CSS, un peu de C# (Arduino).
→ Code commenté en français, explications pédagogiques, analogies Python/HTML quand ça aide.

## Architecture (à garder simple)
```
app/src/main/java/com/atelierjlg/fern/
├── MainActivity.kt          l'unique écran (catégorie HOME), applique le thème
├── LauncherViewModel.kt     l'état et toutes les actions (le « cerveau »)
├── apps/                    liste des applis (LauncherApps), AppIndex (renommées/masquées), recherche, tiroir
├── data/                    LauncherConfig (tout est là, en JSON), ConfigEdits (fonctions pures testées),
│                            ConfigStore (fichier fern-config.json), DefaultLayout, ThemeData
├── search/                  calculatrice, contacts / agenda / raccourcis
├── system/                  accessibilité (verrouiller), notifications (musique), actions système
├── widgets/                 hôte des widgets Android, musique en cours, calculs soleil/lune
└── ui/
    ├── LauncherRoot.kt      empile : accueil, tiroir (bas), recherche (haut), Paramètres, sélecteur
    ├── home/                pages, blocs (packs, rangées, horloge), dock, mode édition, roue d'applis
    ├── drawer/              tiroir, panneau de recherche, résultats
    ├── settings/            onglet Paramètres (thème, Spaces, Focus, gestes, recherche, tiroir, lieu, sauvegarde)
    ├── widgets/             widgets maison (Ciel, Musique, Contexte) + affichage des widgets Android
    ├── common/              petits composants réutilisés (icône, pilule, dialogues, sélecteur d'applis)
    └── theme/               FernColors, FernType (Bricolage Grotesque)
```
- **Toute la configuration** vit dans `LauncherConfig` (JSON). Chaque champ a une valeur par défaut :
  ajouter un champ ne casse jamais un ancien fichier. Modifications = fonctions pures dans `ConfigEdits.kt`,
  avec tests dans `app/src/test`.
- Les couleurs passent **toujours** par `Fern.colors.xxx`, jamais en dur : elles viennent du thème actif.
- Police : `res/font/bricolage_grotesque.ttf` (variable : graisse + largeur 75–100 %). Licence OFL dans `design/`.

## Versions
- Numéro dans `gradle.properties` : `fernVersionName` (lisible) et `fernVersionCode` (entier, toujours croissant).
- Chaque version a une entrée dans `CHANGELOG.md`.
- APK produit : `fern-launcher-vX.Y.Z-release.apk`. Version visible en bas du tiroir (et plus tard dans Paramètres → À propos).
- Release : automatique. À chaque push sur la branche avec un `fernVersionName` pas encore publié, la CI crée le
  tag `vX.Y.Z` et la Release avec l'APK signé (le proxy des sessions cloud refuse de pousser des tags).
  Ensuite : télécharger l'APK de la Release et l'envoyer à Jules (il ne peut pas dézipper sur son téléphone).
- Signature : secrets GitHub `FERN_KEYSTORE_BASE64` + `FERN_KEYSTORE_PASSWORD` (alias `fern`). Même clé pour toujours,
  sinon Android refuse les mises à jour. Jules garde la clé `.jks` en lieu sûr ; elle n'est jamais dans le dépôt.

## Compiler
- La CI GitHub (`.github/workflows/build.yml`) compile à chaque push.
- Dans les sessions Claude Code cloud, `dl.google.com` (SDK Android) est bloqué par défaut : impossible de compiler
  localement, on s'appuie sur la CI. Pour compiler en local, autoriser `dl.google.com` dans le réseau de l'environnement.

## Feuille de route
1. ✅ Socle : projet, CI, APK numéroté, kit dans le dépôt. *(v0.1.x)*
2. ✅ Accueil : pages, dock, packs, mode édition dans l'appli. *(v0.2.0)*
3. ✅ Tiroir : grille/liste, A–Z, fréquence, masquer, renommer. *(v0.3.0)*
4. ✅ Recherche : panneau qui descend du haut, applis puis Firefox ; recherche étendue en option. *(v0.4.0)*
5. ✅ Gestes + roue d'applis + Paramètres + thèmes (export/import) + sauvegarde. *(v0.5.0)*
6. ✅ Spaces + planning + Focus. *(v0.6.0)*
7. ✅ Widgets : Ciel, Musique, Contexte, widgets Android. *(v0.7.0)*
8. ✅ Icônes : plaques par famille (Arcticons recoloré), packs d'icônes, familles dans le tiroir. *(v0.8.0)*
9. ✅ Demi-largeur (2 éléments côte à côte), espace vide, stickers en placement libre. *(v0.9.0)*
10. ✅ Lignes de 4 colonnes : éléments en 1/2/4 colonnes, espaces réglables, « + Appli ». *(v0.10.0)*
11. ✅ Widgets Alternance, Révisions (AnkiDroid, lotus), Carnet du jour (→ Obsidian). *(v0.11.0)*
12. ✅ Taille des widgets Android en cases ; calendrier d'alternance ESB 2026/27. *(v0.12.0 – v0.13.0)*
13. ✅ Widgets Cours du jour, Le chat, Météo (+ sous l'horloge), Plante, Pomodoro, Temps d'écran. *(v0.14.0)*
14. ✅ Liens web et PWA (raccourcis épinglés de Firefox, liens tapés ou partagés). *(v0.27.0)*
15. À venir : glisser-déposer des blocs au doigt ; idées de widgets non retenues pour l'instant :
    Naolib, Budget, Courses, Les miens.

## Applis sœurs : Fern Messages et Fern Contact (depuis le 2026-10-08)
- Remplacent **Fil** (SMS, `com.jules.fil`) et **Fil · Appels** (`com.jules.fil_appels`), deux applis Flutter de Jules.
  Décision : **réécriture en Kotlin + Compose dans ce dépôt** (on garde l'esprit du natif Kotlin d'origine).
  Audit détaillé et feuille de route : `docs/applis-soeurs.md`. Les zips d'origine ne sont pas dans le dépôt.
- Modules : `:app` (lanceur), `:theme` (commun : FernColors, FernType, police, thème partagé),
  `:messages` (`com.atelierjlg.fern.messages`), `:contact` (`com.atelierjlg.fern.contact`),
  `:keyboard` (`com.atelierjlg.fern.keyboard`). Identifiants définitifs.
- **Thème partagé** : Fern publie le thème actif (`ThemeShare`, format = export de thème) via
  `FernThemeProvider` (`content://com.atelierjlg.fern.theme/active`), permission `READ_THEME` de niveau signature
  (déclarée par le module `theme` dans chaque appli) ⇒ **tous les APK doivent être signés avec la même clé**.
  Côté applis sœurs : `FernSharedTheme { }` (relu au retour dans l'appli + observateur ; dernier thème gardé en cache).
- Versions séparées dans `gradle.properties` (`messagesVersionName/Code`, `contactVersionName/Code`),
  tags `messages-vX.Y.Z` / `contact-vX.Y.Z`, APK `fern-messages-vX.Y.Z-release.apk`, une entrée dans CHANGELOG.md.
- Suivent le thème de Fern (sombre). Pas de mode clair séparé pour l'instant.
- Code commun dans `:theme` : `ui/kit` (Avatar, RoundAction, Pill, FernField, TopBar…), `FernIcons` (pictos au trait
  style Lucide, inclus), `common/PhoneNumbers` + `SearchText` (numéros, recherche sans accents, T9). Testés.
- État (2026-10-09) : feuille de route des applis sœurs **terminée** (étapes 0 à 5) — Fern Contact v0.2.x,
  Fern Messages v0.2.x (MMS compris). Reste à valider **sur le téléphone** : rôles par défaut, appels écran
  verrouillé, MMS chez l'opérateur de Jules, messagerie visuelle (souvent absente en France).
- MMS : `messages/mms/Pdu.kt` (format binaire, testé), `MmsStore` (rangement content://mms), `MmsTransport`
  (téléchargement/envoi via SmsManager + FileProvider `${applicationId}.mmsfiles`). Annonces en attente :
  `files/mms-en-attente/*.pdu`, réessayées à l'ouverture.
- Tests purs sans SDK Android : un petit projet Gradle Kotlin/JVM peut compiler `Pdu.kt`, `Otp.kt`,
  `PhoneNumbers.kt` et leurs tests en local (le SDK Android, lui, n'est dispo que dans la CI).
- Attention : deux fichiers de même nom dans le même package mais deux modules (ex. `FernTheme.kt`) ⇒ classes
  `…Kt` en double au moment du dex. Toujours des noms de fichiers uniques.

## Fern Clavier (depuis le 2026-10-15)
- Module `:keyboard` (`com.atelierjlg.fern.keyboard`, identifiant définitif). Versions `keyboardVersionName/Code`,
  tags `clavier-vX.Y.Z`, APK `fern-clavier-vX.Y.Z-release.apk`. Feuille de route et choix : `docs/clavier.md`.
- **Pas de permission INTERNET, jamais** (promesse faite à Jules). Pas de GIF en ligne, pas de cloud.
- `FernKeyboardService` (InputMethodService + cycle de vie maison pour Compose), `KeyboardController` (écrit
  dans l'InputConnection), `ui/FernKeyboard` (touches, gestes, accents), `ui/Wave` (vague + écume).
  Logique pure testée dans `logic/` (Layouts, TextRules, WaveShape) — compilable en local dans un petit
  projet Kotlin/JVM.
- Look retenu : « Vague » (maquette B), écume à deux filets couleur Lichen, ondulation brève à l'ouverture.
- Mots de passe : rien n'est gardé (Jules utilise Proton Pass). Copies « sensibles » jamais proposées.
- Correction (v0.2) : dictionnaire `keyboard/src/main/assets/dico_fr.dat` (du gzip, mais surtout pas en `.gz` :
  les outils Android décompressent et renomment ces fichiers dans l'APK), fabriqué par
  `tools/build_dictionary.py` (sources téléchargées à la main, voir l'en-tête du script ; CC BY-SA 4.0).
  `logic/Corrector` (prudent, élisions, accents, apostrophes, AZERTY), `Predictor` (mot suivant),
  `UserDictionary` (mots appris, fichier `mots-appris.tsv`). `Lexicon` charge tout sur un fil à part.
  Les tests de `CorrectorTest` utilisent le vrai dictionnaire : y ajouter les mots que Jules signale.
- v0.3 : `KeyboardData` (emoji `assets/emoji_fr.tsv` via `tools/build_emoji.py`, favoris/récents, historique
  du presse-papiers), `ui/Panels.kt` (barre d'outils, presse-papiers, emoji, recherche). Code SMS : Fern Messages
  publie `content://com.atelierjlg.fern.messages.codes/latest` (permission signature `READ_CODES`, module theme).
  Proton Pass : suggestions « inline » (InlineSuggestionsRequest, androidx.autofill) dans la barre.
- v0.4 : `Memes` (dossier privé `memes/`, liste `memes.tsv`, miniatures), envoi par `commitContent`
  (FileProvider `${applicationId}.images`) sinon partage vers l'appli ouverte. Fern Launcher prête ses stickers :
  `content://com.atelierjlg.fern.stickers/list` et `/file/<nom>` (FernStickersProvider, permission READ_THEME).
- v0.5 : dictée Whisper. `src/main/cpp` (CMake : whisper.cpp v1.7.6 téléchargé par FetchContent pendant la
  compilation, arm64 seulement, `GGML_CPU_ARM_ARCH=armv8.2-a+dotprod+fp16`), pont JNI `whisper_jni.cpp`
  (texte rendu en octets UTF-8), `voice/Dictation` (AudioRecord 16 kHz, arrêt sur silence), `voice/ModelImport`
  (modèle copié dans `files/whisper/model.bin`, vérifié par l'en-tête « lmgg »).

## Décisions de détail (session du 2026-10-06)
- Recherche (glisser ↓) : panneau **du haut**, résultats **applis puis web**. Le web s'ouvre comme un
  **lien** dans Firefox (pour que la navigation privée des liens externes s'applique). Moteur par défaut DuckDuckGo.
- Contacts / agenda / raccourcis / calcul : « recherche étendue », **désactivée par défaut**.
- Pas de grand titre de page sur l'accueil (seulement en mode édition).
- **Fond d'écran : géré par le téléphone** (fenêtre transparente, `windowShowWallpaper`). Fern ne dessine plus
  de fond, et la grille occupe tout l'écran (juste sous la barre d'état). Les PNG restent dans `design/assets/`.
- Familles : classement auto (`FamilyClassifier`) + corrections de Jules (`appFamilies`), qui passent avant.

## Liens web et PWA (v0.27.0)
- `LauncherConfig.links: List<WebLink>` ; clé `lien:<id>` (`WebLinks.kt` : `linkKey`, `linkIdOf`, adresse,
  icônes candidates — pur, testé). Ils deviennent des `AppEntry` avec `kind` = `Link` ou `Shortcut`
  (construits dans `AppRepository.loadApps`), donc tiroir, recherche, packs, dock, familles, Focus marchent tels quels.
  Pour tout ce qui parle de **paquets**, utiliser `AppIndex.installed` (les vraies applis seulement).
- PWA = raccourci épinglé : `AddToFernActivity` reçoit `CONFIRM_PIN_SHORTCUT` (Fern doit être l'écran
  d'accueil), `request.accept()`, puis `Links.addPinned`. Lancement : `LauncherApps.startShortcut`.
  Même activité pour « Partager → Ajouter à Fern » (ACTION_SEND text/plain).
- Icônes dans `files/liens/<id>.png` (`LinkIcons`), `iconStamp` change quand une icône arrive (recharge la liste).
- `ConfigStore.get(context)` : **un seul** stockage par processus (l'activité d'ajout et l'accueil partagent la config).
