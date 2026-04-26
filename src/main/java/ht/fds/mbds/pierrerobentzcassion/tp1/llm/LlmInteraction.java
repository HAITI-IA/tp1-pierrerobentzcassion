package ht.fds.mbds.pierrerobentzcassion.tp1.llm;

/**
 * Encapsule le résultat d'une interaction avec le LLM :
 * - le JSON de la requête envoyée (pour affichage en mode debug)
 * - le JSON de la réponse reçue (pour affichage en mode debug)
 * - la réponse extraite, prête à afficher à l'utilisateur
 */
public record LlmInteraction(
        String questionJson,
        String reponseJson,
        String reponseExtraite
) {}