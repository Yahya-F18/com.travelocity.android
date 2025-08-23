package com.bumptech.glide.manager;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.collection.C1737a;
import androidx.fragment.app.AbstractC4020m0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.C8781c;
import com.bumptech.glide.C8783e;
import com.bumptech.glide.ComponentCallbacks2C8780b;
import com.bumptech.glide.ComponentCallbacks2C8789j;
import com.google.android.gms.maps.model.PinConfig;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import le0.C43700q;
import xe0.C82587k;
import xe0.C82588l;

/* compiled from: RequestManagerRetriever.java */
/* renamed from: com.bumptech.glide.manager.r */
/* loaded from: classes17.dex */
public class C8836r implements Handler.Callback {

    /* renamed from: n */
    public static final b f44192n = new a();

    /* renamed from: d */
    public volatile ComponentCallbacks2C8789j f44193d;

    /* renamed from: g */
    public final Handler f44196g;

    /* renamed from: h */
    public final b f44197h;

    /* renamed from: l */
    public final InterfaceC8829k f44201l;

    /* renamed from: m */
    public final C8833o f44202m;

    /* renamed from: e */
    public final Map<FragmentManager, FragmentC8835q> f44194e = new HashMap();

    /* renamed from: f */
    public final Map<androidx.fragment.app.FragmentManager, C8839u> f44195f = new HashMap();

    /* renamed from: i */
    public final C1737a<View, Fragment> f44198i = new C1737a<>();

    /* renamed from: j */
    public final C1737a<View, android.app.Fragment> f44199j = new C1737a<>();

    /* renamed from: k */
    public final Bundle f44200k = new Bundle();

    /* compiled from: RequestManagerRetriever.java */
    /* renamed from: com.bumptech.glide.manager.r$a */
    public class a implements b {
        @Override // com.bumptech.glide.manager.C8836r.b
        @NonNull
        /* renamed from: a */
        public ComponentCallbacks2C8789j mo35425a(@NonNull ComponentCallbacks2C8780b componentCallbacks2C8780b, @NonNull InterfaceC8830l interfaceC8830l, @NonNull InterfaceC8837s interfaceC8837s, @NonNull Context context) {
            return new ComponentCallbacks2C8789j(componentCallbacks2C8780b, interfaceC8830l, interfaceC8837s, context);
        }
    }

    /* compiled from: RequestManagerRetriever.java */
    /* renamed from: com.bumptech.glide.manager.r$b */
    public interface b {
        @NonNull
        /* renamed from: a */
        ComponentCallbacks2C8789j mo35425a(@NonNull ComponentCallbacks2C8780b componentCallbacks2C8780b, @NonNull InterfaceC8830l interfaceC8830l, @NonNull InterfaceC8837s interfaceC8837s, @NonNull Context context);
    }

    public C8836r(b bVar, C8783e c8783e) {
        bVar = bVar == null ? f44192n : bVar;
        this.f44197h = bVar;
        this.f44196g = new Handler(Looper.getMainLooper(), this);
        this.f44202m = new C8833o(bVar);
        this.f44201l = m35404b(c8783e);
    }

