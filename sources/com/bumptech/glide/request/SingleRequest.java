package com.bumptech.glide.request;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.NonNull;
import ce0.EnumC8009a;
import com.bumptech.glide.C8781c;
import com.bumptech.glide.C8782d;
import com.bumptech.glide.EnumC8785g;
import com.bumptech.glide.load.engine.GlideException;
import ee0.C24620k;
import ee0.InterfaceC24630u;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import ne0.C54982b;
import te0.AbstractC72482a;
import te0.AbstractC72484c;
import te0.InterfaceC72485d;
import te0.InterfaceC72486e;
import te0.InterfaceC72487f;
import te0.InterfaceC72489h;
import ue0.InterfaceC75550g;
import ue0.InterfaceC75551h;
import ve0.InterfaceC77717c;
import xe0.C82583g;
import xe0.C82588l;
import ye0.AbstractC85320c;
import ye0.C85319b;

/* loaded from: classes17.dex */
public final class SingleRequest<R> implements InterfaceC72485d, InterfaceC75550g, InterfaceC72489h {

    /* renamed from: D */
    public static final boolean f44214D = Log.isLoggable("GlideRequest", 2);

    /* renamed from: A */
    public int f44215A;

    /* renamed from: B */
    public boolean f44216B;

    /* renamed from: C */
    public RuntimeException f44217C;

    /* renamed from: a */
    public int f44218a;

    /* renamed from: b */
    public final String f44219b;

    /* renamed from: c */
    public final AbstractC85320c f44220c;

    /* renamed from: d */
    public final Object f44221d;

    /* renamed from: e */
    public final InterfaceC72487f<R> f44222e;

    /* renamed from: f */
    public final InterfaceC72486e f44223f;

    /* renamed from: g */
    public final Context f44224g;

    /* renamed from: h */
    public final C8782d f44225h;

    /* renamed from: i */
    public final Class<R> f44226i;

    /* renamed from: j */
    public final AbstractC72482a<?> f44227j;

    /* renamed from: k */
    public final int f44228k;

    /* renamed from: l */
    public final int f44229l;

    /* renamed from: m */
    public final EnumC8785g f44230m;
    private final Object model;

    /* renamed from: n */
    public final InterfaceC75551h<R> f44231n;

    /* renamed from: o */
    public final List<InterfaceC72487f<R>> f44232o;

    /* renamed from: p */
    public final InterfaceC77717c<? super R> f44233p;

    /* renamed from: q */
    public final Executor f44234q;

    /* renamed from: r */
    public InterfaceC24630u<R> f44235r;

    /* renamed from: s */
    public C24620k.d f44236s;

    /* renamed from: t */
    public long f44237t;

    /* renamed from: u */
    public volatile C24620k f44238u;

    /* renamed from: v */
    public EnumC8841a f44239v;

    /* renamed from: w */
    public Drawable f44240w;

    /* renamed from: x */
    public Drawable f44241x;

    /* renamed from: y */
    public Drawable f44242y;

    /* renamed from: z */
    public int f44243z;

    /* renamed from: com.bumptech.glide.request.SingleRequest$a */
    public enum EnumC8841a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    public SingleRequest(Context context, C8782d c8782d, @NonNull Object obj, Object obj2, Class<R> cls, AbstractC72482a<?> abstractC72482a, int i14, int i15, EnumC8785g enumC8785g, InterfaceC75551h<R> interfaceC75551h, InterfaceC72487f<R> interfaceC72487f, List<InterfaceC72487f<R>> list, InterfaceC72486e interfaceC72486e, C24620k c24620k, InterfaceC77717c<? super R> interfaceC77717c, Executor executor) {
        this.f44219b = f44214D ? String.valueOf(super.hashCode()) : null;
        this.f44220c = AbstractC85320c.m268118a();
        this.f44221d = obj;
        this.f44224g = context;
        this.f44225h = c8782d;
        this.model = obj2;
        this.f44226i = cls;
        this.f44227j = abstractC72482a;
        this.f44228k = i14;
        this.f44229l = i15;
        this.f44230m = enumC8785g;
        this.f44231n = interfaceC75551h;
        this.f44222e = interfaceC72487f;
        this.f44232o = list;
        this.f44223f = interfaceC72486e;
        this.f44238u = c24620k;
        this.f44233p = interfaceC77717c;
        this.f44234q = executor;
        this.f44239v = EnumC8841a.PENDING;
        if (this.f44217C == null && c8782d.m35184g().m35187a(C8781c.c.class)) {
            this.f44217C = new RuntimeException("Glide request origin trace");
        }
    }

