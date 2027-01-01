# Journal des versions

Chaque version installée sur le téléphone a une entrée ici.
Format : `vX.Y.Z (code N) — date`. Le numéro est défini dans `gradle.properties`.

## Fern Messages v0.6.0 (code 12) — 2027-01-01

- **Réactions reçues par SMS** : quand quelqu'un réagit depuis Google Messages (RCS) ou un iPhone, ton
  téléphone reçoit un SMS du genre `❤️ à "Bonne année !!! 🎉"`. Fern Messages le reconnaît, retrouve le message
  cité dans la conversation et pose l'emoji dessous, au lieu d'afficher une bulle à part.
  - Formats reconnus : `❤️ à « … »`, `A réagi avec 😂 à “…”`, `Reacted 👍 to "…"`, les réactions de l'iPhone en
    toutes lettres (`A aimé`, `A adoré`, `A ri de`, `Loved`, `Liked`…) et les retraits (`A retiré ❤️ de …`).
  - Une personne = une réaction par message (la nouvelle remplace l'ancienne). Toucher la pastille : qui a réagi,
    et quand.
  - Si le message cité est introuvable (effacé, trop ancien), la bulle reste affichée comme avant.
  - Aperçu de la liste et notification : « A réagi ❤️ à « Bonne année !!! 🎉 » ».
  - Supprimer un message efface aussi les SMS de réaction qui s'y rattachent.

## Fern Launcher v0.27.0 (code 42) — 2026-12-19

- **Liens web et PWA**, rangés comme des applis : tiroir, recherche, packs, dock, roue, gestes.
  - **PWA** : dans Firefox, menu ⋮ → « Installer » (ou « Ajouter à l'écran d'accueil »). Fern demande
    confirmation (nom modifiable), puis la PWA arrive dans le tiroir et s'ouvre en plein écran. Avant, Fern ne
    savait pas recevoir ces « raccourcis épinglés » : la demande de Firefox n'aboutissait nulle part.
  - **Lien** : Paramètres → Liens web et PWA → « + Ajouter un lien », ou « + Lien web » dans le choix d'appli
    du mode édition (posé directement dans l'emplacement), ou Partager → « Ajouter à Fern » depuis une page.
    Il s'ouvre dans Firefox, comme un lien ordinaire.
- **Icônes** : Fern va chercher l'icône du site (apple-touch-icon, sinon la plus grande annoncée, sinon
  favicon) ; une PWA garde l'icône donnée par Firefox. Au choix pour chaque lien : l'icône du site dans un rond,
  ou une plaque Fern avec l'initiale (famille « Dehors, maison & web », changeable).
- Appui long dans le tiroir : « Modifier » (nom, adresse, style d'icône) et « Supprimer » (avec confirmation ;
  retiré de partout, et la PWA est désépinglée côté Android).

## Fern Clavier v0.5.2 (code 9) — 2026-10-16

- **Proton Pass** : les identifiants proposés dans la barre apparaissent enfin (le clavier ne les demandait pas
  à Android).
- **Dictée** : « Annuler », fermer le clavier ou ouvrir un autre panneau coupe vraiment le micro, et une
  dictée annulée n'écrit plus jamais son texte plus tard. Arrêt tout seul après 6 s sans rien entendre.
  Le panneau tient dans la hauteur du clavier (le message et les boutons étaient coupés).
- **Frappe rapide à deux pouces** : les lettres ne s'inversent plus.
- Une vieille suggestion ne réapparaît plus après l'envoi d'un message (la toucher réécrivait le mot).
- Memes : la grille n'est plus vide quand les réglages ont été ouverts avant.
- Presse-papiers : l'historique (et les textes épinglés) n'est plus écrasé au démarrage du clavier.
- Plus fluide : le code SMS est lu en arrière-plan, les calculs de suggestions dépassés sont sautés,
  le mot repris est réécrit d'un seul coup (plus de clignotement dans certaines applis).

## Fern Clavier v0.5.1 (code 8) — 2026-10-16

- **Clavier moins haut** : la rangée de chiffres n'a plus sa propre ligne. Elle partage celle de la barre de
  suggestions : les chiffres quand la barre est libre, les suggestions (ou le texte copié, le code SMS, les
  outils) dès qu'il y a quelque chose à proposer. Les chiffres restent toujours à l'appui long sur A Z E R T Y…
- Barre du haut un peu plus fine (44 dp) et touches un poil plus basses (Petite 44 · Normale 50 · Grande 56 dp).

## Fern Clavier v0.5.0 (code 7) — 2026-10-15

- **Dictée hors ligne avec Whisper** (micro pistache au bout de la barre, ou barre d'outils) : tu parles,
  le texte s'écrit avec la ponctuation, sur le téléphone, sans Internet. Onde qui suit ta voix, gros micro
  qui respire, arrêt automatique quand tu te tais (réglable), 30 s maximum par prise.
- **Réglages → Dictée** : autoriser le micro, importer le modèle Whisper téléchargé une fois
  (conseillé : ggml-small-q5_1.bin ≈ 190 Mo ; mieux mais plus lent : ggml-medium-q5_0.bin ≈ 540 Mo),
  le changer ou le supprimer.
- Le texte dicté se recolle proprement (espace, majuscule en début de phrase) et les « génériques »
  inventés par Whisper sur un silence (« Sous-titres réalisés par… ») sont retirés.
- Technique : whisper.cpp v1.7.6 (MIT) compilé pour arm64 (Fairphone 6) avec les instructions dotprod/fp16.

## Fern Clavier v0.4.0 (code 6) · Fern Launcher v0.26.2 (code 41) — 2026-10-15

- **Memes et stickers** (barre d'outils → plaque pistache) : tes images en grille, filtres par mots-clés,
  les plus utilisées en premier. Un toucher = envoyé dans la conversation (Signal, WhatsApp… quand l'appli
  accepte les images du clavier ; sinon le partage d'Android s'ouvre, vers la même appli).
- **Bibliothèque** (réglages du clavier) : « Ajouter des images » depuis la galerie, « Stickers de Fern » pour
  récupérer d'un coup les stickers importés dans Fern Launcher, mots-clés et suppression d'un toucher.
- Fern Launcher : prête ses stickers à Fern Clavier (lecture seule, même clé de signature).

## Fern Clavier v0.3.0 (code 5) · Fern Messages v0.5.1 (code 11) — 2026-10-15

- **Barre d'outils** (bouton à gauche de la barre) : presse-papiers, emoji, tes 3 emoji favoris d'un toucher,
  réglages.
- **Presse-papiers** : les 5 derniers textes copiés (3, 5 ou 10, au choix), à épingler pour les garder,
  à retirer d'un toucher. Les copies de mots de passe (marquées sensibles, ex. Proton Pass) n'y entrent jamais.
- **Emoji** : 1 870 emoji par groupe, onglets Favoris et Récents, **recherche en français** (« chat »,
  « coeur », « fête », « mdr »…), appui long = favori, teinte de peau au choix. Pendant la frappe, l'emoji
  qui va avec le mot est proposé au bout de la barre (« chat » → 🐈).
- **Code SMS** : le code de vérification reçu par Fern Messages est proposé 10 minutes dans la barre,
  à coller d'un toucher (lisible seulement par nos applis, même clé de signature).
- **Proton Pass** : ses suggestions d'identifiants s'affichent dans la barre du clavier (Android 11+).
  Le clavier ne voit jamais le mot de passe : c'est Android qui remplit le champ.
- Fern Messages : prête le dernier code reçu à Fern Clavier.

## Fern Clavier v0.2.1 (code 4) — 2026-10-15

- **Correctif** : dans la v0.2.0, le dictionnaire n'était jamais chargé (les outils Android avaient
  décompressé et renommé le fichier dans l'APK) : pas de correction ni de suggestions. Réparé.

## Fern Clavier v0.2.0 (code 3) — 2026-10-15

Correction automatique et suggestions, pensées pour le français parlé.

- **Dictionnaire** de 356 000 mots, classés par fréquence dans des sous-titres de films (la langue orale :
  « ouais », « chelou », « resto », « dis-moi »…), + formes SMS (mdr, jsp, tkt, chui, koi…).
- **Élisions gérées** : « m'ennuie », « t'inquiète », « qu'est-ce » ne sont plus jamais touchés.
- **Correction prudente** à l'espace ou à la ponctuation, seulement si c'est sûr :
  accents oubliés (deja → déjà, tres → très), apostrophes oubliées (jai → j'ai, cest → c'est,
  daccord → d'accord), fautes de frappe AZERTY (bonjoru → bonjour, maintenat → maintenant),
  mots collés (quelquechose → quelque chose, biensur → bien sûr, sava → ça va).
- **Barre de 3 suggestions** : le mot tel que tapé « entre guillemets », la correction en pistache
  (celle que l'espace écrira), d'autres propositions et complétions. Un toucher = le mot + un espace.
- **Mot suivant** proposé après un espace (« on se » → voit, « bonne » → journée…), puis selon tes habitudes.
- **Apprentissage** : ⌫ juste après une correction remet ton mot ET le retient ; un mot gardé deux fois
  est appris. Rien n'est appris dans les champs de mot de passe ou « incognito ».
- **Noms des contacts** (option, demande l'autorisation) : jamais corrigés.
- Réglages : correction, suggestions, apprentissage, contacts, « Oublier les mots appris ».

## Fern Clavier v0.1.1 (code 2) — 2026-10-15

- **Écume repensée** : un seul ruban qui naît du bord de la vague, se divise en deux brins qui se croisent,
  puis revient s'y fondre. Raccords tout en douceur (aucune coupure), fondu de transparence aux deux bouts,
  bords adoucis, léger voile d'embruns et fin liseré sur la crête.
- **Ouverture** : l'écume se soulève et s'étoffe en 1,3 s, la vague glisse et se pose, puis tout se fige.

## Fern Clavier v0.1.0 (code 1) · Fern Launcher v0.26.1 (code 40) — 2026-10-15

Nouvelle appli sœur : **Fern Clavier** (`com.atelierjlg.fern.keyboard`), le clavier de l'univers Fern.

- **Look « Vague »** : le haut du clavier est une vague douce, avec deux filets d'écume qui s'en détachent et
  y reviennent ; l'écume ondule un instant à l'ouverture. Lettres posées sans plaques, majuscule et effacer
  dans des ronds, Entrée en carmin. Couleurs du thème de Fern, police Bricolage Grotesque.
- **AZERTY français** : accents à l'appui long (é è ê ë, à â, ç, ô œ, ù û…), majuscule (double toucher =
  verrouillée), chiffres à l'appui long sur la rangée du haut ou rangée de chiffres en option, deux pages de
  symboles, pavé numérique pour les numéros de téléphone.
- **Petits plus** : majuscule automatique en début de phrase, deux espaces → « . », glisser sur l'espace pour
  déplacer le curseur, appui long sur l'espace pour changer de clavier, effacer qui accélère, aperçu de la
  lettre au-dessus du doigt, Entrée qui s'adapte (envoyer, rechercher, suivant…).
- **Dernier texte copié** proposé quelques minutes en haut du clavier (jamais les mots de passe marqués
  sensibles, comme ceux de Proton Pass).
- **Réglages** : mise en route en 2 étapes, champ d'essai, vibration, son, hauteur des touches, écume animée.
- **Aucune permission Internet** : rien de ce que tu tapes ne peut sortir du téléphone.
- Fern Launcher : Fern Clavier apparaît dans Paramètres → À propos.

## Fern Messages v0.5.0 (code 10) — 2026-10-09

- **Réglages** (roue dentée en haut de la liste) : appli SMS par défaut, masquer le texte sur l'écran verrouillé,
  sons et vibreur, accusés de remise, groupe MMS ou SMS séparés, MMS en attente (Réessayer), programmés,
  archives, alarmes exactes, numéros bloqués (Débloquer), mes numéros (fiche « Moi »), version.

## Fern Contact v0.4.0 (code 10) · Fern Messages v0.4.2 (code 9) — 2026-10-09

Animations.

- **Transitions** : la fiche (et la modification, les réglages) arrive en glissant depuis la droite, et repart
  par la droite au retour.
- **Boutons vivants** : les boutons ronds, pilules, touches du clavier et cartes favoris se tassent sous le doigt
  et reviennent avec un petit rebond (aussi dans Fern Messages).
- **Onglets** : couleur qui glisse en fondu, picto qui rebondit à la sélection.
- **Listes** : contacts et appels glissent en place quand la liste change (recherche, filtre, suppression).
- **Appel entrant** : ondes autour de la photo, bouton « Répondre » qui respire.
- **Favori** : l'étoile s'allume avec un rebond.

## Fern Contact v0.3.3 (code 9) — 2026-10-09

- **Glisser à gauche / à droite** pour passer d'un onglet à l'autre (Favoris ↔ Récents ↔ Contacts ↔ Clavier).

## Fern Messages v0.4.1 (code 8) — 2026-10-09

- **Photos** : toucher = la photo en grand dans une fenêtre par-dessus (pincer pour zoomer, Enregistrer, Partager) ;
  appui long = Voir en grand, **Enregistrer dans la galerie** (Images → Fern Messages), Partager, **Supprimer**
  (la photo seule si le message contient autre chose, sinon le message).

## Fern Contact v0.3.2 (code 8) — 2026-10-09

- **Anniversaire** : tous les formats sont acceptés (14/05, 14/05/1999, 14-5-99, 14.05.1999, 1405, 14051999,
  19990514, 1999-05-14, « 14 mai 1999 », « 1er janvier »…), avec la date relue en clair sous le champ.
  Clavier complet (avec le « / »), et un **calendrier** (bouton cadeau) avec l'option « Sans l'année ».

## Fern Messages v0.4.0 (code 7) — 2026-10-09

- **Menu « + » complet** : Photo, **Vidéo**, **Vocal** (enregistré sur place, jusqu'à ~3 min),
  **Fichier** (PDF, son, document…), Contact, Ma carte, et **Programmer**.
- **Programmer** est maintenant visible dans le « + » (l'appui long sur l'avion marche toujours), et un message
  programmé peut avoir des **pièces jointes** (copiées dans l'appli pour être encore là à l'heure de l'envoi).
- **Pièces jointes reçues** : vidéo, message vocal, document → « Toucher pour ouvrir » dans l'appli qui convient.
- **Photos** : affichées entières, dans leurs vraies proportions.
- Trop lourd pour un MMS (vidéo longue…) : message clair avec la limite de l'opérateur, au lieu d'un échec muet.

## Fern Contact v0.3.1 (code 7) — 2026-10-09

- **Favoris comme dans Fil** : une carte par personne (photo, surnom, bouton d'appel), grand titre « Favoris ».
  Toucher la carte ouvre la fiche, le bouton appelle. Le surnom (« Maman », « Pipoune ») est affiché s'il existe.

## Fern Contact v0.3.0 (code 6) · Fern Messages v0.3.0 (code 6) — 2026-10-09

Mes infos et ma carte de visite.

- **Fern Contact → Contacts → « Moi »** (tout en haut) : ta fiche à toi (nom, numéros, e-mail, anniversaire,
  photo…). C'est la fiche « Moi » standard d'Android : les autres applis la voient aussi.
- **Envoyer ma carte** (vCard) :
  - depuis ta fiche (bouton « Partager ma carte », ou l'avion sur la ligne « Moi ») : au choix, Signal, mail… ;
  - depuis la fiche de quelqu'un, ou un numéro inconnu dans Récents : « Envoyer ma carte » ouvre Fern Messages
    avec le bon destinataire et ta carte déjà jointe, il n'y a plus qu'à envoyer.
- **Fern Messages** : « + » → « Ma carte » pour la joindre à n'importe quel message ; accepte aussi les cartes
  partagées depuis une autre appli.
- **MMS de groupe** : tes numéros sont repris de ta fiche « Moi », pour que tu ne sois pas compté·e
  parmi les participants (une conversation de groupe ne se coupe plus en deux).

## Fern Messages v0.2.2 (code 5) · Fern Contact v0.2.2 (code 5) — 2026-10-09

Corrections après relecture complète (avant les premiers essais sur le téléphone).

- **Messages** :
  - un MMS ne peut plus être rangé deux fois (téléchargement relancé pendant qu'il était en cours,
    annonce reçue en double) ;
  - un MMS expiré chez l'opérateur n'est plus réessayé sans fin (date limite comptée depuis l'annonce,
    7 jours au plus) ;
  - dans un groupe, « Répondre » depuis la notification et les messages programmés partent en MMS
    à tout le monde (et non en SMS séparés) ;
  - un long SMS dont un morceau a échoué reste « Échec » ;
  - un message programmé n'est plus perdu si l'envoi plante ;
  - plus de notification pour la conversation ouverte à l'écran ;
  - nettoyage des fichiers temporaires.
- **Contact** :
  - si les notifications sont coupées (ou le plein écran refusé), l'écran d'appel entrant s'ouvre
    quand même ;
  - « Répondre » dans la notification ouvre directement l'écran d'appel ;
  - la notification d'appel ne réapparaît plus quand le nom du contact est trouvé ;
  - plus d'appel « fantôme » après un plantage.

## v0.26.0 (code 39) · Fern Messages v0.2.1 (code 4) · Fern Contact v0.2.1 (code 4) — 2026-10-09

Les trois applis ensemble (étape 5).

- **Fern Launcher** : la fiche d'un contact trouvé dans la recherche s'ouvre dans **Fern Contact** (s'il est
  installé). Paramètres → À propos montre les versions de Fern Messages et Fern Contact (toucher = ouvrir).
  Fern Contact est rangé dans la famille Communication.
- **Fern Messages** : « Fiche du contact » ouvre Fern Contact (la fiche, ou « nouveau contact » pré-rempli).
- **Fern Contact** : sait ouvrir une fiche demandée par une autre appli (lien de contact, « voir ou créer »).

## Fern Contact v0.2.0 (code 3) — 2026-10-09

Le confort (étape 4).

- **Refuser avec un message** : sur l'écran d'appel entrant, bouton « Message » → 3 réponses rapides
  (modifiables dans Réglages), envoyées par Fern Messages.
- **Bloquer le démarchage** (activé par défaut) : les numéros réservés par l'ARCEP aux appels commerciaux
  (01 62, 01 63, 02 70, 02 71, 03 77, 03 78, 04 24, 04 25, 05 68, 05 69, 09 48, 09 49) ne sonnent plus ;
  ils restent visibles dans le journal.
- **Numéros bloqués** : la liste, avec « Débloquer » (Réglages, roue dentée dans Contacts).
- **Anniversaires** : notification le matin du jour J (« Léa · 25 ans aujourd'hui »), avec Appeler et Écrire.
- **Sonnerie par contact** : dans la fiche.
- **Messagerie vocale** : filtre « Messagerie » dans Récents (écoute, suppression, transcription) si l'opérateur
  propose la messagerie visuelle ; sinon un bouton pour l'appeler.
- **Sauvegarde** : exporter tous les contacts en .vcf, importer un .vcf.

## Fern Messages v0.2.0 (code 3) — 2026-10-09

Les MMS (étape 3).

- **MMS reçus téléchargés** : photos, cartes de contact, messages de groupe. Android passe par les données
  mobiles ; en cas d'échec, un bandeau « MMS à télécharger · Réessayer » reste dans la liste, et l'appli
  réessaie à chaque ouverture. Les MMS annoncés pendant la v0.1 sont récupérés (s'ils n'ont pas expiré).
- **Envoyer une photo ou un contact** : bouton « + » à gauche de la zone d'écriture. La photo est réduite
  pour tenir dans la limite de l'opérateur. Partager une photo depuis la Galerie vers Fern Messages marche aussi.
- **Conversations de groupe** : écrire à plusieurs = un vrai groupe (MMS), et répondre dans un groupe
  répond à tout le monde.
- **Cartes de contact reçues** : toucher pour les enregistrer dans les contacts.
- **Accusés de remise** des SMS : « Remis » sous le dernier message quand le téléphone d'en face l'a reçu.
- Renvoi d'un MMS en échec (même contenu).

## Fern Messages v0.1.0 (code 2) — 2026-10-09

Première vraie version de l'appli SMS (remplace Fil).

- **Conversations** : SMS et MMS ensemble (les fils « 100 % MMS » apparaissent enfin), mises à jour
  en direct, non lus, brouillons gardés, archives, sélection (appui long : archiver, lu, bloquer, supprimer).
- **Notifications** : toucher ouvre la bonne conversation ; **Répondre** sans ouvrir l'appli, **Lu**, et
  **Copier 123456** quand le SMS contient un code de vérification (copie « sensible », texte masqué sur
  l'écran verrouillé). Son / silencieux / désactivées par conversation.
- **Envoi** : statut Envoi… / Envoyé / Échec, renvoi sans doublon, compteur de SMS pour les longs messages,
  envoi à plusieurs (séparément). **Programmer** : appui long sur l'avion (ce soir, demain matin, date au choix).
- **Codes** : bouton « Copier 123456 » sous le SMS. Texte sélectionnable, copier, supprimer (le bon message :
  fini le MMS qui effaçait un SMS).
- **Recherche** dans tous les SMS (sans accents) et dans les noms. Liens « sms: » (avec le texte) et partage
  de texte depuis une autre appli. « Répondre par SMS » au refus d'un appel (pour Fern Contact).
- **MMS reçus** : affichés s'ils sont déjà dans le téléphone ; le **téléchargement** des nouveaux arrive en v0.2
  (en attendant, l'annonce est gardée pour les récupérer).

## Fern Contact v0.1.0 (code 2) — 2026-10-09

Première vraie version de l'appli Téléphone + contacts (remplace Fil · Appels).

- **Appels fiables** : écran d'appel par-dessus l'écran verrouillé (il allume l'écran), notification
  avec **Répondre / Refuser**, notification « appel en cours » pour revenir à l'appel (chrono, Raccrocher).
- **En appel** : muet, haut-parleur / Bluetooth / casque, attente, clavier (serveurs vocaux), chrono,
  **écran éteint contre l'oreille** (capteur de proximité).
- **Double appel** : le 2ᵉ appel n'écrase plus le 1ᵉʳ (mettre en attente et répondre, raccrocher et répondre,
  basculer, fusionner). **Double SIM** : choix de la SIM quand aucune n'est choisie par défaut.
- **Clavier** : suggestions par numéro (« 0612 », « +33 6… ») et par nom tapé à l'ancienne (5-8-5 → Jules),
  appui long 1 = messagerie, 0 = « + ». Les liens « tel: » ouvrent le clavier pré-rempli.
- **Récents** : Tous / Manqués, appels regroupés, rappeler, créer un contact, copier, bloquer, effacer.
- **Contacts** : recherche sans accents (nom, surnom, société, note, n'importe quel numéro), A–Z,
  favoris (toucher = appeler), fiche (vrais libellés des numéros, e-mails, anniversaire, travail, note),
  **modification sans perte** : seuls les champs modifiés sont réécrits (fini le poste ou les notes effacés).
- Couleurs et police de Fern Launcher (thème partagé).

## v0.25.0 (code 38) — 2026-10-08

- **Thème partagé avec les applis sœurs** : Fern publie son thème actif (celui du Space en cours)
  pour **Fern Messages** et **Fern Contact**, qui se recolorent toutes seules. Réservé aux applis
  signées avec la même clé que Fern. Rien ne change à l'écran dans Fern.
- Coulisses : couleurs, police et thème déplacés dans un module commun `theme/`.

### Fern Messages v0.0.1 · Fern Contact v0.0.1

- Premières versions, **en construction** : une page qui affiche le thème reçu de Fern (nom, état,
  nuancier). Sert à vérifier sur le téléphone que le partage du thème marche. Pas encore de SMS ni d'appels.

## v0.24.1 (code 37) — 2026-10-08

- **Entrée sur un calcul** : ouvre la calculatrice du téléphone, avec le calcul copié (× ÷ √) pour le coller
  (Android ne permet pas de pré-remplir une calculatrice directement).

## v0.24.0 (code 36) — 2026-10-08

- **Calculatrice dans la recherche, toujours active** (plus besoin de la recherche étendue) :
  « 32*23+45√2 », « √(9+16) », « 2π », « 3² », « 3(1+2) », « 15% », « sqrt 2 », « pi ».
  Multiplication implicite (45√2 = 45 × √2). Le résultat s'affiche en premier ; toucher pour le copier.

## v0.23.0 (code 35) — 2026-10-08

- **Emploi du temps de l'école lu directement par Fern** : Paramètres → Cours du jour →
  « Lien de l'emploi du temps » (lien iCal / .ics / webcal:// de l'école). Plus besoin d'ICSx⁵.
  Téléchargé toutes les heures, gardé sur le téléphone pour le hors-connexion, bouton « Actualiser »,
  nombre de cours chargés ou erreur claire (lien qui n'est pas un agenda, serveur injoignable…).
- Le widget Cours du jour l'utilise à la place de l'agenda Android quand le lien est renseigné.

## v0.22.2 (code 34) — 2026-10-06

- **Widget Ciel** : la carte n'a plus une hauteur fixe (la 3ᵉ ligne « 20 % éclairée · lever… » était coupée)
  et le titre (phase de lune, heures du soleil) est un cran plus petit, sur une seule ligne.

## v0.22.1 (code 33) — 2026-10-06

- **Paramètres → Thème** : noms de couleurs universels (Fond, Cartes, Boutons, Séparateurs, Texte,
  Texte secondaire, Texte discret, Accent, Accent foncé, Accent clair), sans les noms « nuit », « lichen »…
- **Couleurs des familles** déplacées dans **Paramètres → Familles** : en dépliant une famille,
  « Couleur de la plaque » et « Couleur du picto » (toujours enregistrées dans le thème actif).

## v0.22.0 (code 32) — 2026-10-06

- **Paramètres → Familles** : chaque famille avec sa couleur et son nombre d'applis.
  Toucher une famille pour voir ses applis, **Renommer** la famille, **+ Ajouter une appli**,
  ou **Changer** la famille d'une appli (ou la remettre en automatique).
  Les noms personnalisés s'affichent partout : tiroir par familles, packs famille.

## v0.21.3 (code 31) — 2026-10-06

- **Diagnostic réseau** : Paramètres → Le chat affiche la **dernière erreur** du partage
  (serveur introuvable, délai, HTTP…) et un bouton **Réessayer maintenant**.
  Paramètres → Lieu affiche l'état de la **météo** (ou son erreur) ; toucher pour actualiser.
- Requêtes vers ntfy / Open-Meteo : en-têtes explicites (User-Agent, Content-Type).

## v0.21.2 (code 30) — 2026-10-06

- **« Faire de Fern l'écran d'accueil »** : en haut des Paramètres tant que Fern n'est pas le lanceur
  par défaut. Ouvre la demande d'Android (rôle « Accueil »), ou à défaut les réglages
  « Applications par défaut » (utile sur Xiaomi / HyperOS).

## v0.21.1 (code 29) — 2026-10-06

- **Widget Chat** : la tâche « Litière » est retirée (il ne reste que la Gamelle, 2 fois par jour).
  Tu peux toujours ajouter des tâches dans Paramètres → Le chat.

## v0.21.0 (code 28) — 2026-10-06

- **Pomodoro** : le bouton lancer / arrêter devient un bouton rond **à droite** (▶ pistache pour lancer,
  ■ pour arrêter, dessinés). Sous la durée : la durée de pause.
- **Réglages du Pomodoro depuis l'accueil** : en mode édition, un **engrenage** sur le widget ouvre
  les durées (travail 15 à 60 min, pause 5 à 20 min) et le mode Focus automatique.

## v0.20.0 (code 27) — 2026-10-06

- **Tiroir** : le bouton Réglages devient un petit **engrenage** dessiné, collé à droite.
  Le choix 4 / 5 colonnes quitte le tiroir et passe dans **Paramètres → Tiroir → Colonnes de la grille**
  (5 par défaut).
- **Textes de recherche** : « Recherche » dans le tiroir ; « Rechercher parmi les applis / sur le web »
  dans le panneau du haut (glisser vers le bas), sans le titre « Chercher ».

## v0.19.0 (code 26) — 2026-10-06

- **Packs « famille »** : en mode édition, **+ Famille** pose un pack qui montre les **4 applis les plus
  utilisées** d'une famille (Social, Argent & courses…), avec une pastille de sa couleur.
  Toucher une appli l'ouvre ; toucher la carte affiche **toute la famille** (« +8 » indique combien il en reste).
  Le pack se met à jour tout seul selon tes lancements et tes corrections de familles.

## v0.18.0 (code 25) — 2026-10-06

- **Rythme des tâches du chat** :
  - **Gamelle** : 2 fois par jour, la case se décoche toute seule à **12 h** et à **minuit**
    (et le cœur du chat disparaît jusqu'au prochain repas).
  - **Litière** : 1 fois par semaine, remise à zéro le **samedi à 18 h**.
  - Réglable dans Paramètres → Le chat → Rythme (2 fois / 1 fois par jour / 1 fois par semaine,
    jour et heure pour l'hebdomadaire). Le partage avec ta compagne suit les mêmes périodes.

## v0.17.2 (code 24) — 2026-10-06

- **La grille occupe tout l'écran** : les pages commencent juste sous la barre d'état
  (plus d'espace réservé au bandeau). Le réglage « Espace en haut de l'accueil » est retiré.

## v0.17.1 (code 23) — 2026-10-06

- **Widget Musique** : les boutons précédent / lecture-pause / suivant sont de vraies icônes dessinées
  (couleur du thème) au lieu de caractères qu'Android affichait en emoji orange.
- Plus d'emoji ailleurs non plus : « ⚙ » remplacé par « Réglages », « ☀ » retiré du widget Contexte.

## v0.17.0 (code 22) — 2026-10-06

- **Fond d'écran géré par le téléphone** : Fern affiche maintenant le fond d'écran d'Android
  (Réglages → Fond d'écran, ou Paramètres → Thème → Fond d'écran). Les images intégrées sont retirées.
- Le fond glisse doucement quand tu changes de page (effet de profondeur, si le fond s'y prête).
- **Espace en haut de l'accueil** réglable (Paramètres → Thème) : 0 à 35 % de l'écran,
  pour laisser voir le haut de ton fond (21 % par défaut).

## v0.16.3 (code 21) — 2026-10-06

- **Le chat sans carte ni texte** : il est posé directement sur le fond, comme un sticker, en plus grand.
  Restent seulement les pastilles des tâches (Gamelle, Litière) dessous.

## v0.16.2 (code 20) — 2026-10-06

- **Chat en plus haute définition** : environ 40 px de haut au lieu de 17. Vrais yeux verts en amande,
  marbrage écaille de tortue naturel, liseré caramel sur le nez, intérieur des oreilles rose,
  moustaches et petit bâillement le matin.
- Les sprites sont générés par `design/tools/chat_sprites.py` (Python) : formes simples → pixels.
  Pour retoucher le chat : modifier le script, puis `python3 design/tools/chat_sprites.py`.

## v0.16.1 (code 19) — 2026-10-06

- **Le chat ressemble au tien** : écaille de tortue (brun très foncé marbré de caramel),
  yeux verts, pattes claires, avec un fin contour pour bien ressortir sur la carte sombre.

## v0.16.0 (code 18) — 2026-10-06

- **Chat partagé** : Paramètres → Le chat → Partage. « Créer un partage » donne un code secret
  (fern-chat-…) à envoyer à ta compagne ; sur son Fern : « Rejoindre » + le code.
  Quand l'un coche « Gamelle », la case se coche chez l'autre (et le chat a son cœur des deux côtés).
  Dans les deux sens, aussi pour décocher. Passe par **ntfy.sh** (libre, sans compte) : rien dans les SMS.
  Fern relève les changements quand l'accueil est affiché (toutes les 30 s) ; sans réseau, ils partent plus tard.

## v0.15.0 (code 17) — 2026-10-06

- **Le chat nourri** : quand la 1re tâche (Gamelle) est cochée, il a une **bouille contente**
  (yeux en « ^ », joues roses, queue qui remue) et un **petit cœur** qui bat à côté de la tête.
- **Tes animations** : Paramètres → Le chat accepte des PNG, **GIF ou WebP animés**, pour 4 moments :
  la journée, le matin, la nuit, et « nourri, content ». Le pixel art reste net (pas de lissage).

## v0.14.0 (code 16) — 2026-10-06

Six nouveaux widgets (mode édition → + Widget). Ils sont en demi-largeur au départ, ⇔ pour passer en pleine largeur.

- **Cours du jour** : le cours en cours ou le prochain (heure, salle), tiré de l'agenda Android
  (Proton via ICSx⁵), et « EXAMEN DANS 12 J » repéré dans les titres (partiel, DS, examen…).
  Les semaines en entreprise, il affiche « Semaine VINCI · ESB dans 20 j ».
  Paramètres → Cours du jour : agendas à lire, mots qui signalent un examen.
- **Le chat** : en pixel art, il dort la nuit (avec des « z »), s'étire le matin et cligne des yeux
  la journée. Tâches du jour à cocher (gamelle, litière). Tu peux mettre tes propres PNG (jour / nuit).
- **Météo** en pixel art (pluie et neige animées) : température, min / max, demain.
  Via Open-Meteo, sans compte ni pistage. Aussi **sous l'horloge** (« MARDI 6 OCTOBRE · 14° PLUIE »),
  désactivable dans Paramètres → Lieu.
- **Plante** : une fougère qui grandit (1 à 7 frondes) avec les habitudes cochées dans le Carnet
  sur 7 jours, et qui pâlit si rien depuis 2 jours.
- **Pomodoro** : une crosse de fougère qui se déroule pendant 25 min ; le **mode Focus s'active**
  tout seul et revient comme avant à la pause. Notification à la fin du travail et de la pause.
- **Temps d'écran doux** : temps passé aujourd'hui sur les applis du mode Focus (ou toutes),
  une jauge par rapport à un repère, sans rouge ni alerte. À autoriser une fois
  (« Accès aux données d'utilisation »).
- CI : la Release (APK signé) est publiée automatiquement à chaque nouveau numéro de version.

## v0.13.0 (code 15) — 2026-10-06

- **Alternance · calendrier ESB 2026/27** : Paramètres → Alternance → « Charger le calendrier ESB 2026/27 »
  remplit toutes les périodes du calendrier officiel (Ingénieur année 1, version du 16/06/2026).
- Nouveau type de période **Mission à l'international** (31/05 → 30/07/2027), en crème dans la frise,
  nom modifiable.

## v0.12.0 (code 14) — 2026-10-06

- **Taille des widgets Android** : en mode édition, bouton **⤢ Taille** sur un widget d'une autre appli.
  Fern propose les tailles en cases (largeur × hauteur : 1×1, 2×1, 2×2, 4×2…) **acceptées par le
  widget** (taille minimale, redimensionnable ou non). Le widget est prévenu et s'adapte.
- APK : désormais publié aussi en **Release GitHub** (fichier .apk direct, sans zip).
- CI : cache des dépendances activé sur la branche (moins de pannes de téléchargement).

## v0.11.0 (code 13) — 2026-10-06

Les trois widgets qui manquaient (+ Widget en mode édition).

- **Alternance** : où tu es cette semaine (ESB ou VINCI), « VINCI dans 5 j », et la frise des
  prochaines semaines (pistache = école, rose = entreprise, semaine en cours entourée).
  Paramètres → Alternance : noms, périodes une par une, ou **générer un rythme**
  (ex. 2 semaines d'école / 3 en entreprise, du … au …).
- **Révisions** : nombre de cartes AnkiDroid à revoir aujourd'hui ; le **lotus s'ouvre**
  quand tout est fait. Toucher ouvre AnkiDroid. Autorisation demandée une fois.
- **Carnet du jour** : l'humeur de la **graine à la fleur** (toucher la plante pour la faire grandir),
  **3 habitudes** à cocher, une **note** (toucher pour écrire) et « **→ Obsidian** » qui l'ajoute
  à la note du jour (Carnet/2026-10-06) avec l'humeur et les habitudes.
  Paramètres → Carnet du jour : noms des habitudes, coffre et dossier Obsidian.
- Les trois passent de demi à pleine largeur avec ⇔.

## v0.10.0 (code 12) — 2026-10-06

Placement plus libre.

- **Lignes de 4 colonnes** : chaque élément prend 1 (quart), 2 (demi) ou 4 colonnes (ligne entière),
  et les éléments se suivent sur la même ligne tant qu'il reste de la place.
- **+ Espace** ajoute une **ligne vide** : **⇔** change sa largeur (entière → demi → quart),
  **↕** sa hauteur (40 → 80 → 120 → 200 dp). Invisible hors mode édition.
  Exemple : horloge, puis une ligne vide, puis ta rangée d'applis.
- **+ Appli** : une appli seule (un quart de largeur), à placer où tu veux, à côté d'autres applis,
  d'un pack ou d'un widget. Le choix de l'appli s'ouvre aussitôt.
- Les éléments étroits ont un menu **⋯** (avant, après, largeur, hauteur, supprimer).

## v0.9.0 (code 11) — 2026-10-06

Côte à côte et stickers.

- **Demi-largeur (2×2)** : deux éléments « petits » se placent côte à côte, dans n'importe
  quelle combinaison — pack + pack, pack + widget, widget + widget…
  - Les packs sont toujours en demi-largeur.
  - Les widgets (Ciel, Musique, Contexte, widgets Android) passent de pleine à demi-largeur
    avec le bouton **⇔** en mode édition. Ciel et Musique ont une version compacte.
  - **+ Espace** : une demi-place vide, pour aérer ou poser un sticker à côté d'un pack.
- **Stickers en placement libre** (+ Sticker en mode édition) : choisis un PNG dans ta galerie
  ou tes fichiers. En mode édition : **un doigt pour déplacer, deux doigts pour agrandir
  et tourner**, ✕ pour retirer. Hors mode édition, ils ne gênent pas les touches.
- Note : les images des stickers ne sont pas incluses dans la sauvegarde (fichier JSON) ;
  seules leurs positions le sont.

## v0.8.0 (code 10) — 2026-10-06

Icônes et familles.

- **Plaques Fern** (style par défaut) : chaque icône devient une plaque ronde de la couleur
  de sa famille, avec le picto à 70 % recoloré (guide Renkin). Les pictos viennent
  d'**Arcticons** s'il est installé ; sinon de l'icône monochrome d'Android ; sinon l'initiale.
  Les plaques **suivent le thème** (et le thème de chaque Space).
- **Familles** : premier classement automatique (mots-clés + catégorie Android),
  à corriger par **appui long dans le tiroir → Famille…** (ou « Automatique »).
- **Tiroir par familles** : la pastille de tri passe par A–Z → **Familles** → Fréquence.
  « Admin & sécurité » reste discret, en dernier.
- **Paramètres → Icônes** : Icônes d'origine / **Pack d'icônes installé** (ton pack Renkin,
  ou n'importe quel pack ADW/Nova) / Plaques Fern ; choix du pack et de la source des pictos.
- **Paramètres → Thème** : les 8 couleurs de plaque et de picto des familles sont réglables.

## v0.7.1 (code 9) — 2026-10-06

- Les titres de pages (Journée, Pratique…) ne sont plus affichés sur l'accueil.
  Ils restent visibles (et modifiables) en mode édition.

## v0.7.0 (code 8) — 2026-10-06

Les widgets.

- **+ Widget** en mode édition (sous les boutons d'une page) :
  - **Ciel** : le jour, l'arc du soleil avec lever ↑ et coucher ↓ ; la nuit, la phase de la lune
    (toucher ouvre Stellarium s'il est installé). Calculé sur le téléphone, sans internet ni GPS ;
    la ville se règle dans Paramètres → Lieu (Nantes par défaut).
  - **Musique** : titre, artiste, pochette **en deux tons carmin et rose**, boutons ⏮ ⏯ ⏭.
    Il faut autoriser une fois Fern dans « Accès aux notifications » (bouton dans le widget).
  - **Contexte** : le moment de la journée, le prochain événement de l'agenda (si autorisé),
    le coucher du soleil le soir, et une **note du jour** (toucher pour l'écrire).
  - **Widget d'une autre appli** : tous les widgets Android installés. Android demande une
    autorisation la première fois, puis l'appli peut proposer de le configurer.
    En mode édition, **↕** change sa hauteur.
- Paramètres → **Lieu (ciel)** : ville, latitude, longitude.

## v0.6.0 (code 7) — 2026-10-06

Spaces et mode Focus.

- **Spaces** (Paramètres → Spaces) : plusieurs jeux de pages + dock, par exemple « Perso » et « Travail ».
  Créer un Space vide ou une copie de l'actuel, renommer, supprimer, **thème propre à chaque Space**.
  Quand il y en a plusieurs, leur nom s'affiche au-dessus du dock : toucher pour passer au suivant.
- **Planning** : bascule automatique selon le jour et l'heure (ex. Travail lun–ven 8:00–18:00).
  Fern ne rebascule qu'au changement de créneau : un changement manuel est respecté jusque-là.
- **Mode Focus** (Paramètres → Focus) : les applis choisies disparaissent de l'accueil,
  du tiroir et de la recherche tant qu'il est actif. À mettre sur un geste pour l'activer d'un coup.
- Nouvelles actions de geste : « Passer au Space suivant », « Activer / couper le mode Focus ».
- Note : l'éditeur de couleurs modifie le thème général ; un Space avec son propre thème
  garde le sien.

## v0.5.0 (code 6) — 2026-10-06

Gestes, Paramètres et thèmes.

- **Onglet Paramètres** (bouton ⚙ en mode édition, ou « ⚙ Réglages » en haut du tiroir) :
  - **Thème** : modifier chaque couleur (curseurs ou code #RRGGBB), thèmes prêts
    (Estampe nuit, Nuit teal = la proposition vert-bleu à tester, Sous-bois),
    **Enregistrer**, **Exporter** (fichier à envoyer à un proche) et **Importer**.
  - **Gestes** : choisir l'action de glisser ↑ / ↓, double appui, appui long
    (tiroir, recherche, notifications, réglages rapides, verrouiller, mode édition,
    roue d'applis, ouvrir une appli précise).
  - **Recherche** : recherche étendue (contacts, agenda, raccourcis, calcul), moteur web.
  - **Tiroir** : affichage, tri, ouverture directe.
  - **Sauvegarde** : exporter / restaurer toute la configuration dans un fichier.
  - **À propos** : version, choisir l'écran d'accueil par défaut.
- **Double appui = verrouiller l'écran** (par défaut). Il faut activer une fois
  « Fern Launcher » dans Paramètres Android → Accessibilité (Fern ne lit rien à l'écran).
- **Roue d'applis** : jusqu'à 8 applis en cercle autour du doigt, à attribuer à un geste.

## v0.4.0 (code 5) — 2026-10-06

La recherche, comme demandé.

- **Glisser vers le bas** : un panneau de recherche **descend du haut**, barre en haut, clavier ouvert.
  Glisser vers le haut sur la barre (ou Retour / Accueil) le referme.
- **Résultats** : tes **applis d'abord**, puis **« Chercher « … » avec Firefox »**.
  La recherche web s'ouvre comme un lien ordinaire dans Firefox : ton réglage
  « liens externes en navigation privée » s'applique. Moteur : DuckDuckGo (modifiable plus tard).
  Si Firefox n'est pas installé, le navigateur par défaut prend le relais.
- **Entrée** : ouvre la première appli, ou lance la recherche web s'il n'y a pas d'appli.
- La barre de recherche du **tiroir** (glisser vers le haut) fonctionne pareil, résultats près du pouce.
- **Recherche étendue** (désactivée par défaut, réglable dans les futurs Paramètres) :
  contacts (appeler / SMS), agenda (dont Proton via ICSx⁵), raccourcis d'applis, calculatrice.

## v0.3.0 (code 4) — 2026-10-06

Le tiroir version complète.

- **Pastilles en haut** : tri **A–Z** ou **Fréquence** (les applis que tu lances le plus d'abord),
  affichage **Grille** ou **Liste**, **4 ou 5 colonnes**.
- **Sections par lettre** (A, B, C…) en tri alphabétique, avec la **barre A–Z** à droite :
  toucher ou glisser sur une lettre pour y sauter.
- **Applis masquées** : bouton en bas du tiroir pour les voir et les faire réapparaître.
- Appui long en mode liste : même menu qu'en grille.

## v0.2.0 (code 3) — 2026-10-06

L'accueil prend forme, et tout se règle dans l'appli.

- **Pages** : glisser à gauche / à droite. Disposition de départ reprise de la charte :
  Accueil (horloge + favoris), Journée, Pratique, Les miens. Les applis sont retrouvées
  par leur nom ; celles qui ne sont pas installées laissent un emplacement vide.
- **Packs** : cartes arrondies de 4 applis en 2×2, deux par ligne.
- **Dock** : 4 applis + bouton du tiroir. Préréglé avec Téléphone, SMS, Signal, Appareil photo.
- **Bandeau** : 29 % de hauteur sur l'accueil, 21 % sur les autres pages, en fondu en changeant de page.
- **Mode édition** (appui long n'importe où sur l'accueil) :
  - ajouter / renommer / déplacer / supprimer des pages ;
  - ajouter des packs, rangées d'applis, horloges ; les renommer, monter, descendre, supprimer ;
  - toucher un emplacement pour choisir l'appli (ou la retirer).
- **Tiroir**, appui long sur une appli : « Ajouter à… » (premier emplacement libre d'un pack ou du dock),
  « Renommer », « Masquer ».
- Tout est enregistré sur le téléphone (`fern-config.json`) et survit aux mises à jour.
- Bouton Accueil : ferme ce qui est ouvert, puis revient à la première page.

## v0.1.1 (code 2) — 2026-10-06

- Corrigé : liseré clair en haut de l'écran (2 lignes de pixels gris clair laissées
  par l'export du bandeau pixel art, + bord gauche semi-transparent).

## v0.1.0 (code 1) — 2026-10-06 · testée sur le Fairphone 6 ✅

Première version : le socle du lanceur.

- Fern peut être choisi comme écran d'accueil.
- Accueil : fond topographique + bandeau pixel art, horloge (minutes en rose) et date.
  Toucher l'horloge ouvre les alarmes.
- Glisser vers le haut : tiroir de toutes les applis (grille de 4, ordre alphabétique).
- Glisser vers le bas : tiroir avec la recherche déjà ouverte.
- Recherche sans accents ni majuscules ; « Entrée » ouvre le premier résultat.
- Appui long sur une appli : infos de l'appli, désinstaller.
- Liste tenue à jour automatiquement (installation, désinstallation, mise à jour, profil travail).
- Fermer le tiroir : Retour, Accueil, ou tirer la liste vers le bas.
