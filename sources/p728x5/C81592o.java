package p728x5;

import android.content.Context;
import android.graphics.Point;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.exoplayer.C4374k2;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.InterfaceC4366i2;
import androidx.media3.exoplayer.InterfaceC4370j2;
import androidx.media3.exoplayer.audio.ExecutorC4278i0;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import com.expedia.flights.shared.FlightsConstants;
import com.google.android.gms.location.GeofenceStatusCodes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.RandomAccess;
import mm3.InterfaceC52610r;
import nm3.AbstractC55475b0;
import nm3.AbstractC55496h1;
import nm3.AbstractC55507l0;
import okhttp3.internal.http2.Http2;
import p200e5.AbstractC23998b0;
import p200e5.C23997b;
import p200e5.C24000c0;
import p200e5.C24001d;
import p200e5.C24002d0;
import p200e5.C24004e0;
import p200e5.InterfaceC24009h;
import p632u5.C74788i0;
import p728x5.AbstractC81574a0;
import p728x5.C81573a;
import p728x5.C81592o;
import p728x5.InterfaceC81602y;
import qm3.C62655e;

/* compiled from: DefaultTrackSelector.java */
/* renamed from: x5.o */
/* loaded from: classes.dex */
public class C81592o extends AbstractC81574a0 implements InterfaceC4370j2.a {

