package p035b4;

import android.database.Cursor;
import android.widget.Filter;

/* compiled from: CursorFilter.java */
/* renamed from: b4.b */
/* loaded from: classes.dex */
public class C5970b extends Filter {

    /* renamed from: a */
    public a f31287a;

    /* compiled from: CursorFilter.java */
    /* renamed from: b4.b$a */
    public interface a {
        /* renamed from: a */
        void mo5914a(Cursor cursor);

        /* renamed from: b */
        Cursor mo26718b();

        /* renamed from: c */
        Cursor mo5915c(CharSequence charSequence);

        CharSequence convertToString(Cursor cursor);
    }

    public C5970b(a aVar) {
        this.f31287a = aVar;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return this.f31287a.convertToString((Cursor) obj);
    }

    @Override // android.widget.Filter
    public Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor cursorMo5915c = this.f31287a.mo5915c(charSequence);
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (cursorMo5915c != null) {
            filterResults.count = cursorMo5915c.getCount();
            filterResults.values = cursorMo5915c;
            return filterResults;
        }
        filterResults.count = 0;
        filterResults.values = null;
        return filterResults;
    }

    @Override // android.widget.Filter
    public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        Cursor cursorMo26718b = this.f31287a.mo26718b();
        Object obj = filterResults.values;
        if (obj == null || obj == cursorMo26718b) {
            return;
        }
        this.f31287a.mo5914a((Cursor) obj);
    }
}
