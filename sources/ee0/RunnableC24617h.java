package ee0;

import android.util.Log;
import androidx.annotation.NonNull;
import ce0.C8014f;
import ce0.C8015g;
import ce0.EnumC8009a;
import ce0.EnumC8011c;
import ce0.InterfaceC8013e;
import ce0.InterfaceC8018j;
import ce0.InterfaceC8019k;
import com.bumptech.glide.C8782d;
import com.bumptech.glide.EnumC8785g;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.data.InterfaceC8797d;
import com.bumptech.glide.load.data.InterfaceC8798e;
import com.bumptech.glide.load.engine.GlideException;
import ee0.C24618i;
import ee0.InterfaceC24615f;
import ge0.InterfaceC29710a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import le0.C43695l;
import p397l3.InterfaceC42823f;
import xe0.C82583g;
import ye0.AbstractC85320c;
import ye0.C85318a;
import ye0.C85319b;

/* compiled from: DecodeJob.java */
/* renamed from: ee0.h */
/* loaded from: classes17.dex */
public class RunnableC24617h<R> implements InterfaceC24615f.a, Runnable, Comparable<RunnableC24617h<?>>, C85318a.f {

    /* renamed from: A */
    public InterfaceC8013e f87777A;

    /* renamed from: B */
    public InterfaceC8013e f87778B;

    /* renamed from: C */
    public Object f87779C;

    /* renamed from: D */
    public EnumC8009a f87780D;

    /* renamed from: E */
    public InterfaceC8797d<?> f87781E;

    /* renamed from: F */
    public volatile InterfaceC24615f f87782F;

    /* renamed from: G */
    public volatile boolean f87783G;

    /* renamed from: H */
    public volatile boolean f87784H;

    /* renamed from: I */
    public boolean f87785I;

    /* renamed from: g */
    public final e f87789g;

    /* renamed from: h */
    public final InterfaceC42823f<RunnableC24617h<?>> f87790h;

    /* renamed from: k */
    public C8782d f87793k;

    /* renamed from: l */
    public InterfaceC8013e f87794l;

    /* renamed from: m */
    public EnumC8785g f87795m;

    /* renamed from: n */
    public C24623n f87796n;

    /* renamed from: o */
    public int f87797o;

    /* renamed from: p */
    public int f87798p;

    /* renamed from: q */
    public AbstractC24619j f87799q;

    /* renamed from: r */
    public C8015g f87800r;

    /* renamed from: s */
    public b<R> f87801s;

    /* renamed from: t */
    public int f87802t;

    /* renamed from: u */
    public h f87803u;

    /* renamed from: v */
    public g f87804v;

    /* renamed from: w */
    public long f87805w;

    /* renamed from: x */
    public boolean f87806x;

    /* renamed from: y */
    public Object f87807y;

    /* renamed from: z */
    public Thread f87808z;

    /* renamed from: d */
    public final C24616g<R> f87786d = new C24616g<>();

    /* renamed from: e */
    public final List<Throwable> f87787e = new ArrayList();

    /* renamed from: f */
    public final AbstractC85320c f87788f = AbstractC85320c.m268118a();

    /* renamed from: i */
    public final d<?> f87791i = new d<>();

    /* renamed from: j */
    public final f f87792j = new f();

    /* compiled from: DecodeJob.java */
    /* renamed from: ee0.h$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f87809a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f87810b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f87811c;

        static {
            int[] iArr = new int[EnumC8011c.values().length];
            f87811c = iArr;
            try {
                iArr[EnumC8011c.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87811c[EnumC8011c.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[h.values().length];
            f87810b = iArr2;
            try {
                iArr2[h.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f87810b[h.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f87810b[h.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f87810b[h.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f87810b[h.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[g.values().length];
            f87809a = iArr3;
            try {
                iArr3[g.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f87809a[g.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f87809a[g.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* compiled from: DecodeJob.java */
    /* renamed from: ee0.h$b */
    public interface b<R> {
        /* renamed from: b */
        void mo72770b(GlideException glideException);

