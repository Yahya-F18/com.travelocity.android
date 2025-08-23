package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.ComponentCallbacks2C8780b;
import com.bumptech.glide.ComponentCallbacks2C8789j;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: SupportRequestManagerFragment.java */
/* renamed from: com.bumptech.glide.manager.u */
/* loaded from: classes17.dex */
public class C8839u extends Fragment {

    /* renamed from: d */
    public final C8819a f44206d;

    /* renamed from: e */
    public final InterfaceC8837s f44207e;

    /* renamed from: f */
    public final Set<C8839u> f44208f;

    /* renamed from: g */
    public C8839u f44209g;

    /* renamed from: h */
    public ComponentCallbacks2C8789j f44210h;

    /* renamed from: i */
    public Fragment f44211i;

    /* compiled from: SupportRequestManagerFragment.java */
    /* renamed from: com.bumptech.glide.manager.u$a */
    public class a implements InterfaceC8837s {
        public a() {
        }

        @Override // com.bumptech.glide.manager.InterfaceC8837s
        @NonNull
        /* renamed from: a */
        public Set<ComponentCallbacks2C8789j> mo35387a() {
            Set<C8839u> setM35435d = C8839u.this.m35435d();
            HashSet hashSet = new HashSet(setM35435d.size());
            for (C8839u c8839u : setM35435d) {
                if (c8839u.m35438g() != null) {
                    hashSet.add(c8839u.m35438g());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + C8839u.this + "}";
        }
    }

    public C8839u() {
        this(new C8819a());
    }

    /* renamed from: h */
    public static FragmentManager m35433h(@NonNull Fragment fragment) {
        while (fragment.getParentFragment() != null) {
            fragment = fragment.getParentFragment();
        }
        return fragment.getFragmentManager();
    }

    /* renamed from: c */
    public final void m35434c(C8839u c8839u) {
        this.f44208f.add(c8839u);
    }

    @NonNull
    /* renamed from: d */
    public Set<C8839u> m35435d() {
        C8839u c8839u = this.f44209g;
        if (c8839u == null) {
            return Collections.EMPTY_SET;
        }
        if (equals(c8839u)) {
            return Collections.unmodifiableSet(this.f44208f);
        }
        HashSet hashSet = new HashSet();
        for (C8839u c8839u2 : this.f44209g.m35435d()) {
            if (m35439m(c8839u2.m35437f())) {
                hashSet.add(c8839u2);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @NonNull
    /* renamed from: e */
    public C8819a m35436e() {
        return this.f44206d;
    }

    /* renamed from: f */
    public final Fragment m35437f() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f44211i;
    }

    /* renamed from: g */
    public ComponentCallbacks2C8789j m35438g() {
        return this.f44210h;
    }

    /* renamed from: m */
    public final boolean m35439m(@NonNull Fragment fragment) {
        Fragment fragmentM35437f = m35437f();
        while (true) {
            Fragment parentFragment = fragment.getParentFragment();
            if (parentFragment == null) {
                return false;
            }
            if (parentFragment.equals(fragmentM35437f)) {
                return true;
            }
            fragment = fragment.getParentFragment();
        }
    }

    /* renamed from: n */
    public final void m35440n(@NonNull Context context, @NonNull FragmentManager fragmentManager) {
        m35443q();
        C8839u c8839uM35421r = ComponentCallbacks2C8780b.m35156c(context).m35171k().m35421r(fragmentManager);
        this.f44209g = c8839uM35421r;
        if (equals(c8839uM35421r)) {
            return;
        }
        this.f44209g.m35434c(this);
    }

    /* renamed from: o */
    public final void m35441o(C8839u c8839u) {
        this.f44208f.remove(c8839u);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        FragmentManager fragmentManagerM35433h = m35433h(this);
        if (fragmentManagerM35433h == null) {
            if (Log.isLoggable("SupportRMFragment", 5)) {
                Log.w("SupportRMFragment", "Unable to register fragment with root, ancestor detached");
            }
        } else {
            try {
                m35440n(getContext(), fragmentManagerM35433h);
            } catch (IllegalStateException e14) {
                if (Log.isLoggable("SupportRMFragment", 5)) {
                    Log.w("SupportRMFragment", "Unable to register fragment with root", e14);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f44206d.m35380c();
        m35443q();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f44211i = null;
        m35443q();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.f44206d.m35381d();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.f44206d.m35382e();
    }

    /* renamed from: p */
    public void m35442p(Fragment fragment) {
        FragmentManager fragmentManagerM35433h;
        this.f44211i = fragment;
        if (fragment == null || fragment.getContext() == null || (fragmentManagerM35433h = m35433h(fragment)) == null) {
            return;
        }
        m35440n(fragment.getContext(), fragmentManagerM35433h);
    }

    /* renamed from: q */
    public final void m35443q() {
        C8839u c8839u = this.f44209g;
        if (c8839u != null) {
            c8839u.m35441o(this);
            this.f44209g = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + m35437f() + "}";
    }

    @SuppressLint({"ValidFragment"})
    public C8839u(@NonNull C8819a c8819a) {
        this.f44207e = new a();
        this.f44208f = new HashSet();
        this.f44206d = c8819a;
    }
}
