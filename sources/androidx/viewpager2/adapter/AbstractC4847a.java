package androidx.viewpager2.adapter;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.collection.C1740b;
import androidx.collection.C1789y;
import androidx.fragment.app.AbstractC4020m0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import androidx.viewpager2.widget.ViewPager2;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p397l3.C42826i;
import p423m3.C46023c1;

/* compiled from: FragmentStateAdapter.java */
/* renamed from: androidx.viewpager2.adapter.a */
/* loaded from: classes12.dex */
public abstract class AbstractC4847a extends RecyclerView.AbstractC4670h<C4848b> implements InterfaceC4849c {
    private static final long GRACE_WINDOW_TIME_MS = 10000;
    private static final String KEY_PREFIX_FRAGMENT = "f#";
    private static final String KEY_PREFIX_STATE = "s#";
    f mFragmentEventDispatcher;
    final FragmentManager mFragmentManager;
    private g mFragmentMaxLifecycleEnforcer;
    final C1789y<Fragment> mFragments;
    private boolean mHasStaleFragments;
    boolean mIsInGracePeriod;
    private final C1789y<Integer> mItemIdToViewHolder;
    final AbstractC4126q mLifecycle;
    private final C1789y<Fragment.SavedState> mSavedStates;

    /* compiled from: FragmentStateAdapter.java */
    /* renamed from: androidx.viewpager2.adapter.a$a */
    public class a implements InterfaceC4139u {

        /* renamed from: d */
        public final /* synthetic */ C4848b f26655d;

        public a(C4848b c4848b) {
            this.f26655d = c4848b;
        }

        @Override // androidx.view.InterfaceC4139u
        public void onStateChanged(@NonNull InterfaceC4149x interfaceC4149x, @NonNull AbstractC4126q.a aVar) {
            if (AbstractC4847a.this.shouldDelayFragmentTransactions()) {
                return;
            }
            interfaceC4149x.getLifecycle().mo18746d(this);
            if (C46023c1.m144985R(this.f26655d.m23182b())) {
                AbstractC4847a.this.placeFragmentInViewHolder(this.f26655d);
            }
        }
    }

    /* compiled from: FragmentStateAdapter.java */
    /* renamed from: androidx.viewpager2.adapter.a$b */
    public class b extends FragmentManager.AbstractC3984l {

        /* renamed from: i */
        public final /* synthetic */ Fragment f26657i;

        /* renamed from: j */
        public final /* synthetic */ FrameLayout f26658j;

        public b(Fragment fragment, FrameLayout frameLayout) {
            this.f26657i = fragment;
            this.f26658j = frameLayout;
        }

        @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
        public void onFragmentViewCreated(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull View view, Bundle bundle) {
            if (fragment == this.f26657i) {
                fragmentManager.m18123O1(this);
                AbstractC4847a.this.addViewToContainer(view, this.f26658j);
            }
        }
    }

