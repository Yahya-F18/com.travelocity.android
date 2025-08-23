package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C8780b;
import com.bumptech.glide.ComponentCallbacks2C8789j;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: RequestManagerFragment.java */
@Deprecated
/* renamed from: com.bumptech.glide.manager.q */
/* loaded from: classes17.dex */
public class FragmentC8835q extends Fragment {

    /* renamed from: d */
    public final C8819a f44185d;

    /* renamed from: e */
    public final InterfaceC8837s f44186e;

    /* renamed from: f */
    public final Set<FragmentC8835q> f44187f;

    /* renamed from: g */
    public ComponentCallbacks2C8789j f44188g;

    /* renamed from: h */
    public FragmentC8835q f44189h;

    /* renamed from: i */
    public Fragment f44190i;

    /* compiled from: RequestManagerFragment.java */
    /* renamed from: com.bumptech.glide.manager.q$a */
    public class a implements InterfaceC8837s {
        public a() {
        }

        @Override // com.bumptech.glide.manager.InterfaceC8837s
        @NonNull
        /* renamed from: a */
        public Set<ComponentCallbacks2C8789j> mo35387a() {
            Set<FragmentC8835q> setM35392b = FragmentC8835q.this.m35392b();
            HashSet hashSet = new HashSet(setM35392b.size());
            for (FragmentC8835q fragmentC8835q : setM35392b) {
                if (fragmentC8835q.m35395e() != null) {
                    hashSet.add(fragmentC8835q.m35395e());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + FragmentC8835q.this + "}";
        }
    }

    public FragmentC8835q() {
        this(new C8819a());
    }

    /* renamed from: a */
    public final void m35391a(FragmentC8835q fragmentC8835q) {
        this.f44187f.add(fragmentC8835q);
    }

    @NonNull
    @TargetApi(17)
    /* renamed from: b */
    public Set<FragmentC8835q> m35392b() {
        if (equals(this.f44189h)) {
            return Collections.unmodifiableSet(this.f44187f);
        }
        if (this.f44189h == null) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet();
        for (FragmentC8835q fragmentC8835q : this.f44189h.m35392b()) {
            if (m35397g(fragmentC8835q.getParentFragment())) {
                hashSet.add(fragmentC8835q);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @NonNull
    /* renamed from: c */
    public C8819a m35393c() {
        return this.f44185d;
    }

    @TargetApi(17)
    /* renamed from: d */
    public final Fragment m35394d() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f44190i;
    }

    /* renamed from: e */
    public ComponentCallbacks2C8789j m35395e() {
        return this.f44188g;
    }

    @NonNull
    /* renamed from: f */
    public InterfaceC8837s m35396f() {
        return this.f44186e;
    }

    @TargetApi(17)
    /* renamed from: g */
    public final boolean m35397g(@NonNull Fragment fragment) {
        Fragment parentFragment = getParentFragment();
        while (true) {
            Fragment parentFragment2 = fragment.getParentFragment();
            if (parentFragment2 == null) {
                return false;
            }
            if (parentFragment2.equals(parentFragment)) {
                return true;
            }
            fragment = fragment.getParentFragment();
        }
    }

    /* renamed from: h */
    public final void m35398h(@NonNull Activity activity) {
        m35402l();
        FragmentC8835q fragmentC8835qM35419p = ComponentCallbacks2C8780b.m35156c(activity).m35171k().m35419p(activity);
        this.f44189h = fragmentC8835qM35419p;
        if (equals(fragmentC8835qM35419p)) {
            return;
        }
        this.f44189h.m35391a(this);
    }

    /* renamed from: i */
    public final void m35399i(FragmentC8835q fragmentC8835q) {
        this.f44187f.remove(fragmentC8835q);
    }

    /* renamed from: j */
    public void m35400j(Fragment fragment) {
        this.f44190i = fragment;
        if (fragment == null || fragment.getActivity() == null) {
            return;
        }
        m35398h(fragment.getActivity());
    }

    /* renamed from: k */
    public void m35401k(ComponentCallbacks2C8789j componentCallbacks2C8789j) {
        this.f44188g = componentCallbacks2C8789j;
    }

    /* renamed from: l */
    public final void m35402l() {
        FragmentC8835q fragmentC8835q = this.f44189h;
        if (fragmentC8835q != null) {
            fragmentC8835q.m35399i(this);
            this.f44189h = null;
        }
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            m35398h(activity);
        } catch (IllegalStateException e14) {
            if (Log.isLoggable("RMFragment", 5)) {
                Log.w("RMFragment", "Unable to register fragment with root", e14);
            }
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f44185d.m35380c();
        m35402l();
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        m35402l();
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.f44185d.m35381d();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.f44185d.m35382e();
    }

    @Override // android.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + m35394d() + "}";
    }

    @SuppressLint({"ValidFragment"})
    public FragmentC8835q(@NonNull C8819a c8819a) {
        this.f44186e = new a();
        this.f44187f = new HashSet();
        this.f44185d = c8819a;
    }
}
