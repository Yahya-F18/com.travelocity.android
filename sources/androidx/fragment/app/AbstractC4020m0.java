package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.view.AbstractC4126q;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import p423m3.C46023c1;
import p464o4.C56963b;

/* compiled from: FragmentTransaction.java */
/* renamed from: androidx.fragment.app.m0 */
/* loaded from: classes.dex */
public abstract class AbstractC4020m0 {

    /* renamed from: a */
    public final C4035u f22225a;

    /* renamed from: b */
    public final ClassLoader f22226b;

    /* renamed from: c */
    public ArrayList<a> f22227c;

    /* renamed from: d */
    public int f22228d;

    /* renamed from: e */
    public int f22229e;

    /* renamed from: f */
    public int f22230f;

    /* renamed from: g */
    public int f22231g;

    /* renamed from: h */
    public int f22232h;

    /* renamed from: i */
    public boolean f22233i;

    /* renamed from: j */
    public boolean f22234j;

    /* renamed from: k */
    public String f22235k;

    /* renamed from: l */
    public int f22236l;

    /* renamed from: m */
    public CharSequence f22237m;

    /* renamed from: n */
    public int f22238n;

    /* renamed from: o */
    public CharSequence f22239o;

    /* renamed from: p */
    public ArrayList<String> f22240p;

    /* renamed from: q */
    public ArrayList<String> f22241q;

    /* renamed from: r */
    public boolean f22242r;

    /* renamed from: s */
    public ArrayList<Runnable> f22243s;

    /* compiled from: FragmentTransaction.java */
    /* renamed from: androidx.fragment.app.m0$a */
    public static final class a {

        /* renamed from: a */
        public int f22244a;

        /* renamed from: b */
        public Fragment f22245b;

        /* renamed from: c */
        public boolean f22246c;

        /* renamed from: d */
        public int f22247d;

        /* renamed from: e */
        public int f22248e;

        /* renamed from: f */
        public int f22249f;

        /* renamed from: g */
        public int f22250g;

        /* renamed from: h */
        public AbstractC4126q.b f22251h;

        /* renamed from: i */
        public AbstractC4126q.b f22252i;

        public a() {
        }

        public a(int i14, Fragment fragment) {
            this.f22244a = i14;
            this.f22245b = fragment;
            this.f22246c = false;
            AbstractC4126q.b bVar = AbstractC4126q.b.RESUMED;
            this.f22251h = bVar;
            this.f22252i = bVar;
        }

        public a(int i14, Fragment fragment, boolean z14) {
            this.f22244a = i14;
            this.f22245b = fragment;
            this.f22246c = z14;
            AbstractC4126q.b bVar = AbstractC4126q.b.RESUMED;
            this.f22251h = bVar;
            this.f22252i = bVar;
        }

        public a(int i14, @NonNull Fragment fragment, AbstractC4126q.b bVar) {
            this.f22244a = i14;
            this.f22245b = fragment;
            this.f22246c = false;
            this.f22251h = fragment.mMaxState;
            this.f22252i = bVar;
        }

        public a(a aVar) {
            this.f22244a = aVar.f22244a;
            this.f22245b = aVar.f22245b;
            this.f22246c = aVar.f22246c;
            this.f22247d = aVar.f22247d;
            this.f22248e = aVar.f22248e;
            this.f22249f = aVar.f22249f;
            this.f22250g = aVar.f22250g;
            this.f22251h = aVar.f22251h;
            this.f22252i = aVar.f22252i;
        }
    }

    @Deprecated
    public AbstractC4020m0() {
        this.f22227c = new ArrayList<>();
        this.f22234j = true;
        this.f22242r = false;
        this.f22225a = null;
        this.f22226b = null;
    }

    @NonNull
    /* renamed from: b */
    public AbstractC4020m0 m18379b(int i14, @NonNull Fragment fragment) {
        mo18254n(i14, fragment, null, 1);
        return this;
    }

    @NonNull
    /* renamed from: c */
    public AbstractC4020m0 m18380c(int i14, @NonNull Fragment fragment, String str) {
        mo18254n(i14, fragment, str, 1);
        return this;
    }

    @NonNull
    /* renamed from: d */
    public final AbstractC4020m0 m18381d(@NonNull ViewGroup viewGroup, @NonNull Fragment fragment, String str) {
        fragment.mContainer = viewGroup;
        fragment.mInDynamicContainer = true;
        return m18380c(viewGroup.getId(), fragment, str);
    }

    @NonNull
    /* renamed from: e */
    public AbstractC4020m0 m18382e(@NonNull Fragment fragment, String str) {
        mo18254n(0, fragment, str, 1);
        return this;
    }

    /* renamed from: f */
    public void m18383f(a aVar) {
        this.f22227c.add(aVar);
        aVar.f22247d = this.f22228d;
        aVar.f22248e = this.f22229e;
        aVar.f22249f = this.f22230f;
        aVar.f22250g = this.f22231g;
    }

    @NonNull
    /* renamed from: g */
    public AbstractC4020m0 m18384g(@NonNull View view, @NonNull String str) {
        if (!C4022n0.m18397f()) {
            return this;
        }
        String strM144969H = C46023c1.m144969H(view);
        if (strM144969H == null) {
            throw new IllegalArgumentException("Unique transitionNames are required for all sharedElements");
        }
        if (this.f22240p == null) {
            this.f22240p = new ArrayList<>();
            this.f22241q = new ArrayList<>();
        } else {
            if (this.f22241q.contains(str)) {
                throw new IllegalArgumentException("A shared element with the target name '" + str + "' has already been added to the transaction.");
            }
            if (this.f22240p.contains(strM144969H)) {
                throw new IllegalArgumentException("A shared element with the source name '" + strM144969H + "' has already been added to the transaction.");
            }
        }
        this.f22240p.add(strM144969H);
        this.f22241q.add(str);
        return this;
    }

