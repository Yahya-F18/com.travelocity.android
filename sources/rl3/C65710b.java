package rl3;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* compiled from: ExpandableWidgetHelper.java */
/* renamed from: rl3.b */
/* loaded from: classes10.dex */
public final class C65710b {

    /* renamed from: a */
    @NonNull
    public final View f263712a;

    /* renamed from: b */
    public boolean f263713b = false;

    /* renamed from: c */
    public int f263714c = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public C65710b(InterfaceC65709a interfaceC65709a) {
        this.f263712a = (View) interfaceC65709a;
    }

    /* renamed from: a */
    public final void m205918a() {
        ViewParent parent = this.f263712a.getParent();
        if (parent instanceof CoordinatorLayout) {
            ((CoordinatorLayout) parent).m16156f(this.f263712a);
        }
    }

    /* renamed from: b */
    public int m205919b() {
        return this.f263714c;
    }

    /* renamed from: c */
    public boolean m205920c() {
        return this.f263713b;
    }

    /* renamed from: d */
    public void m205921d(@NonNull Bundle bundle) {
        this.f263713b = bundle.getBoolean("expanded", false);
        this.f263714c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.f263713b) {
            m205918a();
        }
    }

    @NonNull
    /* renamed from: e */
    public Bundle m205922e() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.f263713b);
        bundle.putInt("expandedComponentIdHint", this.f263714c);
        return bundle;
    }

    /* renamed from: f */
    public void m205923f(int i14) {
        this.f263714c = i14;
    }
}
