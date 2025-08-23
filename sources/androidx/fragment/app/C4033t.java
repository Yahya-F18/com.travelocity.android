package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import p397l3.C42826i;

/* compiled from: FragmentController.java */
/* renamed from: androidx.fragment.app.t */
/* loaded from: classes.dex */
public class C4033t {

    /* renamed from: a */
    public final AbstractC4037v<?> f22307a;

    public C4033t(AbstractC4037v<?> abstractC4037v) {
        this.f22307a = abstractC4037v;
    }

    @NonNull
    /* renamed from: b */
    public static C4033t m18445b(@NonNull AbstractC4037v<?> abstractC4037v) {
        return new C4033t((AbstractC4037v) C42826i.m135061h(abstractC4037v, "callbacks == null"));
    }

    /* renamed from: a */
    public void m18446a(Fragment fragment) {
        FragmentManager fragmentManager = this.f22307a.getFragmentManager();
        AbstractC4037v<?> abstractC4037v = this.f22307a;
        fragmentManager.m18179p(abstractC4037v, abstractC4037v, fragment);
    }

    /* renamed from: c */
    public void m18447c() {
        this.f22307a.getFragmentManager().m18086C();
    }

    /* renamed from: d */
    public boolean m18448d(@NonNull MenuItem menuItem) {
        return this.f22307a.getFragmentManager().m18095F(menuItem);
    }

    /* renamed from: e */
    public void m18449e() {
        this.f22307a.getFragmentManager().m18098G();
    }

    /* renamed from: f */
    public void m18450f() {
        this.f22307a.getFragmentManager().m18104I();
    }

    /* renamed from: g */
    public void m18451g() {
        this.f22307a.getFragmentManager().m18129R();
    }

    /* renamed from: h */
    public void m18452h() {
        this.f22307a.getFragmentManager().m18136V();
    }

    /* renamed from: i */
    public void m18453i() {
        this.f22307a.getFragmentManager().m18138W();
    }

    /* renamed from: j */
    public void m18454j() {
        this.f22307a.getFragmentManager().m18142Y();
    }

    /* renamed from: k */
    public boolean m18455k() {
        return this.f22307a.getFragmentManager().m18156f0(true);
    }

    @NonNull
    /* renamed from: l */
    public FragmentManager m18456l() {
        return this.f22307a.getFragmentManager();
    }

    /* renamed from: m */
    public void m18457m() {
        this.f22307a.getFragmentManager().m18153d1();
    }

    /* renamed from: n */
    public View m18458n(View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        return this.f22307a.getFragmentManager().m18096F0().onCreateView(view, str, context, attributeSet);
    }
}