        /* renamed from: d */
        void mo72771d(InterfaceC24630u<R> interfaceC24630u, EnumC8009a enumC8009a, boolean z14);

        /* renamed from: e */
        void mo72772e(RunnableC24617h<?> runnableC24617h);
    }

    /* compiled from: DecodeJob.java */
    /* renamed from: ee0.h$c */
    public final class c<Z> implements C24618i.a<Z> {

        /* renamed from: a */
        public final EnumC8009a f87812a;

        public c(EnumC8009a enumC8009a) {
            this.f87812a = enumC8009a;
        }

        @Override // ee0.C24618i.a
        @NonNull
        /* renamed from: a */
        public InterfaceC24630u<Z> mo72773a(@NonNull InterfaceC24630u<Z> interfaceC24630u) {
            return RunnableC24617h.this.m72747E(this.f87812a, interfaceC24630u);
        }
    }

    /* compiled from: DecodeJob.java */
    /* renamed from: ee0.h$d */
    public static class d<Z> {

        /* renamed from: a */
        public InterfaceC8013e f87814a;

        /* renamed from: b */
        public InterfaceC8018j<Z> f87815b;

        /* renamed from: c */
        public C24629t<Z> f87816c;

        /* renamed from: a */
        public void m72774a() {
            this.f87814a = null;
            this.f87815b = null;
            this.f87816c = null;
        }

        /* renamed from: b */
        public void m72775b(e eVar, C8015g c8015g) {
            C85319b.m268112a("DecodeJob.encode");
            try {
                eVar.mo72778a().mo88592b(this.f87814a, new C24614e(this.f87815b, this.f87816c, c8015g));
            } finally {
                this.f87816c.m72845f();
                C85319b.m268116e();
            }
        }

        /* renamed from: c */
        public boolean m72776c() {
            return this.f87816c != null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: d */
        public <X> void m72777d(InterfaceC8013e interfaceC8013e, InterfaceC8018j<X> interfaceC8018j, C24629t<X> c24629t) {
            this.f87814a = interfaceC8013e;
            this.f87815b = interfaceC8018j;
            this.f87816c = c24629t;
        }
    }

    /* compiled from: DecodeJob.java */
    /* renamed from: ee0.h$e */
    public interface e {
        /* renamed from: a */
        InterfaceC29710a mo72778a();
    }

    /* compiled from: DecodeJob.java */
    /* renamed from: ee0.h$f */
    public static class f {

        /* renamed from: a */
        public boolean f87817a;

        /* renamed from: b */
        public boolean f87818b;

        /* renamed from: c */
        public boolean f87819c;

        /* renamed from: a */
        public final boolean m72779a(boolean z14) {
            return (this.f87819c || z14 || this.f87818b) && this.f87817a;
        }

        /* renamed from: b */
        public synchronized boolean m72780b() {
            this.f87818b = true;
            return m72779a(false);
        }

        /* renamed from: c */
        public synchronized boolean m72781c() {
            this.f87819c = true;
            return m72779a(false);
        }

        /* renamed from: d */
        public synchronized boolean m72782d(boolean z14) {
            this.f87817a = true;
            return m72779a(z14);
        }

        /* renamed from: e */
        public synchronized void m72783e() {
            this.f87818b = false;
            this.f87817a = false;
            this.f87819c = false;
        }
    }

    /* compiled from: DecodeJob.java */
    /* renamed from: ee0.h$g */
    public enum g {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* compiled from: DecodeJob.java */
    /* renamed from: ee0.h$h */
    public enum h {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    public RunnableC24617h(e eVar, InterfaceC42823f<RunnableC24617h<?>> interfaceC42823f) {
        this.f87789g = eVar;
        this.f87790h = interfaceC42823f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: A */
    public final void m72743A(InterfaceC24630u<R> interfaceC24630u, EnumC8009a enumC8009a, boolean z14) {
        C24629t c24629t;
        C85319b.m268112a("DecodeJob.notifyEncodeAndRelease");
        try {
            if (interfaceC24630u instanceof InterfaceC24626q) {
                ((InterfaceC24626q) interfaceC24630u).initialize();
            }
            if (this.f87791i.m72776c()) {
                interfaceC24630u = C24629t.m72842d(interfaceC24630u);
                c24629t = interfaceC24630u;
            } else {
                c24629t = 0;
            }
            m72769z(interfaceC24630u, enumC8009a, z14);
            this.f87803u = h.ENCODE;
            try {
                if (this.f87791i.m72776c()) {
                    this.f87791i.m72775b(this.f87789g, this.f87800r);
                }
                m72745C();
            } finally {
                if (c24629t != 0) {
                    c24629t.m72845f();
                }
            }
        } finally {
            C85319b.m268116e();
        }
    }

