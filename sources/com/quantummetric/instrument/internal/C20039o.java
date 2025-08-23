package com.quantummetric.instrument.internal;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.quantummetric.instrument.internal.C19931b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* renamed from: com.quantummetric.instrument.internal.o */
/* loaded from: classes11.dex */
final class C20039o extends FragmentManager.AbstractC3984l {

    /* renamed from: a */
    private final List<String> f67969a;

    /* renamed from: b */
    private final List<String> f67970b;

    /* renamed from: c */
    private final List<String> f67971c;

    /* renamed from: d */
    private final C19931b.AnonymousClass10 f67972d;

    /* renamed from: e */
    private volatile boolean f67973e = false;

    /* renamed from: f */
    private final C20040p f67974f;

    /* renamed from: g */
    private final C19997di f67975g;

    /* renamed from: h */
    private final C20021f f67976h;

    /* renamed from: com.quantummetric.instrument.internal.o$a */
    public static class a {

        /* renamed from: a */
        Class<?> f67977a;

        /* renamed from: b */
        String f67978b;

        /* renamed from: c */
        int f67979c;

        /* renamed from: d */
        int f67980d;

        /* renamed from: e */
        int f67981e;

        public a(Fragment fragment, View view) {
            this.f67977a = fragment.getClass();
            this.f67978b = fragment.getClass().getSimpleName();
            this.f67979c = fragment.hashCode();
            this.f67980d = view.hashCode();
            if (fragment instanceof DialogInterfaceOnCancelListenerC4017l) {
                this.f67981e = C20020ed.m57250f(view);
            }
        }

        public final boolean equals(Object obj) {
            return (obj instanceof a) && obj.hashCode() == hashCode();
        }

        public final int hashCode() {
            return this.f67979c * 31;
        }

        @NonNull
        public final String toString() {
            return this.f67978b + " | " + this.f67979c + " | " + this.f67980d;
        }
    }

    public C20039o(C19931b.AnonymousClass10 anonymousClass10, C20040p c20040p, C19997di c19997di, C20021f c20021f, C19985cy c19985cy) {
        this.f67974f = c20040p;
        this.f67975g = c19997di;
        this.f67976h = c20021f;
        ArrayList arrayList = new ArrayList();
        this.f67969a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f67970b = arrayList2;
        this.f67971c = new CopyOnWriteArrayList();
        if (c19985cy.m56817c()) {
            C19973cm c19973cmM56820f = c19985cy.m56820f();
            arrayList.addAll(C19973cm.m56649a((JSONObject) c19973cmM56820f, "fragment_event_blacklist"));
            arrayList2.addAll(C19973cm.m56649a((JSONObject) c19973cmM56820f, "fragment_event_regex_blacklist"));
        }
        this.f67972d = anonymousClass10;
    }

    /* renamed from: a */
    public final void m57387a() {
        this.f67973e = true;
    }

    /* renamed from: b */
    public final void m57388b() {
        this.f67973e = false;
        if (this.f67971c.size() > 0) {
            Iterator<String> it = this.f67971c.iterator();
            while (it.hasNext()) {
                C20012dx.m57161a(-35, it.next(), null, new C19991dc[0]);
            }
            this.f67971c.clear();
        }
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public final void onFragmentActivityCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        super.onFragmentActivityCreated(fragmentManager, fragment, bundle);
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public final void onFragmentAttached(FragmentManager fragmentManager, Fragment fragment, Context context) {
        super.onFragmentAttached(fragmentManager, fragment, context);
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public final void onFragmentCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        super.onFragmentCreated(fragmentManager, fragment, bundle);
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public final void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        super.onFragmentDestroyed(fragmentManager, fragment);
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public final void onFragmentDetached(FragmentManager fragmentManager, Fragment fragment) {
        super.onFragmentDetached(fragmentManager, fragment);
        this.f67974f.m57399c(fragment.getClass().getSimpleName());
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public final void onFragmentPaused(FragmentManager fragmentManager, Fragment fragment) {
        super.onFragmentPaused(fragmentManager, fragment);
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public final void onFragmentPreAttached(FragmentManager fragmentManager, Fragment fragment, Context context) {
        super.onFragmentPreAttached(fragmentManager, fragment, context);
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public final void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
        List<String> list;
        super.onFragmentResumed(fragmentManager, fragment);
        try {
            if (C19985cy.m56806a().m56816b()) {
                View view = fragment.getView();
                String simpleName = fragment.getClass().getSimpleName();
                if (view != null) {
                    this.f67974f.m57394a(view, simpleName);
                }
                if (C20014dz.m57168a()) {
                    return;
                }
                if (!fragment.getClass().getName().contains("androidx.navigation") && (((list = this.f67969a) == null || !list.contains(simpleName)) && !C20020ed.m57216a(simpleName, this.f67970b))) {
                    if (this.f67973e) {
                        this.f67971c.add(simpleName);
                    } else {
                        C20012dx.m57161a(-35, simpleName, null, new C19991dc[0]);
                    }
                }
                this.f67975g.m56921a(simpleName);
                this.f67976h.m57270c();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public final void onFragmentSaveInstanceState(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        super.onFragmentSaveInstanceState(fragmentManager, fragment, bundle);
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public final void onFragmentStarted(FragmentManager fragmentManager, Fragment fragment) {
        View view;
        super.onFragmentStarted(fragmentManager, fragment);
        try {
            if (!C19985cy.m56806a().m56816b() || (view = fragment.getView()) == null) {
                return;
            }
            this.f67972d.mo56465a(new a(fragment, view));
        } catch (Throwable unused) {
        }
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public final void onFragmentStopped(FragmentManager fragmentManager, Fragment fragment) {
        super.onFragmentStopped(fragmentManager, fragment);
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public final void onFragmentViewCreated(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle) {
        super.onFragmentViewCreated(fragmentManager, fragment, view, bundle);
    }

    @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
    public final void onFragmentViewDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        super.onFragmentViewDestroyed(fragmentManager, fragment);
        try {
            this.f67972d.mo56464a(fragment.hashCode());
        } catch (Throwable unused) {
        }
    }
}
