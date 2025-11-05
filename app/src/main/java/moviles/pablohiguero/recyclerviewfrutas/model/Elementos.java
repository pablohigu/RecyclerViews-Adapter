package moviles.pablohiguero.recyclerviewfrutas.model;

import io.realm.RealmObject;
import io.realm.annotations.PrimaryKey;
import moviles.pablohiguero.recyclerviewfrutas.app.MyApplication;

public class Elementos extends RealmObject {
    @PrimaryKey
    private int id;
    private String texto;
    private int imagenId;

    public Elementos(String texto, int imagenId) {
        this.texto = texto;
        this.imagenId = imagenId;
        this.id= MyApplication.elementsID.incrementAndGet();
    }
    public Elementos(){

    }
    public String getTexto() {
        return texto;
    }
    public void setTexto(String texto) {
        this.texto = texto;
    }
    public int getImagenId() {
        return imagenId;
    }
    public void setImagenId(int imagenId) {
        this.imagenId = imagenId;
    }
}
