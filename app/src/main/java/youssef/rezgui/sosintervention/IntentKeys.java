package youssef.rezgui.sosintervention;

// 1. Les clés mta3 putExtra elli nesta3mlouhom bin MainActivity w DetailActivity
// 2. Les clés lkol lezem yabdew b YR majuscules (condition mta3 l'enseignant)
public final class IntentKeys {

    // 3. Nman3ou création mta3 objet men hedhi el classe 5ater fiha constantes bark
    private IntentKeys() {
    }

    // 4. Les informations mta3 l'expert
    public static final String YR_EXPERT_NOM = "YR_EXPERT_NOM";
    public static final String YR_EXPERT_SPECIALITE = "YR_EXPERT_SPECIALITE";
    public static final String YR_EXPERT_TARIF = "YR_EXPERT_TARIF";
    public static final String YR_EXPERT_TELEPHONE = "YR_EXPERT_TELEPHONE";
    public static final String YR_EXPERT_EMAIL = "YR_EXPERT_EMAIL";
    public static final String YR_EXPERT_LATITUDE = "YR_EXPERT_LATITUDE";
    public static final String YR_EXPERT_LONGITUDE = "YR_EXPERT_LONGITUDE";
    public static final String YR_EXPERT_DISPONIBLE = "YR_EXPERT_DISPONIBLE";
    public static final String YR_EXPERT_ICONE = "YR_EXPERT_ICONE";

    // 5. Position mta3 l'expert fel liste (tabda men 0) w nombre total mta3 les experts fel liste
    public static final String YR_EXPERT_POSITION = "YR_EXPERT_POSITION";
    public static final String YR_LISTE_TOTAL = "YR_LISTE_TOTAL";
}