    /* renamed from: B */
    public final void m72744B() {
        m72754L();
        this.f87801s.mo72770b(new GlideException("Failed to load resource", new ArrayList(this.f87787e)));
        m72746D();
    }

    /* renamed from: C */
    public final void m72745C() {
        if (this.f87792j.m72780b()) {
            m72749G();
        }
    }

    /* renamed from: D */
    public final void m72746D() {
        if (this.f87792j.m72781c()) {
            m72749G();
        }
    }

    @NonNull
    /* renamed from: E */
    public <Z> InterfaceC24630u<Z> m72747E(EnumC8009a enumC8009a, @NonNull InterfaceC24630u<Z> interfaceC24630u) {
        InterfaceC24630u<Z> interfaceC24630uMo33027b;
        InterfaceC8019k<Z> interfaceC8019k;
        EnumC8011c enumC8011cMo33026a;
        InterfaceC8013e c24613d;
        Class<?> cls = interfaceC24630u.get().getClass();
        InterfaceC8018j<Z> interfaceC8018jM72731n = null;
        if (enumC8009a != EnumC8009a.RESOURCE_DISK_CACHE) {
            InterfaceC8019k<Z> interfaceC8019kM72736s = this.f87786d.m72736s(cls);
            interfaceC8019k = interfaceC8019kM72736s;
            interfaceC24630uMo33027b = interfaceC8019kM72736s.mo33027b(this.f87793k, interfaceC24630u, this.f87797o, this.f87798p);
        } else {
            interfaceC24630uMo33027b = interfaceC24630u;
            interfaceC8019k = null;
        }
        if (!interfaceC24630u.equals(interfaceC24630uMo33027b)) {
            interfaceC24630u.mo72830a();
        }
        if (this.f87786d.m72740w(interfaceC24630uMo33027b)) {
            interfaceC8018jM72731n = this.f87786d.m72731n(interfaceC24630uMo33027b);
            enumC8011cMo33026a = interfaceC8018jM72731n.mo33026a(this.f87800r);
        } else {
            enumC8011cMo33026a = EnumC8011c.NONE;
        }
        InterfaceC8018j interfaceC8018j = interfaceC8018jM72731n;
        if (!this.f87799q.mo72790d(!this.f87786d.m72742y(this.f87777A), enumC8009a, enumC8011cMo33026a)) {
            return interfaceC24630uMo33027b;
        }
        if (interfaceC8018j == null) {
            throw new Registry.NoResultEncoderAvailableException(interfaceC24630uMo33027b.get().getClass());
        }
        int i14 = a.f87811c[enumC8011cMo33026a.ordinal()];
        if (i14 == 1) {
            c24613d = new C24613d(this.f87777A, this.f87794l);
        } else {
            if (i14 != 2) {
                throw new IllegalArgumentException("Unknown strategy: " + enumC8011cMo33026a);
            }
            c24613d = new C24632w(this.f87786d.m72719b(), this.f87777A, this.f87794l, this.f87797o, this.f87798p, interfaceC8019k, cls, this.f87800r);
        }
        C24629t c24629tM72842d = C24629t.m72842d(interfaceC24630uMo33027b);
        this.f87791i.m72777d(c24613d, interfaceC8018j, c24629tM72842d);
        return c24629tM72842d;
    }

    /* renamed from: F */
    public void m72748F(boolean z14) {
        if (this.f87792j.m72782d(z14)) {
            m72749G();
        }
    }

