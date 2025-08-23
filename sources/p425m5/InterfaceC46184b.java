package p425m5;

import android.util.SparseArray;
import androidx.media3.common.C4165a;
import androidx.media3.common.C4171b;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.util.C4176a;
import androidx.media3.exoplayer.C4336e;
import androidx.media3.exoplayer.C4340f;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import java.io.IOException;
import java.util.List;
import mm3.C52605m;
import p200e5.AbstractC23998b0;
import p200e5.C24004e0;
import p200e5.C24006f0;
import p200e5.C24012i0;
import p200e5.C24017n;
import p200e5.C24021r;
import p200e5.C24023t;
import p200e5.C24026w;
import p200e5.InterfaceC24027x;
import p261g5.C28880a;
import p261g5.C28881b;
import p632u5.C74793n;
import p632u5.C74794o;

/* compiled from: AnalyticsListener.java */
/* renamed from: m5.b */
/* loaded from: classes.dex */
public interface InterfaceC46184b {

    /* compiled from: AnalyticsListener.java */
    /* renamed from: m5.b$a */
    public static final class a {

        /* renamed from: a */
        public final long f185431a;

        /* renamed from: b */
        public final AbstractC23998b0 f185432b;

        /* renamed from: c */
        public final int f185433c;

        /* renamed from: d */
        public final InterfaceC4434l.b f185434d;

        /* renamed from: e */
        public final long f185435e;

        /* renamed from: f */
        public final AbstractC23998b0 f185436f;

        /* renamed from: g */
        public final int f185437g;

        /* renamed from: h */
        public final InterfaceC4434l.b f185438h;

        /* renamed from: i */
        public final long f185439i;

        /* renamed from: j */
        public final long f185440j;

        public a(long j14, AbstractC23998b0 abstractC23998b0, int i14, InterfaceC4434l.b bVar, long j15, AbstractC23998b0 abstractC23998b02, int i15, InterfaceC4434l.b bVar2, long j16, long j17) {
            this.f185431a = j14;
            this.f185432b = abstractC23998b0;
            this.f185433c = i14;
            this.f185434d = bVar;
            this.f185435e = j15;
            this.f185436f = abstractC23998b02;
            this.f185437g = i15;
            this.f185438h = bVar2;
            this.f185439i = j16;
            this.f185440j = j17;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f185431a == aVar.f185431a && this.f185433c == aVar.f185433c && this.f185435e == aVar.f185435e && this.f185437g == aVar.f185437g && this.f185439i == aVar.f185439i && this.f185440j == aVar.f185440j && C52605m.m165271a(this.f185432b, aVar.f185432b) && C52605m.m165271a(this.f185434d, aVar.f185434d) && C52605m.m165271a(this.f185436f, aVar.f185436f) && C52605m.m165271a(this.f185438h, aVar.f185438h)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return C52605m.m165272b(Long.valueOf(this.f185431a), this.f185432b, Integer.valueOf(this.f185433c), this.f185434d, Long.valueOf(this.f185435e), this.f185436f, Integer.valueOf(this.f185437g), this.f185438h, Long.valueOf(this.f185439i), Long.valueOf(this.f185440j));
        }
    }

    /* compiled from: AnalyticsListener.java */
    /* renamed from: m5.b$b */
    public static final class b {

        /* renamed from: a */
        public final C24021r f185441a;

        /* renamed from: b */
        public final SparseArray<a> f185442b;

        public b(C24021r c24021r, SparseArray<a> sparseArray) {
            this.f185441a = c24021r;
            SparseArray<a> sparseArray2 = new SparseArray<>(c24021r.m70679d());
            for (int i14 = 0; i14 < c24021r.m70679d(); i14++) {
                int iM70678c = c24021r.m70678c(i14);
                sparseArray2.append(iM70678c, (a) C4176a.m19074e(sparseArray.get(iM70678c)));
            }
            this.f185442b = sparseArray2;
        }

