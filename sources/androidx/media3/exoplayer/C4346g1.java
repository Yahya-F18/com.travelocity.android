package androidx.media3.exoplayer;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import androidx.media3.common.C4165a;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.InterfaceC4182d;
import androidx.media3.common.util.InterfaceC4198l;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.exoplayer.C4339e2;
import androidx.media3.exoplayer.C4347g2;
import androidx.media3.exoplayer.C4363i;
import androidx.media3.exoplayer.C4381m1;
import androidx.media3.exoplayer.InterfaceC4366i2;
import androidx.media3.exoplayer.InterfaceC4370j2;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import androidx.media3.exoplayer.source.InterfaceC4433k;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.location.GeofenceStatusCodes;
import com.google.android.gms.maps.model.PinConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import mm3.InterfaceC52616x;
import nm3.AbstractC55507l0;
import nm3.C55538v1;
import p200e5.AbstractC23998b0;
import p200e5.C24023t;
import p200e5.C24026w;
import p425m5.C46288v3;
import p425m5.InterfaceC46179a;
import p596s5.C67916c;
import p632u5.C74788i0;
import p632u5.InterfaceC74776c0;
import p632u5.InterfaceC74778d0;
import p693w5.C78880i;
import p728x5.AbstractC81580d0;
import p728x5.C81582e0;
import p728x5.InterfaceC81602y;
import p765y5.InterfaceC84843d;

/* compiled from: ExoPlayerImplInternal.java */
/* renamed from: androidx.media3.exoplayer.g1 */
/* loaded from: classes.dex */
public final class C4346g1 implements Handler.Callback, InterfaceC4433k.a, AbstractC81580d0.a, C4339e2.d, C4363i.a, C4347g2.a {

    /* renamed from: A */
    public C4343f2 f23818A;

    /* renamed from: B */
    public e f23819B;

    /* renamed from: C */
    public boolean f23820C;

    /* renamed from: D */
    public boolean f23821D;

    /* renamed from: E */
    public boolean f23822E;

    /* renamed from: F */
    public boolean f23823F;

    /* renamed from: H */
    public boolean f23825H;

    /* renamed from: I */
    public int f23826I;

    /* renamed from: J */
    public boolean f23827J;

    /* renamed from: K */
    public boolean f23828K;

    /* renamed from: L */
    public boolean f23829L;

    /* renamed from: M */
    public boolean f23830M;

    /* renamed from: N */
    public int f23831N;

    /* renamed from: O */
    public h f23832O;

    /* renamed from: P */
    public long f23833P;

    /* renamed from: Q */
    public int f23834Q;

    /* renamed from: R */
    public boolean f23835R;

    /* renamed from: S */
    public ExoPlaybackException f23836S;

    /* renamed from: T */
    public long f23837T;

    /* renamed from: d */
    public final InterfaceC4366i2[] f23839d;

    /* renamed from: e */
    public final Set<InterfaceC4366i2> f23840e;

    /* renamed from: f */
    public final InterfaceC4370j2[] f23841f;

    /* renamed from: g */
    public final AbstractC81580d0 f23842g;

    /* renamed from: h */
    public final C81582e0 f23843h;

    /* renamed from: i */
    public final InterfaceC4369j1 f23844i;

    /* renamed from: j */
    public final InterfaceC84843d f23845j;

    /* renamed from: k */
    public final InterfaceC4198l f23846k;

    /* renamed from: l */
    public final HandlerThread f23847l;

    /* renamed from: m */
    public final Looper f23848m;

    /* renamed from: n */
    public final AbstractC23998b0.c f23849n;

    /* renamed from: o */
    public final AbstractC23998b0.b f23850o;

    /* renamed from: p */
    public final long f23851p;

    /* renamed from: q */
    public final boolean f23852q;

    /* renamed from: r */
    public final C4363i f23853r;

    /* renamed from: s */
    public final ArrayList<d> f23854s;

    /* renamed from: t */
    public final InterfaceC4182d f23855t;

    /* renamed from: u */
    public final f f23856u;

    /* renamed from: v */
    public final C4408p1 f23857v;

    /* renamed from: w */
    public final C4339e2 f23858w;

    /* renamed from: x */
    public final InterfaceC4365i1 f23859x;

    /* renamed from: y */
    public final long f23860y;

    /* renamed from: z */
    public C4382m2 f23861z;

    /* renamed from: U */
    public long f23838U = -9223372036854775807L;

    /* renamed from: G */
    public long f23824G = -9223372036854775807L;

    /* compiled from: ExoPlayerImplInternal.java */
    /* renamed from: androidx.media3.exoplayer.g1$a */
    public class a implements InterfaceC4366i2.a {
        public a() {
        }

        @Override // androidx.media3.exoplayer.InterfaceC4366i2.a
        /* renamed from: a */
        public void mo20342a() {
            C4346g1.this.f23829L = true;
        }

        @Override // androidx.media3.exoplayer.InterfaceC4366i2.a
        /* renamed from: b */
        public void mo20343b() {
            C4346g1.this.f23846k.mo19104j(2);
        }
    }

    /* compiled from: ExoPlayerImplInternal.java */
    /* renamed from: androidx.media3.exoplayer.g1$b */
    public static final class b {

        /* renamed from: a */
        public final List<C4339e2.c> f23863a;

        /* renamed from: b */
        public final InterfaceC74778d0 f23864b;

        /* renamed from: c */
        public final int f23865c;

        /* renamed from: d */
        public final long f23866d;

        public /* synthetic */ b(List list, InterfaceC74778d0 interfaceC74778d0, int i14, long j14, a aVar) {
            this(list, interfaceC74778d0, i14, j14);
        }

        public b(List<C4339e2.c> list, InterfaceC74778d0 interfaceC74778d0, int i14, long j14) {
            this.f23863a = list;
            this.f23864b = interfaceC74778d0;
            this.f23865c = i14;
            this.f23866d = j14;
        }
    }

    /* compiled from: ExoPlayerImplInternal.java */
    /* renamed from: androidx.media3.exoplayer.g1$c */
    public static class c {

        /* renamed from: a */
        public final int f23867a;

        /* renamed from: b */
        public final int f23868b;

        /* renamed from: c */
        public final int f23869c;

        /* renamed from: d */
        public final InterfaceC74778d0 f23870d;
    }

    /* compiled from: ExoPlayerImplInternal.java */
    /* renamed from: androidx.media3.exoplayer.g1$d */
    public static final class d implements Comparable<d> {

        /* renamed from: d */
        public final C4347g2 f23871d;

        /* renamed from: e */
        public int f23872e;

        /* renamed from: f */
        public long f23873f;

        /* renamed from: g */
        public Object f23874g;

