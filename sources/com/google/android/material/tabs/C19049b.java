package com.google.android.material.tabs;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import java.lang.ref.WeakReference;

/* compiled from: TabLayoutMediator.java */
/* renamed from: com.google.android.material.tabs.b */
/* loaded from: classes10.dex */
public final class C19049b {

    /* renamed from: a */
    @NonNull
    public final TabLayout f62891a;

    /* renamed from: b */
    @NonNull
    public final ViewPager2 f62892b;

    /* renamed from: c */
    public final boolean f62893c;

    /* renamed from: d */
    public final boolean f62894d;

    /* renamed from: e */
    public final b f62895e;

    /* renamed from: f */
    public RecyclerView.AbstractC4670h<?> f62896f;

    /* renamed from: g */
    public boolean f62897g;

    /* renamed from: h */
    public c f62898h;

    /* renamed from: i */
    public TabLayout.InterfaceC19043d f62899i;

    /* renamed from: j */
    public RecyclerView.AbstractC4672j f62900j;

    /* compiled from: TabLayoutMediator.java */
    /* renamed from: com.google.android.material.tabs.b$a */
    public class a extends RecyclerView.AbstractC4672j {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4672j
        /* renamed from: a */
        public void mo22244a() {
            C19049b.this.m51715b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4672j
        /* renamed from: b */
        public void mo22245b(int i14, int i15) {
            C19049b.this.m51715b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4672j
        /* renamed from: c */
        public void mo22246c(int i14, int i15, Object obj) {
            C19049b.this.m51715b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4672j
        /* renamed from: d */
        public void mo22247d(int i14, int i15) {
            C19049b.this.m51715b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4672j
        /* renamed from: e */
        public void mo22248e(int i14, int i15, int i16) {
            C19049b.this.m51715b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4672j
        /* renamed from: f */
        public void mo22249f(int i14, int i15) {
            C19049b.this.m51715b();
        }
    }

    /* compiled from: TabLayoutMediator.java */
    /* renamed from: com.google.android.material.tabs.b$b */
    public interface b {
        /* renamed from: a */
        void mo41260a(@NonNull TabLayout.C19045f c19045f, int i14);
    }

    /* compiled from: TabLayoutMediator.java */
    /* renamed from: com.google.android.material.tabs.b$c */
    public static class c extends ViewPager2.AbstractC4859i {

        /* renamed from: a */
        @NonNull
        public final WeakReference<TabLayout> f62902a;

        /* renamed from: b */
        public int f62903b;

        /* renamed from: c */
        public int f62904c;

        public c(TabLayout tabLayout) {
            this.f62902a = new WeakReference<>(tabLayout);
            m51716a();
        }

        /* renamed from: a */
        public void m51716a() {
            this.f62904c = 0;
            this.f62903b = 0;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4859i
        public void onPageScrollStateChanged(int i14) {
            this.f62903b = this.f62904c;
            this.f62904c = i14;
            TabLayout tabLayout = this.f62902a.get();
            if (tabLayout != null) {
                tabLayout.m51635Z(this.f62904c);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4859i
        public void onPageScrolled(int i14, float f14, int i15) {
            boolean z14;
            TabLayout tabLayout = this.f62902a.get();
            if (tabLayout != null) {
                int i16 = this.f62904c;
                boolean z15 = true;
                if (i16 != 2 || this.f62903b == 1) {
                    z14 = true;
                } else {
                    z14 = true;
                    z15 = false;
                }
                if (i16 == 2 && this.f62903b == 0) {
                    z14 = false;
                }
                tabLayout.m51629T(i14, f14, z15, z14, false);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4859i
        public void onPageSelected(int i14) {
            TabLayout tabLayout = this.f62902a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i14 || i14 >= tabLayout.getTabCount()) {
                return;
            }
            int i15 = this.f62904c;
            tabLayout.m51625P(tabLayout.m51612C(i14), i15 == 0 || (i15 == 2 && this.f62903b == 0));
        }
    }

    public C19049b(@NonNull TabLayout tabLayout, @NonNull ViewPager2 viewPager2, boolean z14, boolean z15, @NonNull b bVar) {
        this.f62891a = tabLayout;
        this.f62892b = viewPager2;
        this.f62893c = z14;
        this.f62894d = z15;
        this.f62895e = bVar;
    }

    /* renamed from: a */
    public void m51714a() {
        if (this.f62897g) {
            throw new IllegalStateException("TabLayoutMediator is already attached");
        }
        RecyclerView.AbstractC4670h<?> adapter = this.f62892b.getAdapter();
        this.f62896f = adapter;
        if (adapter == null) {
            throw new IllegalStateException("TabLayoutMediator attached before ViewPager2 has an adapter");
        }
        this.f62897g = true;
        c cVar = new c(this.f62891a);
        this.f62898h = cVar;
        this.f62892b.m23189g(cVar);
        d dVar = new d(this.f62892b, this.f62894d);
        this.f62899i = dVar;
        this.f62891a.m51637h(dVar);
        if (this.f62893c) {
            a aVar = new a();
            this.f62900j = aVar;
            this.f62896f.registerAdapterDataObserver(aVar);
        }
        m51715b();
        this.f62891a.m51627R(this.f62892b.getCurrentItem(), 0.0f, true);
    }

    /* renamed from: b */
    public void m51715b() {
        this.f62891a.m51618I();
        RecyclerView.AbstractC4670h<?> abstractC4670h = this.f62896f;
        if (abstractC4670h != null) {
            int itemCount = abstractC4670h.getItemCount();
            for (int i14 = 0; i14 < itemCount; i14++) {
                TabLayout.C19045f c19045fM51615F = this.f62891a.m51615F();
                this.f62895e.mo41260a(c19045fM51615F, i14);
                this.f62891a.m51640k(c19045fM51615F, false);
            }
            if (itemCount > 0) {
                int iMin = Math.min(this.f62892b.getCurrentItem(), this.f62891a.getTabCount() - 1);
                if (iMin != this.f62891a.getSelectedTabPosition()) {
                    TabLayout tabLayout = this.f62891a;
                    tabLayout.m51624O(tabLayout.m51612C(iMin));
                }
            }
        }
    }

    /* compiled from: TabLayoutMediator.java */
    /* renamed from: com.google.android.material.tabs.b$d */
    public static class d implements TabLayout.InterfaceC19043d {

        /* renamed from: d */
        public final ViewPager2 f62905d;

        /* renamed from: e */
        public final boolean f62906e;

        public d(ViewPager2 viewPager2, boolean z14) {
            this.f62905d = viewPager2;
            this.f62906e = z14;
        }

        @Override // com.google.android.material.tabs.TabLayout.InterfaceC19042c
        public void onTabSelected(@NonNull TabLayout.C19045f c19045f) {
            this.f62905d.m23192j(c19045f.m51697g(), this.f62906e);
        }

        @Override // com.google.android.material.tabs.TabLayout.InterfaceC19042c
        public void onTabReselected(TabLayout.C19045f c19045f) {
        }

        @Override // com.google.android.material.tabs.TabLayout.InterfaceC19042c
        public void onTabUnselected(TabLayout.C19045f c19045f) {
        }
    }
}
