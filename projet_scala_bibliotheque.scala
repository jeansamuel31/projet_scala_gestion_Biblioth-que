import scala.io.StdIn.{readLine, readInt}
import scala.annotation.varargs
import java.time.LocalDate


//Mes fonctions et mes classes
//creation des différentes classes

//---classe livre----
class Livre(val Id: Int, var titre: String, var auteur: String, var genre: String) {

}

//---création de la classe utilisateur---
class Utilisateur(val Id_utilisateur: Int, var nom_utilisateur: String) {

}

//---classe emprunt---
class Emprunt(val livre: String, val utilisateur: String, val dateDebut: LocalDate, val dateFin: LocalDate) {

}


class Bibliotheque(var livres: List[Livre] = List(), var utilisateurs: List[Utilisateur] = List(), var emprunts: List[Emprunt] = List()) {
  var index_livre = 0
  var index_user = 0

  //methode pour ajouter un livre
  def ajouter_livre(titre_livre: String, nom_auteur: String, genre_livre: String): Livre = {
    //indice qui sera implementer

    // creation d'une instance avec le constructeur
    val new_livre = new Livre(index_livre, titre_livre, nom_auteur, genre_livre)

    //ajout le livre dans la liste Livres
    livres = livres :+ new_livre
    index_livre += 1
    new_livre

  }

  def ajouter_utilisateur(username: String): Utilisateur = {

    val new_user = new Utilisateur(index_user, username)

    //ajout de l'utilisateur dans la liste
    utilisateurs = utilisateurs :+ new_user
    index_user += 1
    new_user


  }

  //fonction emprunter un livre
  def emprunt_livre(nom_livre: String, user_name: String, dateDebut: LocalDate, dateFin: LocalDate): Option[Emprunt] = {

    //cette variable me permettra de stocker la recherche livre dans la liste livre ainsi que l'utilisateur
    val livreExiste = livres.exists(_.titre == nom_livre)
    val utilisateurExiste = utilisateurs.exists(_.nom_utilisateur == user_name)
    val livreDejaEmprunte = emprunts.exists(_.livre == nom_livre)


    //verifiez que le livre et l'utilisateur existe:
    //--pour emprunter un livre il faudrait que le livre existe et que l'utilisateur soit inscrit (autrement dit, l'utilisateur existe)
    if (!livreExiste || !utilisateurExiste) {
      println("ERREUR:verifiez que le livre existe bien ou que l'utilisateur est inscrit")
      None
    } //auusi verifier que le livre soit disponible c'est-à-dire n'a pas déjà prêter à une autre personne.
    else if (livreDejaEmprunte) {
      println("ERREUR : le livre a déjà été emprunté")
      None
    } else {
      println("le livre est dans la bibiliothèque et l'utilisateur est inscrit")
      val new_emprunt = new Emprunt(nom_livre, user_name, dateDebut, dateFin)
      emprunts = emprunts :+ new_emprunt
      Some(new_emprunt)
    }
  }

  //fonction: retirer un livre de la bibliothèque
  def retirer_livre(nom_livre_a_retirer: String): Option[Livre] = {
    // Recherche du livre dans la liste
    livres.find(_.titre == nom_livre_a_retirer) match {
      case Some(livreARetirer) =>
        // Si le livre est trouvé, on le retire de la liste et on retourne le livre retiré
        livres = livres.filterNot(_ == livreARetirer)
        println(s"Le livre '${livreARetirer.titre}' a été retiré de la bibliothèque.")
        Some(livreARetirer)

      case None =>
        // Si le livre n'est pas trouvé, on affiche un message et on retourne None
        println(s"Le livre '${nom_livre_a_retirer}' n'a pas été trouvé dans la bibliothèque.")
        None
    }
  }

  //fonction pour afficher les livres emprunter
  def afficher_livres_empruntes(): Unit = {
    if (emprunts.isEmpty) {
      println("Aucun livre n'est actuellement emprunté.")
    } else {
      println("--- Livres actuellement empruntés ---")
      emprunts.foreach {
        emprunt =>
          println(s"Livre: ${emprunt.livre}, Emprunté par: ${emprunt.utilisateur}, Du: ${emprunt.dateDebut}, Au: ${emprunt.dateFin}")

      }
    }
    println("------------------------------------")
  }

  //fonction pour afficher tous les livres de la bibliotheque
  def afficher_livre_bibliothèque(): Unit = {
    if (livres.isEmpty) {
      println("aucun pour l'instant dans la bibliothèque.")

    } else {
      println("les livres dans la bibliothèque sont :")
      livres.foreach {
        livre =>
          println(s"ce livre est ${livre.titre}, de genre ${livre.genre}, et son auteur est ${livre.auteur}")

      }
    }

  }

  //fonction pour afficher les livres disponibles à l'emprunt
  def afficher_disponible_a_emprunter(): Unit = {
    if (livres.isEmpty) {
      println("aucun livre pour l'instant dans la bibliothèque.")
    } else {

      val titresEmpruntes = emprunts.map(_.livre)
      val livresDisponibles = livres.filterNot(livre => titresEmpruntes.contains(livre.titre))

      if (livresDisponibles.isEmpty) {
        println("Tous les livres de la bibliothèque sont actuellement empruntés.")
      } else {
        println("--- Livres disponibles à l'emprunt ---")
        livresDisponibles.foreach { livre =>
          println(s"Titre: ${livre.titre}, Auteur: ${livre.auteur}, Genre: ${livre.genre}")
        }
      }


    }
  }

