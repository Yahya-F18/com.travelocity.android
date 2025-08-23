package com.activeandroid.widget;

import android.content.Context;
import android.widget.ArrayAdapter;
import com.activeandroid.Model;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public class ModelAdapter<T extends Model> extends ArrayAdapter<T> {
    public ModelAdapter(Context context, int i14) {
        super(context, i14);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public long getItemId(int i14) {
        Model model = (Model) getItem(i14);
        if (model != null) {
            return model.getId().longValue();
        }
        return -1L;
    }

    public void setData(Collection<? extends T> collection) {
        clear();
        if (collection != null) {
            Iterator<? extends T> it = collection.iterator();
            while (it.hasNext()) {
                add(it.next());
            }
        }
    }

    public ModelAdapter(Context context, int i14, int i15) {
        super(context, i14, i15);
    }

    public ModelAdapter(Context context, int i14, List<T> list) {
        super(context, i14, list);
    }

    public ModelAdapter(Context context, int i14, int i15, List<T> list) {
        super(context, i14, i15, list);
    }
}
