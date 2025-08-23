package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.manager.C8838t;
import com.bumptech.glide.manager.C8840v;
import com.bumptech.glide.manager.InterfaceC8821c;
import com.bumptech.glide.manager.InterfaceC8822d;
import com.bumptech.glide.manager.InterfaceC8830l;
import com.bumptech.glide.manager.InterfaceC8832n;
import com.bumptech.glide.manager.InterfaceC8837s;
import ee0.AbstractC24619j;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import te0.C72488g;
import te0.InterfaceC72485d;
import te0.InterfaceC72487f;
import ue0.InterfaceC75551h;
import xe0.C82588l;

/* compiled from: RequestManager.java */
/* renamed from: com.bumptech.glide.j */
/* loaded from: classes17.dex */
public class ComponentCallbacks2C8789j implements ComponentCallbacks2, InterfaceC8832n {

    /* renamed from: o */
    public static final C72488g f44042o = C72488g.m226603n0(Bitmap.class).m226544O();

    /* renamed from: p */
    public static final C72488g f44043p = C72488g.m226603n0(GifDrawable.class).m226544O();

    /* renamed from: q */
    public static final C72488g f44044q = C72488g.m226604o0(AbstractC24619j.f87838c).m226552W(EnumC8785g.LOW).m226564f0(true);

    /* renamed from: d */
    public final ComponentCallbacks2C8780b f44045d;

    /* renamed from: e */
    public final Context f44046e;

    /* renamed from: f */
    public final InterfaceC8830l f44047f;

    /* renamed from: g */
    public final C8838t f44048g;

    /* renamed from: h */
    public final InterfaceC8837s f44049h;

    /* renamed from: i */
    public final C8840v f44050i;

    /* renamed from: j */
    public final Runnable f44051j;

    /* renamed from: k */
    public final InterfaceC8821c f44052k;

    /* renamed from: l */
    public final CopyOnWriteArrayList<InterfaceC72487f<Object>> f44053l;

    /* renamed from: m */
    public C72488g f44054m;

    /* renamed from: n */
    public boolean f44055n;

    /* compiled from: RequestManager.java */
    /* renamed from: com.bumptech.glide.j$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentCallbacks2C8789j componentCallbacks2C8789j = ComponentCallbacks2C8789j.this;
            componentCallbacks2C8789j.f44047f.mo35379b(componentCallbacks2C8789j);
        }
    }

    /* compiled from: RequestManager.java */
    /* renamed from: com.bumptech.glide.j$b */
    public class b implements InterfaceC8821c.a {

        /* renamed from: a */
        public final C8838t f44057a;

        public b(@NonNull C8838t c8838t) {
            this.f44057a = c8838t;
        }

        @Override // com.bumptech.glide.manager.InterfaceC8821c.a
        /* renamed from: a */
        public void mo35236a(boolean z14) {
            if (z14) {
                synchronized (ComponentCallbacks2C8789j.this) {
                    this.f44057a.m35430e();
                }
            }
        }
    }

    public ComponentCallbacks2C8789j(@NonNull ComponentCallbacks2C8780b componentCallbacks2C8780b, @NonNull InterfaceC8830l interfaceC8830l, @NonNull InterfaceC8837s interfaceC8837s, @NonNull Context context) {
        this(componentCallbacks2C8780b, interfaceC8830l, interfaceC8837s, new C8838t(), componentCallbacks2C8780b.m35167g(), context);
    }

    @NonNull
    /* renamed from: i */
    public <ResourceType> C8788i<ResourceType> m35218i(@NonNull Class<ResourceType> cls) {
        return new C8788i<>(this.f44045d, this, cls, this.f44046e);
    }

    @NonNull
    /* renamed from: j */
    public C8788i<Bitmap> m35219j() {
        return m35218i(Bitmap.class).mo35203a(f44042o);
    }

    @NonNull
    /* renamed from: k */
    public C8788i<Drawable> m35220k() {
        return m35218i(Drawable.class);
    }

    /* renamed from: l */
    public void m35221l(InterfaceC75551h<?> interfaceC75551h) {
        if (interfaceC75551h == null) {
            return;
        }
        m35235z(interfaceC75551h);
    }

    /* renamed from: m */
    public List<InterfaceC72487f<Object>> m35222m() {
        return this.f44053l;
    }

    /* renamed from: n */
    public synchronized C72488g m35223n() {
        return this.f44054m;
    }

    @NonNull
    /* renamed from: o */
    public <T> AbstractC8790k<?, T> m35224o(Class<T> cls) {
        return this.f44045d.m35169i().m35182e(cls);
    }

