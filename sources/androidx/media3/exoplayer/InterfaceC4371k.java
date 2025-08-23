package androidx.media3.exoplayer;

import android.content.Context;
import android.os.Looper;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.InterfaceC4182d;
import androidx.media3.exoplayer.C4344g;
import androidx.media3.exoplayer.C4347g2;
import androidx.media3.exoplayer.InterfaceC4371k;
import androidx.media3.exoplayer.source.C4426d;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import com.expedia.android.maps.api.configuration.DefaultTileServerConfiguration;
import java.util.List;
import mm3.InterfaceC52600h;
import mm3.InterfaceC52616x;
import p037b6.C6081l;
import p200e5.C24001d;
import p200e5.InterfaceC24027x;
import p425m5.C46256p1;
import p425m5.InterfaceC46179a;
import p425m5.InterfaceC46184b;
import p728x5.AbstractC81580d0;
import p728x5.C81592o;
import p765y5.C84848i;
import p765y5.InterfaceC84843d;

/* compiled from: ExoPlayer.java */
/* renamed from: androidx.media3.exoplayer.k */
/* loaded from: classes.dex */
public interface InterfaceC4371k extends InterfaceC24027x {

    /* compiled from: ExoPlayer.java */
    /* renamed from: androidx.media3.exoplayer.k$b */
    public static final class b {

        /* renamed from: A */
        public boolean f24142A;

        /* renamed from: B */
        public boolean f24143B;

        /* renamed from: C */
        public Looper f24144C;

        /* renamed from: D */
        public boolean f24145D;

        /* renamed from: E */
        public boolean f24146E;

        /* renamed from: a */
        public final Context f24147a;

        /* renamed from: b */
        public InterfaceC4182d f24148b;

        /* renamed from: c */
        public long f24149c;

        /* renamed from: d */
        public InterfaceC52616x<InterfaceC4378l2> f24150d;

        /* renamed from: e */
        public InterfaceC52616x<InterfaceC4434l.a> f24151e;

        /* renamed from: f */
        public InterfaceC52616x<AbstractC81580d0> f24152f;

        /* renamed from: g */
        public InterfaceC52616x<InterfaceC4369j1> f24153g;

        /* renamed from: h */
        public InterfaceC52616x<InterfaceC84843d> f24154h;

        /* renamed from: i */
        public InterfaceC52600h<InterfaceC4182d, InterfaceC46179a> f24155i;

        /* renamed from: j */
        public Looper f24156j;

        /* renamed from: k */
        public PriorityTaskManager f24157k;

        /* renamed from: l */
        public C24001d f24158l;

        /* renamed from: m */
        public boolean f24159m;

        /* renamed from: n */
        public int f24160n;

        /* renamed from: o */
        public boolean f24161o;

        /* renamed from: p */
        public boolean f24162p;

        /* renamed from: q */
        public boolean f24163q;

        /* renamed from: r */
        public int f24164r;

        /* renamed from: s */
        public int f24165s;

        /* renamed from: t */
        public boolean f24166t;

        /* renamed from: u */
        public C4382m2 f24167u;

        /* renamed from: v */
        public long f24168v;

        /* renamed from: w */
        public long f24169w;

        /* renamed from: x */
        public InterfaceC4365i1 f24170x;

        /* renamed from: y */
        public long f24171y;

        /* renamed from: z */
        public long f24172z;

        public b(final Context context) {
            this(context, new InterfaceC52616x() { // from class: androidx.media3.exoplayer.l
                @Override // mm3.InterfaceC52616x
                public final Object get() {
                    return InterfaceC4371k.b.m20583b(context);
                }
            }, new InterfaceC52616x() { // from class: androidx.media3.exoplayer.m
                @Override // mm3.InterfaceC52616x
                public final Object get() {
                    return InterfaceC4371k.b.m20584c(context);
                }
            });
        }

        /* renamed from: b */
        public static /* synthetic */ InterfaceC4378l2 m20583b(Context context) {
            return new C4367j(context);
        }

        /* renamed from: c */
        public static /* synthetic */ InterfaceC4434l.a m20584c(Context context) {
            return new C4426d(context, new C6081l());
        }

        /* renamed from: f */
        public static /* synthetic */ AbstractC81580d0 m20587f(Context context) {
            return new C81592o(context);
        }

        /* renamed from: g */
        public InterfaceC4371k m20588g() {
            C4176a.m19076g(!this.f24145D);
            this.f24145D = true;
            return new C4417s0(this, null);
        }