    /* renamed from: G */
    public final void m72749G() {
        this.f87792j.m72783e();
        this.f87791i.m72774a();
        this.f87786d.m72718a();
        this.f87783G = false;
        this.f87793k = null;
        this.f87794l = null;
        this.f87800r = null;
        this.f87795m = null;
        this.f87796n = null;
        this.f87801s = null;
        this.f87803u = null;
        this.f87782F = null;
        this.f87808z = null;
        this.f87777A = null;
        this.f87779C = null;
        this.f87780D = null;
        this.f87781E = null;
        this.f87805w = 0L;
        this.f87784H = false;
        this.f87807y = null;
        this.f87787e.clear();
        this.f87790h.mo135052b(this);
    }

    /* renamed from: H */
    public final void m72750H(g gVar) {
        this.f87804v = gVar;
        this.f87801s.mo72772e(this);
    }

    /* renamed from: I */
    public final void m72751I() {
        this.f87808z = Thread.currentThread();
        this.f87805w = C82583g.m260862b();
        boolean zMo72713c = false;
        while (!this.f87784H && this.f87782F != null && !(zMo72713c = this.f87782F.mo72713c())) {
            this.f87803u = m72763t(this.f87803u);
            this.f87782F = m72762s();
            if (this.f87803u == h.SOURCE) {
                m72750H(g.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.f87803u == h.FINISHED || this.f87784H) && !zMo72713c) {
            m72744B();
        }
    }

    /* renamed from: J */
    public final <Data, ResourceType> InterfaceC24630u<R> m72752J(Data data, EnumC8009a enumC8009a, C24628s<Data, ResourceType, R> c24628s) throws GlideException {
        C8015g c8015gM72764u = m72764u(enumC8009a);
        InterfaceC8798e<Data> interfaceC8798eM35148l = this.f87793k.m35186i().m35148l(data);
        try {
            return c24628s.m72840a(interfaceC8798eM35148l, c8015gM72764u, this.f87797o, this.f87798p, new c(enumC8009a));
        } finally {
            interfaceC8798eM35148l.cleanup();
        }
    }

    /* renamed from: K */
    public final void m72753K() {
        int i14 = a.f87809a[this.f87804v.ordinal()];
        if (i14 == 1) {
            this.f87803u = m72763t(h.INITIALIZE);
            this.f87782F = m72762s();
            m72751I();
        } else if (i14 == 2) {
            m72751I();
        } else {
            if (i14 == 3) {
                m72761r();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.f87804v);
        }
    }

    /* renamed from: L */
    public final void m72754L() {
        Throwable th4;
        this.f87788f.mo268120c();
        if (!this.f87783G) {
            this.f87783G = true;
            return;
        }
        if (this.f87787e.isEmpty()) {
            th4 = null;
        } else {
            List<Throwable> list = this.f87787e;
            th4 = list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th4);
    }

    /* renamed from: M */
    public boolean m72755M() {
        h hVarM72763t = m72763t(h.INITIALIZE);
        return hVarM72763t == h.RESOURCE_CACHE || hVarM72763t == h.DATA_CACHE;
    }

    @Override // ee0.InterfaceC24615f.a
    /* renamed from: a */
    public void mo72715a(InterfaceC8013e interfaceC8013e, Exception exc, InterfaceC8797d<?> interfaceC8797d, EnumC8009a enumC8009a) {
        interfaceC8797d.cleanup();
        GlideException glideException = new GlideException("Fetching data failed", exc);
        glideException.m35303j(interfaceC8013e, enumC8009a, interfaceC8797d.mo35259a());
        this.f87787e.add(glideException);
        if (Thread.currentThread() != this.f87808z) {
            m72750H(g.SWITCH_TO_SOURCE_SERVICE);
        } else {
            m72751I();
        }
    }

    @Override // ee0.InterfaceC24615f.a
    /* renamed from: b */
    public void mo72716b(InterfaceC8013e interfaceC8013e, Object obj, InterfaceC8797d<?> interfaceC8797d, EnumC8009a enumC8009a, InterfaceC8013e interfaceC8013e2) {
        this.f87777A = interfaceC8013e;
        this.f87779C = obj;
        this.f87781E = interfaceC8797d;
        this.f87780D = enumC8009a;
        this.f87778B = interfaceC8013e2;
        this.f87785I = interfaceC8013e != this.f87786d.m72720c().get(0);
        if (Thread.currentThread() != this.f87808z) {
            m72750H(g.DECODE_DATA);
            return;
        }
        C85319b.m268112a("DecodeJob.decodeFromRetrievedData");
        try {
            m72761r();
        } finally {
            C85319b.m268116e();
        }
    }

    @Override // ye0.C85318a.f
    @NonNull
    /* renamed from: i */
    public AbstractC85320c mo72756i() {
        return this.f87788f;
    }

    @Override // ee0.InterfaceC24615f.a
    /* renamed from: k */
    public void mo72717k() {
        m72750H(g.SWITCH_TO_SOURCE_SERVICE);
    }

    /* renamed from: l */
    public void m72757l() {
        this.f87784H = true;
        InterfaceC24615f interfaceC24615f = this.f87782F;
        if (interfaceC24615f != null) {
            interfaceC24615f.cancel();
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull RunnableC24617h<?> runnableC24617h) {
        int iM72765v = m72765v() - runnableC24617h.m72765v();
        return iM72765v == 0 ? this.f87802t - runnableC24617h.f87802t : iM72765v;
    }

    /* renamed from: p */
    public final <Data> InterfaceC24630u<R> m72759p(InterfaceC8797d<?> interfaceC8797d, Data data, EnumC8009a enumC8009a) throws GlideException {
        if (data == null) {
            interfaceC8797d.cleanup();
            return null;
        }
        try {
            long jM260862b = C82583g.m260862b();
            InterfaceC24630u<R> interfaceC24630uM72760q = m72760q(data, enumC8009a);
            if (Log.isLoggable("DecodeJob", 2)) {
                m72767x("Decoded result " + interfaceC24630uM72760q, jM260862b);
            }
            return interfaceC24630uM72760q;
        } finally {
            interfaceC8797d.cleanup();
        }
    }

    /* renamed from: q */
    public final <Data> InterfaceC24630u<R> m72760q(Data data, EnumC8009a enumC8009a) throws GlideException {
        return m72752J(data, enumC8009a, this.f87786d.m72725h(data.getClass()));
    }

    /* renamed from: r */
    public final void m72761r() {
        InterfaceC24630u<R> interfaceC24630uM72759p;
        if (Log.isLoggable("DecodeJob", 2)) {
            m72768y("Retrieved data", this.f87805w, "data: " + this.f87779C + ", cache key: " + this.f87777A + ", fetcher: " + this.f87781E);
        }
        try {
            interfaceC24630uM72759p = m72759p(this.f87781E, this.f87779C, this.f87780D);
        } catch (GlideException e14) {
            e14.m35302i(this.f87778B, this.f87780D);
            this.f87787e.add(e14);
            interfaceC24630uM72759p = null;
        }
        if (interfaceC24630uM72759p != null) {
            m72743A(interfaceC24630uM72759p, this.f87780D, this.f87785I);
        } else {
            m72751I();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        C85319b.m268114c("DecodeJob#run(reason=%s, model=%s)", this.f87804v, this.f87807y);
        InterfaceC8797d<?> interfaceC8797d = this.f87781E;
        try {
            try {
                if (this.f87784H) {
                    m72744B();
                    if (interfaceC8797d != null) {
                        interfaceC8797d.cleanup();
                    }
                    C85319b.m268116e();
                    return;
                }
                m72753K();
                if (interfaceC8797d != null) {
                    interfaceC8797d.cleanup();
                }
                C85319b.m268116e();
            } catch (Throwable th4) {
                if (interfaceC8797d != null) {
                    interfaceC8797d.cleanup();
                }
                C85319b.m268116e();
                throw th4;
            }
        } catch (C24611b e14) {
            throw e14;
        } catch (Throwable th5) {
            if (Log.isLoggable("DecodeJob", 3)) {
                Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.f87784H + ", stage: " + this.f87803u, th5);
            }
            if (this.f87803u != h.ENCODE) {
                this.f87787e.add(th5);
                m72744B();
            }
            if (!this.f87784H) {
                throw th5;
            }
            throw th5;
        }
    }

    /* renamed from: s */
    public final InterfaceC24615f m72762s() {
        int i14 = a.f87810b[this.f87803u.ordinal()];
        if (i14 == 1) {
            return new C24631v(this.f87786d, this);
        }
        if (i14 == 2) {
            return new C24612c(this.f87786d, this);
        }
        if (i14 == 3) {
            return new C24634y(this.f87786d, this);
        }
        if (i14 == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.f87803u);
    }

    /* renamed from: t */
    public final h m72763t(h hVar) {
        int i14 = a.f87810b[hVar.ordinal()];
        if (i14 == 1) {
            return this.f87799q.mo72787a() ? h.DATA_CACHE : m72763t(h.DATA_CACHE);
        }
        if (i14 == 2) {
            return this.f87806x ? h.FINISHED : h.SOURCE;
        }
        if (i14 == 3 || i14 == 4) {
            return h.FINISHED;
        }
        if (i14 == 5) {
            return this.f87799q.mo72788b() ? h.RESOURCE_CACHE : m72763t(h.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + hVar);
    }

    @NonNull
    /* renamed from: u */
    public final C8015g m72764u(EnumC8009a enumC8009a) {
        C8015g c8015g = this.f87800r;
        boolean z14 = enumC8009a == EnumC8009a.RESOURCE_DISK_CACHE || this.f87786d.m72741x();
        C8014f<Boolean> c8014f = C43695l.f174940j;
        Boolean bool = (Boolean) c8015g.m33020c(c8014f);
        if (bool != null && (!bool.booleanValue() || z14)) {
            return c8015g;
        }
        C8015g c8015g2 = new C8015g();
        c8015g2.m33021d(this.f87800r);
        c8015g2.m33023f(c8014f, Boolean.valueOf(z14));
        return c8015g2;
    }

    /* renamed from: v */
    public final int m72765v() {
        return this.f87795m.ordinal();
    }

    /* renamed from: w */
    public RunnableC24617h<R> m72766w(C8782d c8782d, Object obj, C24623n c24623n, InterfaceC8013e interfaceC8013e, int i14, int i15, Class<?> cls, Class<R> cls2, EnumC8785g enumC8785g, AbstractC24619j abstractC24619j, Map<Class<?>, InterfaceC8019k<?>> map, boolean z14, boolean z15, boolean z16, C8015g c8015g, b<R> bVar, int i16) {
        this.f87786d.m72739v(c8782d, obj, interfaceC8013e, i14, i15, abstractC24619j, cls, cls2, enumC8785g, c8015g, map, z14, z15, this.f87789g);
        this.f87793k = c8782d;
        this.f87794l = interfaceC8013e;
        this.f87795m = enumC8785g;
        this.f87796n = c24623n;
        this.f87797o = i14;
        this.f87798p = i15;
        this.f87799q = abstractC24619j;
        this.f87806x = z16;
        this.f87800r = c8015g;
        this.f87801s = bVar;
        this.f87802t = i16;
        this.f87804v = g.INITIALIZE;
        this.f87807y = obj;
        return this;
    }

    /* renamed from: x */
    public final void m72767x(String str, long j14) {
        m72768y(str, j14, null);
    }

    /* renamed from: y */
    public final void m72768y(String str, long j14, String str2) {
        String str3;
        StringBuilder sb4 = new StringBuilder();
        sb4.append(str);
        sb4.append(" in ");
        sb4.append(C82583g.m260861a(j14));
        sb4.append(", load key: ");
        sb4.append(this.f87796n);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = "";
        }
        sb4.append(str3);
        sb4.append(", thread: ");
        sb4.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sb4.toString());
    }

    /* renamed from: z */
    public final void m72769z(InterfaceC24630u<R> interfaceC24630u, EnumC8009a enumC8009a, boolean z14) {
        m72754L();
        this.f87801s.mo72771d(interfaceC24630u, enumC8009a, z14);
    }
}
