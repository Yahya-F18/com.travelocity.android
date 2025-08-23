package p035b4;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import p035b4.C5970b;

/* compiled from: CursorAdapter.java */
/* renamed from: b4.a */
/* loaded from: classes.dex */
public abstract class AbstractC5969a extends BaseAdapter implements Filterable, C5970b.a {

    /* renamed from: d */
    public boolean f31277d;

    /* renamed from: e */
    public boolean f31278e;

    /* renamed from: f */
    public Cursor f31279f;

    /* renamed from: g */
    public Context f31280g;

    /* renamed from: h */
    public int f31281h;

    /* renamed from: i */
    public a f31282i;

    /* renamed from: j */
    public DataSetObserver f31283j;

    /* renamed from: k */
    public C5970b f31284k;

    /* compiled from: CursorAdapter.java */
    /* renamed from: b4.a$a */
    public class a extends ContentObserver {
        public a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z14) {
            AbstractC5969a.this.m26721h();
        }
    }

    /* compiled from: CursorAdapter.java */
    /* renamed from: b4.a$b */
    public class b extends DataSetObserver {
        public b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            AbstractC5969a abstractC5969a = AbstractC5969a.this;
            abstractC5969a.f31277d = true;
            abstractC5969a.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            AbstractC5969a abstractC5969a = AbstractC5969a.this;
            abstractC5969a.f31277d = false;
            abstractC5969a.notifyDataSetInvalidated();
        }
    }

    public AbstractC5969a(Context context, Cursor cursor, boolean z14) {
        m26719e(context, cursor, z14 ? 1 : 2);
    }

    /* renamed from: a */
    public void mo5914a(Cursor cursor) {
        Cursor cursorM26722l = m26722l(cursor);
        if (cursorM26722l != null) {
            cursorM26722l.close();
        }
    }

    @Override // p035b4.C5970b.a
    /* renamed from: b */
    public Cursor mo26718b() {
        return this.f31279f;
    }

    public abstract CharSequence convertToString(Cursor cursor);

    /* renamed from: d */
    public abstract void mo5916d(View view, Context context, Cursor cursor);

    /* renamed from: e */
    public void m26719e(Context context, Cursor cursor, int i14) {
        if ((i14 & 1) == 1) {
            i14 |= 2;
            this.f31278e = true;
        } else {
            this.f31278e = false;
        }
        boolean z14 = cursor != null;
        this.f31279f = cursor;
        this.f31277d = z14;
        this.f31280g = context;
        this.f31281h = z14 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i14 & 2) == 2) {
            this.f31282i = new a();
            this.f31283j = new b();
        } else {
            this.f31282i = null;
            this.f31283j = null;
        }
        if (z14) {
            a aVar = this.f31282i;
            if (aVar != null) {
                cursor.registerContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.f31283j;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    /* renamed from: f */
    public abstract View mo26720f(Context context, Cursor cursor, ViewGroup viewGroup);

    /* renamed from: g */
    public abstract View mo5917g(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f31277d || (cursor = this.f31279f) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i14, View view, ViewGroup viewGroup) {
        if (!this.f31277d) {
            return null;
        }
        this.f31279f.moveToPosition(i14);
        if (view == null) {
            view = mo26720f(this.f31280g, this.f31279f, viewGroup);
        }
        mo5916d(view, this.f31280g, this.f31279f);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f31284k == null) {
            this.f31284k = new C5970b(this);
        }
        return this.f31284k;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i14) {
        Cursor cursor;
        if (!this.f31277d || (cursor = this.f31279f) == null) {
            return null;
        }
        cursor.moveToPosition(i14);
        return this.f31279f;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i14) {
        Cursor cursor;
        if (this.f31277d && (cursor = this.f31279f) != null && cursor.moveToPosition(i14)) {
            return this.f31279f.getLong(this.f31281h);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i14, View view, ViewGroup viewGroup) {
        if (!this.f31277d) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.f31279f.moveToPosition(i14)) {
            if (view == null) {
                view = mo5917g(this.f31280g, this.f31279f, viewGroup);
            }
            mo5916d(view, this.f31280g, this.f31279f);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i14);
    }

    /* renamed from: h */
    public void m26721h() {
        Cursor cursor;
        if (!this.f31278e || (cursor = this.f31279f) == null || cursor.isClosed()) {
            return;
        }
        this.f31277d = this.f31279f.requery();
    }

    /* renamed from: l */
    public Cursor m26722l(Cursor cursor) {
        Cursor cursor2 = this.f31279f;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            a aVar = this.f31282i;
            if (aVar != null) {
                cursor2.unregisterContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.f31283j;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f31279f = cursor;
        if (cursor == null) {
            this.f31281h = -1;
            this.f31277d = false;
            notifyDataSetInvalidated();
            return cursor2;
        }
        a aVar2 = this.f31282i;
        if (aVar2 != null) {
            cursor.registerContentObserver(aVar2);
        }
        DataSetObserver dataSetObserver2 = this.f31283j;
        if (dataSetObserver2 != null) {
            cursor.registerDataSetObserver(dataSetObserver2);
        }
        this.f31281h = cursor.getColumnIndexOrThrow("_id");
        this.f31277d = true;
        notifyDataSetChanged();
        return cursor2;
    }
}
