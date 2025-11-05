package moviles.pablohiguero.recyclerviewfrutas.adapters;
import android.text.Layout;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import io.realm.Realm;
import moviles.pablohiguero.recyclerviewfrutas.R;
import moviles.pablohiguero.recyclerviewfrutas.model.Elementos;

public class ElementAdapter extends RecyclerView.Adapter<ElementAdapter.ElementDataHolder> {
    private OnItemClickListener OnItemClickListener;
    private List<Elementos> elementos;
    private Boolean bol;
    public ElementAdapter(List<Elementos> elementos, OnItemClickListener OnItemClickListener, Boolean bol){
        this.elementos = elementos;
        this.bol = bol;
        this.OnItemClickListener = OnItemClickListener;
    }
    public ElementDataHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView;
        int layoutId = 0;
        if (bol) {
           layoutId = R.layout.item_view;
        }
        else
        {
            layoutId = R.layout.item_view2;
        }
        itemView = LayoutInflater.from(parent.getContext()).inflate(layoutId, parent, false);
        return new ElementDataHolder(itemView, OnItemClickListener);
    }

    @Override
    public void onBindViewHolder(@NonNull ElementAdapter.ElementDataHolder holder, int position) {
        holder.assingData(elementos.get(position));
    }
    @Override
    public int getItemCount() {
        return this.elementos.size();
    }
    public class ElementDataHolder extends RecyclerView.ViewHolder  {
        private TextView colorText;
        private ImageView elementImage;
        private OnItemClickListener OnItemClickListener;
        public ElementDataHolder(@NonNull View itemView, OnItemClickListener listener) {
            super(itemView);
            colorText = itemView.findViewById(R.id.txtView);
            elementImage = itemView.findViewById(R.id.imgView);
            this.OnItemClickListener = listener;
        }
        public void assingData(Elementos elemento) {
            colorText.setText(elemento.getTexto());
            elementImage.setImageResource(elemento.getImagenId());
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    OnItemClickListener.onItemClick(elemento.getTexto());
                }
            });
        }
    }
    public interface OnItemClickListener {
        void onItemClick(String name);
    }
}
