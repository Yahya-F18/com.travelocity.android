package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.InterfaceC1598i;
import androidx.appcompat.view.menu.InterfaceC1599j;
import java.util.ArrayList;

/* compiled from: BaseMenuPresenter.java */
/* renamed from: androidx.appcompat.view.menu.a */
/* loaded from: classes.dex */
public abstract class AbstractC1590a implements InterfaceC1598i {

    /* renamed from: d */
    public Context f7699d;

    /* renamed from: e */
    public Context f7700e;

    /* renamed from: f */
    public C1594e f7701f;

    /* renamed from: g */
    public LayoutInflater f7702g;

    /* renamed from: h */
    public LayoutInflater f7703h;

    /* renamed from: i */
    public InterfaceC1598i.a f7704i;

    /* renamed from: j */
    public int f7705j;

    /* renamed from: k */
    public int f7706k;

    /* renamed from: l */
    public InterfaceC1599j f7707l;

    /* renamed from: m */
    public int f7708m;

    public AbstractC1590a(Context context, int i14, int i15) {
        this.f7699d = context;
        this.f7702g = LayoutInflater.from(context);
        this.f7705j = i14;
        this.f7706k = i15;
    }

    /* renamed from: a */
    public void m5177a(View view, int i14) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f7707l).addView(view, i14);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: b */
    public void mo5178b(C1594e c1594e, boolean z14) {
        InterfaceC1598i.a aVar = this.f7704i;
        if (aVar != null) {
            aVar.mo4981b(c1594e, z14);
        }
    }

    /* renamed from: c */
    public abstract void mo5179c(C1596g c1596g, InterfaceC1599j.a aVar);

    @Override // androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: d */
    public boolean mo5180d(C1594e c1594e, C1596g c1596g) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: e */
    public void mo5181e(boolean z14) {
        ViewGroup viewGroup = (ViewGroup) this.f7707l;
        if (viewGroup == null) {
            return;
        }
        C1594e c1594e = this.f7701f;
        int i14 = 0;
        if (c1594e != null) {
            c1594e.m5272r();
            ArrayList<C1596g> arrayListM5229E = this.f7701f.m5229E();
            int size = arrayListM5229E.size();
            int i15 = 0;
            for (int i16 = 0; i16 < size; i16++) {
                C1596g c1596g = arrayListM5229E.get(i16);
                if (mo5192q(i15, c1596g)) {
                    View childAt = viewGroup.getChildAt(i15);
                    C1596g itemData = childAt instanceof InterfaceC1599j.a ? ((InterfaceC1599j.a) childAt).getItemData() : null;
                    View viewMo5189n = mo5189n(c1596g, childAt, viewGroup);
                    if (c1596g != itemData) {
                        viewMo5189n.setPressed(false);
                        viewMo5189n.jumpDrawablesToCurrentState();
                    }
                    if (viewMo5189n != childAt) {
                        m5177a(viewMo5189n, i15);
                    }
                    i15++;
                }
            }
            i14 = i15;
        }
        while (i14 < viewGroup.getChildCount()) {
            if (!mo5187l(viewGroup, i14)) {
                i14++;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: g */
    public boolean mo5182g(C1594e c1594e, C1596g c1596g) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: h */
    public void mo5183h(Context context, C1594e c1594e) {
        this.f7700e = context;
        this.f7703h = LayoutInflater.from(context);
        this.f7701f = c1594e;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: i */
    public void mo5184i(InterfaceC1598i.a aVar) {
        this.f7704i = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.appcompat.view.menu.e] */
    @Override // androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: j */
    public boolean mo5185j(SubMenuC1601l subMenuC1601l) {
        InterfaceC1598i.a aVar = this.f7704i;
        SubMenuC1601l subMenuC1601l2 = subMenuC1601l;
        if (aVar == null) {
            return false;
        }
        if (subMenuC1601l == null) {
            subMenuC1601l2 = this.f7701f;
        }
        return aVar.mo4982c(subMenuC1601l2);
    }

    /* renamed from: k */
    public InterfaceC1599j.a m5186k(ViewGroup viewGroup) {
        return (InterfaceC1599j.a) this.f7702g.inflate(this.f7706k, viewGroup, false);
    }

    /* renamed from: l */
    public boolean mo5187l(ViewGroup viewGroup, int i14) {
        viewGroup.removeViewAt(i14);
        return true;
    }

    /* renamed from: m */
    public InterfaceC1598i.a m5188m() {
        return this.f7704i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n */
    public View mo5189n(C1596g c1596g, View view, ViewGroup viewGroup) {
        InterfaceC1599j.a aVarM5186k = view instanceof InterfaceC1599j.a ? (InterfaceC1599j.a) view : m5186k(viewGroup);
        mo5179c(c1596g, aVarM5186k);
        return (View) aVarM5186k;
    }

    /* renamed from: o */
    public InterfaceC1599j mo5190o(ViewGroup viewGroup) {
        if (this.f7707l == null) {
            InterfaceC1599j interfaceC1599j = (InterfaceC1599j) this.f7702g.inflate(this.f7705j, viewGroup, false);
            this.f7707l = interfaceC1599j;
            interfaceC1599j.mo5158a(this.f7701f);
            mo5181e(true);
        }
        return this.f7707l;
    }

    /* renamed from: p */
    public void m5191p(int i14) {
        this.f7708m = i14;
    }

    /* renamed from: q */
    public abstract boolean mo5192q(int i14, C1596g c1596g);
}