    /* compiled from: FragmentStateAdapter.java */
    /* renamed from: androidx.viewpager2.adapter.a$c */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC4847a abstractC4847a = AbstractC4847a.this;
            abstractC4847a.mIsInGracePeriod = false;
            abstractC4847a.gcFragments();
        }
    }

    /* compiled from: FragmentStateAdapter.java */
    /* renamed from: androidx.viewpager2.adapter.a$d */
    public class d implements InterfaceC4139u {

        /* renamed from: d */
        public final /* synthetic */ Handler f26661d;

        /* renamed from: e */
        public final /* synthetic */ Runnable f26662e;

        public d(Handler handler, Runnable runnable) {
            this.f26661d = handler;
            this.f26662e = runnable;
        }

        @Override // androidx.view.InterfaceC4139u
        public void onStateChanged(@NonNull InterfaceC4149x interfaceC4149x, @NonNull AbstractC4126q.a aVar) {
            if (aVar == AbstractC4126q.a.ON_DESTROY) {
                this.f26661d.removeCallbacks(this.f26662e);
                interfaceC4149x.getLifecycle().mo18746d(this);
            }
        }
    }

    /* compiled from: FragmentStateAdapter.java */
    /* renamed from: androidx.viewpager2.adapter.a$e */
    public static abstract class e extends RecyclerView.AbstractC4672j {
        public e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4672j
        /* renamed from: a */
        public abstract void mo22244a();

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4672j
        /* renamed from: b */
        public final void mo22245b(int i14, int i15) {
            mo22244a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4672j
        /* renamed from: c */
        public final void mo22246c(int i14, int i15, Object obj) {
            mo22244a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4672j
        /* renamed from: d */
        public final void mo22247d(int i14, int i15) {
            mo22244a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4672j
        /* renamed from: e */
        public final void mo22248e(int i14, int i15, int i16) {
            mo22244a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4672j
        /* renamed from: f */
        public final void mo22249f(int i14, int i15) {
            mo22244a();
        }

        public /* synthetic */ e(a aVar) {
            this();
        }
    }

    /* compiled from: FragmentStateAdapter.java */
    /* renamed from: androidx.viewpager2.adapter.a$f */
    public static class f {

        /* renamed from: a */
        public List<h> f26664a = new CopyOnWriteArrayList();

        /* renamed from: a */
        public List<h.b> m23165a(Fragment fragment, AbstractC4126q.b bVar) {
            ArrayList arrayList = new ArrayList();
            Iterator<h> it = this.f26664a.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().m23176a(fragment, bVar));
            }
            return arrayList;
        }

        /* renamed from: b */
        public void m23166b(List<h.b> list) {
            Iterator<h.b> it = list.iterator();
            while (it.hasNext()) {
                it.next().mo23180a();
            }
        }

        /* renamed from: c */
        public List<h.b> m23167c(Fragment fragment) {
            ArrayList arrayList = new ArrayList();
            Iterator<h> it = this.f26664a.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().m23177b(fragment));
            }
            return arrayList;
        }

        /* renamed from: d */
        public List<h.b> m23168d(Fragment fragment) {
            ArrayList arrayList = new ArrayList();
            Iterator<h> it = this.f26664a.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().m23178c(fragment));
            }
            return arrayList;
        }

        /* renamed from: e */
        public List<h.b> m23169e(Fragment fragment) {
            ArrayList arrayList = new ArrayList();
            Iterator<h> it = this.f26664a.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().m23179d(fragment));
            }
            return arrayList;
        }

        /* renamed from: f */
        public void m23170f(h hVar) {
            this.f26664a.add(hVar);
        }

        /* renamed from: g */
        public void m23171g(h hVar) {
            this.f26664a.remove(hVar);
        }
    }

    /* compiled from: FragmentStateAdapter.java */
    /* renamed from: androidx.viewpager2.adapter.a$g */
    public class g {

        /* renamed from: a */
        public ViewPager2.AbstractC4859i f26665a;

        /* renamed from: b */
        public RecyclerView.AbstractC4672j f26666b;

        /* renamed from: c */
        public InterfaceC4139u f26667c;

        /* renamed from: d */
        public ViewPager2 f26668d;

        /* renamed from: e */
        public long f26669e = -1;

        /* compiled from: FragmentStateAdapter.java */
        /* renamed from: androidx.viewpager2.adapter.a$g$a */
        public class a extends ViewPager2.AbstractC4859i {
            public a() {
            }

            @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4859i
            public void onPageScrollStateChanged(int i14) {
                g.this.m23175d(false);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4859i
            public void onPageSelected(int i14) {
                g.this.m23175d(false);
            }
        }

        /* compiled from: FragmentStateAdapter.java */
        /* renamed from: androidx.viewpager2.adapter.a$g$b */
        public class b extends e {
            public b() {
                super(null);
            }

            @Override // androidx.viewpager2.adapter.AbstractC4847a.e, androidx.recyclerview.widget.RecyclerView.AbstractC4672j
            /* renamed from: a */
            public void mo22244a() {
                g.this.m23175d(true);
            }
        }

        /* compiled from: FragmentStateAdapter.java */
        /* renamed from: androidx.viewpager2.adapter.a$g$c */
        public class c implements InterfaceC4139u {
            public c() {
            }

            @Override // androidx.view.InterfaceC4139u
            public void onStateChanged(@NonNull InterfaceC4149x interfaceC4149x, @NonNull AbstractC4126q.a aVar) {
                g.this.m23175d(false);
            }
        }

        public g() {
        }

        @NonNull
        /* renamed from: a */
        public final ViewPager2 m23172a(@NonNull RecyclerView recyclerView) {
            ViewParent parent = recyclerView.getParent();
            if (parent instanceof ViewPager2) {
                return (ViewPager2) parent;
            }
            throw new IllegalStateException("Expected ViewPager2 instance. Got: " + parent);
        }

        /* renamed from: b */
        public void m23173b(@NonNull RecyclerView recyclerView) {
            this.f26668d = m23172a(recyclerView);
            a aVar = new a();
            this.f26665a = aVar;
            this.f26668d.m23189g(aVar);
            b bVar = new b();
            this.f26666b = bVar;
            AbstractC4847a.this.registerAdapterDataObserver(bVar);
            c cVar = new c();
            this.f26667c = cVar;
            AbstractC4847a.this.mLifecycle.mo18743a(cVar);
        }

        /* renamed from: c */
        public void m23174c(@NonNull RecyclerView recyclerView) {
            m23172a(recyclerView).m23196n(this.f26665a);
            AbstractC4847a.this.unregisterAdapterDataObserver(this.f26666b);
            AbstractC4847a.this.mLifecycle.mo18746d(this.f26667c);
            this.f26668d = null;
        }

        /* renamed from: d */
        public void m23175d(boolean z14) {
            int currentItem;
            Fragment fragmentM6284e;
            if (AbstractC4847a.this.shouldDelayFragmentTransactions() || this.f26668d.getScrollState() != 0 || AbstractC4847a.this.mFragments.m6286g() || AbstractC4847a.this.getItemCount() == 0 || (currentItem = this.f26668d.getCurrentItem()) >= AbstractC4847a.this.getItemCount()) {
                return;
            }
            long itemId = AbstractC4847a.this.getItemId(currentItem);
            if ((itemId != this.f26669e || z14) && (fragmentM6284e = AbstractC4847a.this.mFragments.m6284e(itemId)) != null && fragmentM6284e.isAdded()) {
                this.f26669e = itemId;
                AbstractC4020m0 abstractC4020m0M18184r = AbstractC4847a.this.mFragmentManager.m18184r();
                ArrayList arrayList = new ArrayList();
                Fragment fragment = null;
                for (int i14 = 0; i14 < AbstractC4847a.this.mFragments.m6291l(); i14++) {
                    long jM6287h = AbstractC4847a.this.mFragments.m6287h(i14);
                    Fragment fragmentM6292m = AbstractC4847a.this.mFragments.m6292m(i14);
                    if (fragmentM6292m.isAdded()) {
                        if (jM6287h != this.f26669e) {
                            AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                            abstractC4020m0M18184r.mo18258w(fragmentM6292m, bVar);
                            arrayList.add(AbstractC4847a.this.mFragmentEventDispatcher.m23165a(fragmentM6292m, bVar));
                        } else {
                            fragment = fragmentM6292m;
                        }
                        fragmentM6292m.setMenuVisibility(jM6287h == this.f26669e);
                    }
                }
                if (fragment != null) {
                    AbstractC4126q.b bVar2 = AbstractC4126q.b.RESUMED;
                    abstractC4020m0M18184r.mo18258w(fragment, bVar2);
                    arrayList.add(AbstractC4847a.this.mFragmentEventDispatcher.m23165a(fragment, bVar2));
                }
                if (abstractC4020m0M18184r.mo18256p()) {
                    return;
                }
                abstractC4020m0M18184r.mo18252k();
                Collections.reverse(arrayList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    AbstractC4847a.this.mFragmentEventDispatcher.m23166b((List) it.next());
                }
            }
        }
    }

    public AbstractC4847a(@NonNull FragmentActivity fragmentActivity) {
        this(fragmentActivity.getSupportFragmentManager(), fragmentActivity.getLifecycle());
    }

    @NonNull
    private static String createKey(@NonNull String str, long j14) {
        return str + j14;
    }

    private void ensureFragment(int i14) {
        long itemId = getItemId(i14);
        if (this.mFragments.m6283d(itemId)) {
            return;
        }
        Fragment fragmentCreateFragment = createFragment(i14);
        fragmentCreateFragment.setInitialSavedState(this.mSavedStates.m6284e(itemId));
        this.mFragments.m6288i(itemId, fragmentCreateFragment);
    }

    private boolean isFragmentViewBound(long j14) {
        View view;
        if (this.mItemIdToViewHolder.m6283d(j14)) {
            return true;
        }
        Fragment fragmentM6284e = this.mFragments.m6284e(j14);
        return (fragmentM6284e == null || (view = fragmentM6284e.getView()) == null || view.getParent() == null) ? false : true;
    }

    private static boolean isValidKey(@NonNull String str, @NonNull String str2) {
        return str.startsWith(str2) && str.length() > str2.length();
    }

    private Long itemForViewHolder(int i14) {
        Long lValueOf = null;
        for (int i15 = 0; i15 < this.mItemIdToViewHolder.m6291l(); i15++) {
            if (this.mItemIdToViewHolder.m6292m(i15).intValue() == i14) {
                if (lValueOf != null) {
                    throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                }
                lValueOf = Long.valueOf(this.mItemIdToViewHolder.m6287h(i15));
            }
        }
        return lValueOf;
    }

    private static long parseIdFromKey(@NonNull String str, @NonNull String str2) {
        return Long.parseLong(str.substring(str2.length()));
    }

    private void removeFragment(long j14) {
        ViewParent parent;
        Fragment fragmentM6284e = this.mFragments.m6284e(j14);
        if (fragmentM6284e == null) {
            return;
        }
        if (fragmentM6284e.getView() != null && (parent = fragmentM6284e.getView().getParent()) != null) {
            ((FrameLayout) parent).removeAllViews();
        }
        if (!containsItem(j14)) {
            this.mSavedStates.m6289j(j14);
        }
        if (!fragmentM6284e.isAdded()) {
            this.mFragments.m6289j(j14);
            return;
        }
        if (shouldDelayFragmentTransactions()) {
            this.mHasStaleFragments = true;
            return;
        }
        if (fragmentM6284e.isAdded() && containsItem(j14)) {
            List<h.b> listM23169e = this.mFragmentEventDispatcher.m23169e(fragmentM6284e);
            Fragment.SavedState savedStateM18088C1 = this.mFragmentManager.m18088C1(fragmentM6284e);
            this.mFragmentEventDispatcher.m23166b(listM23169e);
            this.mSavedStates.m6288i(j14, savedStateM18088C1);
        }
        List<h.b> listM23168d = this.mFragmentEventDispatcher.m23168d(fragmentM6284e);
        try {
            this.mFragmentManager.m18184r().mo18257q(fragmentM6284e).mo18252k();
            this.mFragments.m6289j(j14);
        } finally {
            this.mFragmentEventDispatcher.m23166b(listM23168d);
        }
    }

    private void scheduleGracePeriodEnd() {
        Handler handler = new Handler(Looper.getMainLooper());
        c cVar = new c();
        this.mLifecycle.mo18743a(new d(handler, cVar));
        handler.postDelayed(cVar, 10000L);
    }

    private void scheduleViewAttach(Fragment fragment, @NonNull FrameLayout frameLayout) {
        this.mFragmentManager.m18183q1(new b(fragment, frameLayout), false);
    }

    public void addViewToContainer(@NonNull View view, @NonNull FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            throw new IllegalStateException("Design assumption violated.");
        }
        if (view.getParent() == frameLayout) {
            return;
        }
        if (frameLayout.getChildCount() > 0) {
            frameLayout.removeAllViews();
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        frameLayout.addView(view);
    }

    public boolean containsItem(long j14) {
        return j14 >= 0 && j14 < ((long) getItemCount());
    }

    @NonNull
    public abstract Fragment createFragment(int i14);

    public void gcFragments() {
        if (!this.mHasStaleFragments || shouldDelayFragmentTransactions()) {
            return;
        }
        C1740b c1740b = new C1740b();
        for (int i14 = 0; i14 < this.mFragments.m6291l(); i14++) {
            long jM6287h = this.mFragments.m6287h(i14);
            if (!containsItem(jM6287h)) {
                c1740b.add(Long.valueOf(jM6287h));
                this.mItemIdToViewHolder.m6289j(jM6287h);
            }
        }
        if (!this.mIsInGracePeriod) {
            this.mHasStaleFragments = false;
            for (int i15 = 0; i15 < this.mFragments.m6291l(); i15++) {
                long jM6287h2 = this.mFragments.m6287h(i15);
                if (!isFragmentViewBound(jM6287h2)) {
                    c1740b.add(Long.valueOf(jM6287h2));
                }
            }
        }
        Iterator<E> it = c1740b.iterator();
        while (it.hasNext()) {
            removeFragment(((Long) it.next()).longValue());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public long getItemId(int i14) {
        return i14;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        C42826i.m135054a(this.mFragmentMaxLifecycleEnforcer == null);
        g gVar = new g();
        this.mFragmentMaxLifecycleEnforcer = gVar;
        gVar.m23173b(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        this.mFragmentMaxLifecycleEnforcer.m23174c(recyclerView);
        this.mFragmentMaxLifecycleEnforcer = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public final boolean onFailedToRecycleView(@NonNull C4848b c4848b) {
        return true;
    }

    public void placeFragmentInViewHolder(@NonNull C4848b c4848b) {
        Fragment fragmentM6284e = this.mFragments.m6284e(c4848b.getItemId());
        if (fragmentM6284e == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        FrameLayout frameLayoutM23182b = c4848b.m23182b();
        View view = fragmentM6284e.getView();
        if (!fragmentM6284e.isAdded() && view != null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        if (fragmentM6284e.isAdded() && view == null) {
            scheduleViewAttach(fragmentM6284e, frameLayoutM23182b);
            return;
        }
        if (fragmentM6284e.isAdded() && view.getParent() != null) {
            if (view.getParent() != frameLayoutM23182b) {
                addViewToContainer(view, frameLayoutM23182b);
                return;
            }
            return;
        }
        if (fragmentM6284e.isAdded()) {
            addViewToContainer(view, frameLayoutM23182b);
            return;
        }
        if (shouldDelayFragmentTransactions()) {
            if (this.mFragmentManager.m18128Q0()) {
                return;
            }
            this.mLifecycle.mo18743a(new a(c4848b));
            return;
        }
        scheduleViewAttach(fragmentM6284e, frameLayoutM23182b);
        List<h.b> listM23167c = this.mFragmentEventDispatcher.m23167c(fragmentM6284e);
        try {
            fragmentM6284e.setMenuVisibility(false);
            this.mFragmentManager.m18184r().m18382e(fragmentM6284e, PhoneLaunchActivity.TAG + c4848b.getItemId()).mo18258w(fragmentM6284e, AbstractC4126q.b.STARTED).mo18252k();
            this.mFragmentMaxLifecycleEnforcer.m23175d(false);
        } finally {
            this.mFragmentEventDispatcher.m23166b(listM23167c);
        }
    }

    public void registerFragmentTransactionCallback(@NonNull h hVar) {
        this.mFragmentEventDispatcher.m23170f(hVar);
    }

    @Override // androidx.viewpager2.adapter.InterfaceC4849c
    public final void restoreState(@NonNull Parcelable parcelable) {
        if (!this.mSavedStates.m6286g() || !this.mFragments.m6286g()) {
            throw new IllegalStateException("Expected the adapter to be 'fresh' while restoring state.");
        }
        Bundle bundle = (Bundle) parcelable;
        if (bundle.getClassLoader() == null) {
            bundle.setClassLoader(getClass().getClassLoader());
        }
        for (String str : bundle.keySet()) {
            if (isValidKey(str, KEY_PREFIX_FRAGMENT)) {
                this.mFragments.m6288i(parseIdFromKey(str, KEY_PREFIX_FRAGMENT), this.mFragmentManager.m18207z0(bundle, str));
            } else {
                if (!isValidKey(str, KEY_PREFIX_STATE)) {
                    throw new IllegalArgumentException("Unexpected key in savedState: " + str);
                }
                long idFromKey = parseIdFromKey(str, KEY_PREFIX_STATE);
                Fragment.SavedState savedState = (Fragment.SavedState) bundle.getParcelable(str);
                if (containsItem(idFromKey)) {
                    this.mSavedStates.m6288i(idFromKey, savedState);
                }
            }
        }
        if (this.mFragments.m6286g()) {
            return;
        }
        this.mHasStaleFragments = true;
        this.mIsInGracePeriod = true;
        gcFragments();
        scheduleGracePeriodEnd();
    }

    @Override // androidx.viewpager2.adapter.InterfaceC4849c
    @NonNull
    public final Parcelable saveState() {
        Bundle bundle = new Bundle(this.mFragments.m6291l() + this.mSavedStates.m6291l());
        for (int i14 = 0; i14 < this.mFragments.m6291l(); i14++) {
            long jM6287h = this.mFragments.m6287h(i14);
            Fragment fragmentM6284e = this.mFragments.m6284e(jM6287h);
            if (fragmentM6284e != null && fragmentM6284e.isAdded()) {
                this.mFragmentManager.m18181p1(bundle, createKey(KEY_PREFIX_FRAGMENT, jM6287h), fragmentM6284e);
            }
        }
        for (int i15 = 0; i15 < this.mSavedStates.m6291l(); i15++) {
            long jM6287h2 = this.mSavedStates.m6287h(i15);
            if (containsItem(jM6287h2)) {
                bundle.putParcelable(createKey(KEY_PREFIX_STATE, jM6287h2), this.mSavedStates.m6284e(jM6287h2));
            }
        }
        return bundle;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public final void setHasStableIds(boolean z14) {
        throw new UnsupportedOperationException("Stable Ids are required for the adapter to function properly, and the adapter takes care of setting the flag.");
    }

    public boolean shouldDelayFragmentTransactions() {
        return this.mFragmentManager.m18143Y0();
    }

    public void unregisterFragmentTransactionCallback(@NonNull h hVar) {
        this.mFragmentEventDispatcher.m23171g(hVar);
    }

    public AbstractC4847a(@NonNull Fragment fragment) {
        this(fragment.getChildFragmentManager(), fragment.getLifecycle());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public final void onBindViewHolder(@NonNull C4848b c4848b, int i14) {
        long itemId = c4848b.getItemId();
        int id4 = c4848b.m23182b().getId();
        Long lItemForViewHolder = itemForViewHolder(id4);
        if (lItemForViewHolder != null && lItemForViewHolder.longValue() != itemId) {
            removeFragment(lItemForViewHolder.longValue());
            this.mItemIdToViewHolder.m6289j(lItemForViewHolder.longValue());
        }
        this.mItemIdToViewHolder.m6288i(itemId, Integer.valueOf(id4));
        ensureFragment(i14);
        if (C46023c1.m144985R(c4848b.m23182b())) {
            placeFragmentInViewHolder(c4848b);
        }
        gcFragments();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NonNull
    public final C4848b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i14) {
        return C4848b.m23181a(viewGroup);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public final void onViewAttachedToWindow(@NonNull C4848b c4848b) {
        placeFragmentInViewHolder(c4848b);
        gcFragments();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public final void onViewRecycled(@NonNull C4848b c4848b) {
        Long lItemForViewHolder = itemForViewHolder(c4848b.m23182b().getId());
        if (lItemForViewHolder != null) {
            removeFragment(lItemForViewHolder.longValue());
            this.mItemIdToViewHolder.m6289j(lItemForViewHolder.longValue());
        }
    }

    public AbstractC4847a(@NonNull FragmentManager fragmentManager, @NonNull AbstractC4126q abstractC4126q) {
        this.mFragments = new C1789y<>();
        this.mSavedStates = new C1789y<>();
        this.mItemIdToViewHolder = new C1789y<>();
        this.mFragmentEventDispatcher = new f();
        this.mIsInGracePeriod = false;
        this.mHasStaleFragments = false;
        this.mFragmentManager = fragmentManager;
        this.mLifecycle = abstractC4126q;
        super.setHasStableIds(true);
    }

    /* compiled from: FragmentStateAdapter.java */
    /* renamed from: androidx.viewpager2.adapter.a$h */
    public static abstract class h {

        /* renamed from: a */
        @NonNull
        public static final b f26674a = new a();

        /* compiled from: FragmentStateAdapter.java */
        /* renamed from: androidx.viewpager2.adapter.a$h$b */
        public interface b {
            /* renamed from: a */
            void mo23180a();
        }

        @NonNull
        /* renamed from: a */
        public b m23176a(@NonNull Fragment fragment, @NonNull AbstractC4126q.b bVar) {
            return f26674a;
        }

        @NonNull
        /* renamed from: b */
        public b m23177b(@NonNull Fragment fragment) {
            return f26674a;
        }

        @NonNull
        /* renamed from: c */
        public b m23178c(@NonNull Fragment fragment) {
            return f26674a;
        }

        @NonNull
        /* renamed from: d */
        public b m23179d(@NonNull Fragment fragment) {
            return f26674a;
        }

        /* compiled from: FragmentStateAdapter.java */
        /* renamed from: androidx.viewpager2.adapter.a$h$a */
        public class a implements b {
            @Override // androidx.viewpager2.adapter.AbstractC4847a.h.b
            /* renamed from: a */
            public void mo23180a() {
            }
        }
    }
}
