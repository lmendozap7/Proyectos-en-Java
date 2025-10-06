package Model;

import java.util.ArrayList;
import javax.swing.AbstractListModel;

/**
 *
 * @author 
 */
public class KGenericListModel extends AbstractListModel {

    private ArrayList values;

    /**
     * Constructor por defecto de la clase
     */
    public KGenericListModel() {
        this.values = new ArrayList();
    }

    /**
     * Constructor de la clase
     *
     * @param values lista de usuarios
     */
    public KGenericListModel(ArrayList values) {
        this.values = values;
    }

    /**
     * Adiciona un nuevo objeto
     *
     * @param item objeto
     */
    public void add(Object item) {
        int index = values.size();
        this.values.add(item);
        fireIntervalAdded(this, index, index);

    }

    /**
     * {@inheritDoc}
     */
    public int getSize() {
        return this.values.size();
    }

    /**
     * Devuelve el usuario en la posición especificada
     *
     * @param index índice del usuario
     *
     * @return usuario
     */
    public Object get(int index) {
        Object obj = this.values.get(index);
        return obj;
    }

    /**
     * Modifica el valor del objeto del usuario especificado
     *
     * @param item usuario
     */
    public void set(Object item) {
        int index = this.values.indexOf(item);
       
        if (index >= 0) {
            this.values.set(index, item);
            fireContentsChanged(this, index, index);
        } else {
            add(item);
        }


    }

    /**
     * {@inheritDoc}
     */
    public Object getElementAt(int index) {
        Object obj = this.values.get(index);
        return obj;
    }

    /**
     * Devuelve la lista de elementos del modelo
     *
     * @return usuarios
     */
    public ArrayList getValues() {
       

        return this.values;
    }

    /**
     * Modifica los valores del modelo
     *
     * @param values nuevos valore
     */
    public void setDataList(ArrayList values) {
        int index = this.values.size();

        if (index >= 1) {
            fireIntervalRemoved(this, 0, (index - 1));
        }

        int index1 = values.size();
        this.values = values;

        fireIntervalAdded(this, 0, index1);
        fireContentsChanged(this, 0, index1);
    }

    /**
     * Elimina el objeto especificado del modelo
     *
     * @param item objeto
     *
     * @return true si se pudo eliminar el objeto, false en caso contrario
     */
    public boolean remove(Object item) {
        int index = this.values.indexOf(item);
        boolean flag = this.values.remove(item);
        if (index >= 0) {
            fireIntervalRemoved(this, index, index);
        }
        return flag;
    }

    /**
     * Elimina el objeto de la posición especificada
     *
     * @param index índice
     *
     * @return objeto eliminado
     */
    public Object remove(int index) {
        Object item = this.values.remove(index);
        fireIntervalRemoved(this, index, index);
        return item;
    }

    /**
     * Elimina todos los objetos del modelo
     */
    public void clear() {
        int index1 = values.size() - 1;
        this.values.clear();

        if (index1 >= 0) {
            fireIntervalRemoved(this, 0, index1);
            fireContentsChanged(this, 0, index1);
        }
    }

    
}