    /* renamed from: k */
    public static final AbstractC55496h1<Integer> f337230k = AbstractC55496h1.m172847b(new Comparator() { // from class: x5.d
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C81592o.m258349v((Integer) obj, (Integer) obj2);
        }
    });

    /* renamed from: l */
    public static final AbstractC55496h1<Integer> f337231l = AbstractC55496h1.m172847b(new Comparator() { // from class: x5.f
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C81592o.m258345r((Integer) obj, (Integer) obj2);
        }
    });

    /* renamed from: d */
    public final Object f337232d;

    /* renamed from: e */
    public final Context f337233e;

    /* renamed from: f */
    public final InterfaceC81602y.b f337234f;

    /* renamed from: g */
    public final boolean f337235g;

    /* renamed from: h */
    public e f337236h;

    /* renamed from: i */
    public g f337237i;

    /* renamed from: j */
    public C24001d f337238j;

    /* compiled from: DefaultTrackSelector.java */
    /* renamed from: x5.o$b */
    public static final class b extends i<b> implements Comparable<b> {

        /* renamed from: h */
        public final int f337239h;

        /* renamed from: i */
        public final boolean f337240i;

        /* renamed from: j */
        public final String f337241j;

        /* renamed from: k */
        public final e f337242k;

        /* renamed from: l */
        public final boolean f337243l;

        /* renamed from: m */
        public final int f337244m;

        /* renamed from: n */
        public final int f337245n;

        /* renamed from: o */
        public final int f337246o;

        /* renamed from: p */
        public final boolean f337247p;

        /* renamed from: q */
        public final boolean f337248q;

        /* renamed from: r */
        public final int f337249r;

        /* renamed from: s */
        public final int f337250s;

        /* renamed from: t */
        public final boolean f337251t;

        /* renamed from: u */
        public final int f337252u;

        /* renamed from: v */
        public final int f337253v;

        /* renamed from: w */
        public final int f337254w;

        /* renamed from: x */
        public final int f337255x;

        /* renamed from: y */
        public final boolean f337256y;

        /* renamed from: z */
        public final boolean f337257z;

        public b(int i14, C24000c0 c24000c0, int i15, e eVar, int i16, boolean z14, InterfaceC52610r<C4165a> interfaceC52610r, int i17) {
            int i18;
            int iM258333I;
            int iM258333I2;
            super(i14, c24000c0, i15);
            this.f337242k = eVar;
            int i19 = eVar.f337294t0 ? 24 : 16;
            this.f337247p = eVar.f337290p0 && (i17 & i19) != 0;
            this.f337241j = C81592o.m258342V(this.f337343g.f22767c);
            this.f337243l = C81592o.m258339Q(i16, false);
            int i24 = 0;
            while (true) {
                i18 = Integer.MAX_VALUE;
                if (i24 >= eVar.f84423n.size()) {
                    iM258333I = 0;
                    i24 = Integer.MAX_VALUE;
                    break;
                } else {
                    iM258333I = C81592o.m258333I(this.f337343g, eVar.f84423n.get(i24), false);
                    if (iM258333I > 0) {
                        break;
                    } else {
                        i24++;
                    }
                }
            }
            this.f337245n = i24;
            this.f337244m = iM258333I;
            this.f337246o = C81592o.m258336M(this.f337343g.f22769e, eVar.f84424o);
            C4165a c4165a = this.f337343g;
            int i25 = c4165a.f22769e;
            this.f337248q = i25 == 0 || (i25 & 1) != 0;
            this.f337251t = (c4165a.f22768d & 1) != 0;
            int i26 = c4165a.f22789y;
            this.f337252u = i26;
            this.f337253v = c4165a.f22790z;
            int i27 = c4165a.f22772h;
            this.f337254w = i27;
            this.f337240i = (i27 == -1 || i27 <= eVar.f84426q) && (i26 == -1 || i26 <= eVar.f84425p) && interfaceC52610r.apply(c4165a);
            String[] strArrM19288r0 = C4197k0.m19288r0();
            int i28 = 0;
            while (true) {
                if (i28 >= strArrM19288r0.length) {
                    iM258333I2 = 0;
                    i28 = Integer.MAX_VALUE;
                    break;
                } else {
                    iM258333I2 = C81592o.m258333I(this.f337343g, strArrM19288r0[i28], false);
                    if (iM258333I2 > 0) {
                        break;
                    } else {
                        i28++;
                    }
                }
            }
            this.f337249r = i28;
            this.f337250s = iM258333I2;
            int i29 = 0;
            while (true) {
                if (i29 < eVar.f84427r.size()) {
                    String str = this.f337343g.f22776l;
                    if (str != null && str.equals(eVar.f84427r.get(i29))) {
                        i18 = i29;
                        break;
                    }
                    i29++;
                } else {
                    break;
                }
            }
            this.f337255x = i18;
            this.f337256y = InterfaceC4370j2.m20564A(i16) == 128;
            this.f337257z = InterfaceC4370j2.m20572t(i16) == 64;
            this.f337239h = m258371m(i16, z14, i19);
        }

        /* renamed from: i */
        public static int m258366i(List<b> list, List<b> list2) {
            return ((b) Collections.max(list)).compareTo((b) Collections.max(list2));
        }

        /* renamed from: l */
        public static AbstractC55507l0<b> m258367l(int i14, C24000c0 c24000c0, e eVar, int[] iArr, boolean z14, InterfaceC52610r<C4165a> interfaceC52610r, int i15) {
            AbstractC55507l0.a aVarM172898s = AbstractC55507l0.m172898s();
            for (int i16 = 0; i16 < c24000c0.f84345a; i16++) {
                aVarM172898s.mo172869a(new b(i14, c24000c0, i16, eVar, iArr[i16], z14, interfaceC52610r, i15));
            }
            return aVarM172898s.m172910k();
        }

        @Override // p728x5.C81592o.i
        /* renamed from: a */
        public int mo258368a() {
            return this.f337239h;
        }

        @Override // java.lang.Comparable
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            AbstractC55496h1 abstractC55496h1Mo172833g = (this.f337240i && this.f337243l) ? C81592o.f337230k : C81592o.f337230k.mo172833g();
            AbstractC55475b0 abstractC55475b0Mo172746g = AbstractC55475b0.m172742k().mo172747h(this.f337243l, bVar.f337243l).mo172746g(Integer.valueOf(this.f337245n), Integer.valueOf(bVar.f337245n), AbstractC55496h1.m172848d().mo172833g()).mo172743d(this.f337244m, bVar.f337244m).mo172743d(this.f337246o, bVar.f337246o).mo172747h(this.f337251t, bVar.f337251t).mo172747h(this.f337248q, bVar.f337248q).mo172746g(Integer.valueOf(this.f337249r), Integer.valueOf(bVar.f337249r), AbstractC55496h1.m172848d().mo172833g()).mo172743d(this.f337250s, bVar.f337250s).mo172747h(this.f337240i, bVar.f337240i).mo172746g(Integer.valueOf(this.f337255x), Integer.valueOf(bVar.f337255x), AbstractC55496h1.m172848d().mo172833g()).mo172746g(Integer.valueOf(this.f337254w), Integer.valueOf(bVar.f337254w), this.f337242k.f84434y ? C81592o.f337230k.mo172833g() : C81592o.f337231l).mo172747h(this.f337256y, bVar.f337256y).mo172747h(this.f337257z, bVar.f337257z).mo172746g(Integer.valueOf(this.f337252u), Integer.valueOf(bVar.f337252u), abstractC55496h1Mo172833g).mo172746g(Integer.valueOf(this.f337253v), Integer.valueOf(bVar.f337253v), abstractC55496h1Mo172833g);
            Integer numValueOf = Integer.valueOf(this.f337254w);
            Integer numValueOf2 = Integer.valueOf(bVar.f337254w);
            if (!C4197k0.m19242c(this.f337241j, bVar.f337241j)) {
                abstractC55496h1Mo172833g = C81592o.f337231l;
            }
            return abstractC55475b0Mo172746g.mo172746g(numValueOf, numValueOf2, abstractC55496h1Mo172833g).mo172749j();
        }

        /* renamed from: m */
        public final int m258371m(int i14, boolean z14, int i15) {
            if (!C81592o.m258339Q(i14, this.f337242k.f337296v0)) {
                return 0;
            }
            if (!this.f337240i && !this.f337242k.f337289o0) {
                return 0;
            }
            e eVar = this.f337242k;
            if (eVar.f84428s.f84440a == 2 && !C81592o.m258343W(eVar, i14, this.f337343g)) {
                return 0;
            }
            if (!C81592o.m258339Q(i14, false) || !this.f337240i || this.f337343g.f22772h == -1) {
                return 1;
            }
            e eVar2 = this.f337242k;
            if (eVar2.f84435z || eVar2.f84434y) {
                return 1;
            }
            return ((!eVar2.f337298x0 && z14) || eVar2.f84428s.f84440a == 2 || (i14 & i15) == 0) ? 1 : 2;
        }

        @Override // p728x5.C81592o.i
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public boolean mo258369b(b bVar) {
            int i14;
            String str;
            int i15;
            if (!this.f337242k.f337292r0 && ((i15 = this.f337343g.f22789y) == -1 || i15 != bVar.f337343g.f22789y)) {
                return false;
            }
            if (!this.f337247p && ((str = this.f337343g.f22776l) == null || !TextUtils.equals(str, bVar.f337343g.f22776l))) {
                return false;
            }
            e eVar = this.f337242k;
            if (!eVar.f337291q0 && ((i14 = this.f337343g.f22790z) == -1 || i14 != bVar.f337343g.f22790z)) {
                return false;
            }
            if (eVar.f337293s0) {
                return true;
            }
            return this.f337256y == bVar.f337256y && this.f337257z == bVar.f337257z;
        }
    }

    /* compiled from: DefaultTrackSelector.java */
    /* renamed from: x5.o$c */
    public static final class c extends i<c> implements Comparable<c> {

        /* renamed from: h */
        public final int f337258h;

        /* renamed from: i */
        public final int f337259i;

        public c(int i14, C24000c0 c24000c0, int i15, e eVar, int i16) {
            super(i14, c24000c0, i15);
            this.f337258h = C81592o.m258339Q(i16, eVar.f337296v0) ? 1 : 0;
            this.f337259i = this.f337343g.m18868c();
        }

        /* renamed from: i */
        public static int m258373i(List<c> list, List<c> list2) {
            return list.get(0).compareTo(list2.get(0));
        }

        /* renamed from: l */
        public static AbstractC55507l0<c> m258374l(int i14, C24000c0 c24000c0, e eVar, int[] iArr) {
            AbstractC55507l0.a aVarM172898s = AbstractC55507l0.m172898s();
            for (int i15 = 0; i15 < c24000c0.f84345a; i15++) {
                aVarM172898s.mo172869a(new c(i14, c24000c0, i15, eVar, iArr[i15]));
            }
            return aVarM172898s.m172910k();
        }

        @Override // p728x5.C81592o.i
        /* renamed from: a */
        public int mo258368a() {
            return this.f337258h;
        }

        @Override // java.lang.Comparable
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            return Integer.compare(this.f337259i, cVar.f337259i);
        }

        @Override // p728x5.C81592o.i
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public boolean mo258369b(c cVar) {
            return false;
        }
    }

    /* compiled from: DefaultTrackSelector.java */
    /* renamed from: x5.o$d */
    public static final class d implements Comparable<d> {

        /* renamed from: d */
        public final boolean f337260d;

        /* renamed from: e */
        public final boolean f337261e;

        public d(C4165a c4165a, int i14) {
            this.f337260d = (c4165a.f22768d & 1) != 0;
            this.f337261e = C81592o.m258339Q(i14, false);
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return AbstractC55475b0.m172742k().mo172747h(this.f337261e, dVar.f337261e).mo172747h(this.f337260d, dVar.f337260d).mo172749j();
        }
    }

    /* compiled from: DefaultTrackSelector.java */
    /* renamed from: x5.o$e */
    public static final class e extends C24004e0 {

        /* renamed from: B0 */
        public static final e f337262B0;

        /* renamed from: C0 */
        @Deprecated
        public static final e f337263C0;

        /* renamed from: D0 */
        public static final String f337264D0;

        /* renamed from: E0 */
        public static final String f337265E0;

        /* renamed from: F0 */
        public static final String f337266F0;

        /* renamed from: G0 */
        public static final String f337267G0;

        /* renamed from: H0 */
        public static final String f337268H0;

        /* renamed from: I0 */
        public static final String f337269I0;

        /* renamed from: J0 */
        public static final String f337270J0;

        /* renamed from: K0 */
        public static final String f337271K0;

        /* renamed from: L0 */
        public static final String f337272L0;

        /* renamed from: M0 */
        public static final String f337273M0;

        /* renamed from: N0 */
        public static final String f337274N0;

        /* renamed from: O0 */
        public static final String f337275O0;

        /* renamed from: P0 */
        public static final String f337276P0;

        /* renamed from: Q0 */
        public static final String f337277Q0;

        /* renamed from: R0 */
        public static final String f337278R0;

        /* renamed from: S0 */
        public static final String f337279S0;

        /* renamed from: T0 */
        public static final String f337280T0;

        /* renamed from: U0 */
        public static final String f337281U0;

        /* renamed from: V0 */
        public static final String f337282V0;

        /* renamed from: W0 */
        @Deprecated
        public static final InterfaceC24009h<e> f337283W0;

        /* renamed from: A0 */
        public final SparseBooleanArray f337284A0;

        /* renamed from: k0 */
        public final boolean f337285k0;

        /* renamed from: l0 */
        public final boolean f337286l0;

        /* renamed from: m0 */
        public final boolean f337287m0;

        /* renamed from: n0 */
        public final boolean f337288n0;

        /* renamed from: o0 */
        public final boolean f337289o0;

        /* renamed from: p0 */
        public final boolean f337290p0;

        /* renamed from: q0 */
        public final boolean f337291q0;

        /* renamed from: r0 */
        public final boolean f337292r0;

        /* renamed from: s0 */
        public final boolean f337293s0;

        /* renamed from: t0 */
        public final boolean f337294t0;

        /* renamed from: u0 */
        public final boolean f337295u0;

        /* renamed from: v0 */
        public final boolean f337296v0;

        /* renamed from: w0 */
        public final boolean f337297w0;

        /* renamed from: x0 */
        public final boolean f337298x0;

        /* renamed from: y0 */
        public final boolean f337299y0;

        /* renamed from: z0 */
        public final SparseArray<Map<C74788i0, f>> f337300z0;

        /* compiled from: DefaultTrackSelector.java */
        /* renamed from: x5.o$e$a */
        public static final class a extends C24004e0.c {

            /* renamed from: C */
            public boolean f337301C;

            /* renamed from: D */
            public boolean f337302D;

            /* renamed from: E */
            public boolean f337303E;

            /* renamed from: F */
            public boolean f337304F;

            /* renamed from: G */
            public boolean f337305G;

            /* renamed from: H */
            public boolean f337306H;

            /* renamed from: I */
            public boolean f337307I;

            /* renamed from: J */
            public boolean f337308J;

            /* renamed from: K */
            public boolean f337309K;

            /* renamed from: L */
            public boolean f337310L;

            /* renamed from: M */
            public boolean f337311M;

            /* renamed from: N */
            public boolean f337312N;

            /* renamed from: O */
            public boolean f337313O;

            /* renamed from: P */
            public boolean f337314P;

            /* renamed from: Q */
            public boolean f337315Q;

            /* renamed from: R */
            public final SparseArray<Map<C74788i0, f>> f337316R;

            /* renamed from: S */
            public final SparseBooleanArray f337317S;

            /* renamed from: g0 */
            public static SparseArray<Map<C74788i0, f>> m258405g0(SparseArray<Map<C74788i0, f>> sparseArray) {
                SparseArray<Map<C74788i0, f>> sparseArray2 = new SparseArray<>();
                for (int i14 = 0; i14 < sparseArray.size(); i14++) {
                    sparseArray2.put(sparseArray.keyAt(i14), new HashMap(sparseArray.valueAt(i14)));
                }
                return sparseArray2;
            }

            @Override // p200e5.C24004e0.c
            /* renamed from: e0, reason: merged with bridge method [inline-methods] */
            public e mo70589C() {
                return new e(this);
            }

            @Override // p200e5.C24004e0.c
            /* renamed from: f0, reason: merged with bridge method [inline-methods] */
            public a mo70590D(int i14) {
                super.mo70590D(i14);
                return this;
            }

            /* renamed from: h0 */
            public final void m258408h0() {
                this.f337301C = true;
                this.f337302D = false;
                this.f337303E = true;
                this.f337304F = false;
                this.f337305G = true;
                this.f337306H = false;
                this.f337307I = false;
                this.f337308J = false;
                this.f337309K = false;
                this.f337310L = true;
                this.f337311M = true;
                this.f337312N = true;
                this.f337313O = false;
                this.f337314P = true;
                this.f337315Q = false;
            }

            /* renamed from: i0 */
            public a m258409i0(C24004e0 c24004e0) {
                super.m70592F(c24004e0);
                return this;
            }

            @Override // p200e5.C24004e0.c
            /* renamed from: j0, reason: merged with bridge method [inline-methods] */
            public a mo70593G(int i14) {
                super.mo70593G(i14);
                return this;
            }

            @Override // p200e5.C24004e0.c
            /* renamed from: k0, reason: merged with bridge method [inline-methods] */
            public a mo70594H(C24002d0 c24002d0) {
                super.mo70594H(c24002d0);
                return this;
            }

            @Override // p200e5.C24004e0.c
            /* renamed from: l0, reason: merged with bridge method [inline-methods] */
            public a mo70595I(Context context) {
                super.mo70595I(context);
                return this;
            }

            @Override // p200e5.C24004e0.c
            /* renamed from: m0, reason: merged with bridge method [inline-methods] */
            public a mo70597K(int i14, boolean z14) {
                super.mo70597K(i14, z14);
                return this;
            }

            @Override // p200e5.C24004e0.c
            /* renamed from: n0, reason: merged with bridge method [inline-methods] */
            public a mo70598L(int i14, int i15, boolean z14) {
                super.mo70598L(i14, i15, z14);
                return this;
            }

            @Override // p200e5.C24004e0.c
            /* renamed from: o0, reason: merged with bridge method [inline-methods] */
            public a mo70599M(Context context, boolean z14) {
                super.mo70599M(context, z14);
                return this;
            }

            @Deprecated
            public a() {
                this.f337316R = new SparseArray<>();
                this.f337317S = new SparseBooleanArray();
                m258408h0();
            }

            public a(Context context) {
                super(context);
                this.f337316R = new SparseArray<>();
                this.f337317S = new SparseBooleanArray();
                m258408h0();
            }

            public a(e eVar) {
                super(eVar);
                this.f337301C = eVar.f337285k0;
                this.f337302D = eVar.f337286l0;
                this.f337303E = eVar.f337287m0;
                this.f337304F = eVar.f337288n0;
                this.f337305G = eVar.f337289o0;
                this.f337306H = eVar.f337290p0;
                this.f337307I = eVar.f337291q0;
                this.f337308J = eVar.f337292r0;
                this.f337309K = eVar.f337293s0;
                this.f337310L = eVar.f337294t0;
                this.f337311M = eVar.f337295u0;
                this.f337312N = eVar.f337296v0;
                this.f337313O = eVar.f337297w0;
                this.f337314P = eVar.f337298x0;
                this.f337315Q = eVar.f337299y0;
                this.f337316R = m258405g0(eVar.f337300z0);
                this.f337317S = eVar.f337284A0.clone();
            }
        }

        static {
            e eVarMo70589C = new a().mo70589C();
            f337262B0 = eVarMo70589C;
            f337263C0 = eVarMo70589C;
            f337264D0 = C4197k0.m19193E0(1000);
            f337265E0 = C4197k0.m19193E0(1001);
            f337266F0 = C4197k0.m19193E0(1002);
            f337267G0 = C4197k0.m19193E0(1003);
            f337268H0 = C4197k0.m19193E0(GeofenceStatusCodes.GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION);
            f337269I0 = C4197k0.m19193E0(1005);
            f337270J0 = C4197k0.m19193E0(1006);
            f337271K0 = C4197k0.m19193E0(1007);
            f337272L0 = C4197k0.m19193E0(1008);
            f337273M0 = C4197k0.m19193E0(1009);
            f337274N0 = C4197k0.m19193E0(1010);
            f337275O0 = C4197k0.m19193E0(1011);
            f337276P0 = C4197k0.m19193E0(1012);
            f337277Q0 = C4197k0.m19193E0(1013);
            f337278R0 = C4197k0.m19193E0(1014);
            f337279S0 = C4197k0.m19193E0(1015);
            f337280T0 = C4197k0.m19193E0(1016);
            f337281U0 = C4197k0.m19193E0(1017);
            f337282V0 = C4197k0.m19193E0(1018);
            f337283W0 = new C23997b();
        }

        /* renamed from: d */
        public static boolean m258380d(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() != size) {
                return false;
            }
            for (int i14 = 0; i14 < size; i14++) {
                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i14)) < 0) {
                    return false;
                }
            }
            return true;
        }

        /* renamed from: e */
        public static boolean m258381e(SparseArray<Map<C74788i0, f>> sparseArray, SparseArray<Map<C74788i0, f>> sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i14 = 0; i14 < size; i14++) {
                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i14));
                if (iIndexOfKey < 0 || !m258382f(sparseArray.valueAt(i14), sparseArray2.valueAt(iIndexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        /* renamed from: f */
        public static boolean m258382f(Map<C74788i0, f> map, Map<C74788i0, f> map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry<C74788i0, f> entry : map.entrySet()) {
                C74788i0 key = entry.getKey();
                if (!map2.containsKey(key) || !C4197k0.m19242c(entry.getValue(), map2.get(key))) {
                    return false;
                }
            }
            return true;
        }

        /* renamed from: h */
        public static e m258383h(Context context) {
            return new a(context).mo70589C();
        }

        @Override // p200e5.C24004e0
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && e.class == obj.getClass()) {
                e eVar = (e) obj;
                if (super.equals(eVar) && this.f337285k0 == eVar.f337285k0 && this.f337286l0 == eVar.f337286l0 && this.f337287m0 == eVar.f337287m0 && this.f337288n0 == eVar.f337288n0 && this.f337289o0 == eVar.f337289o0 && this.f337290p0 == eVar.f337290p0 && this.f337291q0 == eVar.f337291q0 && this.f337292r0 == eVar.f337292r0 && this.f337293s0 == eVar.f337293s0 && this.f337294t0 == eVar.f337294t0 && this.f337295u0 == eVar.f337295u0 && this.f337296v0 == eVar.f337296v0 && this.f337297w0 == eVar.f337297w0 && this.f337298x0 == eVar.f337298x0 && this.f337299y0 == eVar.f337299y0 && m258380d(this.f337284A0, eVar.f337284A0) && m258381e(this.f337300z0, eVar.f337300z0)) {
                    return true;
                }
            }
            return false;
        }

        @Override // p200e5.C24004e0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public a mo70556a() {
            return new a();
        }

        @Override // p200e5.C24004e0
        public int hashCode() {
            return ((((((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.f337285k0 ? 1 : 0)) * 31) + (this.f337286l0 ? 1 : 0)) * 31) + (this.f337287m0 ? 1 : 0)) * 31) + (this.f337288n0 ? 1 : 0)) * 31) + (this.f337289o0 ? 1 : 0)) * 31) + (this.f337290p0 ? 1 : 0)) * 31) + (this.f337291q0 ? 1 : 0)) * 31) + (this.f337292r0 ? 1 : 0)) * 31) + (this.f337293s0 ? 1 : 0)) * 31) + (this.f337294t0 ? 1 : 0)) * 31) + (this.f337295u0 ? 1 : 0)) * 31) + (this.f337296v0 ? 1 : 0)) * 31) + (this.f337297w0 ? 1 : 0)) * 31) + (this.f337298x0 ? 1 : 0)) * 31) + (this.f337299y0 ? 1 : 0);
        }

        /* renamed from: i */
        public boolean m258385i(int i14) {
            return this.f337284A0.get(i14);
        }

        @Deprecated
        /* renamed from: j */
        public f m258386j(int i14, C74788i0 c74788i0) {
            Map<C74788i0, f> map = this.f337300z0.get(i14);
            if (map != null) {
                return map.get(c74788i0);
            }
            return null;
        }

        @Deprecated
        /* renamed from: k */
        public boolean m258387k(int i14, C74788i0 c74788i0) {
            Map<C74788i0, f> map = this.f337300z0.get(i14);
            return map != null && map.containsKey(c74788i0);
        }

        public e(a aVar) {
            super(aVar);
            this.f337285k0 = aVar.f337301C;
            this.f337286l0 = aVar.f337302D;
            this.f337287m0 = aVar.f337303E;
            this.f337288n0 = aVar.f337304F;
            this.f337289o0 = aVar.f337305G;
            this.f337290p0 = aVar.f337306H;
            this.f337291q0 = aVar.f337307I;
            this.f337292r0 = aVar.f337308J;
            this.f337293s0 = aVar.f337309K;
            this.f337294t0 = aVar.f337310L;
            this.f337295u0 = aVar.f337311M;
            this.f337296v0 = aVar.f337312N;
            this.f337297w0 = aVar.f337313O;
            this.f337298x0 = aVar.f337314P;
            this.f337299y0 = aVar.f337315Q;
            this.f337300z0 = aVar.f337316R;
            this.f337284A0 = aVar.f337317S;
        }
    }

    /* compiled from: DefaultTrackSelector.java */
    /* renamed from: x5.o$f */
    public static final class f {

        /* renamed from: d */
        public static final String f337318d = C4197k0.m19193E0(0);

        /* renamed from: e */
        public static final String f337319e = C4197k0.m19193E0(1);

        /* renamed from: f */
        public static final String f337320f = C4197k0.m19193E0(2);

        /* renamed from: g */
        @Deprecated
        public static final InterfaceC24009h<f> f337321g = new C23997b();

        /* renamed from: a */
        public final int f337322a;

        /* renamed from: b */
        public final int[] f337323b;

        /* renamed from: c */
        public final int f337324c;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && f.class == obj.getClass()) {
                f fVar = (f) obj;
                if (this.f337322a == fVar.f337322a && Arrays.equals(this.f337323b, fVar.f337323b) && this.f337324c == fVar.f337324c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((this.f337322a * 31) + Arrays.hashCode(this.f337323b)) * 31) + this.f337324c;
        }
    }

    /* compiled from: DefaultTrackSelector.java */
    /* renamed from: x5.o$g */
    public static class g {

        /* renamed from: a */
        public final Spatializer f337325a;

        /* renamed from: b */
        public final boolean f337326b;

        /* renamed from: c */
        public Handler f337327c;

        /* renamed from: d */
        public Spatializer$OnSpatializerStateChangedListener f337328d;

        /* compiled from: DefaultTrackSelector.java */
        /* renamed from: x5.o$g$a */
        public class a implements Spatializer$OnSpatializerStateChangedListener {

            /* renamed from: a */
            public final /* synthetic */ C81592o f337329a;

            public a(C81592o c81592o) {
                this.f337329a = c81592o;
            }

            public void onSpatializerAvailableChanged(Spatializer spatializer, boolean z14) {
                this.f337329a.m258356T();
            }

            public void onSpatializerEnabledChanged(Spatializer spatializer, boolean z14) {
                this.f337329a.m258356T();
            }
        }

        public g(Spatializer spatializer) {
            this.f337325a = spatializer;
            this.f337326b = spatializer.getImmersiveAudioLevel() != 0;
        }

        /* renamed from: g */
        public static g m258416g(Context context) {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager == null) {
                return null;
            }
            return new g(audioManager.getSpatializer());
        }

        /* renamed from: a */
        public boolean m258417a(C24001d c24001d, C4165a c4165a) throws IllegalArgumentException {
            AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(C4197k0.m19208M(("audio/eac3-joc".equals(c4165a.f22776l) && c4165a.f22789y == 16) ? 12 : c4165a.f22789y));
            int i14 = c4165a.f22790z;
            if (i14 != -1) {
                channelMask.setSampleRate(i14);
            }
            return this.f337325a.canBeSpatialized(c24001d.m70550a().f84363a, channelMask.build());
        }

        /* renamed from: b */
        public void m258418b(C81592o c81592o, Looper looper) {
            if (this.f337328d == null && this.f337327c == null) {
                this.f337328d = new a(c81592o);
                Handler handler = new Handler(looper);
                this.f337327c = handler;
                Spatializer spatializer = this.f337325a;
                Objects.requireNonNull(handler);
                spatializer.addOnSpatializerStateChangedListener(new ExecutorC4278i0(handler), this.f337328d);
            }
        }

        /* renamed from: c */
        public boolean m258419c() {
            return this.f337325a.isAvailable();
        }

        /* renamed from: d */
        public boolean m258420d() {
            return this.f337325a.isEnabled();
        }

        /* renamed from: e */
        public boolean m258421e() {
            return this.f337326b;
        }

        /* renamed from: f */
        public void m258422f() {
            Spatializer$OnSpatializerStateChangedListener spatializer$OnSpatializerStateChangedListener = this.f337328d;
            if (spatializer$OnSpatializerStateChangedListener == null || this.f337327c == null) {
                return;
            }
            this.f337325a.removeOnSpatializerStateChangedListener(spatializer$OnSpatializerStateChangedListener);
            ((Handler) C4197k0.m19260i(this.f337327c)).removeCallbacksAndMessages(null);
            this.f337327c = null;
            this.f337328d = null;
        }
    }

    /* compiled from: DefaultTrackSelector.java */
    /* renamed from: x5.o$h */
    public static final class h extends i<h> implements Comparable<h> {

        /* renamed from: h */
        public final int f337331h;

        /* renamed from: i */
        public final boolean f337332i;

        /* renamed from: j */
        public final boolean f337333j;

        /* renamed from: k */
        public final boolean f337334k;

        /* renamed from: l */
        public final int f337335l;

        /* renamed from: m */
        public final int f337336m;

        /* renamed from: n */
        public final int f337337n;

        /* renamed from: o */
        public final int f337338o;

        /* renamed from: p */
        public final boolean f337339p;

        public h(int i14, C24000c0 c24000c0, int i15, e eVar, int i16, String str) {
            int iM258333I;
            super(i14, c24000c0, i15);
            int i17 = 0;
            this.f337332i = C81592o.m258339Q(i16, false);
            int i18 = this.f337343g.f22768d & (~eVar.f84431v);
            this.f337333j = (i18 & 1) != 0;
            this.f337334k = (i18 & 2) != 0;
            AbstractC55507l0<String> abstractC55507l0M172889B = eVar.f84429t.isEmpty() ? AbstractC55507l0.m172889B("") : eVar.f84429t;
            int i19 = 0;
            while (true) {
                if (i19 >= abstractC55507l0M172889B.size()) {
                    i19 = Integer.MAX_VALUE;
                    iM258333I = 0;
                    break;
                } else {
                    iM258333I = C81592o.m258333I(this.f337343g, abstractC55507l0M172889B.get(i19), eVar.f84432w);
                    if (iM258333I > 0) {
                        break;
                    } else {
                        i19++;
                    }
                }
            }
            this.f337335l = i19;
            this.f337336m = iM258333I;
            int iM258336M = C81592o.m258336M(this.f337343g.f22769e, eVar.f84430u);
            this.f337337n = iM258336M;
            this.f337339p = (this.f337343g.f22769e & 1088) != 0;
            int iM258333I2 = C81592o.m258333I(this.f337343g, str, C81592o.m258342V(str) == null);
            this.f337338o = iM258333I2;
            boolean z14 = iM258333I > 0 || (eVar.f84429t.isEmpty() && iM258336M > 0) || this.f337333j || (this.f337334k && iM258333I2 > 0);
            if (C81592o.m258339Q(i16, eVar.f337296v0) && z14) {
                i17 = 1;
            }
            this.f337331h = i17;
        }

        /* renamed from: i */
        public static int m258423i(List<h> list, List<h> list2) {
            return list.get(0).compareTo(list2.get(0));
        }

        /* renamed from: l */
        public static AbstractC55507l0<h> m258424l(int i14, C24000c0 c24000c0, e eVar, int[] iArr, String str) {
            AbstractC55507l0.a aVarM172898s = AbstractC55507l0.m172898s();
            for (int i15 = 0; i15 < c24000c0.f84345a; i15++) {
                aVarM172898s.mo172869a(new h(i14, c24000c0, i15, eVar, iArr[i15], str));
            }
            return aVarM172898s.m172910k();
        }

        @Override // p728x5.C81592o.i
        /* renamed from: a */
        public int mo258368a() {
            return this.f337331h;
        }

        @Override // java.lang.Comparable
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public int compareTo(h hVar) {
            AbstractC55475b0 abstractC55475b0Mo172743d = AbstractC55475b0.m172742k().mo172747h(this.f337332i, hVar.f337332i).mo172746g(Integer.valueOf(this.f337335l), Integer.valueOf(hVar.f337335l), AbstractC55496h1.m172848d().mo172833g()).mo172743d(this.f337336m, hVar.f337336m).mo172743d(this.f337337n, hVar.f337337n).mo172747h(this.f337333j, hVar.f337333j).mo172746g(Boolean.valueOf(this.f337334k), Boolean.valueOf(hVar.f337334k), this.f337336m == 0 ? AbstractC55496h1.m172848d() : AbstractC55496h1.m172848d().mo172833g()).mo172743d(this.f337338o, hVar.f337338o);
            if (this.f337337n == 0) {
                abstractC55475b0Mo172743d = abstractC55475b0Mo172743d.mo172748i(this.f337339p, hVar.f337339p);
            }
            return abstractC55475b0Mo172743d.mo172749j();
        }

        @Override // p728x5.C81592o.i
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public boolean mo258369b(h hVar) {
            return false;
        }
    }

    /* compiled from: DefaultTrackSelector.java */
    /* renamed from: x5.o$i */
    public static abstract class i<T extends i<T>> {

        /* renamed from: d */
        public final int f337340d;

        /* renamed from: e */
        public final C24000c0 f337341e;

        /* renamed from: f */
        public final int f337342f;

        /* renamed from: g */
        public final C4165a f337343g;

        /* compiled from: DefaultTrackSelector.java */
        /* renamed from: x5.o$i$a */
        public interface a<T extends i<T>> {
            /* renamed from: a */
            List<T> mo258324a(int i14, C24000c0 c24000c0, int[] iArr);
        }

        public i(int i14, C24000c0 c24000c0, int i15) {
            this.f337340d = i14;
            this.f337341e = c24000c0;
            this.f337342f = i15;
            this.f337343g = c24000c0.m70547a(i15);
        }

        /* renamed from: a */
        public abstract int mo258368a();

        /* renamed from: b */
        public abstract boolean mo258369b(T t14);
    }

    /* compiled from: DefaultTrackSelector.java */
    /* renamed from: x5.o$j */
    public static final class j extends i<j> {

        /* renamed from: h */
        public final boolean f337344h;

        /* renamed from: i */
        public final e f337345i;

        /* renamed from: j */
        public final boolean f337346j;

        /* renamed from: k */
        public final boolean f337347k;

        /* renamed from: l */
        public final int f337348l;

        /* renamed from: m */
        public final int f337349m;

        /* renamed from: n */
        public final int f337350n;

        /* renamed from: o */
        public final int f337351o;

        /* renamed from: p */
        public final boolean f337352p;

        /* renamed from: q */
        public final boolean f337353q;

        /* renamed from: r */
        public final int f337354r;

        /* renamed from: s */
        public final boolean f337355s;

        /* renamed from: t */
        public final boolean f337356t;

        /* renamed from: u */
        public final int f337357u;

        /* JADX WARN: Removed duplicated region for block: B:31:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0079  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public j(int r5, p200e5.C24000c0 r6, int r7, p728x5.C81592o.e r8, int r9, int r10, boolean r11) {
            /*
                Method dump skipped, instructions count: 246
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p728x5.C81592o.j.<init>(int, e5.c0, int, x5.o$e, int, int, boolean):void");
        }

        /* renamed from: l */
        public static int m258429l(j jVar, j jVar2) {
            AbstractC55475b0 abstractC55475b0Mo172747h = AbstractC55475b0.m172742k().mo172747h(jVar.f337347k, jVar2.f337347k).mo172743d(jVar.f337351o, jVar2.f337351o).mo172747h(jVar.f337352p, jVar2.f337352p).mo172747h(jVar.f337344h, jVar2.f337344h).mo172747h(jVar.f337346j, jVar2.f337346j).mo172746g(Integer.valueOf(jVar.f337350n), Integer.valueOf(jVar2.f337350n), AbstractC55496h1.m172848d().mo172833g()).mo172747h(jVar.f337355s, jVar2.f337355s).mo172747h(jVar.f337356t, jVar2.f337356t);
            if (jVar.f337355s && jVar.f337356t) {
                abstractC55475b0Mo172747h = abstractC55475b0Mo172747h.mo172743d(jVar.f337357u, jVar2.f337357u);
            }
            return abstractC55475b0Mo172747h.mo172749j();
        }

        /* renamed from: m */
        public static int m258430m(j jVar, j jVar2) {
            AbstractC55496h1 abstractC55496h1Mo172833g = (jVar.f337344h && jVar.f337347k) ? C81592o.f337230k : C81592o.f337230k.mo172833g();
            return AbstractC55475b0.m172742k().mo172746g(Integer.valueOf(jVar.f337348l), Integer.valueOf(jVar2.f337348l), jVar.f337345i.f84434y ? C81592o.f337230k.mo172833g() : C81592o.f337231l).mo172746g(Integer.valueOf(jVar.f337349m), Integer.valueOf(jVar2.f337349m), abstractC55496h1Mo172833g).mo172746g(Integer.valueOf(jVar.f337348l), Integer.valueOf(jVar2.f337348l), abstractC55496h1Mo172833g).mo172749j();
        }

        /* renamed from: p */
        public static int m258431p(List<j> list, List<j> list2) {
            return AbstractC55475b0.m172742k().mo172746g((j) Collections.max(list, new Comparator() { // from class: x5.w
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C81592o.j.m258429l((C81592o.j) obj, (C81592o.j) obj2);
                }
            }), (j) Collections.max(list2, new Comparator() { // from class: x5.w
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C81592o.j.m258429l((C81592o.j) obj, (C81592o.j) obj2);
                }
            }), new Comparator() { // from class: x5.w
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C81592o.j.m258429l((C81592o.j) obj, (C81592o.j) obj2);
                }
            }).mo172743d(list.size(), list2.size()).mo172746g((j) Collections.max(list, new Comparator() { // from class: x5.x
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C81592o.j.m258430m((C81592o.j) obj, (C81592o.j) obj2);
                }
            }), (j) Collections.max(list2, new Comparator() { // from class: x5.x
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C81592o.j.m258430m((C81592o.j) obj, (C81592o.j) obj2);
                }
            }), new Comparator() { // from class: x5.x
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C81592o.j.m258430m((C81592o.j) obj, (C81592o.j) obj2);
                }
            }).mo172749j();
        }

        /* renamed from: q */
        public static AbstractC55507l0<j> m258432q(int i14, C24000c0 c24000c0, e eVar, int[] iArr, int i15) {
            int iM258334J = C81592o.m258334J(c24000c0, eVar.f84418i, eVar.f84419j, eVar.f84420k);
            AbstractC55507l0.a aVarM172898s = AbstractC55507l0.m172898s();
            for (int i16 = 0; i16 < c24000c0.f84345a; i16++) {
                int iM18868c = c24000c0.m70547a(i16).m18868c();
                aVarM172898s.mo172869a(new j(i14, c24000c0, i16, eVar, iArr[i16], i15, iM258334J == Integer.MAX_VALUE || (iM18868c != -1 && iM18868c <= iM258334J)));
            }
            return aVarM172898s.m172910k();
        }

        @Override // p728x5.C81592o.i
        /* renamed from: a */
        public int mo258368a() {
            return this.f337354r;
        }

        /* renamed from: r */
        public final int m258433r(int i14, int i15) {
            if ((this.f337343g.f22769e & Http2.INITIAL_MAX_FRAME_SIZE) != 0 || !C81592o.m258339Q(i14, this.f337345i.f337296v0)) {
                return 0;
            }
            if (!this.f337344h && !this.f337345i.f337285k0) {
                return 0;
            }
            if (!C81592o.m258339Q(i14, false) || !this.f337346j || !this.f337344h || this.f337343g.f22772h == -1) {
                return 1;
            }
            e eVar = this.f337345i;
            return (eVar.f84435z || eVar.f84434y || (i14 & i15) == 0) ? 1 : 2;
        }

        @Override // p728x5.C81592o.i
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public boolean mo258369b(j jVar) {
            if (!this.f337353q && !C4197k0.m19242c(this.f337343g.f22776l, jVar.f337343g.f22776l)) {
                return false;
            }
            if (this.f337345i.f337288n0) {
                return true;
            }
            return this.f337355s == jVar.f337355s && this.f337356t == jVar.f337356t;
        }
    }

    public C81592o(Context context) {
        this(context, new C81573a.b());
    }

    /* renamed from: F */
    public static void m258330F(AbstractC81574a0.a aVar, e eVar, InterfaceC81602y.a[] aVarArr) {
        int iM258301d = aVar.m258301d();
        for (int i14 = 0; i14 < iM258301d; i14++) {
            C74788i0 c74788i0M258303f = aVar.m258303f(i14);
            if (eVar.m258387k(i14, c74788i0M258303f)) {
                f fVarM258386j = eVar.m258386j(i14, c74788i0M258303f);
                aVarArr[i14] = (fVarM258386j == null || fVarM258386j.f337323b.length == 0) ? null : new InterfaceC81602y.a(c74788i0M258303f.m235076b(fVarM258386j.f337322a), fVarM258386j.f337323b, fVarM258386j.f337324c);
            }
        }
    }

    /* renamed from: G */
    public static void m258331G(AbstractC81574a0.a aVar, C24004e0 c24004e0, InterfaceC81602y.a[] aVarArr) {
        int iM258301d = aVar.m258301d();
        HashMap map = new HashMap();
        for (int i14 = 0; i14 < iM258301d; i14++) {
            m258332H(aVar.m258303f(i14), c24004e0, map);
        }
        m258332H(aVar.m258305h(), c24004e0, map);
        for (int i15 = 0; i15 < iM258301d; i15++) {
            C24002d0 c24002d0 = (C24002d0) map.get(Integer.valueOf(aVar.m258302e(i15)));
            if (c24002d0 != null) {
                aVarArr[i15] = (c24002d0.f84373b.isEmpty() || aVar.m258303f(i15).m235078d(c24002d0.f84372a) == -1) ? null : new InterfaceC81602y.a(c24002d0.f84372a, C62655e.m194987k(c24002d0.f84373b));
            }
        }
    }

    /* renamed from: H */
    public static void m258332H(C74788i0 c74788i0, C24004e0 c24004e0, Map<Integer, C24002d0> map) {
        C24002d0 c24002d0;
        for (int i14 = 0; i14 < c74788i0.f302374a; i14++) {
            C24002d0 c24002d02 = c24004e0.f84408A.get(c74788i0.m235076b(i14));
            if (c24002d02 != null && ((c24002d0 = map.get(Integer.valueOf(c24002d02.m70554a()))) == null || (c24002d0.f84373b.isEmpty() && !c24002d02.f84373b.isEmpty()))) {
                map.put(Integer.valueOf(c24002d02.m70554a()), c24002d02);
            }
        }
    }

    /* renamed from: I */
    public static int m258333I(C4165a c4165a, String str, boolean z14) {
        if (!TextUtils.isEmpty(str) && str.equals(c4165a.f22767c)) {
            return 4;
        }
        String strM258342V = m258342V(str);
        String strM258342V2 = m258342V(c4165a.f22767c);
        if (strM258342V2 == null || strM258342V == null) {
            return (z14 && strM258342V2 == null) ? 1 : 0;
        }
        if (strM258342V2.startsWith(strM258342V) || strM258342V.startsWith(strM258342V2)) {
            return 3;
        }
        return C4197k0.m19274m1(strM258342V2, FlightsConstants.MINUS_OPERATOR)[0].equals(C4197k0.m19274m1(strM258342V, FlightsConstants.MINUS_OPERATOR)[0]) ? 2 : 0;
    }

    /* renamed from: J */
    public static int m258334J(C24000c0 c24000c0, int i14, int i15, boolean z14) {
        int i16;
        int i17 = Integer.MAX_VALUE;
        if (i14 != Integer.MAX_VALUE && i15 != Integer.MAX_VALUE) {
            for (int i18 = 0; i18 < c24000c0.f84345a; i18++) {
                C4165a c4165aM70547a = c24000c0.m70547a(i18);
                int i19 = c4165aM70547a.f22781q;
                if (i19 > 0 && (i16 = c4165aM70547a.f22782r) > 0) {
                    Point pointM258335K = m258335K(z14, i14, i15, i19, i16);
                    int i24 = c4165aM70547a.f22781q;
                    int i25 = c4165aM70547a.f22782r;
                    int i26 = i24 * i25;
                    if (i24 >= ((int) (pointM258335K.x * 0.98f)) && i25 >= ((int) (pointM258335K.y * 0.98f)) && i26 < i17) {
                        i17 = i26;
                    }
                }
            }
        }
        return i17;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x000f  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Point m258335K(boolean r3, int r4, int r5, int r6, int r7) {
        /*
            if (r3 == 0) goto Lf
            r3 = 0
            r0 = 1
            if (r6 <= r7) goto L8
            r1 = r0
            goto L9
        L8:
            r1 = r3
        L9:
            if (r4 <= r5) goto Lc
            r3 = r0
        Lc:
            if (r1 == r3) goto Lf
            goto L12
        Lf:
            r2 = r5
            r5 = r4
            r4 = r2
        L12:
            int r3 = r6 * r4
            int r0 = r7 * r5
            if (r3 < r0) goto L22
            android.graphics.Point r3 = new android.graphics.Point
            int r4 = androidx.media3.common.util.C4197k0.m19266k(r0, r6)
            r3.<init>(r5, r4)
            return r3
        L22:
            android.graphics.Point r5 = new android.graphics.Point
            int r3 = androidx.media3.common.util.C4197k0.m19266k(r3, r7)
            r5.<init>(r3, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p728x5.C81592o.m258335K(boolean, int, int, int, int):android.graphics.Point");
    }

    /* renamed from: M */
    public static int m258336M(int i14, int i15) {
        if (i14 == 0 || i14 != i15) {
            return Integer.bitCount(i14 & i15);
        }
        return Integer.MAX_VALUE;
    }

    /* renamed from: N */
    public static int m258337N(String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
        }
        return 0;
    }

    /* renamed from: P */
    public static boolean m258338P(C4165a c4165a) {
        String str = c4165a.f22776l;
        if (str == null) {
            return false;
        }
        str.getClass();
        switch (str) {
        }
        return false;
    }

    /* renamed from: Q */
    public static boolean m258339Q(int i14, boolean z14) {
        int iM20573y = InterfaceC4370j2.m20573y(i14);
        if (iM20573y != 4) {
            return z14 && iM20573y == 3;
        }
        return true;
    }

    /* renamed from: R */
    public static void m258340R(e eVar, AbstractC81574a0.a aVar, int[][][] iArr, C4374k2[] c4374k2Arr, InterfaceC81602y[] interfaceC81602yArr) {
        int i14 = -1;
        boolean z14 = false;
        int i15 = 0;
        for (int i16 = 0; i16 < aVar.m258301d(); i16++) {
            int iM258302e = aVar.m258302e(i16);
            InterfaceC81602y interfaceC81602y = interfaceC81602yArr[i16];
            if (iM258302e != 1 && interfaceC81602y != null) {
                return;
            }
            if (iM258302e == 1 && interfaceC81602y != null && interfaceC81602y.length() == 1) {
                if (m258343W(eVar, iArr[i16][aVar.m258303f(i16).m235078d(interfaceC81602y.mo21193h())][interfaceC81602y.mo21189d(0)], interfaceC81602y.mo21197l())) {
                    i15++;
                    i14 = i16;
                }
            }
        }
        if (i15 == 1) {
            int i17 = eVar.f84428s.f84441b ? 1 : 2;
            C4374k2 c4374k2 = c4374k2Arr[i14];
            if (c4374k2 != null && c4374k2.f24181b) {
                z14 = true;
            }
            c4374k2Arr[i14] = new C4374k2(i17, z14);
        }
    }

    /* renamed from: S */
    public static void m258341S(AbstractC81574a0.a aVar, int[][][] iArr, C4374k2[] c4374k2Arr, InterfaceC81602y[] interfaceC81602yArr) {
        boolean z14;
        int i14 = -1;
        int i15 = -1;
        for (int i16 = 0; i16 < aVar.m258301d(); i16++) {
            int iM258302e = aVar.m258302e(i16);
            InterfaceC81602y interfaceC81602y = interfaceC81602yArr[i16];
            if ((iM258302e == 1 || iM258302e == 2) && interfaceC81602y != null && m258344X(iArr[i16], aVar.m258303f(i16), interfaceC81602y)) {
                if (iM258302e == 1) {
                    if (i15 != -1) {
                        z14 = false;
                        break;
                    }
                    i15 = i16;
                } else {
                    if (i14 != -1) {
                        z14 = false;
                        break;
                    }
                    i14 = i16;
                }
            }
        }
        z14 = true;
        if (z14 && ((i15 == -1 || i14 == -1) ? false : true)) {
            C4374k2 c4374k2 = new C4374k2(0, true);
            c4374k2Arr[i15] = c4374k2;
            c4374k2Arr[i14] = c4374k2;
        }
    }

    /* renamed from: V */
    public static String m258342V(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    /* renamed from: W */
    public static boolean m258343W(e eVar, int i14, C4165a c4165a) {
        if (InterfaceC4370j2.m20570o(i14) == 0) {
            return false;
        }
        if (eVar.f84428s.f84442c && (InterfaceC4370j2.m20570o(i14) & 2048) == 0) {
            return false;
        }
        if (eVar.f84428s.f84441b) {
            boolean z14 = (c4165a.f22757B == 0 && c4165a.f22758C == 0) ? false : true;
            boolean z15 = (InterfaceC4370j2.m20570o(i14) & 1024) != 0;
            if (z14 && !z15) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: X */
    public static boolean m258344X(int[][] iArr, C74788i0 c74788i0, InterfaceC81602y interfaceC81602y) {
        if (interfaceC81602y == null) {
            return false;
        }
        int iM235078d = c74788i0.m235078d(interfaceC81602y.mo21193h());
        for (int i14 = 0; i14 < interfaceC81602y.length(); i14++) {
            if (InterfaceC4370j2.m20566F(iArr[iM235078d][interfaceC81602y.mo21189d(i14)]) != 32) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: r */
    public static /* synthetic */ int m258345r(Integer num, Integer num2) {
        return 0;
    }

    /* renamed from: s */
    public static /* synthetic */ List m258346s(final C81592o c81592o, e eVar, boolean z14, int[] iArr, int i14, C24000c0 c24000c0, int[] iArr2) {
        c81592o.getClass();
        return b.m258367l(i14, c24000c0, eVar, iArr2, z14, new InterfaceC52610r() { // from class: x5.e
            @Override // mm3.InterfaceC52610r
            public final boolean apply(Object obj) {
                return this.f337215d.m258355O((C4165a) obj);
            }
        }, iArr[i14]);
    }

    /* renamed from: v */
    public static /* synthetic */ int m258349v(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }

    @Override // p728x5.AbstractC81580d0
    /* renamed from: L, reason: merged with bridge method [inline-methods] */
    public e mo258312c() {
        e eVar;
        synchronized (this.f337232d) {
            eVar = this.f337236h;
        }
        return eVar;
    }

    /* renamed from: O */
    public final boolean m258355O(C4165a c4165a) {
        boolean z14;
        g gVar;
        g gVar2;
        synchronized (this.f337232d) {
            try {
                if (this.f337236h.f337295u0 && !this.f337235g && c4165a.f22789y > 2 && (!m258338P(c4165a) || (C4197k0.f23020a >= 32 && (gVar2 = this.f337237i) != null && gVar2.m258421e()))) {
                    z14 = C4197k0.f23020a >= 32 && (gVar = this.f337237i) != null && gVar.m258421e() && this.f337237i.m258419c() && this.f337237i.m258420d() && this.f337237i.m258417a(this.f337238j, c4165a);
                }
            } finally {
            }
        }
        return z14;
    }

    /* renamed from: T */
    public final void m258356T() {
        boolean z14;
        g gVar;
        synchronized (this.f337232d) {
            try {
                z14 = this.f337236h.f337295u0 && !this.f337235g && C4197k0.f23020a >= 32 && (gVar = this.f337237i) != null && gVar.m258421e();
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (z14) {
            m258315f();
        }
    }

    /* renamed from: U */
    public final void m258357U(InterfaceC4366i2 interfaceC4366i2) {
        boolean z14;
        synchronized (this.f337232d) {
            z14 = this.f337236h.f337299y0;
        }
        if (z14) {
            m258316g(interfaceC4366i2);
        }
    }

    /* renamed from: Y */
    public InterfaceC81602y.a[] m258358Y(AbstractC81574a0.a aVar, int[][][] iArr, int[] iArr2, e eVar) throws ExoPlaybackException {
        int iM258301d = aVar.m258301d();
        InterfaceC81602y.a[] aVarArr = new InterfaceC81602y.a[iM258301d];
        Pair<InterfaceC81602y.a, Integer> pairM258364e0 = m258364e0(aVar, iArr, iArr2, eVar);
        String str = null;
        Pair<InterfaceC81602y.a, Integer> pairM258360a0 = (eVar.f84433x || pairM258364e0 == null) ? m258360a0(aVar, iArr, eVar) : null;
        if (pairM258360a0 != null) {
            aVarArr[((Integer) pairM258360a0.second).intValue()] = (InterfaceC81602y.a) pairM258360a0.first;
        } else if (pairM258364e0 != null) {
            aVarArr[((Integer) pairM258364e0.second).intValue()] = (InterfaceC81602y.a) pairM258364e0.first;
        }
        Pair<InterfaceC81602y.a, Integer> pairM258359Z = m258359Z(aVar, iArr, iArr2, eVar);
        if (pairM258359Z != null) {
            aVarArr[((Integer) pairM258359Z.second).intValue()] = (InterfaceC81602y.a) pairM258359Z.first;
        }
        if (pairM258359Z != null) {
            Object obj = pairM258359Z.first;
            str = ((InterfaceC81602y.a) obj).f337358a.m70547a(((InterfaceC81602y.a) obj).f337359b[0]).f22767c;
        }
        Pair<InterfaceC81602y.a, Integer> pairM258362c0 = m258362c0(aVar, iArr, eVar, str);
        if (pairM258362c0 != null) {
            aVarArr[((Integer) pairM258362c0.second).intValue()] = (InterfaceC81602y.a) pairM258362c0.first;
        }
        for (int i14 = 0; i14 < iM258301d; i14++) {
            int iM258302e = aVar.m258302e(i14);
            if (iM258302e != 2 && iM258302e != 1 && iM258302e != 3 && iM258302e != 4) {
                aVarArr[i14] = m258361b0(iM258302e, aVar.m258303f(i14), iArr[i14], eVar);
            }
        }
        return aVarArr;
    }

    /* renamed from: Z */
    public Pair<InterfaceC81602y.a, Integer> m258359Z(AbstractC81574a0.a aVar, int[][][] iArr, final int[] iArr2, final e eVar) throws ExoPlaybackException {
        final boolean z14 = false;
        int i14 = 0;
        while (true) {
            if (i14 < aVar.m258301d()) {
                if (2 == aVar.m258302e(i14) && aVar.m258303f(i14).f302374a > 0) {
                    z14 = true;
                    break;
                }
                i14++;
            } else {
                break;
            }
        }
        return m258363d0(1, aVar, iArr, new i.a() { // from class: x5.i
            @Override // p728x5.C81592o.i.a
            /* renamed from: a */
            public final List mo258324a(int i15, C24000c0 c24000c0, int[] iArr3) {
                return C81592o.m258346s(this.f337222a, eVar, z14, iArr2, i15, c24000c0, iArr3);
            }
        }, new Comparator() { // from class: x5.j
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C81592o.b.m258366i((List) obj, (List) obj2);
            }
        });
    }

    /* renamed from: a0 */
    public Pair<InterfaceC81602y.a, Integer> m258360a0(AbstractC81574a0.a aVar, int[][][] iArr, final e eVar) throws ExoPlaybackException {
        if (eVar.f84428s.f84440a == 2) {
            return null;
        }
        return m258363d0(4, aVar, iArr, new i.a() { // from class: x5.g
            @Override // p728x5.C81592o.i.a
            /* renamed from: a */
            public final List mo258324a(int i14, C24000c0 c24000c0, int[] iArr2) {
                return C81592o.c.m258374l(i14, c24000c0, eVar, iArr2);
            }
        }, new Comparator() { // from class: x5.h
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C81592o.c.m258373i((List) obj, (List) obj2);
            }
        });
    }

    @Override // androidx.media3.exoplayer.InterfaceC4370j2.a
    /* renamed from: b */
    public void mo20574b(InterfaceC4366i2 interfaceC4366i2) {
        m258357U(interfaceC4366i2);
    }

    /* renamed from: b0 */
    public InterfaceC81602y.a m258361b0(int i14, C74788i0 c74788i0, int[][] iArr, e eVar) throws ExoPlaybackException {
        if (eVar.f84428s.f84440a == 2) {
            return null;
        }
        int i15 = 0;
        C24000c0 c24000c0 = null;
        d dVar = null;
        for (int i16 = 0; i16 < c74788i0.f302374a; i16++) {
            C24000c0 c24000c0M235076b = c74788i0.m235076b(i16);
            int[] iArr2 = iArr[i16];
            for (int i17 = 0; i17 < c24000c0M235076b.f84345a; i17++) {
                if (m258339Q(iArr2[i17], eVar.f337296v0)) {
                    d dVar2 = new d(c24000c0M235076b.m70547a(i17), iArr2[i17]);
                    if (dVar == null || dVar2.compareTo(dVar) > 0) {
                        c24000c0 = c24000c0M235076b;
                        i15 = i17;
                        dVar = dVar2;
                    }
                }
            }
        }
        if (c24000c0 == null) {
            return null;
        }
        return new InterfaceC81602y.a(c24000c0, i15);
    }

    /* renamed from: c0 */
    public Pair<InterfaceC81602y.a, Integer> m258362c0(AbstractC81574a0.a aVar, int[][][] iArr, final e eVar, final String str) throws ExoPlaybackException {
        if (eVar.f84428s.f84440a == 2) {
            return null;
        }
        return m258363d0(3, aVar, iArr, new i.a() { // from class: x5.m
            @Override // p728x5.C81592o.i.a
            /* renamed from: a */
            public final List mo258324a(int i14, C24000c0 c24000c0, int[] iArr2) {
                return C81592o.h.m258424l(i14, c24000c0, eVar, iArr2, str);
            }
        }, new Comparator() { // from class: x5.n
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C81592o.h.m258423i((List) obj, (List) obj2);
            }
        });
    }

    /* renamed from: d0 */
    public final <T extends i<T>> Pair<InterfaceC81602y.a, Integer> m258363d0(int i14, AbstractC81574a0.a aVar, int[][][] iArr, i.a<T> aVar2, Comparator<List<T>> comparator) {
        int i15;
        RandomAccess randomAccessM172889B;
        AbstractC81574a0.a aVar3 = aVar;
        ArrayList arrayList = new ArrayList();
        int iM258301d = aVar3.m258301d();
        int i16 = 0;
        while (i16 < iM258301d) {
            if (i14 == aVar3.m258302e(i16)) {
                C74788i0 c74788i0M258303f = aVar3.m258303f(i16);
                for (int i17 = 0; i17 < c74788i0M258303f.f302374a; i17++) {
                    C24000c0 c24000c0M235076b = c74788i0M258303f.m235076b(i17);
                    List<T> listMo258324a = aVar2.mo258324a(i16, c24000c0M235076b, iArr[i16][i17]);
                    boolean[] zArr = new boolean[c24000c0M235076b.f84345a];
                    int i18 = 0;
                    while (i18 < c24000c0M235076b.f84345a) {
                        T t14 = listMo258324a.get(i18);
                        int iMo258368a = t14.mo258368a();
                        if (zArr[i18] || iMo258368a == 0) {
                            i15 = iM258301d;
                        } else {
                            if (iMo258368a == 1) {
                                randomAccessM172889B = AbstractC55507l0.m172889B(t14);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(t14);
                                int i19 = i18 + 1;
                                while (i19 < c24000c0M235076b.f84345a) {
                                    T t15 = listMo258324a.get(i19);
                                    int i24 = iM258301d;
                                    if (t15.mo258368a() == 2 && t14.mo258369b(t15)) {
                                        arrayList2.add(t15);
                                        zArr[i19] = true;
                                    }
                                    i19++;
                                    iM258301d = i24;
                                }
                                randomAccessM172889B = arrayList2;
                            }
                            i15 = iM258301d;
                            arrayList.add(randomAccessM172889B);
                        }
                        i18++;
                        iM258301d = i15;
                    }
                }
            }
            i16++;
            aVar3 = aVar;
            iM258301d = iM258301d;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i25 = 0; i25 < list.size(); i25++) {
            iArr2[i25] = ((i) list.get(i25)).f337342f;
        }
        i iVar = (i) list.get(0);
        return Pair.create(new InterfaceC81602y.a(iVar.f337341e, iArr2), Integer.valueOf(iVar.f337340d));
    }

    /* renamed from: e0 */
    public Pair<InterfaceC81602y.a, Integer> m258364e0(AbstractC81574a0.a aVar, int[][][] iArr, final int[] iArr2, final e eVar) throws ExoPlaybackException {
        if (eVar.f84428s.f84440a == 2) {
            return null;
        }
        return m258363d0(2, aVar, iArr, new i.a() { // from class: x5.k
            @Override // p728x5.C81592o.i.a
            /* renamed from: a */
            public final List mo258324a(int i14, C24000c0 c24000c0, int[] iArr3) {
                return C81592o.j.m258432q(i14, c24000c0, eVar, iArr3, iArr2[i14]);
            }
        }, new Comparator() { // from class: x5.l
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C81592o.j.m258431p((List) obj, (List) obj2);
            }
        });
    }

    /* renamed from: f0 */
    public final void m258365f0(e eVar) {
        boolean zEquals;
        C4176a.m19074e(eVar);
        synchronized (this.f337232d) {
            zEquals = this.f337236h.equals(eVar);
            this.f337236h = eVar;
        }
        if (zEquals) {
            return;
        }
        if (eVar.f337295u0 && this.f337233e == null) {
            C4203p.m19342h("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        m258315f();
    }

    @Override // p728x5.AbstractC81580d0
    /* renamed from: h */
    public boolean mo258317h() {
        return true;
    }

    @Override // p728x5.AbstractC81580d0
    /* renamed from: j */
    public void mo258318j() {
        g gVar;
        synchronized (this.f337232d) {
            try {
                if (C4197k0.f23020a >= 32 && (gVar = this.f337237i) != null) {
                    gVar.m258422f();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        super.mo258318j();
    }

    @Override // p728x5.AbstractC81580d0
    /* renamed from: l */
    public void mo258319l(C24001d c24001d) {
        boolean zEquals;
        synchronized (this.f337232d) {
            zEquals = this.f337238j.equals(c24001d);
            this.f337238j = c24001d;
        }
        if (zEquals) {
            return;
        }
        m258356T();
    }

    @Override // p728x5.AbstractC81580d0
    /* renamed from: m */
    public void mo258320m(C24004e0 c24004e0) {
        if (c24004e0 instanceof e) {
            m258365f0((e) c24004e0);
        }
        m258365f0(new e.a().m258409i0(c24004e0).mo70589C());
    }

    @Override // p728x5.AbstractC81574a0
    /* renamed from: q */
    public final Pair<C4374k2[], InterfaceC81602y[]> mo258297q(AbstractC81574a0.a aVar, int[][][] iArr, int[] iArr2, InterfaceC4434l.b bVar, AbstractC23998b0 abstractC23998b0) throws ExoPlaybackException {
        e eVar;
        g gVar;
        synchronized (this.f337232d) {
            try {
                eVar = this.f337236h;
                if (eVar.f337295u0 && C4197k0.f23020a >= 32 && (gVar = this.f337237i) != null) {
                    gVar.m258418b(this, (Looper) C4176a.m19078i(Looper.myLooper()));
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        int iM258301d = aVar.m258301d();
        InterfaceC81602y.a[] aVarArrM258358Y = m258358Y(aVar, iArr, iArr2, eVar);
        m258331G(aVar, eVar, aVarArrM258358Y);
        m258330F(aVar, eVar, aVarArrM258358Y);
        for (int i14 = 0; i14 < iM258301d; i14++) {
            int iM258302e = aVar.m258302e(i14);
            if (eVar.m258385i(i14) || eVar.f84409B.contains(Integer.valueOf(iM258302e))) {
                aVarArrM258358Y[i14] = null;
            }
        }
        InterfaceC81602y[] interfaceC81602yArrMo258290a = this.f337234f.mo258290a(aVarArrM258358Y, m258311a(), bVar, abstractC23998b0);
        C4374k2[] c4374k2Arr = new C4374k2[iM258301d];
        for (int i15 = 0; i15 < iM258301d; i15++) {
            c4374k2Arr[i15] = (eVar.m258385i(i15) || eVar.f84409B.contains(Integer.valueOf(aVar.m258302e(i15))) || (aVar.m258302e(i15) != -2 && interfaceC81602yArrMo258290a[i15] == null)) ? null : C4374k2.f24179c;
        }
        if (eVar.f337297w0) {
            m258341S(aVar, iArr, c4374k2Arr, interfaceC81602yArrMo258290a);
        }
        if (eVar.f84428s.f84440a != 0) {
            m258340R(eVar, aVar, iArr, c4374k2Arr, interfaceC81602yArrMo258290a);
        }
        return Pair.create(c4374k2Arr, interfaceC81602yArrMo258290a);
    }

    public C81592o(Context context, InterfaceC81602y.b bVar) {
        this(context, e.m258383h(context), bVar);
    }

    public C81592o(Context context, C24004e0 c24004e0, InterfaceC81602y.b bVar) {
        this(c24004e0, bVar, context);
    }

    public C81592o(C24004e0 c24004e0, InterfaceC81602y.b bVar, Context context) {
        this.f337232d = new Object();
        this.f337233e = context != null ? context.getApplicationContext() : null;
        this.f337234f = bVar;
        if (c24004e0 instanceof e) {
            this.f337236h = (e) c24004e0;
        } else {
            this.f337236h = (context == null ? e.f337262B0 : e.m258383h(context)).mo70556a().m258409i0(c24004e0).mo70589C();
        }
        this.f337238j = C24001d.f84350g;
        boolean z14 = context != null && C4197k0.m19209M0(context);
        this.f337235g = z14;
        if (!z14 && context != null && C4197k0.f23020a >= 32) {
            this.f337237i = g.m258416g(context);
        }
        if (this.f337236h.f337295u0 && context == null) {
            C4203p.m19342h("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    @Override // p728x5.AbstractC81580d0
    /* renamed from: d */
    public InterfaceC4370j2.a mo258313d() {
        return this;
    }
}