        public d(C4347g2 c4347g2) {
            this.f23871d = c4347g2;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            Object obj = this.f23874g;
            if ((obj == null) != (dVar.f23874g == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i14 = this.f23872e - dVar.f23872e;
            return i14 != 0 ? i14 : C4197k0.m19275n(this.f23873f, dVar.f23873f);
        }

        /* renamed from: b */
        public void m20349b(int i14, long j14, Object obj) {
            this.f23872e = i14;
            this.f23873f = j14;
            this.f23874g = obj;
        }
    }

    /* compiled from: ExoPlayerImplInternal.java */
    /* renamed from: androidx.media3.exoplayer.g1$e */
    public static final class e {

        /* renamed from: a */
        public boolean f23875a;

        /* renamed from: b */
        public C4343f2 f23876b;

        /* renamed from: c */
        public int f23877c;

        /* renamed from: d */
        public boolean f23878d;

        /* renamed from: e */
        public int f23879e;

        /* renamed from: f */
        public boolean f23880f;

        /* renamed from: g */
        public int f23881g;

        public e(C4343f2 c4343f2) {
            this.f23876b = c4343f2;
        }

        /* renamed from: b */
        public void m20351b(int i14) {
            this.f23875a |= i14 > 0;
            this.f23877c += i14;
        }

        /* renamed from: c */
        public void m20352c(int i14) {
            this.f23875a = true;
            this.f23880f = true;
            this.f23881g = i14;
        }

        /* renamed from: d */
        public void m20353d(C4343f2 c4343f2) {
            this.f23875a |= this.f23876b != c4343f2;
            this.f23876b = c4343f2;
        }

        /* renamed from: e */
        public void m20354e(int i14) {
            if (this.f23878d && this.f23879e != 5) {
                C4176a.m19070a(i14 == 5);
                return;
            }
            this.f23875a = true;
            this.f23878d = true;
            this.f23879e = i14;
        }
    }

    /* compiled from: ExoPlayerImplInternal.java */
    /* renamed from: androidx.media3.exoplayer.g1$f */
    public interface f {
        /* renamed from: a */
        void mo20355a(e eVar);
    }

    /* compiled from: ExoPlayerImplInternal.java */
    /* renamed from: androidx.media3.exoplayer.g1$g */
    public static final class g {

        /* renamed from: a */
        public final InterfaceC4434l.b f23882a;

        /* renamed from: b */
        public final long f23883b;

        /* renamed from: c */
        public final long f23884c;

        /* renamed from: d */
        public final boolean f23885d;

        /* renamed from: e */
        public final boolean f23886e;

        /* renamed from: f */
        public final boolean f23887f;

        public g(InterfaceC4434l.b bVar, long j14, long j15, boolean z14, boolean z15, boolean z16) {
            this.f23882a = bVar;
            this.f23883b = j14;
            this.f23884c = j15;
            this.f23885d = z14;
            this.f23886e = z15;
            this.f23887f = z16;
        }
    }

    /* compiled from: ExoPlayerImplInternal.java */
    /* renamed from: androidx.media3.exoplayer.g1$h */
    public static final class h {

        /* renamed from: a */
        public final AbstractC23998b0 f23888a;

        /* renamed from: b */
        public final int f23889b;

        /* renamed from: c */
        public final long f23890c;

        public h(AbstractC23998b0 abstractC23998b0, int i14, long j14) {
            this.f23888a = abstractC23998b0;
            this.f23889b = i14;
            this.f23890c = j14;
        }
    }

    public C4346g1(InterfaceC4366i2[] interfaceC4366i2Arr, AbstractC81580d0 abstractC81580d0, C81582e0 c81582e0, InterfaceC4369j1 interfaceC4369j1, InterfaceC84843d interfaceC84843d, int i14, boolean z14, InterfaceC46179a interfaceC46179a, C4382m2 c4382m2, InterfaceC4365i1 interfaceC4365i1, long j14, boolean z15, Looper looper, InterfaceC4182d interfaceC4182d, f fVar, C46288v3 c46288v3, Looper looper2) {
        this.f23856u = fVar;
        this.f23839d = interfaceC4366i2Arr;
        this.f23842g = abstractC81580d0;
        this.f23843h = c81582e0;
        this.f23844i = interfaceC4369j1;
        this.f23845j = interfaceC84843d;
        this.f23826I = i14;
        this.f23827J = z14;
        this.f23861z = c4382m2;
        this.f23859x = interfaceC4365i1;
        this.f23860y = j14;
        this.f23837T = j14;
        this.f23821D = z15;
        this.f23855t = interfaceC4182d;
        this.f23851p = interfaceC4369j1.mo20380g();
        this.f23852q = interfaceC4369j1.mo20377c();
        C4343f2 c4343f2M20192k = C4343f2.m20192k(c81582e0);
        this.f23818A = c4343f2M20192k;
        this.f23819B = new e(c4343f2M20192k);
        this.f23841f = new InterfaceC4370j2[interfaceC4366i2Arr.length];
        InterfaceC4370j2.a aVarMo258313d = abstractC81580d0.mo258313d();
        for (int i15 = 0; i15 < interfaceC4366i2Arr.length; i15++) {
            interfaceC4366i2Arr[i15].mo19944G(i15, c46288v3, interfaceC4182d);
            this.f23841f[i15] = interfaceC4366i2Arr[i15].mo19946J();
            if (aVarMo258313d != null) {
                this.f23841f[i15].mo19947K(aVarMo258313d);
            }
        }
        this.f23853r = new C4363i(this, interfaceC4182d);
        this.f23854s = new ArrayList<>();
        this.f23840e = C55538v1.m173091h();
        this.f23849n = new AbstractC23998b0.c();
        this.f23850o = new AbstractC23998b0.b();
        abstractC81580d0.m258314e(this, interfaceC84843d);
        this.f23835R = true;
        InterfaceC4198l interfaceC4198lMo19089b = interfaceC4182d.mo19089b(looper, null);
        this.f23857v = new C4408p1(interfaceC46179a, interfaceC4198lMo19089b, new C4381m1.a() { // from class: androidx.media3.exoplayer.f1
            @Override // androidx.media3.exoplayer.C4381m1.a
            /* renamed from: a */
            public final C4381m1 mo20191a(C4399n1 c4399n1, long j15) {
                return this.f23769a.m20316q(c4399n1, j15);
            }
        });
        this.f23858w = new C4339e2(this, interfaceC46179a, interfaceC4198lMo19089b, c46288v3);
        if (looper2 != null) {
            this.f23847l = null;
            this.f23848m = looper2;
        } else {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
            this.f23847l = handlerThread;
            handlerThread.start();
            this.f23848m = handlerThread.getLooper();
        }
        this.f23846k = interfaceC4182d.mo19089b(this.f23848m, this);
    }

    /* renamed from: B */
    public static C4165a[] m20217B(InterfaceC81602y interfaceC81602y) {
        int length = interfaceC81602y != null ? interfaceC81602y.length() : 0;
        C4165a[] c4165aArr = new C4165a[length];
        for (int i14 = 0; i14 < length; i14++) {
            c4165aArr[i14] = interfaceC81602y.mo21200o(i14);
        }
        return c4165aArr;
    }

    /* renamed from: B0 */
    public static g m20218B0(AbstractC23998b0 abstractC23998b0, C4343f2 c4343f2, h hVar, C4408p1 c4408p1, int i14, boolean z14, AbstractC23998b0.c cVar, AbstractC23998b0.b bVar) {
        long j14;
        long jLongValue;
        int iMo19570a;
        boolean z15;
        boolean z16;
        boolean z17;
        int iMo19570a2;
        boolean z18;
        AbstractC23998b0 abstractC23998b02;
        AbstractC23998b0.b bVar2;
        long j15;
        int i15;
        boolean z19;
        boolean z24;
        boolean z25;
        if (abstractC23998b0.m70501q()) {
            return new g(C4343f2.m20193l(), 0L, -9223372036854775807L, false, true, false);
        }
        InterfaceC4434l.b bVar3 = c4343f2.f23772b;
        Object obj = bVar3.f24597a;
        boolean zM20223W = m20223W(c4343f2, bVar);
        long j16 = (c4343f2.f23772b.m21155b() || zM20223W) ? c4343f2.f23773c : c4343f2.f23788r;
        boolean z26 = false;
        if (hVar != null) {
            Pair<Object, Long> pairM20219C0 = m20219C0(abstractC23998b0, hVar, true, i14, z14, cVar, bVar);
            if (pairM20219C0 == null) {
                iMo19570a = abstractC23998b0.mo19570a(z14);
                jLongValue = j16;
                j14 = -9223372036854775807L;
                z19 = false;
                z24 = false;
                z25 = true;
            } else {
                if (hVar.f23890c == -9223372036854775807L) {
                    iMo19570a = abstractC23998b0.mo19575h(pairM20219C0.first, bVar).f84271c;
                    jLongValue = j16;
                    z19 = false;
                } else {
                    obj = pairM20219C0.first;
                    jLongValue = ((Long) pairM20219C0.second).longValue();
                    iMo19570a = -1;
                    z19 = true;
                }
                j14 = -9223372036854775807L;
                z24 = c4343f2.f23775e == 4;
                z25 = false;
            }
            z17 = z19;
            z15 = z24;
            z16 = z25;
        } else {
            j14 = -9223372036854775807L;
            if (c4343f2.f23771a.m70501q()) {
                iMo19570a = abstractC23998b0.mo19570a(z14);
            } else if (abstractC23998b0.mo19571b(obj) == -1) {
                Object objM20220D0 = m20220D0(cVar, bVar, i14, z14, obj, c4343f2.f23771a, abstractC23998b0);
                if (objM20220D0 == null) {
                    iMo19570a2 = abstractC23998b0.mo19570a(z14);
                    z18 = true;
                } else {
                    iMo19570a2 = abstractC23998b0.mo19575h(objM20220D0, bVar).f84271c;
                    z18 = false;
                }
                iMo19570a = iMo19570a2;
                obj = obj;
                jLongValue = j16;
                z16 = z18;
                z15 = false;
                z17 = false;
            } else if (j16 == -9223372036854775807L) {
                iMo19570a = abstractC23998b0.mo19575h(obj, bVar).f84271c;
                obj = obj;
            } else if (zM20223W) {
                c4343f2.f23771a.mo19575h(bVar3.f24597a, bVar);
                if (c4343f2.f23771a.m70500n(bVar.f84271c, cVar).f84307o == c4343f2.f23771a.mo19571b(bVar3.f24597a)) {
                    Pair<Object, Long> pairM70498j = abstractC23998b0.m70498j(cVar, bVar, abstractC23998b0.mo19575h(obj, bVar).f84271c, bVar.m70516n() + j16);
                    obj = pairM70498j.first;
                    jLongValue = ((Long) pairM70498j.second).longValue();
                } else {
                    obj = obj;
                    jLongValue = j16;
                }
                iMo19570a = -1;
                z15 = false;
                z16 = false;
                z17 = true;
            } else {
                obj = obj;
                jLongValue = j16;
                iMo19570a = -1;
                z15 = false;
                z16 = false;
                z17 = false;
            }
            jLongValue = j16;
            z15 = false;
            z16 = false;
            z17 = false;
        }
        if (iMo19570a != -1) {
            abstractC23998b02 = abstractC23998b0;
            Pair<Object, Long> pairM70498j2 = abstractC23998b02.m70498j(cVar, bVar, iMo19570a, -9223372036854775807L);
            bVar2 = bVar;
            obj = pairM70498j2.first;
            jLongValue = ((Long) pairM70498j2.second).longValue();
            j15 = j14;
        } else {
            abstractC23998b02 = abstractC23998b0;
            bVar2 = bVar;
            j15 = jLongValue;
        }
        InterfaceC4434l.b bVarM20830E = c4408p1.m20830E(abstractC23998b02, obj, jLongValue);
        int i16 = bVarM20830E.f24601e;
        boolean z27 = i16 == -1 || ((i15 = bVar3.f24601e) != -1 && i16 >= i15);
        if (bVar3.f24597a.equals(obj) && !bVar3.m21155b() && !bVarM20830E.m21155b() && z27) {
            z26 = true;
        }
        InterfaceC4434l.b bVar4 = bVarM20830E;
        boolean zM20221S = m20221S(zM20223W, bVar3, j16, bVar4, abstractC23998b02.mo19575h(obj, bVar2), j15);
        if (z26 || zM20221S) {
            bVar4 = bVar3;
        }
        if (bVar4.m21155b()) {
            if (bVar4.equals(bVar3)) {
                jLongValue = c4343f2.f23788r;
            } else {
                abstractC23998b02.mo19575h(bVar4.f24597a, bVar2);
                jLongValue = bVar4.f24599c == bVar2.m70513k(bVar4.f24598b) ? bVar2.m70509g() : 0L;
            }
        }
        return new g(bVar4, jLongValue, j15, z15, z16, z17);
    }

    /* renamed from: C0 */
    public static Pair<Object, Long> m20219C0(AbstractC23998b0 abstractC23998b0, h hVar, boolean z14, int i14, boolean z15, AbstractC23998b0.c cVar, AbstractC23998b0.b bVar) {
        Pair<Object, Long> pairM70498j;
        AbstractC23998b0 abstractC23998b02;
        Object objM20220D0;
        AbstractC23998b0 abstractC23998b03 = hVar.f23888a;
        if (abstractC23998b0.m70501q()) {
            return null;
        }
        if (abstractC23998b03.m70501q()) {
            abstractC23998b03 = abstractC23998b0;
        }
        try {
            pairM70498j = abstractC23998b03.m70498j(cVar, bVar, hVar.f23889b, hVar.f23890c);
            abstractC23998b02 = abstractC23998b03;
        } catch (IndexOutOfBoundsException unused) {
        }
        if (abstractC23998b0.equals(abstractC23998b02)) {
            return pairM70498j;
        }
        if (abstractC23998b0.mo19571b(pairM70498j.first) != -1) {
            return (abstractC23998b02.mo19575h(pairM70498j.first, bVar).f84274f && abstractC23998b02.m70500n(bVar.f84271c, cVar).f84307o == abstractC23998b02.mo19571b(pairM70498j.first)) ? abstractC23998b0.m70498j(cVar, bVar, abstractC23998b0.mo19575h(pairM70498j.first, bVar).f84271c, hVar.f23890c) : pairM70498j;
        }
        if (z14 && (objM20220D0 = m20220D0(cVar, bVar, i14, z15, pairM70498j.first, abstractC23998b02, abstractC23998b0)) != null) {
            return abstractC23998b0.m70498j(cVar, bVar, abstractC23998b0.mo19575h(objM20220D0, bVar).f84271c, -9223372036854775807L);
        }
        return null;
    }

    /* renamed from: D0 */
    public static Object m20220D0(AbstractC23998b0.c cVar, AbstractC23998b0.b bVar, int i14, boolean z14, Object obj, AbstractC23998b0 abstractC23998b0, AbstractC23998b0 abstractC23998b02) {
        int iMo19571b = abstractC23998b0.mo19571b(obj);
        int iMo20393i = abstractC23998b0.mo20393i();
        int i15 = 0;
        int iM70496d = iMo19571b;
        int iMo19571b2 = -1;
        while (i15 < iMo20393i && iMo19571b2 == -1) {
            AbstractC23998b0.c cVar2 = cVar;
            AbstractC23998b0.b bVar2 = bVar;
            int i16 = i14;
            boolean z15 = z14;
            AbstractC23998b0 abstractC23998b03 = abstractC23998b0;
            iM70496d = abstractC23998b03.m70496d(iM70496d, bVar2, cVar2, i16, z15);
            if (iM70496d == -1) {
                break;
            }
            iMo19571b2 = abstractC23998b02.mo19571b(abstractC23998b03.mo19577m(iM70496d));
            i15++;
            abstractC23998b0 = abstractC23998b03;
            bVar = bVar2;
            cVar = cVar2;
            i14 = i16;
            z14 = z15;
        }
        if (iMo19571b2 == -1) {
            return null;
        }
        return abstractC23998b02.mo19577m(iMo19571b2);
    }

    /* renamed from: S */
    public static boolean m20221S(boolean z14, InterfaceC4434l.b bVar, long j14, InterfaceC4434l.b bVar2, AbstractC23998b0.b bVar3, long j15) {
        if (!z14 && j14 == j15 && bVar.f24597a.equals(bVar2.f24597a)) {
            if (bVar.m21155b() && bVar3.m70520r(bVar.f24598b)) {
                return (bVar3.m70510h(bVar.f24598b, bVar.f24599c) == 4 || bVar3.m70510h(bVar.f24598b, bVar.f24599c) == 2) ? false : true;
            }
            if (bVar2.m21155b() && bVar3.m70520r(bVar2.f24598b)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: U */
    public static boolean m20222U(InterfaceC4366i2 interfaceC4366i2) {
        return interfaceC4366i2.getState() != 0;
    }

    /* renamed from: W */
    public static boolean m20223W(C4343f2 c4343f2, AbstractC23998b0.b bVar) {
        InterfaceC4434l.b bVar2 = c4343f2.f23772b;
        AbstractC23998b0 abstractC23998b0 = c4343f2.f23771a;
        return abstractC23998b0.m70501q() || abstractC23998b0.mo19575h(bVar2.f24597a, bVar).f84274f;
    }

    /* renamed from: h */
    public static /* synthetic */ void m20225h(C4346g1 c4346g1, C4347g2 c4347g2) {
        c4346g1.getClass();
        try {
            c4346g1.m20319r(c4347g2);
        } catch (ExoPlaybackException e14) {
            C4203p.m19338d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e14);
            throw new RuntimeException(e14);
        }
    }

    /* renamed from: y0 */
    public static void m20229y0(AbstractC23998b0 abstractC23998b0, d dVar, AbstractC23998b0.c cVar, AbstractC23998b0.b bVar) {
        int i14 = abstractC23998b0.m70500n(abstractC23998b0.mo19575h(dVar.f23874g, bVar).f84271c, cVar).f84308p;
        Object obj = abstractC23998b0.mo19574g(i14, bVar, true).f84270b;
        long j14 = bVar.f84272d;
        dVar.m20349b(i14, j14 != -9223372036854775807L ? j14 - 1 : Long.MAX_VALUE, obj);
    }

    /* renamed from: z0 */
    public static boolean m20230z0(d dVar, AbstractC23998b0 abstractC23998b0, AbstractC23998b0 abstractC23998b02, int i14, boolean z14, AbstractC23998b0.c cVar, AbstractC23998b0.b bVar) {
        Object obj = dVar.f23874g;
        if (obj == null) {
            Pair<Object, Long> pairM20219C0 = m20219C0(abstractC23998b0, new h(dVar.f23871d.m20363h(), dVar.f23871d.m20359d(), dVar.f23871d.m20361f() == Long.MIN_VALUE ? -9223372036854775807L : C4197k0.m19219R0(dVar.f23871d.m20361f())), false, i14, z14, cVar, bVar);
            if (pairM20219C0 == null) {
                return false;
            }
            dVar.m20349b(abstractC23998b0.mo19571b(pairM20219C0.first), ((Long) pairM20219C0.second).longValue(), pairM20219C0.first);
            if (dVar.f23871d.m20361f() == Long.MIN_VALUE) {
                m20229y0(abstractC23998b0, dVar, cVar, bVar);
            }
            return true;
        }
        int iMo19571b = abstractC23998b0.mo19571b(obj);
        if (iMo19571b == -1) {
            return false;
        }
        if (dVar.f23871d.m20361f() == Long.MIN_VALUE) {
            m20229y0(abstractC23998b0, dVar, cVar, bVar);
            return true;
        }
        dVar.f23872e = iMo19571b;
        abstractC23998b02.mo19575h(dVar.f23874g, bVar);
        if (bVar.f84274f && abstractC23998b02.m70500n(bVar.f84271c, cVar).f84307o == abstractC23998b02.mo19571b(dVar.f23874g)) {
            Pair<Object, Long> pairM70498j = abstractC23998b0.m70498j(cVar, bVar, abstractC23998b0.mo19575h(dVar.f23874g, bVar).f84271c, dVar.f23873f + bVar.m70516n());
            dVar.m20349b(abstractC23998b0.mo19571b(pairM70498j.first), ((Long) pairM70498j.second).longValue(), pairM70498j.first);
        }
        return true;
    }

    /* renamed from: A */
    public final long m20231A() {
        C4343f2 c4343f2 = this.f23818A;
        return m20233C(c4343f2.f23771a, c4343f2.f23772b.f24597a, c4343f2.f23788r);
    }

    /* renamed from: A0 */
    public final void m20232A0(AbstractC23998b0 abstractC23998b0, AbstractC23998b0 abstractC23998b02) {
        if (abstractC23998b0.m70501q() && abstractC23998b02.m70501q()) {
            return;
        }
        int size = this.f23854s.size() - 1;
        while (size >= 0) {
            AbstractC23998b0 abstractC23998b03 = abstractC23998b0;
            AbstractC23998b0 abstractC23998b04 = abstractC23998b02;
            if (!m20230z0(this.f23854s.get(size), abstractC23998b03, abstractC23998b04, this.f23826I, this.f23827J, this.f23849n, this.f23850o)) {
                this.f23854s.get(size).f23871d.m20366k(false);
                this.f23854s.remove(size);
            }
            size--;
            abstractC23998b0 = abstractC23998b03;
            abstractC23998b02 = abstractC23998b04;
        }
        Collections.sort(this.f23854s);
    }

    /* renamed from: C */
    public final long m20233C(AbstractC23998b0 abstractC23998b0, Object obj, long j14) {
        abstractC23998b0.m70500n(abstractC23998b0.mo19575h(obj, this.f23850o).f84271c, this.f23849n);
        AbstractC23998b0.c cVar = this.f23849n;
        if (cVar.f84298f != -9223372036854775807L && cVar.m70528f()) {
            AbstractC23998b0.c cVar2 = this.f23849n;
            if (cVar2.f84301i) {
                return C4197k0.m19219R0(cVar2.m70523a() - this.f23849n.f84298f) - (j14 + this.f23850o.m70516n());
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: D */
    public final long m20234D() {
        C4381m1 c4381m1M20854s = this.f23857v.m20854s();
        if (c4381m1M20854s == null) {
            return 0L;
        }
        long jM20613l = c4381m1M20854s.m20613l();
        if (!c4381m1M20854s.f24189d) {
            return jM20613l;
        }
        int i14 = 0;
        while (true) {
            InterfaceC4366i2[] interfaceC4366i2Arr = this.f23839d;
            if (i14 >= interfaceC4366i2Arr.length) {
                return jM20613l;
            }
            if (m20222U(interfaceC4366i2Arr[i14]) && this.f23839d[i14].mo19963g() == c4381m1M20854s.f24188c[i14]) {
                long jMo19972v = this.f23839d[i14].mo19972v();
                if (jMo19972v == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jM20613l = Math.max(jMo19972v, jM20613l);
            }
            i14++;
        }
    }

    /* renamed from: E */
    public final Pair<InterfaceC4434l.b, Long> m20235E(AbstractC23998b0 abstractC23998b0) {
        if (abstractC23998b0.m70501q()) {
            return Pair.create(C4343f2.m20193l(), 0L);
        }
        Pair<Object, Long> pairM70498j = abstractC23998b0.m70498j(this.f23849n, this.f23850o, abstractC23998b0.mo19570a(this.f23827J), -9223372036854775807L);
        InterfaceC4434l.b bVarM20830E = this.f23857v.m20830E(abstractC23998b0, pairM70498j.first, 0L);
        long jLongValue = ((Long) pairM70498j.second).longValue();
        if (bVarM20830E.m21155b()) {
            abstractC23998b0.mo19575h(bVarM20830E.f24597a, this.f23850o);
            jLongValue = bVarM20830E.f24599c == this.f23850o.m70513k(bVarM20830E.f24598b) ? this.f23850o.m70509g() : 0L;
        }
        return Pair.create(bVarM20830E, Long.valueOf(jLongValue));
    }

    /* renamed from: E0 */
    public final void m20236E0(long j14, long j15) {
        this.f23846k.mo19105k(2, j14 + j15);
    }

    /* renamed from: F */
    public Looper m20237F() {
        return this.f23848m;
    }

    /* renamed from: F0 */
    public void m20238F0(AbstractC23998b0 abstractC23998b0, int i14, long j14) {
        this.f23846k.mo19097c(3, new h(abstractC23998b0, i14, j14)).mo19107a();
    }

    /* renamed from: G */
    public final long m20239G() {
        return m20241H(this.f23818A.f23786p);
    }

    /* renamed from: G0 */
    public final void m20240G0(boolean z14) throws ExoPlaybackException {
        InterfaceC4434l.b bVar = this.f23857v.m20853r().f24191f.f24328a;
        long jM20246J0 = m20246J0(bVar, this.f23818A.f23788r, true, false);
        if (jM20246J0 != this.f23818A.f23788r) {
            C4343f2 c4343f2 = this.f23818A;
            this.f23818A = m20257P(bVar, jM20246J0, c4343f2.f23773c, c4343f2.f23774d, z14, 5);
        }
    }

    /* renamed from: H */
    public final long m20241H(long j14) {
        C4381m1 c4381m1M20847l = this.f23857v.m20847l();
        if (c4381m1M20847l == null) {
            return 0L;
        }
        return Math.max(0L, j14 - c4381m1M20847l.m20625y(this.f23833P));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a1 A[Catch: all -> 0x00a4, TryCatch #1 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:30:0x00ad, B:32:0x00b3, B:33:0x00b6, B:35:0x00be, B:39:0x00d0, B:43:0x00d8), top: B:91:0x0097 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00aa  */
    /* renamed from: H0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m20242H0(androidx.media3.exoplayer.C4346g1.h r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.C4346g1.m20242H0(androidx.media3.exoplayer.g1$h):void");
    }

    /* renamed from: I */
    public final void m20243I(InterfaceC4433k interfaceC4433k) {
        if (this.f23857v.m20860y(interfaceC4433k)) {
            this.f23857v.m20828B(this.f23833P);
            m20270X();
        }
    }

    /* renamed from: I0 */
    public final long m20244I0(InterfaceC4434l.b bVar, long j14, boolean z14) throws ExoPlaybackException {
        return m20246J0(bVar, j14, this.f23857v.m20853r() != this.f23857v.m20854s(), z14);
    }

    /* renamed from: J */
    public final void m20245J(IOException iOException, int i14) {
        ExoPlaybackException exoPlaybackExceptionM19546e = ExoPlaybackException.m19546e(iOException, i14);
        C4381m1 c4381m1M20853r = this.f23857v.m20853r();
        if (c4381m1M20853r != null) {
            exoPlaybackExceptionM19546e = exoPlaybackExceptionM19546e.m19549c(c4381m1M20853r.f24191f.f24328a);
        }
        C4203p.m19338d("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionM19546e);
        m20309n1(false, false);
        this.f23818A = this.f23818A.m20199f(exoPlaybackExceptionM19546e);
    }

    /* renamed from: J0 */
    public final long m20246J0(InterfaceC4434l.b bVar, long j14, boolean z14, boolean z15) throws ExoPlaybackException {
        m20312o1();
        m20333v1(false, true);
        if (z15 || this.f23818A.f23775e == 3) {
            m20291f1(2);
        }
        C4381m1 c4381m1M20853r = this.f23857v.m20853r();
        C4381m1 c4381m1M20611j = c4381m1M20853r;
        while (c4381m1M20611j != null && !bVar.equals(c4381m1M20611j.f24191f.f24328a)) {
            c4381m1M20611j = c4381m1M20611j.m20611j();
        }
        if (z14 || c4381m1M20853r != c4381m1M20611j || (c4381m1M20611j != null && c4381m1M20611j.m20626z(j14) < 0)) {
            for (InterfaceC4366i2 interfaceC4366i2 : this.f23839d) {
                m20322s(interfaceC4366i2);
            }
            if (c4381m1M20611j != null) {
                while (this.f23857v.m20853r() != c4381m1M20611j) {
                    this.f23857v.m20837b();
                }
                this.f23857v.m20829C(c4381m1M20611j);
                c4381m1M20611j.m20624x(1000000000000L);
                m20331v();
            }
        }
        if (c4381m1M20611j != null) {
            this.f23857v.m20829C(c4381m1M20611j);
            if (!c4381m1M20611j.f24189d) {
                c4381m1M20611j.f24191f = c4381m1M20611j.f24191f.m20818b(j14);
            } else if (c4381m1M20611j.f24190e) {
                j14 = c4381m1M20611j.f24186a.mo21070h(j14);
                c4381m1M20611j.f24186a.mo21080t(j14 - this.f23851p, this.f23852q);
            }
            m20338x0(j14);
            m20270X();
        } else {
            this.f23857v.m20841f();
            m20338x0(j14);
        }
        m20247K(false);
        this.f23846k.mo19104j(2);
        return j14;
    }

    /* renamed from: K */
    public final void m20247K(boolean z14) {
        C4381m1 c4381m1M20847l = this.f23857v.m20847l();
        InterfaceC4434l.b bVar = c4381m1M20847l == null ? this.f23818A.f23772b : c4381m1M20847l.f24191f.f24328a;
        boolean zEquals = this.f23818A.f23781k.equals(bVar);
        if (!zEquals) {
            this.f23818A = this.f23818A.m20196c(bVar);
        }
        C4343f2 c4343f2 = this.f23818A;
        c4343f2.f23786p = c4381m1M20847l == null ? c4343f2.f23788r : c4381m1M20847l.m20610i();
        this.f23818A.f23787q = m20239G();
        if ((!zEquals || z14) && c4381m1M20847l != null && c4381m1M20847l.f24189d) {
            m20318q1(c4381m1M20847l.f24191f.f24328a, c4381m1M20847l.m20615n(), c4381m1M20847l.m20616o());
        }
    }

    /* renamed from: K0 */
    public final void m20248K0(C4347g2 c4347g2) throws ExoPlaybackException {
        if (c4347g2.m20361f() == -9223372036854775807L) {
            m20250L0(c4347g2);
            return;
        }
        if (this.f23818A.f23771a.m70501q()) {
            this.f23854s.add(new d(c4347g2));
            return;
        }
        d dVar = new d(c4347g2);
        AbstractC23998b0 abstractC23998b0 = this.f23818A.f23771a;
        if (!m20230z0(dVar, abstractC23998b0, abstractC23998b0, this.f23826I, this.f23827J, this.f23849n, this.f23850o)) {
            c4347g2.m20366k(false);
        } else {
            this.f23854s.add(dVar);
            Collections.sort(this.f23854s);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0189  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m20249L(p200e5.AbstractC23998b0 r22, boolean r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.C4346g1.m20249L(e5.b0, boolean):void");
    }

    /* renamed from: L0 */
    public final void m20250L0(C4347g2 c4347g2) throws ExoPlaybackException {
        if (c4347g2.m20358c() != this.f23848m) {
            this.f23846k.mo19097c(15, c4347g2).mo19107a();
            return;
        }
        m20319r(c4347g2);
        int i14 = this.f23818A.f23775e;
        if (i14 == 3 || i14 == 2) {
            this.f23846k.mo19104j(2);
        }
    }

    /* renamed from: M */
    public final void m20251M(InterfaceC4433k interfaceC4433k) throws ExoPlaybackException {
        C4346g1 c4346g1;
        if (this.f23857v.m20860y(interfaceC4433k)) {
            C4381m1 c4381m1M20847l = this.f23857v.m20847l();
            c4381m1M20847l.m20617p(this.f23853r.mo19799e().f84716a, this.f23818A.f23771a);
            m20318q1(c4381m1M20847l.f24191f.f24328a, c4381m1M20847l.m20615n(), c4381m1M20847l.m20616o());
            if (c4381m1M20847l == this.f23857v.m20853r()) {
                m20338x0(c4381m1M20847l.f24191f.f24329b);
                m20331v();
                C4343f2 c4343f2 = this.f23818A;
                InterfaceC4434l.b bVar = c4343f2.f23772b;
                long j14 = c4381m1M20847l.f24191f.f24329b;
                c4346g1 = this;
                c4346g1.f23818A = c4346g1.m20257P(bVar, j14, c4343f2.f23773c, j14, false, 5);
            } else {
                c4346g1 = this;
            }
            c4346g1.m20270X();
        }
    }

    /* renamed from: M0 */
    public final void m20252M0(final C4347g2 c4347g2) {
        Looper looperM20358c = c4347g2.m20358c();
        if (looperM20358c.getThread().isAlive()) {
            this.f23855t.mo19089b(looperM20358c, null).mo19103i(new Runnable() { // from class: androidx.media3.exoplayer.e1
                @Override // java.lang.Runnable
                public final void run() {
                    C4346g1.m20225h(this.f23738d, c4347g2);
                }
            });
        } else {
            C4203p.m19342h("TAG", "Trying to send message on a dead thread.");
            c4347g2.m20366k(false);
        }
    }

    /* renamed from: N */
    public final void m20253N(C24026w c24026w, float f14, boolean z14, boolean z15) throws ExoPlaybackException {
        if (z14) {
            if (z15) {
                this.f23819B.m20351b(1);
            }
            this.f23818A = this.f23818A.m20200g(c24026w);
        }
        m20336w1(c24026w.f84716a);
        for (InterfaceC4366i2 interfaceC4366i2 : this.f23839d) {
            if (interfaceC4366i2 != null) {
                interfaceC4366i2.mo20550M(f14, c24026w.f84716a);
            }
        }
    }

    /* renamed from: N0 */
    public final void m20254N0(long j14) {
        for (InterfaceC4366i2 interfaceC4366i2 : this.f23839d) {
            if (interfaceC4366i2.mo19963g() != null) {
                m20256O0(interfaceC4366i2, j14);
            }
        }
    }

    /* renamed from: O */
    public final void m20255O(C24026w c24026w, boolean z14) throws ExoPlaybackException {
        m20253N(c24026w, c24026w.f84716a, true, z14);
    }

    /* renamed from: O0 */
    public final void m20256O0(InterfaceC4366i2 interfaceC4366i2, long j14) {
        interfaceC4366i2.mo19943D();
        if (interfaceC4366i2 instanceof C78880i) {
            ((C78880i) interfaceC4366i2).m247625C0(j14);
        }
    }

    /* renamed from: P */
    public final C4343f2 m20257P(InterfaceC4434l.b bVar, long j14, long j15, long j16, boolean z14, int i14) {
        List list;
        C74788i0 c74788i0;
        C81582e0 c81582e0;
        this.f23835R = (!this.f23835R && j14 == this.f23818A.f23788r && bVar.equals(this.f23818A.f23772b)) ? false : true;
        m20335w0();
        C4343f2 c4343f2 = this.f23818A;
        C74788i0 c74788i02 = c4343f2.f23778h;
        C81582e0 c81582e02 = c4343f2.f23779i;
        List listM172888A = c4343f2.f23780j;
        if (this.f23858w.m20161t()) {
            C4381m1 c4381m1M20853r = this.f23857v.m20853r();
            C74788i0 c74788i0M20615n = c4381m1M20853r == null ? C74788i0.f302371d : c4381m1M20853r.m20615n();
            C81582e0 c81582e0M20616o = c4381m1M20853r == null ? this.f23843h : c4381m1M20853r.m20616o();
            List listM20341z = m20341z(c81582e0M20616o.f337218c);
            if (c4381m1M20853r != null) {
                C4399n1 c4399n1 = c4381m1M20853r.f24191f;
                if (c4399n1.f24330c != j15) {
                    c4381m1M20853r.f24191f = c4399n1.m20817a(j15);
                }
            }
            m20279b0();
            c74788i0 = c74788i0M20615n;
            c81582e0 = c81582e0M20616o;
            list = listM20341z;
        } else {
            if (!bVar.equals(this.f23818A.f23772b)) {
                c74788i02 = C74788i0.f302371d;
                c81582e02 = this.f23843h;
                listM172888A = AbstractC55507l0.m172888A();
            }
            list = listM172888A;
            c74788i0 = c74788i02;
            c81582e0 = c81582e02;
        }
        if (z14) {
            this.f23819B.m20354e(i14);
        }
        return this.f23818A.m20197d(bVar, j14, j15, j16, m20239G(), c74788i0, c81582e0, list);
    }

    /* renamed from: P0 */
    public final void m20258P0(boolean z14, AtomicBoolean atomicBoolean) {
        if (this.f23828K != z14) {
            this.f23828K = z14;
            if (!z14) {
                for (InterfaceC4366i2 interfaceC4366i2 : this.f23839d) {
                    if (!m20222U(interfaceC4366i2) && this.f23840e.remove(interfaceC4366i2)) {
                        interfaceC4366i2.reset();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    /* renamed from: Q */
    public final boolean m20259Q(InterfaceC4366i2 interfaceC4366i2, C4381m1 c4381m1) {
        C4381m1 c4381m1M20611j = c4381m1.m20611j();
        if (c4381m1.f24191f.f24333f && c4381m1M20611j.f24189d) {
            return (interfaceC4366i2 instanceof C78880i) || (interfaceC4366i2 instanceof C67916c) || interfaceC4366i2.mo19972v() >= c4381m1M20611j.m20614m();
        }
        return false;
    }

    /* renamed from: Q0 */
    public final void m20260Q0(C24026w c24026w) {
        this.f23846k.mo19106l(16);
        this.f23853r.mo19796d(c24026w);
    }

    /* renamed from: R */
    public final boolean m20261R() {
        C4381m1 c4381m1M20854s = this.f23857v.m20854s();
        if (!c4381m1M20854s.f24189d) {
            return false;
        }
        int i14 = 0;
        while (true) {
            InterfaceC4366i2[] interfaceC4366i2Arr = this.f23839d;
            if (i14 >= interfaceC4366i2Arr.length) {
                return true;
            }
            InterfaceC4366i2 interfaceC4366i2 = interfaceC4366i2Arr[i14];
            InterfaceC74776c0 interfaceC74776c0 = c4381m1M20854s.f24188c[i14];
            if (interfaceC4366i2.mo19963g() != interfaceC74776c0 || (interfaceC74776c0 != null && !interfaceC4366i2.mo19965j() && !m20259Q(interfaceC4366i2, c4381m1M20854s))) {
                break;
            }
            i14++;
        }
        return false;
    }

    /* renamed from: R0 */
    public final void m20262R0(b bVar) throws Throwable {
        this.f23819B.m20351b(1);
        if (bVar.f23865c != -1) {
            this.f23832O = new h(new C4351h2(bVar.f23863a, bVar.f23864b), bVar.f23865c, bVar.f23866d);
        }
        m20249L(this.f23858w.m20149C(bVar.f23863a, bVar.f23864b), false);
    }

    /* renamed from: S0 */
    public void m20263S0(List<C4339e2.c> list, int i14, long j14, InterfaceC74778d0 interfaceC74778d0) {
        this.f23846k.mo19097c(17, new b(list, interfaceC74778d0, i14, j14, null)).mo19107a();
    }

    /* renamed from: T */
    public final boolean m20264T() {
        C4381m1 c4381m1M20847l = this.f23857v.m20847l();
        return (c4381m1M20847l == null || c4381m1M20847l.m20612k() == Long.MIN_VALUE) ? false : true;
    }

    /* renamed from: T0 */
    public final void m20265T0(boolean z14) {
        if (z14 == this.f23830M) {
            return;
        }
        this.f23830M = z14;
        if (z14 || !this.f23818A.f23785o) {
            return;
        }
        this.f23846k.mo19104j(2);
    }

    /* renamed from: U0 */
    public final void m20266U0(boolean z14) throws ExoPlaybackException {
        this.f23821D = z14;
        m20335w0();
        if (!this.f23822E || this.f23857v.m20854s() == this.f23857v.m20853r()) {
            return;
        }
        m20240G0(true);
        m20247K(false);
    }

    /* renamed from: V */
    public final boolean m20267V() {
        C4381m1 c4381m1M20853r = this.f23857v.m20853r();
        long j14 = c4381m1M20853r.f24191f.f24332e;
        if (c4381m1M20853r.f24189d) {
            return j14 == -9223372036854775807L || this.f23818A.f23788r < j14 || !m20297i1();
        }
        return false;
    }

    /* renamed from: V0 */
    public void m20268V0(boolean z14, int i14) {
        this.f23846k.mo19099e(1, z14 ? 1 : 0, i14).mo19107a();
    }

    /* renamed from: W0 */
    public final void m20269W0(boolean z14, int i14, boolean z15, int i15) throws ExoPlaybackException {
        this.f23819B.m20351b(z15 ? 1 : 0);
        this.f23819B.m20352c(i15);
        this.f23818A = this.f23818A.m20198e(z14, i14);
        m20333v1(false, false);
        m20296i0(z14);
        if (!m20297i1()) {
            m20312o1();
            m20327t1();
            return;
        }
        int i16 = this.f23818A.f23775e;
        if (i16 == 3) {
            m20304l1();
            this.f23846k.mo19104j(2);
        } else if (i16 == 2) {
            this.f23846k.mo19104j(2);
        }
    }

    /* renamed from: X */
    public final void m20270X() {
        boolean zM20295h1 = m20295h1();
        this.f23825H = zM20295h1;
        if (zM20295h1) {
            this.f23857v.m20847l().m20606d(this.f23833P, this.f23853r.mo19799e().f84716a, this.f23824G);
        }
        m20315p1();
    }

    /* renamed from: X0 */
    public void m20271X0(C24026w c24026w) {
        this.f23846k.mo19097c(4, c24026w).mo19107a();
    }

    /* renamed from: Y */
    public final void m20272Y() {
        this.f23819B.m20353d(this.f23818A);
        if (this.f23819B.f23875a) {
            this.f23856u.mo20355a(this.f23819B);
            this.f23819B = new e(this.f23818A);
        }
    }

    /* renamed from: Y0 */
    public final void m20273Y0(C24026w c24026w) throws ExoPlaybackException {
        m20260Q0(c24026w);
        m20255O(this.f23853r.mo19799e(), true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0079, code lost:
    
        r3 = null;
     */
    /* renamed from: Z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m20274Z(long r9, long r11) throws androidx.media3.exoplayer.ExoPlaybackException {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.C4346g1.m20274Z(long, long):void");
    }

    /* renamed from: Z0 */
    public void m20275Z0(int i14) {
        this.f23846k.mo19099e(11, i14, 0).mo19107a();
    }

    /* renamed from: a0 */
    public final void m20276a0() throws ExoPlaybackException {
        C4399n1 c4399n1M20852q;
        this.f23857v.m20828B(this.f23833P);
        if (this.f23857v.m20832G() && (c4399n1M20852q = this.f23857v.m20852q(this.f23833P, this.f23818A)) != null) {
            C4381m1 c4381m1M20842g = this.f23857v.m20842g(c4399n1M20852q);
            c4381m1M20842g.f24186a.mo21078r(this, c4399n1M20852q.f24329b);
            if (this.f23857v.m20853r() == c4381m1M20842g) {
                m20338x0(c4399n1M20852q.f24329b);
            }
            m20247K(false);
        }
        if (!this.f23825H) {
            m20270X();
        } else {
            this.f23825H = m20264T();
            m20315p1();
        }
    }

    /* renamed from: a1 */
    public final void m20277a1(int i14) throws ExoPlaybackException {
        this.f23826I = i14;
        if (!this.f23857v.m20835J(this.f23818A.f23771a, i14)) {
            m20240G0(true);
        }
        m20247K(false);
    }

    @Override // p728x5.AbstractC81580d0.a
    /* renamed from: b */
    public void mo20278b(InterfaceC4366i2 interfaceC4366i2) {
        this.f23846k.mo19104j(26);
    }

    /* renamed from: b0 */
    public final void m20279b0() {
        boolean z14;
        C4381m1 c4381m1M20853r = this.f23857v.m20853r();
        if (c4381m1M20853r != null) {
            C81582e0 c81582e0M20616o = c4381m1M20853r.m20616o();
            boolean z15 = false;
            int i14 = 0;
            boolean z16 = false;
            while (true) {
                if (i14 >= this.f23839d.length) {
                    z14 = true;
                    break;
                }
                if (c81582e0M20616o.m258323c(i14)) {
                    if (this.f23839d[i14].mo19964i() != 1) {
                        z14 = false;
                        break;
                    } else if (c81582e0M20616o.f337217b[i14].f24180a != 0) {
                        z16 = true;
                    }
                }
                i14++;
            }
            if (z16 && z14) {
                z15 = true;
            }
            m20265T0(z15);
        }
    }

    /* renamed from: b1 */
    public final void m20280b1(C4382m2 c4382m2) {
        this.f23861z = c4382m2;
    }

    @Override // p728x5.AbstractC81580d0.a
    /* renamed from: c */
    public void mo20281c() {
        this.f23846k.mo19104j(10);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* renamed from: c0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m20282c0() throws androidx.media3.exoplayer.ExoPlaybackException {
        /*
            r14 = this;
            r0 = 0
            r1 = r0
        L2:
            boolean r2 = r14.m20293g1()
            if (r2 == 0) goto L65
            if (r1 == 0) goto Ld
            r14.m20272Y()
        Ld:
            androidx.media3.exoplayer.p1 r1 = r14.f23857v
            androidx.media3.exoplayer.m1 r1 = r1.m20837b()
            java.lang.Object r1 = androidx.media3.common.util.C4176a.m19074e(r1)
            androidx.media3.exoplayer.m1 r1 = (androidx.media3.exoplayer.C4381m1) r1
            androidx.media3.exoplayer.f2 r2 = r14.f23818A
            androidx.media3.exoplayer.source.l$b r2 = r2.f23772b
            java.lang.Object r2 = r2.f24597a
            androidx.media3.exoplayer.n1 r3 = r1.f24191f
            androidx.media3.exoplayer.source.l$b r3 = r3.f24328a
            java.lang.Object r3 = r3.f24597a
            boolean r2 = r2.equals(r3)
            r3 = 1
            if (r2 == 0) goto L45
            androidx.media3.exoplayer.f2 r2 = r14.f23818A
            androidx.media3.exoplayer.source.l$b r2 = r2.f23772b
            int r4 = r2.f24598b
            r5 = -1
            if (r4 != r5) goto L45
            androidx.media3.exoplayer.n1 r4 = r1.f24191f
            androidx.media3.exoplayer.source.l$b r4 = r4.f24328a
            int r6 = r4.f24598b
            if (r6 != r5) goto L45
            int r2 = r2.f24601e
            int r4 = r4.f24601e
            if (r2 == r4) goto L45
            r2 = r3
            goto L46
        L45:
            r2 = r0
        L46:
            androidx.media3.exoplayer.n1 r1 = r1.f24191f
            androidx.media3.exoplayer.source.l$b r5 = r1.f24328a
            long r6 = r1.f24329b
            long r8 = r1.f24330c
            r12 = r2 ^ 1
            r13 = 0
            r10 = r6
            r4 = r14
            androidx.media3.exoplayer.f2 r14 = r4.m20257P(r5, r6, r8, r10, r12, r13)
            r4.f23818A = r14
            r4.m20335w0()
            r4.m20327t1()
            r4.m20310o()
            r1 = r3
            r14 = r4
            goto L2
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.C4346g1.m20282c0():void");
    }

    /* renamed from: c1 */
    public void m20283c1(boolean z14) {
        this.f23846k.mo19099e(12, z14 ? 1 : 0, 0).mo19107a();
    }

    @Override // androidx.media3.exoplayer.C4339e2.d
    /* renamed from: d */
    public void mo20190d() {
        this.f23846k.mo19104j(22);
    }

    /* renamed from: d0 */
    public final void m20284d0() throws ExoPlaybackException {
        C4381m1 c4381m1M20854s = this.f23857v.m20854s();
        if (c4381m1M20854s == null) {
            return;
        }
        int i14 = 0;
        if (c4381m1M20854s.m20611j() != null && !this.f23822E) {
            if (m20261R()) {
                if (c4381m1M20854s.m20611j().f24189d || this.f23833P >= c4381m1M20854s.m20611j().m20614m()) {
                    C81582e0 c81582e0M20616o = c4381m1M20854s.m20616o();
                    C4381m1 c4381m1M20838c = this.f23857v.m20838c();
                    C81582e0 c81582e0M20616o2 = c4381m1M20838c.m20616o();
                    AbstractC23998b0 abstractC23998b0 = this.f23818A.f23771a;
                    m20330u1(abstractC23998b0, c4381m1M20838c.f24191f.f24328a, abstractC23998b0, c4381m1M20854s.f24191f.f24328a, -9223372036854775807L, false);
                    if (c4381m1M20838c.f24189d && c4381m1M20838c.f24186a.mo21071i() != -9223372036854775807L) {
                        m20254N0(c4381m1M20838c.m20614m());
                        if (c4381m1M20838c.m20618q()) {
                            return;
                        }
                        this.f23857v.m20829C(c4381m1M20838c);
                        m20247K(false);
                        m20270X();
                        return;
                    }
                    for (int i15 = 0; i15 < this.f23839d.length; i15++) {
                        boolean zM258323c = c81582e0M20616o.m258323c(i15);
                        boolean zM258323c2 = c81582e0M20616o2.m258323c(i15);
                        if (zM258323c && !this.f23839d[i15].mo19970q()) {
                            boolean z14 = this.f23841f[i15].mo19964i() == -2;
                            C4374k2 c4374k2 = c81582e0M20616o.f337217b[i15];
                            C4374k2 c4374k22 = c81582e0M20616o2.f337217b[i15];
                            if (!zM258323c2 || !c4374k22.equals(c4374k2) || z14) {
                                m20256O0(this.f23839d[i15], c4381m1M20838c.m20614m());
                            }
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!c4381m1M20854s.f24191f.f24336i && !this.f23822E) {
            return;
        }
        while (true) {
            InterfaceC4366i2[] interfaceC4366i2Arr = this.f23839d;
            if (i14 >= interfaceC4366i2Arr.length) {
                return;
            }
            InterfaceC4366i2 interfaceC4366i2 = interfaceC4366i2Arr[i14];
            InterfaceC74776c0 interfaceC74776c0 = c4381m1M20854s.f24188c[i14];
            if (interfaceC74776c0 != null && interfaceC4366i2.mo19963g() == interfaceC74776c0 && interfaceC4366i2.mo19965j()) {
                long j14 = c4381m1M20854s.f24191f.f24332e;
                m20256O0(interfaceC4366i2, (j14 == -9223372036854775807L || j14 == Long.MIN_VALUE) ? -9223372036854775807L : c4381m1M20854s.m20613l() + c4381m1M20854s.f24191f.f24332e);
            }
            i14++;
        }
    }

    /* renamed from: d1 */
    public final void m20285d1(boolean z14) throws ExoPlaybackException {
        this.f23827J = z14;
        if (!this.f23857v.m20836K(this.f23818A.f23771a, z14)) {
            m20240G0(true);
        }
        m20247K(false);
    }

    @Override // androidx.media3.exoplayer.C4347g2.a
    /* renamed from: e */
    public synchronized void mo20286e(C4347g2 c4347g2) {
        if (!this.f23820C && this.f23848m.getThread().isAlive()) {
            this.f23846k.mo19097c(14, c4347g2).mo19107a();
            return;
        }
        C4203p.m19342h("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        c4347g2.m20366k(false);
    }

    /* renamed from: e0 */
    public final void m20287e0() throws ExoPlaybackException {
        C4381m1 c4381m1M20854s = this.f23857v.m20854s();
        if (c4381m1M20854s == null || this.f23857v.m20853r() == c4381m1M20854s || c4381m1M20854s.f24192g || !m20323s0()) {
            return;
        }
        m20331v();
    }

    /* renamed from: e1 */
    public final void m20288e1(InterfaceC74778d0 interfaceC74778d0) throws Throwable {
        this.f23819B.m20351b(1);
        m20249L(this.f23858w.m20150D(interfaceC74778d0), false);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k.a
    /* renamed from: f */
    public void mo20289f(InterfaceC4433k interfaceC4433k) {
        this.f23846k.mo19097c(8, interfaceC4433k).mo19107a();
    }

    /* renamed from: f0 */
    public final void m20290f0() throws Throwable {
        m20249L(this.f23858w.m20155i(), true);
    }

    /* renamed from: f1 */
    public final void m20291f1(int i14) {
        C4343f2 c4343f2 = this.f23818A;
        if (c4343f2.f23775e != i14) {
            if (i14 != 2) {
                this.f23838U = -9223372036854775807L;
            }
            this.f23818A = c4343f2.m20201h(i14);
        }
    }

    /* renamed from: g0 */
    public final void m20292g0(c cVar) throws Throwable {
        this.f23819B.m20351b(1);
        m20249L(this.f23858w.m20163v(cVar.f23867a, cVar.f23868b, cVar.f23869c, cVar.f23870d), false);
    }

    /* renamed from: g1 */
    public final boolean m20293g1() {
        C4381m1 c4381m1M20853r;
        C4381m1 c4381m1M20611j;
        return m20297i1() && !this.f23822E && (c4381m1M20853r = this.f23857v.m20853r()) != null && (c4381m1M20611j = c4381m1M20853r.m20611j()) != null && this.f23833P >= c4381m1M20611j.m20614m() && c4381m1M20611j.f24192g;
    }

    /* renamed from: h0 */
    public final void m20294h0() {
        for (C4381m1 c4381m1M20853r = this.f23857v.m20853r(); c4381m1M20853r != null; c4381m1M20853r = c4381m1M20853r.m20611j()) {
            for (InterfaceC81602y interfaceC81602y : c4381m1M20853r.m20616o().f337218c) {
                if (interfaceC81602y != null) {
                    interfaceC81602y.mo21191f();
                }
            }
        }
    }

    /* renamed from: h1 */
    public final boolean m20295h1() {
        if (!m20264T()) {
            return false;
        }
        C4381m1 c4381m1M20847l = this.f23857v.m20847l();
        long jM20241H = m20241H(c4381m1M20847l.m20612k());
        long jM20625y = c4381m1M20847l == this.f23857v.m20853r() ? c4381m1M20847l.m20625y(this.f23833P) : c4381m1M20847l.m20625y(this.f23833P) - c4381m1M20847l.f24191f.f24329b;
        boolean zMo20379f = this.f23844i.mo20379f(jM20625y, jM20241H, this.f23853r.mo19799e().f84716a);
        if (zMo20379f || jM20241H >= 500000 || (this.f23851p <= 0 && !this.f23852q)) {
            return zMo20379f;
        }
        this.f23857v.m20853r().f24186a.mo21080t(this.f23818A.f23788r, false);
        return this.f23844i.mo20379f(jM20625y, jM20241H, this.f23853r.mo19799e().f84716a);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Throwable {
        C4381m1 c4381m1M20854s;
        int i14;
        try {
            switch (message.what) {
                case 0:
                    m20305m0();
                    break;
                case 1:
                    m20269W0(message.arg1 != 0, message.arg2, true, 1);
                    break;
                case 2:
                    m20325t();
                    break;
                case 3:
                    m20242H0((h) message.obj);
                    break;
                case 4:
                    m20273Y0((C24026w) message.obj);
                    break;
                case 5:
                    m20280b1((C4382m2) message.obj);
                    break;
                case 6:
                    m20309n1(false, true);
                    break;
                case 7:
                    m20311o0();
                    return true;
                case 8:
                    m20251M((InterfaceC4433k) message.obj);
                    break;
                case 9:
                    m20243I((InterfaceC4433k) message.obj);
                    break;
                case 10:
                    m20326t0();
                    break;
                case 11:
                    m20277a1(message.arg1);
                    break;
                case 12:
                    m20285d1(message.arg1 != 0);
                    break;
                case 13:
                    m20258P0(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    m20248K0((C4347g2) message.obj);
                    break;
                case 15:
                    m20252M0((C4347g2) message.obj);
                    break;
                case 16:
                    m20255O((C24026w) message.obj, false);
                    break;
                case 17:
                    m20262R0((b) message.obj);
                    break;
                case 18:
                    m20307n((b) message.obj, message.arg1);
                    break;
                case 19:
                    m20292g0((c) message.obj);
                    break;
                case 20:
                    m20317q0(message.arg1, message.arg2, (InterfaceC74778d0) message.obj);
                    break;
                case 21:
                    m20288e1((InterfaceC74778d0) message.obj);
                    break;
                case 22:
                    m20290f0();
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    m20266U0(message.arg1 != 0);
                    break;
                case 24:
                default:
                    return false;
                case 25:
                    m20313p();
                    break;
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                    m20329u0();
                    break;
                case 27:
                    m20321r1(message.arg1, message.arg2, (List) message.obj);
                    break;
            }
        } catch (ParserException e14) {
            int i15 = e14.f22703e;
            if (i15 == 1) {
                i14 = e14.f22702d ? AuthApiStatusCodes.AUTH_API_ACCESS_FORBIDDEN : AuthApiStatusCodes.AUTH_API_SERVER_ERROR;
            } else {
                if (i15 == 4) {
                    i14 = e14.f22702d ? AuthApiStatusCodes.AUTH_API_CLIENT_ERROR : AuthApiStatusCodes.AUTH_TOKEN_ERROR;
                }
                m20245J(e14, i);
            }
            i = i14;
            m20245J(e14, i);
        } catch (DataSourceException e15) {
            m20245J(e15, e15.f23099d);
        } catch (ExoPlaybackException e16) {
            e = e16;
            if (e.f23243l == 1 && (c4381m1M20854s = this.f23857v.m20854s()) != null) {
                e = e.m19549c(c4381m1M20854s.f24191f.f24328a);
            }
            if (e.f23249r && (this.f23836S == null || e.f22710d == 5003)) {
                C4203p.m19343i("ExoPlayerImplInternal", "Recoverable renderer error", e);
                ExoPlaybackException exoPlaybackException = this.f23836S;
                if (exoPlaybackException != null) {
                    exoPlaybackException.addSuppressed(e);
                    e = this.f23836S;
                } else {
                    this.f23836S = e;
                }
                InterfaceC4198l interfaceC4198l = this.f23846k;
                interfaceC4198l.mo19100f(interfaceC4198l.mo19097c(25, e));
            } else {
                ExoPlaybackException exoPlaybackException2 = this.f23836S;
                if (exoPlaybackException2 != null) {
                    exoPlaybackException2.addSuppressed(e);
                    e = this.f23836S;
                }
                C4203p.m19338d("ExoPlayerImplInternal", "Playback error", e);
                if (e.f23243l == 1 && this.f23857v.m20853r() != this.f23857v.m20854s()) {
                    while (this.f23857v.m20853r() != this.f23857v.m20854s()) {
                        this.f23857v.m20837b();
                    }
                    C4399n1 c4399n1 = ((C4381m1) C4176a.m19074e(this.f23857v.m20853r())).f24191f;
                    InterfaceC4434l.b bVar = c4399n1.f24328a;
                    long j14 = c4399n1.f24329b;
                    this.f23818A = m20257P(bVar, j14, c4399n1.f24330c, j14, true, 0);
                }
                m20309n1(true, false);
                this.f23818A = this.f23818A.m20199f(e);
            }
        } catch (DrmSession.DrmSessionException e17) {
            m20245J(e17, e17.f23692d);
        } catch (BehindLiveWindowException e18) {
            m20245J(e18, 1002);
        } catch (IOException e19) {
            m20245J(e19, 2000);
        } catch (RuntimeException e24) {
            ExoPlaybackException exoPlaybackExceptionM19547f = ExoPlaybackException.m19547f(e24, ((e24 instanceof IllegalStateException) || (e24 instanceof IllegalArgumentException)) ? GeofenceStatusCodes.GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION : 1000);
            C4203p.m19338d("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionM19547f);
            m20309n1(true, false);
            this.f23818A = this.f23818A.m20199f(exoPlaybackExceptionM19547f);
        }
        m20272Y();
        return true;
    }

    /* renamed from: i0 */
    public final void m20296i0(boolean z14) {
        for (C4381m1 c4381m1M20853r = this.f23857v.m20853r(); c4381m1M20853r != null; c4381m1M20853r = c4381m1M20853r.m20611j()) {
            for (InterfaceC81602y interfaceC81602y : c4381m1M20853r.m20616o().f337218c) {
                if (interfaceC81602y != null) {
                    interfaceC81602y.mo21204s(z14);
                }
            }
        }
    }

    /* renamed from: i1 */
    public final boolean m20297i1() {
        C4343f2 c4343f2 = this.f23818A;
        return c4343f2.f23782l && c4343f2.f23783m == 0;
    }

    /* renamed from: j0 */
    public final void m20299j0() {
        for (C4381m1 c4381m1M20853r = this.f23857v.m20853r(); c4381m1M20853r != null; c4381m1M20853r = c4381m1M20853r.m20611j()) {
            for (InterfaceC81602y interfaceC81602y : c4381m1M20853r.m20616o().f337218c) {
                if (interfaceC81602y != null) {
                    interfaceC81602y.mo21199n();
                }
            }
        }
    }

    /* renamed from: j1 */
    public final boolean m20300j1(boolean z14) {
        if (this.f23831N == 0) {
            return m20267V();
        }
        if (!z14) {
            return false;
        }
        if (!this.f23818A.f23777g) {
            return true;
        }
        C4381m1 c4381m1M20853r = this.f23857v.m20853r();
        long jMo20209b = m20302k1(this.f23818A.f23771a, c4381m1M20853r.f24191f.f24328a) ? this.f23859x.mo20209b() : -9223372036854775807L;
        C4381m1 c4381m1M20847l = this.f23857v.m20847l();
        return (c4381m1M20847l.m20618q() && c4381m1M20847l.f24191f.f24336i) || (c4381m1M20847l.f24191f.f24328a.m21155b() && !c4381m1M20847l.f24189d) || this.f23844i.mo20381h(this.f23818A.f23771a, c4381m1M20853r.f24191f.f24328a, m20239G(), this.f23853r.mo19799e().f84716a, this.f23823F, jMo20209b);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4443u.a
    /* renamed from: k0, reason: merged with bridge method [inline-methods] */
    public void mo20298j(InterfaceC4433k interfaceC4433k) {
        this.f23846k.mo19097c(9, interfaceC4433k).mo19107a();
    }

    /* renamed from: k1 */
    public final boolean m20302k1(AbstractC23998b0 abstractC23998b0, InterfaceC4434l.b bVar) {
        if (!bVar.m21155b() && !abstractC23998b0.m70501q()) {
            abstractC23998b0.m70500n(abstractC23998b0.mo19575h(bVar.f24597a, this.f23850o).f84271c, this.f23849n);
            if (this.f23849n.m70528f()) {
                AbstractC23998b0.c cVar = this.f23849n;
                if (cVar.f84301i && cVar.f84298f != -9223372036854775807L) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: l0 */
    public void m20303l0() {
        this.f23846k.mo19095a(0).mo19107a();
    }

    /* renamed from: l1 */
    public final void m20304l1() throws ExoPlaybackException {
        m20333v1(false, false);
        this.f23853r.m20545g();
        for (InterfaceC4366i2 interfaceC4366i2 : this.f23839d) {
            if (m20222U(interfaceC4366i2)) {
                interfaceC4366i2.start();
            }
        }
    }

    /* renamed from: m0 */
    public final void m20305m0() {
        this.f23819B.m20351b(1);
        m20332v0(false, false, false, true);
        this.f23844i.mo20375a();
        m20291f1(this.f23818A.f23771a.m70501q() ? 4 : 2);
        this.f23858w.m20164w(this.f23845j.mo267014h());
        this.f23846k.mo19104j(2);
    }

    /* renamed from: m1 */
    public void m20306m1() {
        this.f23846k.mo19095a(6).mo19107a();
    }

    /* renamed from: n */
    public final void m20307n(b bVar, int i14) throws Throwable {
        this.f23819B.m20351b(1);
        C4339e2 c4339e2 = this.f23858w;
        if (i14 == -1) {
            i14 = c4339e2.m20160r();
        }
        m20249L(c4339e2.m20152f(i14, bVar.f23863a, bVar.f23864b), false);
    }

    /* renamed from: n0 */
    public synchronized boolean m20308n0() {
        if (!this.f23820C && this.f23848m.getThread().isAlive()) {
            this.f23846k.mo19104j(7);
            m20339x1(new InterfaceC52616x() { // from class: androidx.media3.exoplayer.d1
                @Override // mm3.InterfaceC52616x
                public final Object get() {
                    return Boolean.valueOf(this.f23614d.f23820C);
                }
            }, this.f23860y);
            return this.f23820C;
        }
        return true;
    }

    /* renamed from: n1 */
    public final void m20309n1(boolean z14, boolean z15) {
        m20332v0(z14 || !this.f23828K, false, true, false);
        this.f23819B.m20351b(z15 ? 1 : 0);
        this.f23844i.mo20376b();
        m20291f1(1);
    }

    /* renamed from: o */
    public final void m20310o() {
        C81582e0 c81582e0M20616o = this.f23857v.m20853r().m20616o();
        for (int i14 = 0; i14 < this.f23839d.length; i14++) {
            if (c81582e0M20616o.m258323c(i14)) {
                this.f23839d[i14].mo20549C();
            }
        }
    }

    /* renamed from: o0 */
    public final void m20311o0() {
        m20332v0(true, false, true, false);
        m20314p0();
        this.f23844i.mo20378e();
        m20291f1(1);
        HandlerThread handlerThread = this.f23847l;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        synchronized (this) {
            this.f23820C = true;
            notifyAll();
        }
    }

    /* renamed from: o1 */
    public final void m20312o1() throws ExoPlaybackException {
        this.f23853r.m20546h();
        for (InterfaceC4366i2 interfaceC4366i2 : this.f23839d) {
            if (m20222U(interfaceC4366i2)) {
                m20337x(interfaceC4366i2);
            }
        }
    }

    @Override // androidx.media3.exoplayer.C4363i.a
    public void onPlaybackParametersChanged(C24026w c24026w) {
        this.f23846k.mo19097c(16, c24026w).mo19107a();
    }

    /* renamed from: p */
    public final void m20313p() throws ExoPlaybackException {
        m20329u0();
    }

    /* renamed from: p0 */
    public final void m20314p0() {
        for (int i14 = 0; i14 < this.f23839d.length; i14++) {
            this.f23841f[i14].mo19974z();
            this.f23839d[i14].release();
        }
    }

    /* renamed from: p1 */
    public final void m20315p1() {
        C4381m1 c4381m1M20847l = this.f23857v.m20847l();
        boolean z14 = this.f23825H || (c4381m1M20847l != null && c4381m1M20847l.f24186a.isLoading());
        C4343f2 c4343f2 = this.f23818A;
        if (z14 != c4343f2.f23777g) {
            this.f23818A = c4343f2.m20195b(z14);
        }
    }

    /* renamed from: q */
    public final C4381m1 m20316q(C4399n1 c4399n1, long j14) {
        return new C4381m1(this.f23841f, j14, this.f23842g, this.f23844i.mo20382j(), this.f23858w, c4399n1, this.f23843h);
    }

    /* renamed from: q0 */
    public final void m20317q0(int i14, int i15, InterfaceC74778d0 interfaceC74778d0) throws Throwable {
        this.f23819B.m20351b(1);
        m20249L(this.f23858w.m20147A(i14, i15, interfaceC74778d0), false);
    }

    /* renamed from: q1 */
    public final void m20318q1(InterfaceC4434l.b bVar, C74788i0 c74788i0, C81582e0 c81582e0) {
        this.f23844i.mo20383k(this.f23818A.f23771a, bVar, this.f23839d, c74788i0, c81582e0.f337218c);
    }

    /* renamed from: r */
    public final void m20319r(C4347g2 c4347g2) throws ExoPlaybackException {
        if (c4347g2.m20365j()) {
            return;
        }
        try {
            c4347g2.m20362g().mo790n(c4347g2.m20364i(), c4347g2.m20360e());
        } finally {
            c4347g2.m20366k(true);
        }
    }

    /* renamed from: r0 */
    public void m20320r0(int i14, int i15, InterfaceC74778d0 interfaceC74778d0) {
        this.f23846k.mo19101g(20, i14, i15, interfaceC74778d0).mo19107a();
    }

    /* renamed from: r1 */
    public final void m20321r1(int i14, int i15, List<C24023t> list) throws Throwable {
        this.f23819B.m20351b(1);
        m20249L(this.f23858w.m20151E(i14, i15, list), false);
    }

    /* renamed from: s */
    public final void m20322s(InterfaceC4366i2 interfaceC4366i2) throws ExoPlaybackException {
        if (m20222U(interfaceC4366i2)) {
            this.f23853r.m20541a(interfaceC4366i2);
            m20337x(interfaceC4366i2);
            interfaceC4366i2.mo19961c();
            this.f23831N--;
        }
    }

    /* renamed from: s0 */
    public final boolean m20323s0() throws ExoPlaybackException {
        C4381m1 c4381m1M20854s = this.f23857v.m20854s();
        C81582e0 c81582e0M20616o = c4381m1M20854s.m20616o();
        int i14 = 0;
        boolean z14 = false;
        while (true) {
            InterfaceC4366i2[] interfaceC4366i2Arr = this.f23839d;
            if (i14 >= interfaceC4366i2Arr.length) {
                return !z14;
            }
            InterfaceC4366i2 interfaceC4366i2 = interfaceC4366i2Arr[i14];
            if (m20222U(interfaceC4366i2)) {
                boolean z15 = interfaceC4366i2.mo19963g() != c4381m1M20854s.f24188c[i14];
                if (!c81582e0M20616o.m258323c(i14) || z15) {
                    if (!interfaceC4366i2.mo19970q()) {
                        interfaceC4366i2.mo19949O(m20217B(c81582e0M20616o.f337218c[i14]), c4381m1M20854s.f24188c[i14], c4381m1M20854s.m20614m(), c4381m1M20854s.m20613l(), c4381m1M20854s.f24191f.f24328a);
                        if (this.f23830M) {
                            m20265T0(false);
                        }
                    } else if (interfaceC4366i2.mo786b()) {
                        m20322s(interfaceC4366i2);
                    } else {
                        z14 = true;
                    }
                }
            }
            i14++;
        }
    }

    /* renamed from: s1 */
    public final void m20324s1() throws ExoPlaybackException {
        if (this.f23818A.f23771a.m70501q() || !this.f23858w.m20161t()) {
            return;
        }
        m20276a0();
        m20284d0();
        m20287e0();
        m20282c0();
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01a4  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m20325t() throws androidx.media3.exoplayer.ExoPlaybackException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.C4346g1.m20325t():void");
    }

    /* renamed from: t0 */
    public final void m20326t0() throws ExoPlaybackException {
        int i14;
        float f14 = this.f23853r.mo19799e().f84716a;
        C4381m1 c4381m1M20854s = this.f23857v.m20854s();
        boolean z14 = true;
        for (C4381m1 c4381m1M20853r = this.f23857v.m20853r(); c4381m1M20853r != null && c4381m1M20853r.f24189d; c4381m1M20853r = c4381m1M20853r.m20611j()) {
            C81582e0 c81582e0M20622v = c4381m1M20853r.m20622v(f14, this.f23818A.f23771a);
            if (!c81582e0M20622v.m258321a(c4381m1M20853r.m20616o())) {
                if (z14) {
                    C4381m1 c4381m1M20853r2 = this.f23857v.m20853r();
                    boolean zM20829C = this.f23857v.m20829C(c4381m1M20853r2);
                    boolean[] zArr = new boolean[this.f23839d.length];
                    long jM20604b = c4381m1M20853r2.m20604b(c81582e0M20622v, this.f23818A.f23788r, zM20829C, zArr);
                    C4343f2 c4343f2 = this.f23818A;
                    boolean z15 = (c4343f2.f23775e == 4 || jM20604b == c4343f2.f23788r) ? false : true;
                    C4343f2 c4343f22 = this.f23818A;
                    i14 = 4;
                    this.f23818A = m20257P(c4343f22.f23772b, jM20604b, c4343f22.f23773c, c4343f22.f23774d, z15, 5);
                    if (z15) {
                        m20338x0(jM20604b);
                    }
                    boolean[] zArr2 = new boolean[this.f23839d.length];
                    int i15 = 0;
                    while (true) {
                        InterfaceC4366i2[] interfaceC4366i2Arr = this.f23839d;
                        if (i15 >= interfaceC4366i2Arr.length) {
                            break;
                        }
                        InterfaceC4366i2 interfaceC4366i2 = interfaceC4366i2Arr[i15];
                        boolean zM20222U = m20222U(interfaceC4366i2);
                        zArr2[i15] = zM20222U;
                        InterfaceC74776c0 interfaceC74776c0 = c4381m1M20853r2.f24188c[i15];
                        if (zM20222U) {
                            if (interfaceC74776c0 != interfaceC4366i2.mo19963g()) {
                                m20322s(interfaceC4366i2);
                            } else if (zArr[i15]) {
                                interfaceC4366i2.mo19973w(this.f23833P);
                            }
                        }
                        i15++;
                    }
                    m20334w(zArr2, this.f23833P);
                } else {
                    i14 = 4;
                    this.f23857v.m20829C(c4381m1M20853r);
                    if (c4381m1M20853r.f24189d) {
                        c4381m1M20853r.m20603a(c81582e0M20622v, Math.max(c4381m1M20853r.f24191f.f24329b, c4381m1M20853r.m20625y(this.f23833P)), false);
                    }
                }
                m20247K(true);
                if (this.f23818A.f23775e != i14) {
                    m20270X();
                    m20327t1();
                    this.f23846k.mo19104j(2);
                    return;
                }
                return;
            }
            if (c4381m1M20853r == c4381m1M20854s) {
                z14 = false;
            }
        }
    }

    /* renamed from: t1 */
    public final void m20327t1() throws ExoPlaybackException {
        C4381m1 c4381m1M20853r = this.f23857v.m20853r();
        if (c4381m1M20853r == null) {
            return;
        }
        long jMo21071i = c4381m1M20853r.f24189d ? c4381m1M20853r.f24186a.mo21071i() : -9223372036854775807L;
        if (jMo21071i != -9223372036854775807L) {
            if (!c4381m1M20853r.m20618q()) {
                this.f23857v.m20829C(c4381m1M20853r);
                m20247K(false);
                m20270X();
            }
            m20338x0(jMo21071i);
            if (jMo21071i != this.f23818A.f23788r) {
                C4343f2 c4343f2 = this.f23818A;
                long j14 = jMo21071i;
                this.f23818A = m20257P(c4343f2.f23772b, j14, c4343f2.f23773c, j14, true, 5);
            }
        } else {
            long jM20547i = this.f23853r.m20547i(c4381m1M20853r != this.f23857v.m20854s());
            this.f23833P = jM20547i;
            long jM20625y = c4381m1M20853r.m20625y(jM20547i);
            m20274Z(this.f23818A.f23788r, jM20625y);
            if (this.f23853r.mo19808m()) {
                C4343f2 c4343f22 = this.f23818A;
                this.f23818A = m20257P(c4343f22.f23772b, jM20625y, c4343f22.f23773c, jM20625y, true, 6);
            } else {
                this.f23818A.m20206o(jM20625y);
            }
        }
        this.f23818A.f23786p = this.f23857v.m20847l().m20610i();
        this.f23818A.f23787q = m20239G();
        C4343f2 c4343f23 = this.f23818A;
        if (c4343f23.f23782l && c4343f23.f23775e == 3 && m20302k1(c4343f23.f23771a, c4343f23.f23772b) && this.f23818A.f23784n.f84716a == 1.0f) {
            float fMo20208a = this.f23859x.mo20208a(m20231A(), m20239G());
            if (this.f23853r.mo19799e().f84716a != fMo20208a) {
                m20260Q0(this.f23818A.f23784n.m70770b(fMo20208a));
                m20253N(this.f23818A.f23784n, this.f23853r.mo19799e().f84716a, false, false);
            }
        }
    }

    /* renamed from: u */
    public final void m20328u(int i14, boolean z14, long j14) throws ExoPlaybackException {
        InterfaceC4366i2 interfaceC4366i2 = this.f23839d[i14];
        if (m20222U(interfaceC4366i2)) {
            return;
        }
        C4381m1 c4381m1M20854s = this.f23857v.m20854s();
        boolean z15 = c4381m1M20854s == this.f23857v.m20853r();
        C81582e0 c81582e0M20616o = c4381m1M20854s.m20616o();
        C4374k2 c4374k2 = c81582e0M20616o.f337217b[i14];
        C4165a[] c4165aArrM20217B = m20217B(c81582e0M20616o.f337218c[i14]);
        boolean z16 = m20297i1() && this.f23818A.f23775e == 3;
        boolean z17 = !z14 && z16;
        this.f23831N++;
        this.f23840e.add(interfaceC4366i2);
        interfaceC4366i2.mo19942B(c4374k2, c4165aArrM20217B, c4381m1M20854s.f24188c[i14], this.f23833P, z17, z15, j14, c4381m1M20854s.m20613l(), c4381m1M20854s.f24191f.f24328a);
        interfaceC4366i2.mo790n(11, new a());
        this.f23853r.m20542b(interfaceC4366i2);
        if (z16) {
            interfaceC4366i2.start();
        }
    }

    /* renamed from: u0 */
    public final void m20329u0() throws ExoPlaybackException {
        m20326t0();
        m20240G0(true);
    }

    /* renamed from: u1 */
    public final void m20330u1(AbstractC23998b0 abstractC23998b0, InterfaceC4434l.b bVar, AbstractC23998b0 abstractC23998b02, InterfaceC4434l.b bVar2, long j14, boolean z14) throws ExoPlaybackException {
        if (!m20302k1(abstractC23998b0, bVar)) {
            C24026w c24026w = bVar.m21155b() ? C24026w.f84712d : this.f23818A.f23784n;
            if (this.f23853r.mo19799e().equals(c24026w)) {
                return;
            }
            m20260Q0(c24026w);
            m20253N(this.f23818A.f23784n, c24026w.f84716a, false, false);
            return;
        }
        abstractC23998b0.m70500n(abstractC23998b0.mo19575h(bVar.f24597a, this.f23850o).f84271c, this.f23849n);
        this.f23859x.mo20210c((C24023t.g) C4197k0.m19260i(this.f23849n.f84303k));
        if (j14 != -9223372036854775807L) {
            this.f23859x.mo20212e(m20233C(abstractC23998b0, bVar.f24597a, j14));
            return;
        }
        if (!C4197k0.m19242c(!abstractC23998b02.m70501q() ? abstractC23998b02.m70500n(abstractC23998b02.mo19575h(bVar2.f24597a, this.f23850o).f84271c, this.f23849n).f84293a : null, this.f23849n.f84293a) || z14) {
            this.f23859x.mo20212e(-9223372036854775807L);
        }
    }

    /* renamed from: v */
    public final void m20331v() throws ExoPlaybackException {
        m20334w(new boolean[this.f23839d.length], this.f23857v.m20854s().m20614m());
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a2 A[PHI: r5 r6 r8
  0x00a2: PHI (r5v3 androidx.media3.exoplayer.source.l$b) = (r5v2 androidx.media3.exoplayer.source.l$b), (r5v6 androidx.media3.exoplayer.source.l$b) binds: [B:28:0x0078, B:30:0x009d] A[DONT_GENERATE, DONT_INLINE]
  0x00a2: PHI (r6v2 long) = (r6v1 long), (r6v9 long) binds: [B:28:0x0078, B:30:0x009d] A[DONT_GENERATE, DONT_INLINE]
  0x00a2: PHI (r8v3 long) = (r8v2 long), (r8v8 long) binds: [B:28:0x0078, B:30:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e9 A[PHI: r0
  0x00e9: PHI (r0v10 e5.b0) = (r0v9 e5.b0), (r0v9 e5.b0), (r0v19 e5.b0), (r0v19 e5.b0) binds: [B:34:0x00af, B:36:0x00b3, B:38:0x00c4, B:40:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: v0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m20332v0(boolean r33, boolean r34, boolean r35, boolean r36) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.C4346g1.m20332v0(boolean, boolean, boolean, boolean):void");
    }

    /* renamed from: v1 */
    public final void m20333v1(boolean z14, boolean z15) {
        this.f23823F = z14;
        this.f23824G = z15 ? -9223372036854775807L : this.f23855t.elapsedRealtime();
    }

    /* renamed from: w */
    public final void m20334w(boolean[] zArr, long j14) throws ExoPlaybackException {
        C4381m1 c4381m1M20854s = this.f23857v.m20854s();
        C81582e0 c81582e0M20616o = c4381m1M20854s.m20616o();
        for (int i14 = 0; i14 < this.f23839d.length; i14++) {
            if (!c81582e0M20616o.m258323c(i14) && this.f23840e.remove(this.f23839d[i14])) {
                this.f23839d[i14].reset();
            }
        }
        for (int i15 = 0; i15 < this.f23839d.length; i15++) {
            if (c81582e0M20616o.m258323c(i15)) {
                m20328u(i15, zArr[i15], j14);
            }
        }
        c4381m1M20854s.f24192g = true;
    }

    /* renamed from: w0 */
    public final void m20335w0() {
        C4381m1 c4381m1M20853r = this.f23857v.m20853r();
        this.f23822E = c4381m1M20853r != null && c4381m1M20853r.f24191f.f24335h && this.f23821D;
    }

    /* renamed from: w1 */
    public final void m20336w1(float f14) {
        for (C4381m1 c4381m1M20853r = this.f23857v.m20853r(); c4381m1M20853r != null; c4381m1M20853r = c4381m1M20853r.m20611j()) {
            for (InterfaceC81602y interfaceC81602y : c4381m1M20853r.m20616o().f337218c) {
                if (interfaceC81602y != null) {
                    interfaceC81602y.mo21202q(f14);
                }
            }
        }
    }

    /* renamed from: x */
    public final void m20337x(InterfaceC4366i2 interfaceC4366i2) {
        if (interfaceC4366i2.getState() == 2) {
            interfaceC4366i2.stop();
        }
    }

    /* renamed from: x0 */
    public final void m20338x0(long j14) throws ExoPlaybackException {
        C4381m1 c4381m1M20853r = this.f23857v.m20853r();
        long jM20626z = c4381m1M20853r == null ? j14 + 1000000000000L : c4381m1M20853r.m20626z(j14);
        this.f23833P = jM20626z;
        this.f23853r.m20543c(jM20626z);
        for (InterfaceC4366i2 interfaceC4366i2 : this.f23839d) {
            if (m20222U(interfaceC4366i2)) {
                interfaceC4366i2.mo19973w(this.f23833P);
            }
        }
        m20294h0();
    }

    /* renamed from: x1 */
    public final synchronized void m20339x1(InterfaceC52616x<Boolean> interfaceC52616x, long j14) {
        long jElapsedRealtime = this.f23855t.elapsedRealtime() + j14;
        boolean z14 = false;
        while (!interfaceC52616x.get().booleanValue() && j14 > 0) {
            try {
                this.f23855t.mo19088a();
                wait(j14);
            } catch (InterruptedException unused) {
                z14 = true;
            }
            j14 = jElapsedRealtime - this.f23855t.elapsedRealtime();
        }
        if (z14) {
            Thread.currentThread().interrupt();
        }
    }

    /* renamed from: y */
    public void m20340y(long j14) {
        this.f23837T = j14;
    }

    /* renamed from: z */
    public final AbstractC55507l0<Metadata> m20341z(InterfaceC81602y[] interfaceC81602yArr) {
        AbstractC55507l0.a aVar = new AbstractC55507l0.a();
        boolean z14 = false;
        for (InterfaceC81602y interfaceC81602y : interfaceC81602yArr) {
            if (interfaceC81602y != null) {
                Metadata metadata = interfaceC81602y.mo21200o(0).f22774j;
                if (metadata == null) {
                    aVar.mo172869a(new Metadata(new Metadata.Entry[0]));
                } else {
                    aVar.mo172869a(metadata);
                    z14 = true;
                }
            }
        }
        return z14 ? aVar.m172910k() : AbstractC55507l0.m172888A();
    }
}