    @NonNull
    /* renamed from: h */
    public AbstractC4020m0 m18385h(String str) {
        if (!this.f22234j) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        this.f22233i = true;
        this.f22235k = str;
        return this;
    }

    /* renamed from: i */
    public abstract int mo18250i();

    /* renamed from: j */
    public abstract int mo18251j();

    /* renamed from: k */
    public abstract void mo18252k();

    /* renamed from: l */
    public abstract void mo18253l();

    @NonNull
    /* renamed from: m */
    public AbstractC4020m0 m18386m() {
        if (this.f22233i) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f22234j = false;
        return this;
    }

    /* renamed from: n */
    public void mo18254n(int i14, Fragment fragment, String str, int i15) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            C56963b.m177594f(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = fragment.mTag;
            if (str3 != null && !str.equals(str3)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.mTag + " now " + str);
            }
            fragment.mTag = str;
        }
        if (i14 != 0) {
            if (i14 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i16 = fragment.mFragmentId;
            if (i16 != 0 && i16 != i14) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i14);
            }
            fragment.mFragmentId = i14;
            fragment.mContainerId = i14;
        }
        m18383f(new a(i15, fragment));
    }

    @NonNull
    /* renamed from: o */
    public AbstractC4020m0 mo18255o(@NonNull Fragment fragment) {
        m18383f(new a(4, fragment));
        return this;
    }

    /* renamed from: p */
    public boolean mo18256p() {
        return this.f22227c.isEmpty();
    }

    @NonNull
    /* renamed from: q */
    public AbstractC4020m0 mo18257q(@NonNull Fragment fragment) {
        m18383f(new a(3, fragment));
        return this;
    }

    @NonNull
    /* renamed from: r */
    public AbstractC4020m0 m18387r(int i14, @NonNull Fragment fragment) {
        return m18388s(i14, fragment, null);
    }

    @NonNull
    /* renamed from: s */
    public AbstractC4020m0 m18388s(int i14, @NonNull Fragment fragment, String str) {
        if (i14 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        mo18254n(i14, fragment, str, 2);
        return this;
    }

    @NonNull
    /* renamed from: t */
    public AbstractC4020m0 m18389t(boolean z14, @NonNull Runnable runnable) {
        if (!z14) {
            m18386m();
        }
        if (this.f22243s == null) {
            this.f22243s = new ArrayList<>();
        }
        this.f22243s.add(runnable);
        return this;
    }

    @NonNull
    /* renamed from: u */
    public AbstractC4020m0 m18390u(int i14, int i15) {
        return m18391v(i14, i15, 0, 0);
    }

    @NonNull
    /* renamed from: v */
    public AbstractC4020m0 m18391v(int i14, int i15, int i16, int i17) {
        this.f22228d = i14;
        this.f22229e = i15;
        this.f22230f = i16;
        this.f22231g = i17;
        return this;
    }

    @NonNull
    /* renamed from: w */
    public AbstractC4020m0 mo18258w(@NonNull Fragment fragment, @NonNull AbstractC4126q.b bVar) {
        m18383f(new a(10, fragment, bVar));
        return this;
    }

    @NonNull
    /* renamed from: x */
    public AbstractC4020m0 mo18259x(Fragment fragment) {
        m18383f(new a(8, fragment));
        return this;
    }

    @NonNull
    /* renamed from: y */
    public AbstractC4020m0 m18392y(boolean z14) {
        this.f22242r = z14;
        return this;
    }

    @NonNull
    /* renamed from: z */
    public AbstractC4020m0 mo18260z(@NonNull Fragment fragment) {
        m18383f(new a(5, fragment));
        return this;
    }

    public AbstractC4020m0(@NonNull C4035u c4035u, ClassLoader classLoader) {
        this.f22227c = new ArrayList<>();
        this.f22234j = true;
        this.f22242r = false;
        this.f22225a = c4035u;
        this.f22226b = classLoader;
    }

    public AbstractC4020m0(@NonNull C4035u c4035u, ClassLoader classLoader, @NonNull AbstractC4020m0 abstractC4020m0) {
        this(c4035u, classLoader);
        Iterator<a> it = abstractC4020m0.f22227c.iterator();
        while (it.hasNext()) {
            this.f22227c.add(new a(it.next()));
        }
        this.f22228d = abstractC4020m0.f22228d;
        this.f22229e = abstractC4020m0.f22229e;
        this.f22230f = abstractC4020m0.f22230f;
        this.f22231g = abstractC4020m0.f22231g;
        this.f22232h = abstractC4020m0.f22232h;
        this.f22233i = abstractC4020m0.f22233i;
        this.f22234j = abstractC4020m0.f22234j;
        this.f22235k = abstractC4020m0.f22235k;
        this.f22238n = abstractC4020m0.f22238n;
        this.f22239o = abstractC4020m0.f22239o;
        this.f22236l = abstractC4020m0.f22236l;
        this.f22237m = abstractC4020m0.f22237m;
        if (abstractC4020m0.f22240p != null) {
            ArrayList<String> arrayList = new ArrayList<>();
            this.f22240p = arrayList;
            arrayList.addAll(abstractC4020m0.f22240p);
        }
        if (abstractC4020m0.f22241q != null) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            this.f22241q = arrayList2;
            arrayList2.addAll(abstractC4020m0.f22241q);
        }
        this.f22242r = abstractC4020m0.f22242r;
    }
}
