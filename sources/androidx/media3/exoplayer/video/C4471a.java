package androidx.media3.exoplayer.video;

import android.content.Context;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import androidx.media3.common.C4165a;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4177a0;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.InterfaceC4182d;
import androidx.media3.common.util.InterfaceC4198l;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.video.C4471a;
import androidx.media3.exoplayer.video.C4474d;
import androidx.media3.exoplayer.video.VideoSink;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import mm3.C52617y;
import mm3.InterfaceC52616x;
import nm3.AbstractC55507l0;
import p200e5.C23996a0;
import p200e5.C24012i0;
import p200e5.C24013j;
import p200e5.C24022s;
import p200e5.InterfaceC24008g0;
import p200e5.InterfaceC24010h0;
import p200e5.InterfaceC24016m;
import p200e5.InterfaceC24018o;
import p200e5.InterfaceC24028y;
import p800z5.InterfaceC86850i;

/* compiled from: CompositingVideoSinkProvider.java */
/* renamed from: androidx.media3.exoplayer.video.a */
/* loaded from: classes.dex */
public final class C4471a implements InterfaceC4476f, InterfaceC24010h0.a, C4474d.a {

    /* renamed from: q */
    public static final Executor f24872q = new Executor() { // from class: z5.e
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            C4471a.m21427p(runnable);
        }
    };

    /* renamed from: a */
    public final Context f24873a;

    /* renamed from: b */
    public final InterfaceC24028y.a f24874b;

    /* renamed from: c */
    public InterfaceC4182d f24875c;

    /* renamed from: d */
    public C4473c f24876d;

    /* renamed from: e */
    public C4474d f24877e;

    /* renamed from: f */
    public C4165a f24878f;

    /* renamed from: g */
    public InterfaceC86850i f24879g;

    /* renamed from: h */
    public InterfaceC4198l f24880h;

    /* renamed from: i */
    public InterfaceC24028y f24881i;

    /* renamed from: j */
    public e f24882j;

    /* renamed from: k */
    public List<InterfaceC24018o> f24883k;

    /* renamed from: l */
    public Pair<Surface, C4177a0> f24884l;

    /* renamed from: m */
    public VideoSink.InterfaceC4470a f24885m;

    /* renamed from: n */
    public Executor f24886n;

    /* renamed from: o */
    public int f24887o;

    /* renamed from: p */
    public int f24888p;

    /* compiled from: CompositingVideoSinkProvider.java */
    /* renamed from: androidx.media3.exoplayer.video.a$b */
    public static final class b {

        /* renamed from: a */
        public final Context f24889a;

        /* renamed from: b */
        public InterfaceC24008g0.a f24890b;

        /* renamed from: c */
        public InterfaceC24028y.a f24891c;

        /* renamed from: d */
        public boolean f24892d;

        public b(Context context) {
            this.f24889a = context;
        }

        /* renamed from: c */
        public C4471a m21454c() {
            C4176a.m19076g(!this.f24892d);
            if (this.f24891c == null) {
                if (this.f24890b == null) {
                    this.f24890b = new c();
                }
                this.f24891c = new d(this.f24890b);
            }
            C4471a c4471a = new C4471a(this);
            this.f24892d = true;
            return c4471a;
        }
    }

    /* compiled from: CompositingVideoSinkProvider.java */
    /* renamed from: androidx.media3.exoplayer.video.a$c */
    public static final class c implements InterfaceC24008g0.a {

        /* renamed from: a */
        public static final InterfaceC52616x<InterfaceC24008g0.a> f24893a = C52617y.m165338a(new InterfaceC52616x() { // from class: z5.f
            @Override // mm3.InterfaceC52616x
            public final Object get() {
                return C4471a.c.m21455a();
            }
        });

        public c() {
        }

        /* renamed from: a */
        public static /* synthetic */ InterfaceC24008g0.a m21455a() throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
            try {
                Class<?> cls = Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
                return (InterfaceC24008g0.a) C4176a.m19074e(cls.getMethod("build", null).invoke(cls.getConstructor(null).newInstance(null), null));
            } catch (Exception e14) {
                throw new IllegalStateException(e14);
            }
        }
    }

    /* compiled from: CompositingVideoSinkProvider.java */
    /* renamed from: androidx.media3.exoplayer.video.a$d */
    public static final class d implements InterfaceC24028y.a {

        /* renamed from: a */
        public final InterfaceC24008g0.a f24894a;

        public d(InterfaceC24008g0.a aVar) {
            this.f24894a = aVar;
        }

        @Override // p200e5.InterfaceC24028y.a
        /* renamed from: a */
        public InterfaceC24028y mo21456a(Context context, C24013j c24013j, C24013j c24013j2, InterfaceC24016m interfaceC24016m, InterfaceC24010h0.a aVar, Executor executor, List<InterfaceC24018o> list, long j14) throws VideoFrameProcessingException {
            try {
                return ((InterfaceC24028y.a) Class.forName("androidx.media3.effect.PreviewingSingleInputVideoGraph$Factory").getConstructor(InterfaceC24008g0.a.class).newInstance(this.f24894a)).mo21456a(context, c24013j, c24013j2, interfaceC24016m, aVar, executor, list, j14);
            } catch (Exception e14) {
                throw VideoFrameProcessingException.m18863a(e14);
            }
        }
    }

    /* compiled from: CompositingVideoSinkProvider.java */
    /* renamed from: androidx.media3.exoplayer.video.a$e */
    public static final class e implements VideoSink {

        /* renamed from: a */
        public final Context f24895a;

        /* renamed from: b */
        public final C4471a f24896b;

        /* renamed from: c */
        public final int f24897c;

        /* renamed from: d */
        public final ArrayList<InterfaceC24018o> f24898d;

        /* renamed from: e */
        public InterfaceC24018o f24899e;

        /* renamed from: f */
        public C4165a f24900f;

        /* renamed from: g */
        public int f24901g;

        /* renamed from: h */
        public long f24902h;

        /* renamed from: i */
        public boolean f24903i;

        /* renamed from: j */
        public long f24904j;

        /* renamed from: k */
        public long f24905k;

        /* renamed from: l */
        public boolean f24906l;

        /* renamed from: m */
        public long f24907m;

        /* compiled from: CompositingVideoSinkProvider.java */
        /* renamed from: androidx.media3.exoplayer.video.a$e$a */
        public static final class a {

            /* renamed from: a */
            public static Constructor<?> f24908a;

            /* renamed from: b */
            public static Method f24909b;

            /* renamed from: c */
            public static Method f24910c;

            /* renamed from: a */
            public static InterfaceC24018o m21461a(float f14) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
                try {
                    m21462b();
                    Object objNewInstance = f24908a.newInstance(null);
                    f24909b.invoke(objNewInstance, Float.valueOf(f14));
                    return (InterfaceC24018o) C4176a.m19074e(f24910c.invoke(objNewInstance, null));
                } catch (Exception e14) {
                    throw new IllegalStateException(e14);
                }
            }

            /* renamed from: b */
            public static void m21462b() throws NoSuchMethodException, ClassNotFoundException {
                if (f24908a == null || f24909b == null || f24910c == null) {
                    Class<?> cls = Class.forName("androidx.media3.effect.ScaleAndRotateTransformation$Builder");
                    f24908a = cls.getConstructor(null);
                    f24909b = cls.getMethod("setRotationDegrees", Float.TYPE);
                    f24910c = cls.getMethod("build", null);
                }
            }
        }

        public e(Context context, C4471a c4471a, InterfaceC24028y interfaceC24028y) throws VideoFrameProcessingException {
            this.f24895a = context;
            this.f24896b = c4471a;
            this.f24897c = C4197k0.m19255g0(context);
            interfaceC24028y.m70643a(interfaceC24028y.m70645d());
            this.f24898d = new ArrayList<>();
            this.f24904j = -9223372036854775807L;
            this.f24905k = -9223372036854775807L;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* renamed from: a */
        public long mo21413a(long j14, boolean z14) {
            C4176a.m19076g(this.f24897c != -1);
            long j15 = this.f24907m;
            if (j15 != -9223372036854775807L) {
                if (!this.f24896b.m21448w(j15)) {
                    return -9223372036854775807L;
                }
                m21457i();
                this.f24907m = -9223372036854775807L;
            }
            throw null;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* renamed from: b */
        public boolean mo21414b() {
            long j14 = this.f24904j;
            return j14 != -9223372036854775807L && this.f24896b.m21448w(j14);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* renamed from: c */
        public Surface mo21415c() {
            throw null;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* renamed from: d */
        public void mo21416d(VideoSink.InterfaceC4470a interfaceC4470a, Executor executor) {
            this.f24896b.m21434A(interfaceC4470a, executor);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* renamed from: e */
        public void mo21417e(int i14, C4165a c4165a) {
            int i15;
            C4165a c4165a2;
            if (i14 != 1 && i14 != 2) {
                throw new UnsupportedOperationException("Unsupported input type " + i14);
            }
            if (i14 != 1 || C4197k0.f23020a >= 21 || (i15 = c4165a.f22784t) == -1 || i15 == 0) {
                this.f24899e = null;
            } else if (this.f24899e == null || (c4165a2 = this.f24900f) == null || c4165a2.f22784t != i15) {
                this.f24899e = a.m21461a(i15);
            }
            this.f24901g = i14;
            this.f24900f = c4165a;
            if (this.f24906l) {
                C4176a.m19076g(this.f24905k != -9223372036854775807L);
                this.f24907m = this.f24905k;
            } else {
                m21457i();
                this.f24906l = true;
                this.f24907m = -9223372036854775807L;
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* renamed from: f */
        public void mo21418f(long j14, long j15) throws VideoSink.VideoSinkException {
            try {
                this.f24896b.m21451z(j14, j15);
            } catch (ExoPlaybackException e14) {
                C4165a c4165aM18904H = this.f24900f;
                if (c4165aM18904H == null) {
                    c4165aM18904H = new C4165a.b().m18904H();
                }
                throw new VideoSink.VideoSinkException(e14, c4165aM18904H);
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void flush() {
            throw null;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* renamed from: g */
        public boolean mo21419g() {
            return C4197k0.m19203J0(this.f24895a);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* renamed from: h */
        public void mo21420h(float f14) {
            this.f24896b.m21435B(f14);
        }

        /* renamed from: i */
        public final void m21457i() {
            if (this.f24900f == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            InterfaceC24018o interfaceC24018o = this.f24899e;
            if (interfaceC24018o != null) {
                arrayList.add(interfaceC24018o);
            }
            arrayList.addAll(this.f24898d);
            C4165a c4165a = (C4165a) C4176a.m19074e(this.f24900f);
            new C24022s.b(C4471a.m21433v(c4165a.f22788x), c4165a.f22781q, c4165a.f22782r).m70686b(c4165a.f22785u).m70685a();
            throw null;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public boolean isReady() {
            return this.f24896b.m21449x();
        }

        /* renamed from: j */
        public void m21458j(List<InterfaceC24018o> list) {
            this.f24898d.clear();
            this.f24898d.addAll(list);
        }

        /* renamed from: k */
        public void m21459k(long j14) {
            this.f24903i = this.f24902h != j14;
            this.f24902h = j14;
        }

        /* renamed from: l */
        public void m21460l(List<InterfaceC24018o> list) {
            m21458j(list);
            m21457i();
        }
    }

    /* renamed from: v */
    public static C24013j m21433v(C24013j c24013j) {
        return (c24013j == null || !C24013j.m70650h(c24013j)) ? C24013j.f84506h : c24013j;
    }

    /* renamed from: A */
    public final void m21434A(VideoSink.InterfaceC4470a interfaceC4470a, Executor executor) {
        if (Objects.equals(interfaceC4470a, this.f24885m)) {
            C4176a.m19076g(Objects.equals(executor, this.f24886n));
        } else {
            this.f24885m = interfaceC4470a;
            this.f24886n = executor;
        }
    }

    /* renamed from: B */
    public final void m21435B(float f14) {
        ((C4474d) C4176a.m19078i(this.f24877e)).m21551h(f14);
    }

    @Override // androidx.media3.exoplayer.video.InterfaceC4476f
    /* renamed from: a */
    public void mo21436a(C4473c c4473c) {
        C4176a.m19076g(!isInitialized());
        this.f24876d = c4473c;
        this.f24877e = new C4474d(this, c4473c);
    }

    @Override // androidx.media3.exoplayer.video.InterfaceC4476f
    /* renamed from: b */
    public void mo21437b(InterfaceC86850i interfaceC86850i) {
        this.f24879g = interfaceC86850i;
    }

    @Override // androidx.media3.exoplayer.video.InterfaceC4476f
    /* renamed from: c */
    public C4473c mo21438c() {
        return this.f24876d;
    }

    @Override // androidx.media3.exoplayer.video.InterfaceC4476f
    /* renamed from: d */
    public void mo21439d(C4165a c4165a) throws VideoSink.VideoSinkException {
        boolean z14 = false;
        C4176a.m19076g(this.f24888p == 0);
        C4176a.m19078i(this.f24883k);
        if (this.f24877e != null && this.f24876d != null) {
            z14 = true;
        }
        C4176a.m19076g(z14);
        this.f24880h = this.f24875c.mo19089b((Looper) C4176a.m19078i(Looper.myLooper()), null);
        C24013j c24013jM21433v = m21433v(c4165a.f22788x);
        C24013j c24013jM70659a = c24013jM21433v.f84517c == 7 ? c24013jM21433v.m70654a().m70663e(6).m70659a() : c24013jM21433v;
        try {
            InterfaceC24028y.a aVar = this.f24874b;
            Context context = this.f24873a;
            InterfaceC24016m interfaceC24016m = InterfaceC24016m.f84528a;
            final InterfaceC4198l interfaceC4198l = this.f24880h;
            Objects.requireNonNull(interfaceC4198l);
            this.f24881i = aVar.mo21456a(context, c24013jM21433v, c24013jM70659a, interfaceC24016m, this, new Executor() { // from class: z5.d
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    interfaceC4198l.mo19103i(runnable);
                }
            }, AbstractC55507l0.m172888A(), 0L);
            Pair<Surface, C4177a0> pair = this.f24884l;
            if (pair != null) {
                Surface surface = (Surface) pair.first;
                C4177a0 c4177a0 = (C4177a0) pair.second;
                m21450y(surface, c4177a0.m19081b(), c4177a0.m19080a());
            }
            e eVar = new e(this.f24873a, this, this.f24881i);
            this.f24882j = eVar;
            eVar.m21460l((List) C4176a.m19074e(this.f24883k));
            this.f24888p = 1;
        } catch (VideoFrameProcessingException e14) {
            throw new VideoSink.VideoSinkException(e14, c4165a);
        }
    }

    @Override // androidx.media3.exoplayer.video.C4474d.a
    /* renamed from: e */
    public void mo21440e(long j14, long j15, long j16, boolean z14) {
        if (z14 && this.f24886n != f24872q) {
            final e eVar = (e) C4176a.m19078i(this.f24882j);
            final VideoSink.InterfaceC4470a interfaceC4470a = this.f24885m;
            this.f24886n.execute(new Runnable() { // from class: z5.a
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC4470a.mo21421a(eVar);
                }
            });
        }
        if (this.f24879g != null) {
            C4165a c4165aM18904H = this.f24878f;
            if (c4165aM18904H == null) {
                c4165aM18904H = new C4165a.b().m18904H();
            }
            this.f24879g.mo820e(j15 - j16, this.f24875c.nanoTime(), c4165aM18904H, null);
        }
        ((InterfaceC24028y) C4176a.m19078i(this.f24881i)).m70780c(j14);
    }

    @Override // androidx.media3.exoplayer.video.InterfaceC4476f
    /* renamed from: f */
    public void mo21441f(Surface surface, C4177a0 c4177a0) {
        Pair<Surface, C4177a0> pair = this.f24884l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((C4177a0) this.f24884l.second).equals(c4177a0)) {
            return;
        }
        this.f24884l = Pair.create(surface, c4177a0);
        m21450y(surface, c4177a0.m19081b(), c4177a0.m19080a());
    }

    @Override // androidx.media3.exoplayer.video.InterfaceC4476f
    /* renamed from: g */
    public void mo21442g(InterfaceC4182d interfaceC4182d) {
        C4176a.m19076g(!isInitialized());
        this.f24875c = interfaceC4182d;
    }

    @Override // androidx.media3.exoplayer.video.InterfaceC4476f
    /* renamed from: h */
    public VideoSink mo21443h() {
        return (VideoSink) C4176a.m19078i(this.f24882j);
    }

    @Override // androidx.media3.exoplayer.video.C4474d.a
    /* renamed from: i */
    public void mo21444i() {
        final VideoSink.InterfaceC4470a interfaceC4470a = this.f24885m;
        this.f24886n.execute(new Runnable() { // from class: z5.c
            @Override // java.lang.Runnable
            public final void run() {
                interfaceC4470a.mo21423c((VideoSink) C4176a.m19078i(this.f358536d.f24882j));
            }
        });
        ((InterfaceC24028y) C4176a.m19078i(this.f24881i)).m70780c(-2L);
    }

    @Override // androidx.media3.exoplayer.video.InterfaceC4476f
    public boolean isInitialized() {
        return this.f24888p == 1;
    }

    @Override // androidx.media3.exoplayer.video.InterfaceC4476f
    /* renamed from: j */
    public void mo21445j(List<InterfaceC24018o> list) {
        this.f24883k = list;
        if (isInitialized()) {
            ((e) C4176a.m19078i(this.f24882j)).m21460l(list);
        }
    }

    @Override // androidx.media3.exoplayer.video.InterfaceC4476f
    /* renamed from: k */
    public void mo21446k() {
        C4177a0 c4177a0 = C4177a0.f22967c;
        m21450y(null, c4177a0.m19081b(), c4177a0.m19080a());
        this.f24884l = null;
    }

    @Override // androidx.media3.exoplayer.video.InterfaceC4476f
    /* renamed from: l */
    public void mo21447l(long j14) {
        ((e) C4176a.m19078i(this.f24882j)).m21459k(j14);
    }

    @Override // androidx.media3.exoplayer.video.C4474d.a
    public void onVideoSizeChanged(final C24012i0 c24012i0) {
        this.f24878f = new C4165a.b().m18938p0(c24012i0.f84502a).m18917U(c24012i0.f84503b).m18931i0("video/raw").m18904H();
        final e eVar = (e) C4176a.m19078i(this.f24882j);
        final VideoSink.InterfaceC4470a interfaceC4470a = this.f24885m;
        this.f24886n.execute(new Runnable() { // from class: z5.b
            @Override // java.lang.Runnable
            public final void run() {
                interfaceC4470a.mo21422b(eVar, c24012i0);
            }
        });
    }

    @Override // androidx.media3.exoplayer.video.InterfaceC4476f
    public void release() {
        if (this.f24888p == 2) {
            return;
        }
        InterfaceC4198l interfaceC4198l = this.f24880h;
        if (interfaceC4198l != null) {
            interfaceC4198l.mo19098d(null);
        }
        InterfaceC24028y interfaceC24028y = this.f24881i;
        if (interfaceC24028y != null) {
            interfaceC24028y.release();
        }
        this.f24884l = null;
        this.f24888p = 2;
    }

    /* renamed from: w */
    public final boolean m21448w(long j14) {
        return this.f24887o == 0 && ((C4474d) C4176a.m19078i(this.f24877e)).m21545b(j14);
    }

    /* renamed from: x */
    public final boolean m21449x() {
        return this.f24887o == 0 && ((C4474d) C4176a.m19078i(this.f24877e)).m21546c();
    }

    /* renamed from: y */
    public final void m21450y(Surface surface, int i14, int i15) {
        if (this.f24881i != null) {
            this.f24881i.m70644b(surface != null ? new C23996a0(surface, i14, i15) : null);
            ((C4473c) C4176a.m19074e(this.f24876d)).m21533q(surface);
        }
    }

    /* renamed from: z */
    public void m21451z(long j14, long j15) throws ExoPlaybackException {
        if (this.f24887o == 0) {
            ((C4474d) C4176a.m19078i(this.f24877e)).m21549f(j14, j15);
        }
    }

    public C4471a(b bVar) {
        this.f24873a = bVar.f24889a;
        this.f24874b = (InterfaceC24028y.a) C4176a.m19078i(bVar.f24891c);
        this.f24875c = InterfaceC4182d.f22979a;
        this.f24885m = VideoSink.InterfaceC4470a.f24871a;
        this.f24886n = f24872q;
        this.f24888p = 0;
    }

    /* renamed from: p */
    public static /* synthetic */ void m21427p(Runnable runnable) {
    }
}
