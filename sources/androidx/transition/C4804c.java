package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.AbstractC4026p0;
import androidx.fragment.app.Fragment;
import androidx.transition.AbstractC4806e;
import java.util.ArrayList;
import java.util.List;
import p308i3.C33546d;

/* compiled from: FragmentTransitionSupport.java */
@SuppressLint({"RestrictedApi"})
/* renamed from: androidx.transition.c */
/* loaded from: classes12.dex */
public class C4804c extends AbstractC4026p0 {

    /* compiled from: FragmentTransitionSupport.java */
    /* renamed from: androidx.transition.c$a */
    public class a extends AbstractC4806e.f {

        /* renamed from: a */
        public final /* synthetic */ Rect f26452a;

        public a(Rect rect) {
            this.f26452a = rect;
        }
    }

    /* compiled from: FragmentTransitionSupport.java */
    /* renamed from: androidx.transition.c$c */
    public class c extends C4807f {

        /* renamed from: d */
        public final /* synthetic */ Object f26457d;

        /* renamed from: e */
        public final /* synthetic */ ArrayList f26458e;

        /* renamed from: f */
        public final /* synthetic */ Object f26459f;

        /* renamed from: g */
        public final /* synthetic */ ArrayList f26460g;

        /* renamed from: h */
        public final /* synthetic */ Object f26461h;

        /* renamed from: i */
        public final /* synthetic */ ArrayList f26462i;

        public c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f26457d = obj;
            this.f26458e = arrayList;
            this.f26459f = obj2;
            this.f26460g = arrayList2;
            this.f26461h = obj3;
            this.f26462i = arrayList3;
        }

        @Override // androidx.transition.C4807f, androidx.transition.AbstractC4806e.g
        /* renamed from: b */
        public void mo22974b(@NonNull AbstractC4806e abstractC4806e) {
            Object obj = this.f26457d;
            if (obj != null) {
                C4804c.this.m22973D(obj, this.f26458e, null);
            }
            Object obj2 = this.f26459f;
            if (obj2 != null) {
                C4804c.this.m22973D(obj2, this.f26460g, null);
            }
            Object obj3 = this.f26461h;
            if (obj3 != null) {
                C4804c.this.m22973D(obj3, this.f26462i, null);
            }
        }

