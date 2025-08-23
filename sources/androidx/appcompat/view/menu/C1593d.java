package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.InterfaceC1599j;
import java.util.ArrayList;

/* compiled from: MenuAdapter.java */
/* renamed from: androidx.appcompat.view.menu.d */
/* loaded from: classes.dex */
public class C1593d extends BaseAdapter {

    /* renamed from: d */
    public C1594e f7757d;

    /* renamed from: e */
    public int f7758e = -1;

    /* renamed from: f */
    public boolean f7759f;

    /* renamed from: g */
    public final boolean f7760g;

    /* renamed from: h */
    public final LayoutInflater f7761h;

    /* renamed from: i */
    public final int f7762i;

    public C1593d(C1594e c1594e, LayoutInflater layoutInflater, boolean z14, int i14) {
        this.f7760g = z14;
        this.f7761h = layoutInflater;
        this.f7757d = c1594e;
        this.f7762i = i14;
        m5220a();
    }

    /* renamed from: a */
    public void m5220a() {
        C1596g c1596gM5276v = this.f7757d.m5276v();
        if (c1596gM5276v != null) {
            ArrayList<C1596g> arrayListM5280z = this.f7757d.m5280z();
            int size = arrayListM5280z.size();
            for (int i14 = 0; i14 < size; i14++) {
                if (arrayListM5280z.get(i14) == c1596gM5276v) {
                    this.f7758e = i14;
                    return;
                }
            }
        }
        this.f7758e = -1;
    }

    /* renamed from: b */
    public C1594e m5221b() {
        return this.f7757d;
    }

    @Override // android.widget.Adapter
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public C1596g getItem(int i14) {
        ArrayList<C1596g> arrayListM5280z = this.f7760g ? this.f7757d.m5280z() : this.f7757d.m5229E();
        int i15 = this.f7758e;
        if (i15 >= 0 && i14 >= i15) {
            i14++;
        }
        return arrayListM5280z.get(i14);
    }

    /* renamed from: d */
    public void m5223d(boolean z14) {
        this.f7759f = z14;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f7758e < 0 ? (this.f7760g ? this.f7757d.m5280z() : this.f7757d.m5229E()).size() : r0.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i14) {
        return i14;
    }

    @Override // android.widget.Adapter
    public View getView(int i14, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f7761h.inflate(this.f7762i, viewGroup, false);
        }
        int groupId = getItem(i14).getGroupId();
        int i15 = i14 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f7757d.mo5231G() && groupId != (i15 >= 0 ? getItem(i15).getGroupId() : groupId));
        InterfaceC1599j.a aVar = (InterfaceC1599j.a) view;
        if (this.f7759f) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.mo5151d(getItem(i14), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        m5220a();
        super.notifyDataSetChanged();
    }
}
