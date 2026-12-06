package youssef.rezgui.sosintervention;

import android.content.Context;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import java.util.List;

// 1. Adapter personnalisé يرث من ArrayAdapter<Expert> (condition obligatoire fel examen)
public class ExpertAdapter extends ArrayAdapter<Expert> {

    // 2. Seuil mta3 tarif: el mise en forme tetbadel ken ki tarif ykoun akber men 50 DT
    private static final double SEUIL_TARIF = 50;

    // 3. Constructeur: na3tiwh contexte w liste mta3 les experts
    // 0 5ater a7na bech n3amlou design mta3 kol ligne wa7adna fel getView
    public ExpertAdapter(@NonNull Context context, @NonNull List<Expert> experts) {
        super(context, 0, experts);
    }

    // 4. Fonction getView: tet3ayet kol mara bech naffichiw ligne fel liste
    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {

        // 4.1 Ken fama ancienne ligne nesta3mlouha, sinon ncréyiw ligne jdida men item_expert.xml
        View itemView = convertView;
        if (itemView == null) {
            itemView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_expert, parent, false);
        }

        // 4.2 Njibou l'expert elli fi position hedhi w nthabtou ken mahouche null
        Expert expert = getItem(position);
        if (expert == null) {
            return itemView;
        }

        // 4.3 Nربطou les éléments graphiques bel variables mte3hom
        ImageView imgSpecialite = itemView.findViewById(R.id.imgSpecialite);
        TextView txtNom = itemView.findViewById(R.id.txtNom);
        TextView txtSpecialite = itemView.findViewById(R.id.txtSpecialite);
        TextView txtTarif = itemView.findViewById(R.id.txtTarif);
        View viewDisponibilite = itemView.findViewById(R.id.viewDisponibilite);

        // 4.4 N7ottou les informations mta3 l'expert fel interface
        imgSpecialite.setImageResource(expert.getIconeResId());
        txtNom.setText(expert.getNom());
        txtSpecialite.setText(expert.getSpecialite());
        txtTarif.setText(getContext().getString(R.string.price_format, expert.getTarifFormate()));

        // 4.5 Indicateur mta3 disponibilité: vert ken disponible w rouge ken non
        if (expert.estDisponible()) {
            viewDisponibilite.setBackgroundResource(R.drawable.bg_status_available);
            viewDisponibilite.setContentDescription(getContext().getString(R.string.status_available));
        } else {
            viewDisponibilite.setBackgroundResource(R.drawable.bg_status_unavailable);
            viewDisponibilite.setContentDescription(getContext().getString(R.string.status_unavailable));
        }

        // 4.6 Mise en forme conditionnelle: expert non disponible w tarifou akber men 50 DT
        boolean ligneGrisee = !expert.estDisponible() && expert.getTarifHoraire() > SEUIL_TARIF;

        if (ligneGrisee) {
            // 4.6.1 N7ottou fond gris clair w tarif b rouge barré
            itemView.setBackgroundColor(
                    ContextCompat.getColor(getContext(), R.color.row_unavailable_gray));
            txtTarif.setTextColor(ContextCompat.getColor(getContext(), R.color.unavailable_red));
            txtTarif.setPaintFlags(txtTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            // 4.6.2 Fel les autres cas, narj3ou lel affichage normal
            // Important: lezem narj3ou les couleurs w format normal 5ater ListView testa3mel les anciennes lignes (convertView)
            itemView.setBackgroundColor(
                    ContextCompat.getColor(getContext(), R.color.card_background));
            txtTarif.setTextColor(ContextCompat.getColor(getContext(), R.color.text_price));
            txtTarif.setPaintFlags(txtTarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
        }

        // 4.7 Narj3ou la ligne ba3d ma wallew les informations w le design wajdin
        return itemView;
    }
}