        /* renamed from: a */
        public boolean m145724a(int i14) {
            return this.f185441a.m70676a(i14);
        }

        /* renamed from: b */
        public int m145725b(int i14) {
            return this.f185441a.m70678c(i14);
        }

        /* renamed from: c */
        public a m145726c(int i14) {
            return (a) C4176a.m19074e(this.f185442b.get(i14));
        }

        /* renamed from: d */
        public int m145727d() {
            return this.f185441a.m70679d();
        }
    }

    /* renamed from: E */
    default void m145659E(a aVar) {
    }

    /* renamed from: Z */
    default void m145677Z(a aVar) {
    }

    /* renamed from: a */
    default void m145678a(a aVar) {
    }

    @Deprecated
    /* renamed from: d0 */
    default void m145685d0(a aVar) {
    }

    @Deprecated
    /* renamed from: h0 */
    default void m145691h0(a aVar) {
    }

    /* renamed from: n0 */
    default void m145702n0(a aVar) {
    }

    /* renamed from: y */
    default void m145722y(a aVar) {
    }

    /* renamed from: A */
    default void m145655A(a aVar, String str) {
    }

    /* renamed from: D */
    default void m145658D(a aVar, Exception exc) {
    }

    /* renamed from: F */
    default void m145660F(a aVar, C4336e c4336e) {
    }

    /* renamed from: G */
    default void m145661G(a aVar, C4171b c4171b) {
    }

    /* renamed from: H */
    default void m145662H(a aVar, int i14) {
    }

    /* renamed from: I */
    default void mo145663I(a aVar, C4336e c4336e) {
    }

    /* renamed from: K */
    default void mo145665K(a aVar, C24012i0 c24012i0) {
    }

    /* renamed from: M */
    default void m145666M(a aVar, float f14) {
    }

    /* renamed from: N */
    default void m145667N(a aVar, C4336e c4336e) {
    }

    /* renamed from: O */
    default void m145668O(a aVar, C24006f0 c24006f0) {
    }

    /* renamed from: R */
    default void mo145670R(InterfaceC24027x interfaceC24027x, b bVar) {
    }

    /* renamed from: S */
    default void m145671S(a aVar, int i14) {
    }

    /* renamed from: U */
    default void m145673U(a aVar, C24017n c24017n) {
    }

    /* renamed from: W */
    default void mo65635W(a aVar, PlaybackException playbackException) {
    }

    /* renamed from: X */
    default void m145675X(a aVar, boolean z14) {
    }

    @Deprecated
    /* renamed from: Y */
    default void m145676Y(a aVar, List<C28880a> list) {
    }

    @Deprecated
    /* renamed from: a0 */
    default void m145679a0(a aVar, C4165a c4165a) {
    }

    /* renamed from: b */
    default void m145680b(a aVar, boolean z14) {
    }

    /* renamed from: c */
    default void mo145682c(a aVar, int i14) {
    }

    /* renamed from: d */
    default void m145684d(a aVar, Exception exc) {
    }

    /* renamed from: e0 */
    default void m145687e0(a aVar, Exception exc) {
    }

    @Deprecated
    /* renamed from: g */
    default void m145689g(a aVar, int i14) {
    }

    /* renamed from: i0 */
    default void m145693i0(a aVar, Exception exc) {
    }

    /* renamed from: j */
    default void m145694j(a aVar, C28881b c28881b) {
    }

    /* renamed from: k0 */
    default void mo65636k0(a aVar, boolean z14) {
    }

    /* renamed from: l */
    default void m145697l(a aVar, long j14) {
    }

    /* renamed from: m */
    default void m145699m(a aVar, InterfaceC24027x.b bVar) {
    }

    /* renamed from: m0 */
    default void m145700m0(a aVar, C74794o c74794o) {
    }

    /* renamed from: n */
    default void m145701n(a aVar, PlaybackException playbackException) {
    }