    @TargetApi(17)
    /* renamed from: a */
    public static void m35403a(@NonNull Activity activity) {
        if (activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    /* renamed from: b */
    public static InterfaceC8829k m35404b(C8783e c8783e) {
        return (C43700q.f174955h && C43700q.f174954g) ? c8783e.m35187a(C8781c.d.class) ? new ComponentCallbacks2C8827i() : new C8828j() : new C8825g();
    }

    /* renamed from: c */
    public static Activity m35405c(@NonNull Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return m35405c(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* renamed from: e */
    public static void m35406e(Collection<Fragment> collection, @NonNull Map<View, Fragment> map) {
        if (collection == null) {
            return;
        }
        for (Fragment fragment : collection) {
            if (fragment != null && fragment.getView() != null) {
                map.put(fragment.getView(), fragment);
                m35406e(fragment.getChildFragmentManager().m18090D0(), map);
            }
        }
    }

    /* renamed from: t */
    public static boolean m35407t(Context context) {
        Activity activityM35405c = m35405c(context);
        return activityM35405c == null || !activityM35405c.isFinishing();
    }

    @TargetApi(PinConfig.BITMAP_WIDTH_DP)
    @Deprecated
    /* renamed from: d */
    public final void m35408d(@NonNull FragmentManager fragmentManager, @NonNull C1737a<View, android.app.Fragment> c1737a) {
        for (android.app.Fragment fragment : fragmentManager.getFragments()) {
            if (fragment.getView() != null) {
                c1737a.put(fragment.getView(), fragment);
                m35408d(fragment.getChildFragmentManager(), c1737a);
            }
        }
    }

    @Deprecated
    /* renamed from: f */
    public final android.app.Fragment m35409f(@NonNull View view, @NonNull Activity activity) {
        this.f44199j.clear();
        m35408d(activity.getFragmentManager(), this.f44199j);
        View viewFindViewById = activity.findViewById(R.id.content);
        android.app.Fragment fragment = null;
        while (!view.equals(viewFindViewById) && (fragment = this.f44199j.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f44199j.clear();
        return fragment;
    }

    /* renamed from: g */
    public final Fragment m35410g(@NonNull View view, @NonNull FragmentActivity fragmentActivity) {
        this.f44198i.clear();
        m35406e(fragmentActivity.getSupportFragmentManager().m18090D0(), this.f44198i);
        View viewFindViewById = fragmentActivity.findViewById(R.id.content);
        Fragment fragment = null;
        while (!view.equals(viewFindViewById) && (fragment = this.f44198i.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f44198i.clear();
        return fragment;
    }

    @NonNull
    @Deprecated
    /* renamed from: h */
    public final ComponentCallbacks2C8789j m35411h(@NonNull Context context, @NonNull FragmentManager fragmentManager, android.app.Fragment fragment, boolean z14) {
        FragmentC8835q fragmentC8835qM35420q = m35420q(fragmentManager, fragment);
        ComponentCallbacks2C8789j componentCallbacks2C8789jM35395e = fragmentC8835qM35420q.m35395e();
        if (componentCallbacks2C8789jM35395e != null) {
            return componentCallbacks2C8789jM35395e;
        }
        ComponentCallbacks2C8789j componentCallbacks2C8789jMo35425a = this.f44197h.mo35425a(ComponentCallbacks2C8780b.m35156c(context), fragmentC8835qM35420q.m35393c(), fragmentC8835qM35420q.m35396f(), context);
        if (z14) {
            componentCallbacks2C8789jMo35425a.onStart();
        }
        fragmentC8835qM35420q.m35401k(componentCallbacks2C8789jMo35425a);
        return componentCallbacks2C8789jMo35425a;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        FragmentManager fragmentManager;
        FragmentManager fragmentManager2;
        boolean z14 = true;
        boolean z15 = false;
        boolean z16 = message.arg1 == 1;
        int i14 = message.what;
        Object objRemove = null;
        if (i14 == 1) {
            FragmentManager fragmentManager3 = (FragmentManager) message.obj;
            if (m35423u(fragmentManager3, z16)) {
                objRemove = this.f44194e.remove(fragmentManager3);
                fragmentManager = fragmentManager3;
                z15 = true;
                fragmentManager2 = fragmentManager;
            }
            z15 = true;
            z14 = false;
            fragmentManager2 = null;
        } else if (i14 != 2) {
            z14 = false;
            fragmentManager2 = null;
        } else {
            androidx.fragment.app.FragmentManager fragmentManager4 = (androidx.fragment.app.FragmentManager) message.obj;
            if (m35424v(fragmentManager4, z16)) {
                objRemove = this.f44195f.remove(fragmentManager4);
                fragmentManager = fragmentManager4;
                z15 = true;
                fragmentManager2 = fragmentManager;
            }
            z15 = true;
            z14 = false;
            fragmentManager2 = null;
        }
        if (Log.isLoggable("RMRetriever", 5) && z14 && objRemove == null) {
            Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + fragmentManager2);
        }
        return z15;
    }

    @NonNull
    @Deprecated
    /* renamed from: i */
    public ComponentCallbacks2C8789j m35412i(@NonNull Activity activity) {
        if (C82588l.m260893p()) {
            return m35414k(activity.getApplicationContext());
        }
        if (activity instanceof FragmentActivity) {
            return m35417n((FragmentActivity) activity);
        }
        m35403a(activity);
        this.f44201l.mo35386a(activity);
        return m35411h(activity, activity.getFragmentManager(), null, m35407t(activity));
    }

    @NonNull
    @TargetApi(17)
    @Deprecated
    /* renamed from: j */
    public ComponentCallbacks2C8789j m35413j(@NonNull android.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
        }
        if (C82588l.m260893p()) {
            return m35414k(fragment.getActivity().getApplicationContext());
        }
        if (fragment.getActivity() != null) {
            this.f44201l.mo35386a(fragment.getActivity());
        }
        return m35411h(fragment.getActivity(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
    }

    @NonNull
    /* renamed from: k */
    public ComponentCallbacks2C8789j m35414k(@NonNull Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (C82588l.m260894q() && !(context instanceof Application)) {
            if (context instanceof FragmentActivity) {
                return m35417n((FragmentActivity) context);
            }
            if (context instanceof Activity) {
                return m35412i((Activity) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return m35414k(contextWrapper.getBaseContext());
                }
            }
        }
        return m35418o(context);
    }

    @NonNull
    /* renamed from: l */
    public ComponentCallbacks2C8789j m35415l(@NonNull View view) {
        if (C82588l.m260893p()) {
            return m35414k(view.getContext().getApplicationContext());
        }
        C82587k.m260876d(view);
        C82587k.m260877e(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity activityM35405c = m35405c(view.getContext());
        if (activityM35405c == null) {
            return m35414k(view.getContext().getApplicationContext());
        }
        if (!(activityM35405c instanceof FragmentActivity)) {
            android.app.Fragment fragmentM35409f = m35409f(view, activityM35405c);
            return fragmentM35409f == null ? m35412i(activityM35405c) : m35413j(fragmentM35409f);
        }
        FragmentActivity fragmentActivity = (FragmentActivity) activityM35405c;
        Fragment fragmentM35410g = m35410g(view, fragmentActivity);
        return fragmentM35410g != null ? m35416m(fragmentM35410g) : m35417n(fragmentActivity);
    }

    @NonNull
    /* renamed from: m */
    public ComponentCallbacks2C8789j m35416m(@NonNull Fragment fragment) {
        C82587k.m260877e(fragment.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (C82588l.m260893p()) {
            return m35414k(fragment.getContext().getApplicationContext());
        }
        if (fragment.getActivity() != null) {
            this.f44201l.mo35386a(fragment.getActivity());
        }
        androidx.fragment.app.FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        Context context = fragment.getContext();
        return this.f44202m.m35389b(context, ComponentCallbacks2C8780b.m35156c(context.getApplicationContext()), fragment.getLifecycle(), childFragmentManager, fragment.isVisible());
    }

    @NonNull
    /* renamed from: n */
    public ComponentCallbacks2C8789j m35417n(@NonNull FragmentActivity fragmentActivity) {
        if (C82588l.m260893p()) {
            return m35414k(fragmentActivity.getApplicationContext());
        }
        m35403a(fragmentActivity);
        this.f44201l.mo35386a(fragmentActivity);
        boolean zM35407t = m35407t(fragmentActivity);
        return this.f44202m.m35389b(fragmentActivity, ComponentCallbacks2C8780b.m35156c(fragmentActivity.getApplicationContext()), fragmentActivity.getLifecycle(), fragmentActivity.getSupportFragmentManager(), zM35407t);
    }

    @NonNull
    /* renamed from: o */
    public final ComponentCallbacks2C8789j m35418o(@NonNull Context context) {
        if (this.f44193d == null) {
            synchronized (this) {
                try {
                    if (this.f44193d == null) {
                        this.f44193d = this.f44197h.mo35425a(ComponentCallbacks2C8780b.m35156c(context.getApplicationContext()), new C8820b(), new C8826h(), context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return this.f44193d;
    }

    @NonNull
    @Deprecated
    /* renamed from: p */
    public FragmentC8835q m35419p(Activity activity) {
        return m35420q(activity.getFragmentManager(), null);
    }

    @NonNull
    /* renamed from: q */
    public final FragmentC8835q m35420q(@NonNull FragmentManager fragmentManager, android.app.Fragment fragment) {
        FragmentC8835q fragmentC8835q = this.f44194e.get(fragmentManager);
        if (fragmentC8835q != null) {
            return fragmentC8835q;
        }
        FragmentC8835q fragmentC8835q2 = (FragmentC8835q) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (fragmentC8835q2 != null) {
            return fragmentC8835q2;
        }
        FragmentC8835q fragmentC8835q3 = new FragmentC8835q();
        fragmentC8835q3.m35400j(fragment);
        this.f44194e.put(fragmentManager, fragmentC8835q3);
        fragmentManager.beginTransaction().add(fragmentC8835q3, "com.bumptech.glide.manager").commitAllowingStateLoss();
        this.f44196g.obtainMessage(1, fragmentManager).sendToTarget();
        return fragmentC8835q3;
    }

    @NonNull
    /* renamed from: r */
    public C8839u m35421r(androidx.fragment.app.FragmentManager fragmentManager) {
        return m35422s(fragmentManager, null);
    }

    @NonNull
    /* renamed from: s */
    public final C8839u m35422s(@NonNull androidx.fragment.app.FragmentManager fragmentManager, Fragment fragment) {
        C8839u c8839u = this.f44195f.get(fragmentManager);
        if (c8839u != null) {
            return c8839u;
        }
        C8839u c8839u2 = (C8839u) fragmentManager.m18177o0("com.bumptech.glide.manager");
        if (c8839u2 != null) {
            return c8839u2;
        }
        C8839u c8839u3 = new C8839u();
        c8839u3.m35442p(fragment);
        this.f44195f.put(fragmentManager, c8839u3);
        fragmentManager.m18184r().m18382e(c8839u3, "com.bumptech.glide.manager").mo18251j();
        this.f44196g.obtainMessage(2, fragmentManager).sendToTarget();
        return c8839u3;
    }

    /* renamed from: u */
    public final boolean m35423u(FragmentManager fragmentManager, boolean z14) {
        FragmentC8835q fragmentC8835q = this.f44194e.get(fragmentManager);
        FragmentC8835q fragmentC8835q2 = (FragmentC8835q) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (fragmentC8835q2 == fragmentC8835q) {
            return true;
        }
        if (fragmentC8835q2 != null && fragmentC8835q2.m35395e() != null) {
            throw new IllegalStateException("We've added two fragments with requests! Old: " + fragmentC8835q2 + " New: " + fragmentC8835q);
        }
        if (z14 || fragmentManager.isDestroyed()) {
            if (Log.isLoggable("RMRetriever", 5)) {
                if (fragmentManager.isDestroyed()) {
                    Log.w("RMRetriever", "Parent was destroyed before our Fragment could be added");
                } else {
                    Log.w("RMRetriever", "Tried adding Fragment twice and failed twice, giving up!");
                }
            }
            fragmentC8835q.m35393c().m35380c();
            return true;
        }
        FragmentTransaction fragmentTransactionAdd = fragmentManager.beginTransaction().add(fragmentC8835q, "com.bumptech.glide.manager");
        if (fragmentC8835q2 != null) {
            fragmentTransactionAdd.remove(fragmentC8835q2);
        }
        fragmentTransactionAdd.commitAllowingStateLoss();
        this.f44196g.obtainMessage(1, 1, 0, fragmentManager).sendToTarget();
        if (Log.isLoggable("RMRetriever", 3)) {
            Log.d("RMRetriever", "We failed to add our Fragment the first time around, trying again...");
        }
        return false;
    }

    /* renamed from: v */
    public final boolean m35424v(androidx.fragment.app.FragmentManager fragmentManager, boolean z14) {
        C8839u c8839u = this.f44195f.get(fragmentManager);
        C8839u c8839u2 = (C8839u) fragmentManager.m18177o0("com.bumptech.glide.manager");
        if (c8839u2 == c8839u) {
            return true;
        }
        if (c8839u2 != null && c8839u2.m35438g() != null) {
            throw new IllegalStateException("We've added two fragments with requests! Old: " + c8839u2 + " New: " + c8839u);
        }
        if (z14 || fragmentManager.m18128Q0()) {
            if (fragmentManager.m18128Q0()) {
                if (Log.isLoggable("RMRetriever", 5)) {
                    Log.w("RMRetriever", "Parent was destroyed before our Fragment could be added, all requests for the destroyed parent are cancelled");
                }
            } else if (Log.isLoggable("RMRetriever", 6)) {
                Log.e("RMRetriever", "ERROR: Tried adding Fragment twice and failed twice, giving up and cancelling all associated requests! This probably means you're starting loads in a unit test with an Activity that you haven't created and never create. If you're using Robolectric, create the Activity as part of your test setup");
            }
            c8839u.m35436e().m35380c();
            return true;
        }
        AbstractC4020m0 abstractC4020m0M18382e = fragmentManager.m18184r().m18382e(c8839u, "com.bumptech.glide.manager");
        if (c8839u2 != null) {
            abstractC4020m0M18382e.mo18257q(c8839u2);
        }
        abstractC4020m0M18382e.mo18253l();
        this.f44196g.obtainMessage(2, 1, 0, fragmentManager).sendToTarget();
        if (Log.isLoggable("RMRetriever", 3)) {
            Log.d("RMRetriever", "We failed to add our Fragment the first time around, trying again...");
        }
        return false;
    }
}