        /* renamed from: h */
        public b m20589h(final InterfaceC4369j1 interfaceC4369j1) {
            C4176a.m19076g(!this.f24145D);
            C4176a.m19074e(interfaceC4369j1);
            this.f24153g = new InterfaceC52616x() { // from class: androidx.media3.exoplayer.s
                @Override // mm3.InterfaceC52616x
                public final Object get() {
                    return InterfaceC4371k.b.m20585d(interfaceC4369j1);
                }
            };
            return this;
        }

        /* renamed from: i */
        public b m20590i(final InterfaceC4378l2 interfaceC4378l2) {
            C4176a.m19076g(!this.f24145D);
            C4176a.m19074e(interfaceC4378l2);
            this.f24150d = new InterfaceC52616x() { // from class: androidx.media3.exoplayer.t
                @Override // mm3.InterfaceC52616x
                public final Object get() {
                    return InterfaceC4371k.b.m20582a(interfaceC4378l2);
                }
            };
            return this;
        }

        /* renamed from: j */
        public b m20591j(int i14) {
            C4176a.m19076g(!this.f24145D);
            this.f24164r = i14;
            return this;
        }

        public b(final Context context, InterfaceC52616x<InterfaceC4378l2> interfaceC52616x, InterfaceC52616x<InterfaceC4434l.a> interfaceC52616x2) {
            this(context, interfaceC52616x, interfaceC52616x2, new InterfaceC52616x() { // from class: androidx.media3.exoplayer.n
                @Override // mm3.InterfaceC52616x
                public final Object get() {
                    return InterfaceC4371k.b.m20587f(context);
                }
            }, new InterfaceC52616x() { // from class: androidx.media3.exoplayer.o
                @Override // mm3.InterfaceC52616x
                public final Object get() {
                    return new C4348h();
                }
            }, new InterfaceC52616x() { // from class: androidx.media3.exoplayer.p
                @Override // mm3.InterfaceC52616x
                public final Object get() {
                    return C84848i.m267035n(context);
                }
            }, new InterfaceC52600h() { // from class: androidx.media3.exoplayer.q
                @Override // mm3.InterfaceC52600h
                public final Object apply(Object obj) {
                    return new C46256p1((InterfaceC4182d) obj);
                }
            });
        }

        public b(Context context, InterfaceC52616x<InterfaceC4378l2> interfaceC52616x, InterfaceC52616x<InterfaceC4434l.a> interfaceC52616x2, InterfaceC52616x<AbstractC81580d0> interfaceC52616x3, InterfaceC52616x<InterfaceC4369j1> interfaceC52616x4, InterfaceC52616x<InterfaceC84843d> interfaceC52616x5, InterfaceC52600h<InterfaceC4182d, InterfaceC46179a> interfaceC52600h) {
            this.f24147a = (Context) C4176a.m19074e(context);
            this.f24150d = interfaceC52616x;
            this.f24151e = interfaceC52616x2;
            this.f24152f = interfaceC52616x3;
            this.f24153g = interfaceC52616x4;
            this.f24154h = interfaceC52616x5;
            this.f24155i = interfaceC52600h;
            this.f24156j = C4197k0.m19226V();
            this.f24158l = C24001d.f84350g;
            this.f24160n = 0;
            this.f24164r = 1;
            this.f24165s = 0;
            this.f24166t = true;
            this.f24167u = C4382m2.f24205g;
            this.f24168v = 5000L;
            this.f24169w = 15000L;
            this.f24170x = new C4344g.b().m20216a();
            this.f24148b = InterfaceC4182d.f22979a;
            this.f24171y = 500L;
            this.f24172z = DefaultTileServerConfiguration.timeout;
            this.f24143B = true;
        }

        /* renamed from: a */
        public static /* synthetic */ InterfaceC4378l2 m20582a(InterfaceC4378l2 interfaceC4378l2) {
            return interfaceC4378l2;
        }

        /* renamed from: d */
        public static /* synthetic */ InterfaceC4369j1 m20585d(InterfaceC4369j1 interfaceC4369j1) {
            return interfaceC4369j1;
        }
    }

    /* renamed from: N */
    void mo20575N(List<InterfaceC4434l> list);

    /* renamed from: P */
    C4347g2 mo20576P(C4347g2.b bVar);

    @Override // p200e5.InterfaceC24027x
    /* renamed from: a */
    ExoPlaybackException mo20577a();

    /* renamed from: e0 */
    void mo20578e0(InterfaceC46184b interfaceC46184b);

    /* renamed from: k */
    void mo20579k(InterfaceC4434l interfaceC4434l, boolean z14);

    /* compiled from: ExoPlayer.java */
    /* renamed from: androidx.media3.exoplayer.k$a */
    public interface a {
        /* renamed from: j */
        default void m20580j(boolean z14) {
        }

        /* renamed from: k */
        default void mo20581k(boolean z14) {
        }
    }
}
