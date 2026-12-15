package SMARTPARK;

// Les états possibles d'une réservation
public enum StatutReservation {
    EN_ATTENTE,   // créée mais pas encore confirmée
    CONFIRMEE,    // confirmée : la place est bloquée pour l'étudiant
    ANNULEE       // annulée : la place est libérée
}