        @Override // androidx.transition.AbstractC4806e.g
        /* renamed from: d */
        public void mo22963d(@NonNull AbstractC4806e abstractC4806e) {
            abstractC4806e.mo22996S(this);
        }
    }

    /* compiled from: FragmentTransitionSupport.java */
    /* renamed from: androidx.transition.c$d */
    public class d implements C33546d.a {

        /* renamed from: a */
        public final /* synthetic */ AbstractC4806e f26464a;

        public d(AbstractC4806e abstractC4806e) {
            this.f26464a = abstractC4806e;
        }

        @Override // p308i3.C33546d.a
        public void onCancel() {
            this.f26464a.cancel();
        }
    }

    /* compiled from: FragmentTransitionSupport.java */
    /* renamed from: androidx.transition.c$f */
    public class f extends AbstractC4806e.f {

        /* renamed from: a */
        public final /* synthetic */ Rect f26468a;

        public f(Rect rect) {
            this.f26468a = rect;
        }
    }

    /* renamed from: C */
    public static boolean m22972C(AbstractC4806e abstractC4806e) {
        return (AbstractC4026p0.m18420l(abstractC4806e.m22982C()) && AbstractC4026p0.m18420l(abstractC4806e.m22983D()) && AbstractC4026p0.m18420l(abstractC4806e.m22984E())) ? false : true;
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: A */
    public void mo18400A(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        C4809h c4809h = (C4809h) obj;
        if (c4809h != null) {
            c4809h.m22985F().clear();
            c4809h.m22985F().addAll(arrayList2);
            m22973D(c4809h, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: B */
    public Object mo18401B(Object obj) {
        if (obj == null) {
            return null;
        }
        C4809h c4809h = new C4809h();
        c4809h.m23039h0((AbstractC4806e) obj);
        return c4809h;
    }

    /* renamed from: D */
    public void m22973D(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        AbstractC4806e abstractC4806e = (AbstractC4806e) obj;
        int i14 = 0;
        if (abstractC4806e instanceof C4809h) {
            C4809h c4809h = (C4809h) abstractC4806e;
            int iM23042k0 = c4809h.m23042k0();
            while (i14 < iM23042k0) {
                m22973D(c4809h.m23041j0(i14), arrayList, arrayList2);
                i14++;
            }
            return;
        }
        if (m22972C(abstractC4806e)) {
            return;
        }
        List<View> listM22985F = abstractC4806e.m22985F();
        if (listM22985F.size() == arrayList.size() && listM22985F.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i14 < size) {
                abstractC4806e.mo23007c(arrayList2.get(i14));
                i14++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                abstractC4806e.mo22997T(arrayList.get(size2));
            }
        }
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: a */
    public void mo18403a(Object obj, View view) {
        if (obj != null) {
            ((AbstractC4806e) obj).mo23007c(view);
        }
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: b */
    public void mo18404b(Object obj, ArrayList<View> arrayList) {
        AbstractC4806e abstractC4806e = (AbstractC4806e) obj;
        if (abstractC4806e == null) {
            return;
        }
        int i14 = 0;
        if (abstractC4806e instanceof C4809h) {
            C4809h c4809h = (C4809h) abstractC4806e;
            int iM23042k0 = c4809h.m23042k0();
            while (i14 < iM23042k0) {
                mo18404b(c4809h.m23041j0(i14), arrayList);
                i14++;
            }
            return;
        }
        if (m22972C(abstractC4806e) || !AbstractC4026p0.m18420l(abstractC4806e.m22985F())) {
            return;
        }
        int size = arrayList.size();
        while (i14 < size) {
            abstractC4806e.mo23007c(arrayList.get(i14));
            i14++;
        }
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: e */
    public void mo18405e(ViewGroup viewGroup, Object obj) {
        C4808g.m23032a(viewGroup, (AbstractC4806e) obj);
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: g */
    public boolean mo18406g(Object obj) {
        return obj instanceof AbstractC4806e;
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: h */
    public Object mo18407h(Object obj) {
        if (obj != null) {
            return ((AbstractC4806e) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: o */
    public Object mo18410o(Object obj, Object obj2, Object obj3) {
        AbstractC4806e abstractC4806eM23047p0 = (AbstractC4806e) obj;
        AbstractC4806e abstractC4806e = (AbstractC4806e) obj2;
        AbstractC4806e abstractC4806e2 = (AbstractC4806e) obj3;
        if (abstractC4806eM23047p0 != null && abstractC4806e != null) {
            abstractC4806eM23047p0 = new C4809h().m23039h0(abstractC4806eM23047p0).m23039h0(abstractC4806e).m23047p0(1);
        } else if (abstractC4806eM23047p0 == null) {
            abstractC4806eM23047p0 = abstractC4806e != null ? abstractC4806e : null;
        }
        if (abstractC4806e2 == null) {
            return abstractC4806eM23047p0;
        }
        C4809h c4809h = new C4809h();
        if (abstractC4806eM23047p0 != null) {
            c4809h.m23039h0(abstractC4806eM23047p0);
        }
        c4809h.m23039h0(abstractC4806e2);
        return c4809h;
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: p */
    public Object mo18411p(Object obj, Object obj2, Object obj3) {
        C4809h c4809h = new C4809h();
        if (obj != null) {
            c4809h.m23039h0((AbstractC4806e) obj);
        }
        if (obj2 != null) {
            c4809h.m23039h0((AbstractC4806e) obj2);
        }
        if (obj3 != null) {
            c4809h.m23039h0((AbstractC4806e) obj3);
        }
        return c4809h;
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: r */
    public void mo18412r(Object obj, View view, ArrayList<View> arrayList) {
        ((AbstractC4806e) obj).mo23004a(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: s */
    public void mo18413s(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((AbstractC4806e) obj).mo23004a(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: u */
    public void mo18414u(Object obj, Rect rect) {
        if (obj != null) {
            ((AbstractC4806e) obj).mo23002Y(new f(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: v */
    public void mo18415v(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            m18424k(view, rect);
            ((AbstractC4806e) obj).mo23002Y(new a(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: w */
    public void mo18416w(@NonNull Fragment fragment, @NonNull Object obj, @NonNull C33546d c33546d, @NonNull Runnable runnable) {
        AbstractC4806e abstractC4806e = (AbstractC4806e) obj;
        c33546d.m99650b(new d(abstractC4806e));
        abstractC4806e.mo23004a(new e(runnable));
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: z */
    public void mo18417z(Object obj, View view, ArrayList<View> arrayList) {
        C4809h c4809h = (C4809h) obj;
        List<View> listM22985F = c4809h.m22985F();
        listM22985F.clear();
        int size = arrayList.size();
        for (int i14 = 0; i14 < size; i14++) {
            AbstractC4026p0.m18418f(listM22985F, arrayList.get(i14));
        }
        listM22985F.add(view);
        arrayList.add(view);
        mo18404b(c4809h, arrayList);
    }

    /* compiled from: FragmentTransitionSupport.java */
    /* renamed from: androidx.transition.c$b */
    public class b implements AbstractC4806e.g {

        /* renamed from: d */
        public final /* synthetic */ View f26454d;

        /* renamed from: e */
        public final /* synthetic */ ArrayList f26455e;

        public b(View view, ArrayList arrayList) {
            this.f26454d = view;
            this.f26455e = arrayList;
        }

        @Override // androidx.transition.AbstractC4806e.g
        /* renamed from: b */
        public void mo22974b(@NonNull AbstractC4806e abstractC4806e) {
            abstractC4806e.mo22996S(this);
            abstractC4806e.mo23004a(this);
        }

        @Override // androidx.transition.AbstractC4806e.g
        /* renamed from: d */
        public void mo22963d(@NonNull AbstractC4806e abstractC4806e) {
            abstractC4806e.mo22996S(this);
            this.f26454d.setVisibility(8);
            int size = this.f26455e.size();
            for (int i14 = 0; i14 < size; i14++) {
                ((View) this.f26455e.get(i14)).setVisibility(0);
            }
        }

        @Override // androidx.transition.AbstractC4806e.g
        /* renamed from: a */
        public void mo22961a(@NonNull AbstractC4806e abstractC4806e) {
        }

        @Override // androidx.transition.AbstractC4806e.g
        /* renamed from: c */
        public void mo22962c(@NonNull AbstractC4806e abstractC4806e) {
        }

        @Override // androidx.transition.AbstractC4806e.g
        /* renamed from: e */
        public void mo22964e(@NonNull AbstractC4806e abstractC4806e) {
        }
    }

    /* compiled from: FragmentTransitionSupport.java */
    /* renamed from: androidx.transition.c$e */
    public class e implements AbstractC4806e.g {

        /* renamed from: d */
        public final /* synthetic */ Runnable f26466d;

        public e(Runnable runnable) {
            this.f26466d = runnable;
        }

        @Override // androidx.transition.AbstractC4806e.g
        /* renamed from: d */
        public void mo22963d(@NonNull AbstractC4806e abstractC4806e) {
            this.f26466d.run();
        }

        @Override // androidx.transition.AbstractC4806e.g
        /* renamed from: a */
        public void mo22961a(@NonNull AbstractC4806e abstractC4806e) {
        }

        @Override // androidx.transition.AbstractC4806e.g
        /* renamed from: b */
        public void mo22974b(@NonNull AbstractC4806e abstractC4806e) {
        }

        @Override // androidx.transition.AbstractC4806e.g
        /* renamed from: c */
        public void mo22962c(@NonNull AbstractC4806e abstractC4806e) {
        }

        @Override // androidx.transition.AbstractC4806e.g
        /* renamed from: e */
        public void mo22964e(@NonNull AbstractC4806e abstractC4806e) {
        }
    }
}