    /* renamed from: o */
    default void m145703o(a aVar, Metadata metadata) {
    }

    @Deprecated
    /* renamed from: o0 */
    default void m145704o0(a aVar, C4165a c4165a) {
    }

    /* renamed from: p */
    default void m145705p(a aVar, C24026w c24026w) {
    }

    /* renamed from: p0 */
    default void m145706p0(a aVar, int i14) {
    }

    /* renamed from: q0 */
    default void m145708q0(a aVar, C24004e0 c24004e0) {
    }

    /* renamed from: r0 */
    default void m145710r0(a aVar, int i14) {
    }

    /* renamed from: s0 */
    default void m145712s0(a aVar, AudioSink.C4246a c4246a) {
    }

    /* renamed from: t0 */
    default void mo145714t0(a aVar, C74794o c74794o) {
    }

    /* renamed from: u */
    default void m145715u(a aVar, boolean z14) {
    }

    /* renamed from: v0 */
    default void m145718v0(a aVar, C4336e c4336e) {
    }

    /* renamed from: w */
    default void m145719w(a aVar, String str) {
    }

    @Deprecated
    /* renamed from: w0 */
    default void m145720w0(a aVar, boolean z14) {
    }

    /* renamed from: z */
    default void m145723z(a aVar, AudioSink.C4246a c4246a) {
    }

    /* renamed from: C */
    default void m145657C(a aVar, C4165a c4165a, C4340f c4340f) {
    }

    /* renamed from: J */
    default void m145664J(a aVar, boolean z14, int i14) {
    }

    /* renamed from: Q */
    default void m145669Q(a aVar, C74793n c74793n, C74794o c74794o) {
    }

    /* renamed from: T */
    default void m145672T(a aVar, C74793n c74793n, C74794o c74794o) {
    }

    /* renamed from: V */
    default void m145674V(a aVar, C4165a c4165a, C4340f c4340f) {
    }

    /* renamed from: b0 */
    default void m145681b0(a aVar, int i14, int i15) {
    }

    /* renamed from: f0 */
    default void m145688f0(a aVar, int i14, long j14) {
    }

    /* renamed from: h */
    default void m145690h(a aVar, int i14, boolean z14) {
    }

    /* renamed from: i */
    default void m145692i(a aVar, C24023t c24023t, int i14) {
    }

    @Deprecated
    /* renamed from: j0 */
    default void m145695j0(a aVar, String str, long j14) {
    }

    /* renamed from: k */
    default void m145696k(a aVar, C74793n c74793n, C74794o c74794o) {
    }

    /* renamed from: t */
    default void mo145713t(a aVar, Object obj, long j14) {
    }

    /* renamed from: u0 */
    default void m145716u0(a aVar, long j14, int i14) {
    }

    @Deprecated
    /* renamed from: v */
    default void m145717v(a aVar, String str, long j14) {
    }

    @Deprecated
    /* renamed from: x */
    default void m145721x(a aVar, boolean z14, int i14) {
    }

    /* renamed from: B */
    default void m145656B(a aVar, String str, long j14, long j15) {
    }

    /* renamed from: c0 */
    default void m145683c0(a aVar, String str, long j14, long j15) {
    }

    /* renamed from: e */
    default void mo145686e(a aVar, int i14, long j14, long j15) {
    }

    /* renamed from: q */
    default void m145707q(a aVar, int i14, long j14, long j15) {
    }

    /* renamed from: r */
    default void mo145709r(a aVar, InterfaceC24027x.e eVar, InterfaceC24027x.e eVar2, int i14) {
    }

    /* renamed from: l0 */
    default void mo145698l0(a aVar, C74793n c74793n, C74794o c74794o, IOException iOException, boolean z14) {
    }

    @Deprecated
    /* renamed from: s */
    default void m145711s(a aVar, int i14, int i15, int i16, float f14) {
    }
}