    @Override // com.bumptech.glide.manager.InterfaceC8832n
    public synchronized void onDestroy() {
        try {
            this.f44050i.onDestroy();
            Iterator<InterfaceC75551h<?>> it = this.f44050i.m35445j().iterator();
            while (it.hasNext()) {
                m35221l(it.next());
            }
            this.f44050i.m35444i();
            this.f44048g.m35427b();
            this.f44047f.mo35378a(this);
            this.f44047f.mo35378a(this.f44052k);
            C82588l.m260898u(this.f44051j);
            this.f44045d.m35175s(this);
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // com.bumptech.glide.manager.InterfaceC8832n
    public synchronized void onStart() {
        m35231v();
        this.f44050i.onStart();
    }

    @Override // com.bumptech.glide.manager.InterfaceC8832n
    public synchronized void onStop() {
        m35230u();
        this.f44050i.onStop();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i14) {
        if (i14 == 60 && this.f44055n) {
            m35229t();
        }
    }

    @NonNull
    /* renamed from: p */
    public C8788i<Drawable> m35225p(Drawable drawable) {
        return m35220k().m35197C0(drawable);
    }

    @NonNull
    /* renamed from: q */
    public C8788i<Drawable> m35226q(Integer num) {
        return m35220k().m35198D0(num);
    }

    @NonNull
    /* renamed from: r */
    public C8788i<Drawable> m35227r(String str) {
        return m35220k().m35200F0(str);
    }

    /* renamed from: s */
    public synchronized void m35228s() {
        this.f44048g.m35428c();
    }

    /* renamed from: t */
    public synchronized void m35229t() {
        m35228s();
        Iterator<ComponentCallbacks2C8789j> it = this.f44049h.mo35387a().iterator();
        while (it.hasNext()) {
            it.next().m35228s();
        }
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f44048g + ", treeNode=" + this.f44049h + "}";
    }

    /* renamed from: u */
    public synchronized void m35230u() {
        this.f44048g.m35429d();
    }

    /* renamed from: v */
    public synchronized void m35231v() {
        this.f44048g.m35431f();
    }

    /* renamed from: w */
    public synchronized void m35232w(@NonNull C72488g c72488g) {
        this.f44054m = c72488g.mo35204f().m226558c();
    }

    /* renamed from: x */
    public synchronized void m35233x(@NonNull InterfaceC75551h<?> interfaceC75551h, @NonNull InterfaceC72485d interfaceC72485d) {
        this.f44050i.m35446k(interfaceC75551h);
        this.f44048g.m35432g(interfaceC72485d);
    }

    /* renamed from: y */
    public synchronized boolean m35234y(@NonNull InterfaceC75551h<?> interfaceC75551h) {
        InterfaceC72485d interfaceC72485dMo236758a = interfaceC75551h.mo236758a();
        if (interfaceC72485dMo236758a == null) {
            return true;
        }
        if (!this.f44048g.m35426a(interfaceC72485dMo236758a)) {
            return false;
        }
        this.f44050i.m35447l(interfaceC75551h);
        interfaceC75551h.mo236761g(null);
        return true;
    }

    /* renamed from: z */
    public final void m35235z(@NonNull InterfaceC75551h<?> interfaceC75551h) {
        boolean zM35234y = m35234y(interfaceC75551h);
        InterfaceC72485d interfaceC72485dMo236758a = interfaceC75551h.mo236758a();
        if (zM35234y || this.f44045d.m35173p(interfaceC75551h) || interfaceC72485dMo236758a == null) {
            return;
        }
        interfaceC75551h.mo236761g(null);
        interfaceC72485dMo236758a.clear();
    }

    public ComponentCallbacks2C8789j(ComponentCallbacks2C8780b componentCallbacks2C8780b, InterfaceC8830l interfaceC8830l, InterfaceC8837s interfaceC8837s, C8838t c8838t, InterfaceC8822d interfaceC8822d, Context context) {
        this.f44050i = new C8840v();
        a aVar = new a();
        this.f44051j = aVar;
        this.f44045d = componentCallbacks2C8780b;
        this.f44047f = interfaceC8830l;
        this.f44049h = interfaceC8837s;
        this.f44048g = c8838t;
        this.f44046e = context;
        InterfaceC8821c interfaceC8821cMo35383a = interfaceC8822d.mo35383a(context.getApplicationContext(), new b(c8838t));
        this.f44052k = interfaceC8821cMo35383a;
        componentCallbacks2C8780b.m35172o(this);
        if (C82588l.m260893p()) {
            C82588l.m260897t(aVar);
        } else {
            interfaceC8830l.mo35379b(this);
        }
        interfaceC8830l.mo35379b(interfaceC8821cMo35383a);
        this.f44053l = new CopyOnWriteArrayList<>(componentCallbacks2C8780b.m35169i().m35180c());
        m35232w(componentCallbacks2C8780b.m35169i().m35181d());
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
