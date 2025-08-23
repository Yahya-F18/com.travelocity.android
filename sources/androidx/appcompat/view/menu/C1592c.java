package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.C1533R;
import androidx.appcompat.view.menu.InterfaceC1598i;
import androidx.appcompat.view.menu.InterfaceC1599j;
import java.util.ArrayList;

/* compiled from: ListMenuPresenter.java */
/* renamed from: androidx.appcompat.view.menu.c */
/* loaded from: classes.dex */
public class C1592c implements InterfaceC1598i, AdapterView.OnItemClickListener {

    /* renamed from: d */
    public Context f7746d;

    /* renamed from: e */
    public LayoutInflater f7747e;

    /* renamed from: f */
    public C1594e f7748f;

    /* renamed from: g */
    public ExpandedMenuView f7749g;

    /* renamed from: h */
    public int f7750h;

    /* renamed from: i */
    public int f7751i;

    /* renamed from: j */
    public int f7752j;

    /* renamed from: k */
    public InterfaceC1598i.a f7753k;

    /* renamed from: l */
    public a f7754l;

    /* compiled from: ListMenuPresenter.java */
    /* renamed from: androidx.appcompat.view.menu.c$a */
    public class a extends BaseAdapter {

        /* renamed from: d */
        public int f7755d = -1;

        public a() {
            m5218a();
        }

        /* renamed from: a */
        public void m5218a() {
            C1596g c1596gM5276v = C1592c.this.f7748f.m5276v();
            if (c1596gM5276v != null) {
                ArrayList<C1596g> arrayListM5280z = C1592c.this.f7748f.m5280z();
                int size = arrayListM5280z.size();
                for (int i14 = 0; i14 < size; i14++) {
                    if (arrayListM5280z.get(i14) == c1596gM5276v) {
                        this.f7755d = i14;
                        return;
                    }
                }
            }
            this.f7755d = -1;
        }

        @Override // android.widget.Adapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C1596g getItem(int i14) {
            ArrayList<C1596g> arrayListM5280z = C1592c.this.f7748f.m5280z();
            int i15 = i14 + C1592c.this.f7750h;
            int i16 = this.f7755d;
            if (i16 >= 0 && i15 >= i16) {
                i15++;
            }
            return arrayListM5280z.get(i15);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = C1592c.this.f7748f.m5280z().size() - C1592c.this.f7750h;
            return this.f7755d < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i14) {
            return i14;
        }

        @Override // android.widget.Adapter
        public View getView(int i14, View view, ViewGroup viewGroup) {
            if (view == null) {
                C1592c c1592c = C1592c.this;
                view = c1592c.f7747e.inflate(c1592c.f7752j, viewGroup, false);
            }
            ((InterfaceC1599j.a) view).mo5151d(getItem(i14), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            m5218a();
            super.notifyDataSetChanged();
        }
    }

    public C1592c(Context context, int i14) {
        this(i14, 0);
        this.f7746d = context;
        this.f7747e = LayoutInflater.from(context);
    }

    /* renamed from: a */
    public ListAdapter m5216a() {
        if (this.f7754l == null) {
            this.f7754l = new a();
        }
        return this.f7754l;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: b */
    public void mo5178b(C1594e c1594e, boolean z14) {
        InterfaceC1598i.a aVar = this.f7753k;
        if (aVar != null) {
            aVar.mo4981b(c1594e, z14);
        }
    }

    /* renamed from: c */
    public InterfaceC1599j m5217c(ViewGroup viewGroup) {
        if (this.f7749g == null) {
            this.f7749g = (ExpandedMenuView) this.f7747e.inflate(C1533R.layout.abc_expanded_menu_layout, viewGroup, false);
            if (this.f7754l == null) {
                this.f7754l = new a();
            }
            this.f7749g.setAdapter((ListAdapter) this.f7754l);
            this.f7749g.setOnItemClickListener(this);
        }
        return this.f7749g;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: d */
    public boolean mo5180d(C1594e c1594e, C1596g c1596g) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: e */
    public void mo5181e(boolean z14) {
        a aVar = this.f7754l;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: f */
    public boolean mo5201f() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: g */
    public boolean mo5182g(C1594e c1594e, C1596g c1596g) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: h */
    public void mo5183h(Context context, C1594e c1594e) {
        if (this.f7751i != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f7751i);
            this.f7746d = contextThemeWrapper;
            this.f7747e = LayoutInflater.from(contextThemeWrapper);
        } else if (this.f7746d != null) {
            this.f7746d = context;
            if (this.f7747e == null) {
                this.f7747e = LayoutInflater.from(context);
            }
        }
        this.f7748f = c1594e;
        a aVar = this.f7754l;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: i */
    public void mo5184i(InterfaceC1598i.a aVar) {
        this.f7753k = aVar;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: j */
    public boolean mo5185j(SubMenuC1601l subMenuC1601l) {
        if (!subMenuC1601l.hasVisibleItems()) {
            return false;
        }
        new DialogInterfaceOnKeyListenerC1595f(subMenuC1601l).m5282d(null);
        InterfaceC1598i.a aVar = this.f7753k;
        if (aVar == null) {
            return true;
        }
        aVar.mo4982c(subMenuC1601l);
        return true;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i14, long j14) {
        this.f7748f.m5238N(this.f7754l.getItem(i14), this, 0);
    }

    public C1592c(int i14, int i15) {
        this.f7752j = i14;
        this.f7751i = i15;
    }
}
