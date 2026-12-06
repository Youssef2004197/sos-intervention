package youssef.rezgui.sosintervention;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class DetailActivity extends AppCompatActivity {

    // Les attributs mta3 l'expert w tartibou fel liste
    private Expert expert;
    private int rang;
    private int total;

    // 3. Création mta3 l'activity
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // 3.1 Na9raw les données w nthabtou ken s7a7, sinon nsakrou l'ecran
        if (!readExtras()) {
            Toast.makeText(this, R.string.toast_invalid_data, Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        // 3.2 N'affichiw les informations w nactiviw les boutons
        displayExpert();
        setupActionButtons();
    }

    // 4. Fonction ta9ra les données mta3 l'Intent w tthabet fihom
    private boolean readExtras() {
        Intent intent = getIntent();
        if (intent == null || !intent.hasExtra(IntentKeys.YR_EXPERT_NOM)) {
            return false;
        }

        // 4.1 Na5dhou les textes, ynajmou ykounou null
        String nom = intent.getStringExtra(IntentKeys.YR_EXPERT_NOM);
        String specialite = intent.getStringExtra(IntentKeys.YR_EXPERT_SPECIALITE);
        String telephone = intent.getStringExtra(IntentKeys.YR_EXPERT_TELEPHONE);
        String email = intent.getStringExtra(IntentKeys.YR_EXPERT_EMAIL);

        // 4.2 Le nom w telephone obligatoire, sinon nraj3ou false
        // Ken specialite wala email mawjoudch, na3tiwhom chaine fergha
        if (nom == null || telephone == null) {
            return false;
        }
        if (specialite == null) {
            specialite = "";
        }
        if (email == null) {
            email = "";
        }

        // 4.3 Na5dhou les nombres w les valeurs boolean m3a valeurs par défaut
        double tarif = intent.getDoubleExtra(IntentKeys.YR_EXPERT_TARIF, 0);
        double latitude = intent.getDoubleExtra(IntentKeys.YR_EXPERT_LATITUDE, 0);
        double longitude = intent.getDoubleExtra(IntentKeys.YR_EXPERT_LONGITUDE, 0);
        boolean disponible = intent.getBooleanExtra(IntentKeys.YR_EXPERT_DISPONIBLE, false);
        int icone = intent.getIntExtra(IntentKeys.YR_EXPERT_ICONE, R.drawable.ic_appliance);

        // 4.4 Na5dhou position mta3 l'expert fel liste w nthabtou elli s7i7a
        // Position lezem tkoun bin 0 w total - 1
        int position = intent.getIntExtra(IntentKeys.YR_EXPERT_POSITION, -1);
        total = intent.getIntExtra(IntentKeys.YR_LISTE_TOTAL, 0);
        if (position < 0 || total <= 0 || position >= total) {
            return false;
        }
        rang = position + 1;   // Nzidou 1 5ater l'affichage yabda men 1 moch 0

        // 4.5 N3awdou n'créyiw objet Expert bel données elli 5dhinehom
        expert = new Expert(nom, specialite, tarif, telephone, email,
                latitude, longitude, disponible, icone);
        return true;
    }

    // 5. Fonction ta3 affichage les informations mta3 l'expert
    private void displayExpert() {
        ImageView imgIcone = findViewById(R.id.imgDetailIcone);
        TextView txtNom = findViewById(R.id.txtDetailNom);
        TextView txtSpecialite = findViewById(R.id.txtDetailSpecialite);
        TextView txtRang = findViewById(R.id.txtDetailRang);
        TextView txtTarif = findViewById(R.id.txtTarifValue);
        TextView txtTelephone = findViewById(R.id.txtTelephoneValue);
        TextView txtEmail = findViewById(R.id.txtEmailValue);
        TextView txtPosition = findViewById(R.id.txtPositionValue);
        TextView txtStatut = findViewById(R.id.txtStatutValue);

        imgIcone.setImageResource(expert.getIconeResId());
        txtNom.setText(expert.getNom());
        txtSpecialite.setText(expert.getSpecialite());

        // 5.1 N'affichiw rang mta3 l'expert, exemple: Intervenant n°4 sur 12
        txtRang.setText(getString(R.string.rank_format, rang, total));

        txtTarif.setText(getString(R.string.price_format, expert.getTarifFormate()));
        txtTelephone.setText(expert.getTelephone());
        txtEmail.setText(expert.getEmail());
        txtPosition.setText(getString(R.string.coords_format,
                String.valueOf(expert.getLatitude()),
                String.valueOf(expert.getLongitude())));

        // 5.2 N'affichiw ken l'expert disponible wala non
        // Vert ken disponible w rouge ken mahouche disponible
        if (expert.estDisponible()) {
            txtStatut.setText(R.string.status_available);
            txtStatut.setTextColor(ContextCompat.getColor(this, R.color.available_green));
        } else {
            txtStatut.setText(R.string.status_unavailable);
            txtStatut.setTextColor(ContextCompat.getColor(this, R.color.unavailable_red));
        }
    }

    // 6. Nربطou les 3 boutons bel actions mte3hom
    private void setupActionButtons() {
        Button btnAppeler = findViewById(R.id.btnAppeler);
        Button btnLocaliser = findViewById(R.id.btnLocaliser);
        Button btnDevis = findViewById(R.id.btnDevis);

        btnAppeler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                callExpert();
            }
        });

        btnLocaliser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                locateExpert();
            }
        });

        btnDevis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                requestQuote();
            }
        });
    }

    // 7. Fonction générale testa3mel Intent w tthabet ken fama application tnajem ta3mel l'action
    private void startImplicitIntent(Intent intent, int errorMessageResId) {
        // 7.1 resolveActivity tchouf ken fama application tnajem tnadhhem l'action
        // Ken ma famech application, traja3 null
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            // 7.2 Ken ma famech application, n'affichiw message d'erreur
            Toast.makeText(this, errorMessageResId, Toast.LENGTH_LONG).show();
        }
    }

    // 8. Action loula: appeler l'expert w n7adhrou numero fel clavier
    private void callExpert() {
        Uri numero = Uri.fromParts("tel", expert.getTelephone(), null);
        Intent intent = new Intent(Intent.ACTION_DIAL, numero);
        startImplicitIntent(intent, R.string.toast_no_dialer);
    }

    // 9. Action thenya: n7ellou l'emplacement mta3 l'expert fel carte bel GPS
    private void locateExpert() {
        String coordonnees = expert.getLatitude() + "," + expert.getLongitude();
        Uri uriCarte = Uri.parse("geo:" + coordonnees + "?q=" + coordonnees
                + "(" + Uri.encode(expert.getNom()) + ")");
        Intent intent = new Intent(Intent.ACTION_VIEW, uriCarte);
        startImplicitIntent(intent, R.string.toast_no_map);
    }

    // 10. Action theltha: nab3thou demande de devis par email
    private void requestQuote() {
        // 10.1 N7adhrou sujet w contenu mta3 l'email
        // Fel e5er nzidou signature mta3 les étudiants
        String sujet = getString(R.string.quote_subject,
                expert.getNom(), expert.getSpecialite());
        String message = getString(R.string.quote_body,
                expert.getNom(), expert.getSpecialite(), getString(R.string.signature_full));

        // 10.2 ACTION_SENDTO m3a mailto: bech y7ell application mta3 email bark
        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:"));
        intent.putExtra(Intent.EXTRA_EMAIL, new String[]{expert.getEmail()});
        intent.putExtra(Intent.EXTRA_SUBJECT, sujet);
        intent.putExtra(Intent.EXTRA_TEXT, message);

        startImplicitIntent(intent, R.string.toast_no_mail);
    }
}