  //fonction pour retourner un livre
  def retour_livre(nom_utilisateur: String, nom_livre: String): Unit = {
    // Vérifier s'il existe un emprunt pour cet utilisateur et ce livre
    emprunts.find(e => e.utilisateur == nom_utilisateur && e.livre == nom_livre) match {
      case Some(empruntARetourner) =>
        // Si un emprunt est trouvé, on le retire de la liste des emprunts
        emprunts = emprunts.filterNot(_ == empruntARetourner)
        println(s"Le livre '${nom_livre}' a été retourné par '${nom_utilisateur}'.")

      case None =>
        // Si aucun emprunt correspondant n'est trouvé
        println(s"Erreur : Aucun emprunt trouvé pour le livre '${nom_livre}' par l'utilisateur '${nom_utilisateur}'.")
    }
  }

}


@main def run(): Unit = {
  //creation de l'instance Bibliothèque
  val maBibliotheque = new Bibliotheque()
  var dateDebutEmprunt: Option[LocalDate] = None
  var dateFinEmprunt: Option[LocalDate] = None
  var choix = -1
  //choix
  while (choix != 0) {

    println("taper 1 pour inscrire un client")
    println("taper 2 pour ajouter un livre ")
    println("taper 3 pour emprunter  un livre à la bibliothèque")
    println("taper 4  pour retirer  un livre de la bibliothèque")
    println("taper 5 pour afficher la liste des livres empruntés")
    println("taper 6 pour afficher la liste des livres de la bibliothèque")
    println("taper 7 pour afficher la liste des livres disponible à l'emprunt")
    println("taper 8 si l'utilisateur veut retourner un livre")
    println("Taper 0 pour quitter le programme")
    println("saisissez votre choix:")

    choix = readInt() // Correction ici: suppression de 'var'

    choix match {
      case 1 =>
        println("entrez le nom de l'utilisateur:")
        var nom_utilisateur = readLine()
        //pour inscrire l'utilisateur dans la bibliothèque avant de lui preter quoi que ce soit
        maBibliotheque.ajouter_utilisateur(nom_utilisateur)

      case 2 =>
        println("entrez le titre du livre:")
        var titre_livre = readLine()
        println("entrez le nom de l'auteur:")
        var auteur_livre = readLine()
        println("entrez le genre du livre:")
        var genre_livre = readLine()
        //ajouter un livre
        maBibliotheque.ajouter_livre(titre_livre, auteur_livre, genre_livre)


      case 3 =>
        //Option car on ne peut pas initialiser une variable de type LocalDate avec null(ce que j'avais fait au depart)

        println("quel est livre que vous voulez empruntez ?")
        var titre_livre_emprunt = readLine()
        println("entrez le nom de la personne qui veut emprunter le livre:")
        var user_emprunt = readLine()
        println("----la date de l'emprunt----")
        println("entrez l'année:")
        val anneeDebutEmprunt = readInt()
        println("entrez le mois:")
        val moisDebutEmprunt = readInt()
        println("entrez le jour:")
        val jourDebutEmprunt = readInt()


        println("----la date de retour du livre----")
        println("entrez l'année:")
        val anneeRetourEmprunt = readInt()
        println("entrez le mois:")
        val moisRetourEmprunt = readInt()
        println("entrez le jour:")
        val jourRetourEmprunt = readInt()

        ////formater ces dates au format dateLocal
        //j'utilise pour Some pour dire qu'il peut prendre deux valeurs soit None soit la date qu'on aura saisi
        try {
          dateDebutEmprunt = Some(LocalDate.of(anneeDebutEmprunt, moisDebutEmprunt, jourDebutEmprunt))
          dateFinEmprunt = Some(LocalDate.of(anneeRetourEmprunt, moisRetourEmprunt, jourRetourEmprunt))
        } catch {
          case e: Exception =>
            println("Erreur lors de la création des dates. Veuillez vérifier les informations entrées.")
            dateDebutEmprunt = None
            dateFinEmprunt = None

        }

        //je verifie bien datedDebutEmprunt et dateFinEmprunt a bien definie c'est-à-dire différent de None
        //get() va me permettre de recuperer la valeur de LocalDate dans la fonction
        if (dateDebutEmprunt.isDefined && dateFinEmprunt.isDefined) {
          maBibliotheque.emprunt_livre(titre_livre_emprunt, user_emprunt, dateDebutEmprunt.get, dateFinEmprunt.get)
        } else {
          println("L'emprunt n'a pas pu être enregistré à cause d'une erreur de date.")
        }

      case 4 =>
        //pour retirer le livre de la bibliothèque
        println("entrez le nom du livre que vous voulez retirer de la bibliothèque:")
        val titre_livre_a_retirer = readLine()
        maBibliotheque.retirer_livre(titre_livre_a_retirer) match {
          case Some(livre_a_retirer) =>
            println(s"Le livre '${titre_livre_a_retirer}' a été retiré avec succès.")
          case None =>
            println(s"Le livre '${titre_livre_a_retirer}' n'a pas été trouvé dans la bibliothèque.")
        }
      case 5 =>
        println("affichage des livres empruntés:")
        maBibliotheque.afficher_livres_empruntes()

      case 6 =>
        println("la liste des livres dans la bibliothèque :")
        maBibliotheque.afficher_livre_bibliothèque()

      case 7 =>
        println("la liste des livres disponibles à l'emprunt:")
        maBibliotheque.afficher_disponible_a_emprunter()

      case 8 =>
        println("entrez le nom de l'empreteur:")
        val nom_emprunteur = readLine()
        println("entrez le nom du livre emprunter")
        val nom_livre_emprunter = readLine()
        maBibliotheque.retour_livre(nom_emprunteur, nom_livre_emprunter)

      case 0 =>
        println("Merci d'avoir utilisé la bibliothèque !")

      case _ =>
        println("Choix invalide.")
    }

  }

}