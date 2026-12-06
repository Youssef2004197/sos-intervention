package youssef.rezgui.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

// 1. Ecran principal: liste mta3 les experts m3a filtre mta3 disponibilité
public class MainActivity extends AppCompatActivity {

    // 2. Les variables
    private ArrayList<Expert> allExperts;   // Liste complète, ma nbaddlouch fiha ba3d ma ncréyiwha
    private ExpertAdapter adapter;          // Na3mlou adapter marra wa7da w nesta3mlouh dima
    private ListView listViewExperts;
    private CheckBox checkBoxDisponibles;
    private TextView txtEmpty;

    // 3. Cycle de vie: création mta3 l'ecran
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 3.1 Nربطou les éléments graphiques bel variables
        listViewExperts = findViewById(R.id.listViewExperts);
        checkBoxDisponibles = findViewById(R.id.checkBoxDisponibles);
        txtEmpty = findViewById(R.id.txtEmpty);

        // 3.2 Nchargiw les 12 experts fel mémoire
        allExperts = createExperts();

        // 3.3 Ncréyiw adapter marra wa7da bark
        // Na3tiwh copie men la liste bech liste complète ma tetfas5ech ki na3mlou filtre
        adapter = new ExpertAdapter(this, new ArrayList<Expert>(allExperts));
        listViewExperts.setAdapter(adapter);
        listViewExperts.setEmptyView(txtEmpty);

        // 3.4 Ki nenzelou 3al CheckBox, nbadlou contenu mta3 nafs l'adapter
        // Ma ncréyiwouch adapter jdid
        checkBoxDisponibles.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                        applyFilter(isChecked);
                    }
                });

        // 3.5 Ki nenzelou 3la expert fel liste, n7ellou ecran mta3 détails
        listViewExperts.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                openDetail(position);
            }
        });
    }

    // 4. Filtrage: nesta3mlou nafs l'adapter, nfarrghouh w n3awdou n3abbiwh
    private void applyFilter(boolean seulementDisponibles) {
        // 4.1 Nwa9fou notification automatique bech liste ma tetbaddelch barcha marrat
        adapter.setNotifyOnChange(false);

        // 4.2 Nfarrghou l'adapter, ama liste complète allExperts teb9a kif ma hiya
        adapter.clear();

        // 4.3 Nzidou ken les experts elli yesta7a9ou yodh'hrou fel liste
        for (Expert expert : allExperts) {
            if (!seulementDisponibles || expert.estDisponible()) {
                adapter.add(expert);
            }
        }

        // 4.4 N3almou l'affichage elli liste tetbaddlet marra wa7da
        adapter.notifyDataSetChanged();
    }

    // 5. N7ellou DetailActivity b Intent explicite w nab3thou les informations mta3 l'expert
    private void openDetail(int position) {
        // 5.1 Position hiya blaset l'expert fel liste affichée (ba3d filtrage)
        Expert expert = adapter.getItem(position);
        if (expert == null) {
            return;
        }

        Intent intent = new Intent(MainActivity.this, DetailActivity.class);

        // 5.2 Nab3thou les informations lkol b les clés elli 7adharnahom fi IntentKeys
        intent.putExtra(IntentKeys.YR_EXPERT_NOM, expert.getNom());
        intent.putExtra(IntentKeys.YR_EXPERT_SPECIALITE, expert.getSpecialite());
        intent.putExtra(IntentKeys.YR_EXPERT_TARIF, expert.getTarifHoraire());
        intent.putExtra(IntentKeys.YR_EXPERT_TELEPHONE, expert.getTelephone());
        intent.putExtra(IntentKeys.YR_EXPERT_EMAIL, expert.getEmail());
        intent.putExtra(IntentKeys.YR_EXPERT_LATITUDE, expert.getLatitude());
        intent.putExtra(IntentKeys.YR_EXPERT_LONGITUDE, expert.getLongitude());
        intent.putExtra(IntentKeys.YR_EXPERT_DISPONIBLE, expert.estDisponible());
        intent.putExtra(IntentKeys.YR_EXPERT_ICONE, expert.getIconeResId());

        // 5.3 Nab3thou position mta3 l'expert fel liste affichée w nombre total mta3 les éléments
        intent.putExtra(IntentKeys.YR_EXPERT_POSITION, position);
        intent.putExtra(IntentKeys.YR_LISTE_TOTAL, adapter.getCount());

        startActivity(intent);
    }

    // 6. Création mta3 liste initiale fiha 12 experts: disponibles w non disponibles
    private ArrayList<Expert> createExperts() {
        ArrayList<Expert> list = new ArrayList<>();

        list.add(new Expert("Ahmed Ben Salah", "Plombier", 45,
                "+21620100001", "ahmed.bensalah@sos-intervention.tn",
                36.8625, 10.1956, true, R.drawable.ic_plumber));

        list.add(new Expert("Mohamed Trabelsi", "Serrurier", 60,
                "+21620100002", "mohamed.trabelsi@sos-intervention.tn",
                36.8092, 10.1380, false, R.drawable.ic_locksmith));

        list.add(new Expert("Sami Gharbi", "Électricien", 55,
                "+21620100003", "sami.gharbi@sos-intervention.tn",
                36.8440, 10.1700, true, R.drawable.ic_electrician));

        list.add(new Expert("Karim Jebali", "Réparateur Telecom", 40,
                "+21620100004", "karim.jebali@sos-intervention.tn",
                36.7530, 10.2310, false, R.drawable.ic_telecom));

        list.add(new Expert("Nadia Mansouri", "Réparatrice de machine à café", 35,
                "+21620100005", "nadia.mansouri@sos-intervention.tn",
                36.8830, 10.3220, true, R.drawable.ic_coffee));

        list.add(new Expert("Hichem Dridi", "Plombier", 70,
                "+21620100006", "hichem.dridi@sos-intervention.tn",
                36.8300, 10.2300, false, R.drawable.ic_plumber));

        list.add(new Expert("Walid Chaabane", "Serrurier", 50,
                "+21620100007", "walid.chaabane@sos-intervention.tn",
                36.8100, 10.1000, false, R.drawable.ic_locksmith));

        list.add(new Expert("Rim Kefi", "Technicienne climatisation", 65,
                "+21620100008", "rim.kefi@sos-intervention.tn",
                36.8500, 10.3300, true, R.drawable.ic_climatisation));

        list.add(new Expert("Anis Bouzid", "Électricien", 48.5,
                "+21620100009", "anis.bouzid@sos-intervention.tn",
                36.7700, 10.2700, false, R.drawable.ic_electrician));

        list.add(new Expert("Fatma Saidi", "Réparatrice électroménager", 52.5,
                "+21620100010", "fatma.saidi@sos-intervention.tn",
                36.7300, 10.2100, false, R.drawable.ic_appliance));

        list.add(new Expert("Bilel Hamdi", "Menuisier", 42,
                "+21620100011", "bilel.hamdi@sos-intervention.tn",
                36.8700, 10.2500, true, R.drawable.ic_carpenter));

        list.add(new Expert("Salma Ouertani", "Réparatrice Telecom", 58,
                "+21620100012", "salma.ouertani@sos-intervention.tn",
                36.8300, 10.2300, true, R.drawable.ic_telecom));

        return list;
    }
}