    /* renamed from: w */
    public static int m35448w(int i14, float f14) {
        return i14 == Integer.MIN_VALUE ? i14 : Math.round(f14 * i14);
    }

    /* renamed from: z */
    public static <R> SingleRequest<R> m35449z(Context context, C8782d c8782d, Object obj, Object obj2, Class<R> cls, AbstractC72482a<?> abstractC72482a, int i14, int i15, EnumC8785g enumC8785g, InterfaceC75551h<R> interfaceC75551h, InterfaceC72487f<R> interfaceC72487f, List<InterfaceC72487f<R>> list, InterfaceC72486e interfaceC72486e, C24620k c24620k, InterfaceC77717c<? super R> interfaceC77717c, Executor executor) {
        return new SingleRequest<>(context, c8782d, obj, obj2, cls, abstractC72482a, i14, i15, enumC8785g, interfaceC75551h, interfaceC72487f, list, interfaceC72486e, c24620k, interfaceC77717c, executor);
    }

    /* renamed from: A */
    public final void m35450A(GlideException glideException, int i14) {
        boolean zMo55791b;
        this.f44220c.mo268120c();
        synchronized (this.f44221d) {
            try {
                glideException.m35304l(this.f44217C);
                int iM35185h = this.f44225h.m35185h();
                if (iM35185h <= i14) {
                    Log.w("Glide", "Load failed for [" + this.model + "] with dimensions [" + this.f44243z + "x" + this.f44215A + "]", glideException);
                    if (iM35185h <= 4) {
                        glideException.m35300g("Glide");
                    }
                }
                this.f44236s = null;
                this.f44239v = EnumC8841a.FAILED;
                m35475x();
                boolean z14 = true;
                this.f44216B = true;
                try {
                    List<InterfaceC72487f<R>> list = this.f44232o;
                    if (list != null) {
                        Iterator<InterfaceC72487f<R>> it = list.iterator();
                        zMo55791b = false;
                        while (it.hasNext()) {
                            zMo55791b |= it.next().mo55791b(glideException, this.model, this.f44231n, m35472t());
                        }
                    } else {
                        zMo55791b = false;
                    }
                    InterfaceC72487f<R> interfaceC72487f = this.f44222e;
                    if (interfaceC72487f == null || !interfaceC72487f.mo55791b(glideException, this.model, this.f44231n, m35472t())) {
                        z14 = false;
                    }
                    if (!(zMo55791b | z14)) {
                        m35452C();
                    }
                    this.f44216B = false;
                    C85319b.m268117f("GlideRequest", this.f44218a);
                } catch (Throwable th4) {
                    this.f44216B = false;
                    throw th4;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    /* renamed from: B */
    public final void m35451B(InterfaceC24630u<R> interfaceC24630u, R r14, EnumC8009a enumC8009a, boolean z14) {
        boolean zMo55790a;
        boolean zM35472t = m35472t();
        this.f44239v = EnumC8841a.COMPLETE;
        this.f44235r = interfaceC24630u;
        if (this.f44225h.m35185h() <= 3) {
            Log.d("Glide", "Finished loading " + r14.getClass().getSimpleName() + " from " + enumC8009a + " for " + this.model + " with size [" + this.f44243z + "x" + this.f44215A + "] in " + C82583g.m260861a(this.f44237t) + " ms");
        }
        m35476y();
        boolean z15 = true;
        this.f44216B = true;
        try {
            List<InterfaceC72487f<R>> list = this.f44232o;
            if (list != null) {
                Iterator<InterfaceC72487f<R>> it = list.iterator();
                zMo55790a = false;
                while (it.hasNext()) {
                    R r15 = r14;
                    EnumC8009a enumC8009a2 = enumC8009a;
                    zMo55790a |= it.next().mo55790a(r15, this.model, this.f44231n, enumC8009a2, zM35472t);
                    r14 = r15;
                    enumC8009a = enumC8009a2;
                }
            } else {
                zMo55790a = false;
            }
            R r16 = r14;
            EnumC8009a enumC8009a3 = enumC8009a;
            InterfaceC72487f<R> interfaceC72487f = this.f44222e;
            if (interfaceC72487f == null || !interfaceC72487f.mo55790a(r16, this.model, this.f44231n, enumC8009a3, zM35472t)) {
                z15 = false;
            }
            if (!(z15 | zMo55790a)) {
                this.f44231n.mo35364d(r16, this.f44233p.mo243801a(enumC8009a3, zM35472t));
            }
            this.f44216B = false;
            C85319b.m268117f("GlideRequest", this.f44218a);
        } catch (Throwable th4) {
            this.f44216B = false;
            throw th4;
        }
    }

    /* renamed from: C */
    public final void m35452C() {
        if (m35465m()) {
            Drawable drawableM35470r = this.model == null ? m35470r() : null;
            if (drawableM35470r == null) {
                drawableM35470r = m35469q();
            }
            if (drawableM35470r == null) {
                drawableM35470r = m35471s();
            }
            this.f44231n.mo236755h(drawableM35470r);
        }
    }

    @Override // te0.InterfaceC72485d
    /* renamed from: a */
    public boolean mo35453a() {
        boolean z14;
        synchronized (this.f44221d) {
            z14 = this.f44239v == EnumC8841a.COMPLETE;
        }
        return z14;
    }

    @Override // te0.InterfaceC72489h
    /* renamed from: b */
    public void mo35454b(GlideException glideException) {
        m35450A(glideException, 5);
    }

    @Override // te0.InterfaceC72485d
    /* renamed from: c */
    public void mo35455c() {
        synchronized (this.f44221d) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // te0.InterfaceC72485d
    public void clear() {
        synchronized (this.f44221d) {
            try {
                m35462j();
                this.f44220c.mo268120c();
                EnumC8841a enumC8841a = this.f44239v;
                EnumC8841a enumC8841a2 = EnumC8841a.CLEARED;
                if (enumC8841a == enumC8841a2) {
                    return;
                }
                m35467o();
                InterfaceC24630u<R> interfaceC24630u = this.f44235r;
                if (interfaceC24630u != null) {
                    this.f44235r = null;
                } else {
                    interfaceC24630u = null;
                }
                if (m35464l()) {
                    this.f44231n.mo35363c(m35471s());
                }
                C85319b.m268117f("GlideRequest", this.f44218a);
                this.f44239v = enumC8841a2;
                if (interfaceC24630u != null) {
                    this.f44238u.m72801k(interfaceC24630u);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // te0.InterfaceC72489h
    /* renamed from: d */
    public void mo35456d(InterfaceC24630u<?> interfaceC24630u, EnumC8009a enumC8009a, boolean z14) {
        this.f44220c.mo268120c();
        InterfaceC24630u<?> interfaceC24630u2 = null;
        try {
            synchronized (this.f44221d) {
                try {
                    this.f44236s = null;
                    if (interfaceC24630u == null) {
                        mo35454b(new GlideException("Expected to receive a Resource<R> with an object of " + this.f44226i + " inside, but instead got null."));
                        return;
                    }
                    Object obj = interfaceC24630u.get();
                    try {
                        if (obj == null || !this.f44226i.isAssignableFrom(obj.getClass())) {
                            this.f44235r = null;
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append("Expected to receive an object of ");
                            sb4.append(this.f44226i);
                            sb4.append(" but instead got ");
                            sb4.append(obj != null ? obj.getClass() : "");
                            sb4.append("{");
                            sb4.append(obj);
                            sb4.append("} inside Resource{");
                            sb4.append(interfaceC24630u);
                            sb4.append("}.");
                            sb4.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            mo35454b(new GlideException(sb4.toString()));
                        } else if (m35466n()) {
                            m35451B(interfaceC24630u, obj, enumC8009a, z14);
                            return;
                        } else {
                            this.f44235r = null;
                            this.f44239v = EnumC8841a.COMPLETE;
                            C85319b.m268117f("GlideRequest", this.f44218a);
                        }
                        this.f44238u.m72801k(interfaceC24630u);
                    } catch (Throwable th4) {
                        interfaceC24630u2 = interfaceC24630u;
                        th = th4;
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            }
        } catch (Throwable th6) {
            if (interfaceC24630u2 != null) {
                this.f44238u.m72801k(interfaceC24630u2);
            }
            throw th6;
        }
    }

    @Override // ue0.InterfaceC75550g
    /* renamed from: e */
    public void mo35457e(int i14, int i15) {
        this.f44220c.mo268120c();
        synchronized (this.f44221d) {
            try {
                boolean z14 = f44214D;
                if (z14) {
                    m35474v("Got onSizeReady in " + C82583g.m260861a(this.f44237t));
                }
                if (this.f44239v != EnumC8841a.WAITING_FOR_SIZE) {
                    return;
                }
                EnumC8841a enumC8841a = EnumC8841a.RUNNING;
                this.f44239v = enumC8841a;
                float fM226590z = this.f44227j.m226590z();
                this.f44243z = m35448w(i14, fM226590z);
                this.f44215A = m35448w(i15, fM226590z);
                if (z14) {
                    m35474v("finished setup for calling load in " + C82583g.m260861a(this.f44237t));
                }
                this.f44236s = this.f44238u.m72797f(this.f44225h, this.model, this.f44227j.m226589y(), this.f44243z, this.f44215A, this.f44227j.m226588x(), this.f44226i, this.f44230m, this.f44227j.m226573k(), this.f44227j.m226532B(), this.f44227j.m226541L(), this.f44227j.m226538H(), this.f44227j.m226582q(), this.f44227j.m226536F(), this.f44227j.m226534D(), this.f44227j.m226533C(), this.f44227j.m226581p(), this, this.f44234q);
                if (this.f44239v != enumC8841a) {
                    this.f44236s = null;
                }
                if (z14) {
                    m35474v("finished onSizeReady in " + C82583g.m260861a(this.f44237t));
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // te0.InterfaceC72485d
    /* renamed from: f */
    public boolean mo35458f() {
        boolean z14;
        synchronized (this.f44221d) {
            z14 = this.f44239v == EnumC8841a.CLEARED;
        }
        return z14;
    }

    @Override // te0.InterfaceC72485d
    /* renamed from: g */
    public boolean mo35459g() {
        boolean z14;
        synchronized (this.f44221d) {
            z14 = this.f44239v == EnumC8841a.COMPLETE;
        }
        return z14;
    }

    @Override // te0.InterfaceC72485d
    /* renamed from: h */
    public boolean mo35460h(InterfaceC72485d interfaceC72485d) {
        int i14;
        int i15;
        Object obj;
        Class<R> cls;
        AbstractC72482a<?> abstractC72482a;
        EnumC8785g enumC8785g;
        int size;
        int i16;
        int i17;
        Object obj2;
        Class<R> cls2;
        AbstractC72482a<?> abstractC72482a2;
        EnumC8785g enumC8785g2;
        int size2;
        if (!(interfaceC72485d instanceof SingleRequest)) {
            return false;
        }
        synchronized (this.f44221d) {
            try {
                i14 = this.f44228k;
                i15 = this.f44229l;
                obj = this.model;
                cls = this.f44226i;
                abstractC72482a = this.f44227j;
                enumC8785g = this.f44230m;
                List<InterfaceC72487f<R>> list = this.f44232o;
                size = list != null ? list.size() : 0;
            } finally {
            }
        }
        SingleRequest singleRequest = (SingleRequest) interfaceC72485d;
        synchronized (singleRequest.f44221d) {
            try {
                i16 = singleRequest.f44228k;
                i17 = singleRequest.f44229l;
                obj2 = singleRequest.model;
                cls2 = singleRequest.f44226i;
                abstractC72482a2 = singleRequest.f44227j;
                enumC8785g2 = singleRequest.f44230m;
                List<InterfaceC72487f<R>> list2 = singleRequest.f44232o;
                size2 = list2 != null ? list2.size() : 0;
            } finally {
            }
        }
        return i14 == i16 && i15 == i17 && C82588l.m260879b(obj, obj2) && cls.equals(cls2) && abstractC72482a.equals(abstractC72482a2) && enumC8785g == enumC8785g2 && size == size2;
    }

    @Override // te0.InterfaceC72489h
    /* renamed from: i */
    public Object mo35461i() {
        this.f44220c.mo268120c();
        return this.f44221d;
    }

    @Override // te0.InterfaceC72485d
    public boolean isRunning() {
        boolean z14;
        synchronized (this.f44221d) {
            try {
                EnumC8841a enumC8841a = this.f44239v;
                z14 = enumC8841a == EnumC8841a.RUNNING || enumC8841a == EnumC8841a.WAITING_FOR_SIZE;
            } finally {
            }
        }
        return z14;
    }

    /* renamed from: j */
    public final void m35462j() {
        if (this.f44216B) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    @Override // te0.InterfaceC72485d
    /* renamed from: k */
    public void mo35463k() {
        synchronized (this.f44221d) {
            try {
                m35462j();
                this.f44220c.mo268120c();
                this.f44237t = C82583g.m260862b();
                Object obj = this.model;
                if (obj == null) {
                    if (C82588l.m260896s(this.f44228k, this.f44229l)) {
                        this.f44243z = this.f44228k;
                        this.f44215A = this.f44229l;
                    }
                    m35450A(new GlideException("Received null model"), m35470r() == null ? 5 : 3);
                    return;
                }
                EnumC8841a enumC8841a = this.f44239v;
                EnumC8841a enumC8841a2 = EnumC8841a.RUNNING;
                if (enumC8841a == enumC8841a2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (enumC8841a == EnumC8841a.COMPLETE) {
                    mo35456d(this.f44235r, EnumC8009a.MEMORY_CACHE, false);
                    return;
                }
                m35468p(obj);
                this.f44218a = C85319b.m268113b("GlideRequest");
                EnumC8841a enumC8841a3 = EnumC8841a.WAITING_FOR_SIZE;
                this.f44239v = enumC8841a3;
                if (C82588l.m260896s(this.f44228k, this.f44229l)) {
                    mo35457e(this.f44228k, this.f44229l);
                } else {
                    this.f44231n.mo236759b(this);
                }
                EnumC8841a enumC8841a4 = this.f44239v;
                if ((enumC8841a4 == enumC8841a2 || enumC8841a4 == enumC8841a3) && m35465m()) {
                    this.f44231n.mo236754f(m35471s());
                }
                if (f44214D) {
                    m35474v("finished run method in " + C82583g.m260861a(this.f44237t));
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: l */
    public final boolean m35464l() {
        InterfaceC72486e interfaceC72486e = this.f44223f;
        return interfaceC72486e == null || interfaceC72486e.mo226595j(this);
    }

    /* renamed from: m */
    public final boolean m35465m() {
        InterfaceC72486e interfaceC72486e = this.f44223f;
        return interfaceC72486e == null || interfaceC72486e.mo226593e(this);
    }

    /* renamed from: n */
    public final boolean m35466n() {
        InterfaceC72486e interfaceC72486e = this.f44223f;
        return interfaceC72486e == null || interfaceC72486e.mo226594i(this);
    }

    /* renamed from: o */
    public final void m35467o() {
        m35462j();
        this.f44220c.mo268120c();
        this.f44231n.mo236760e(this);
        C24620k.d dVar = this.f44236s;
        if (dVar != null) {
            dVar.m72807a();
            this.f44236s = null;
        }
    }

    /* renamed from: p */
    public final void m35468p(Object obj) {
        List<InterfaceC72487f<R>> list = this.f44232o;
        if (list == null) {
            return;
        }
        for (InterfaceC72487f<R> interfaceC72487f : list) {
            if (interfaceC72487f instanceof AbstractC72484c) {
                ((AbstractC72484c) interfaceC72487f).m226601c(obj);
            }
        }
    }

    /* renamed from: q */
    public final Drawable m35469q() {
        if (this.f44240w == null) {
            Drawable drawableM226577m = this.f44227j.m226577m();
            this.f44240w = drawableM226577m;
            if (drawableM226577m == null && this.f44227j.m226575l() > 0) {
                this.f44240w = m35473u(this.f44227j.m226575l());
            }
        }
        return this.f44240w;
    }

    /* renamed from: r */
    public final Drawable m35470r() {
        if (this.f44242y == null) {
            Drawable drawableM226579n = this.f44227j.m226579n();
            this.f44242y = drawableM226579n;
            if (drawableM226579n == null && this.f44227j.m226580o() > 0) {
                this.f44242y = m35473u(this.f44227j.m226580o());
            }
        }
        return this.f44242y;
    }

    /* renamed from: s */
    public final Drawable m35471s() {
        if (this.f44241x == null) {
            Drawable drawableM226585u = this.f44227j.m226585u();
            this.f44241x = drawableM226585u;
            if (drawableM226585u == null && this.f44227j.m226586v() > 0) {
                this.f44241x = m35473u(this.f44227j.m226586v());
            }
        }
        return this.f44241x;
    }

    /* renamed from: t */
    public final boolean m35472t() {
        InterfaceC72486e interfaceC72486e = this.f44223f;
        return interfaceC72486e == null || !interfaceC72486e.getRoot().mo35453a();
    }

    public String toString() {
        Object obj;
        Class<R> cls;
        synchronized (this.f44221d) {
            obj = this.model;
            cls = this.f44226i;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }

    /* renamed from: u */
    public final Drawable m35473u(int i14) {
        return C54982b.m171133a(this.f44224g, i14, this.f44227j.m226531A() != null ? this.f44227j.m226531A() : this.f44224g.getTheme());
    }

    /* renamed from: v */
    public final void m35474v(String str) {
        Log.v("GlideRequest", str + " this: " + this.f44219b);
    }

    /* renamed from: x */
    public final void m35475x() {
        InterfaceC72486e interfaceC72486e = this.f44223f;
        if (interfaceC72486e != null) {
            interfaceC72486e.mo226591b(this);
        }
    }

    /* renamed from: y */
    public final void m35476y() {
        InterfaceC72486e interfaceC72486e = this.f44223f;
        if (interfaceC72486e != null) {
            interfaceC72486e.mo226592d(this);
        }
    }
}
