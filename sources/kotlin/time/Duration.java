package kotlin.time;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import io.ably.lib.transport.Defaults;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.LongRange;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.Http2Connection;
import org.jetbrains.annotations.NotNull;

/* compiled from: Duration.kt */
@SinceKotlin
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b(\b\u0087@\u0018\u0000 [2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\\B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0013\u0010\n\u001a\u00020\u0000H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0005J\u0018\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u001b\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0017H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\bJ\r\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\bJ\r\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\bJ\r\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\bJ\u0018\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\u00172\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J?\u00100\u001a\u00020/*\u00060)j\u0002`*2\u0006\u0010+\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u00132\u0006\u0010!\u001a\u00020&2\u0006\u0010.\u001a\u00020\u0006H\u0002¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020&¢\u0006\u0004\b2\u0010(J\u0010\u00103\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b3\u00104J\u001a\u00106\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u000105HÖ\u0003¢\u0006\u0004\b6\u00107R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010\u001dR\u0014\u0010:\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u0010\u0005R\u0014\u0010=\u001a\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0014\u0010?\u001a\u00020\u00008Fø\u0001\u0000¢\u0006\u0006\u001a\u0004\b>\u0010\u0005R\u001a\u0010C\u001a\u00020\u00138@X\u0081\u0004¢\u0006\f\u0012\u0004\bA\u0010B\u001a\u0004\b@\u00104R\u001a\u0010F\u001a\u00020\u00138@X\u0081\u0004¢\u0006\f\u0012\u0004\bE\u0010B\u001a\u0004\bD\u00104R\u001a\u0010I\u001a\u00020\u00138@X\u0081\u0004¢\u0006\f\u0012\u0004\bH\u0010B\u001a\u0004\bG\u00104R\u001a\u0010L\u001a\u00020\u00138@X\u0081\u0004¢\u0006\f\u0012\u0004\bK\u0010B\u001a\u0004\bJ\u00104R\u0011\u0010N\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bM\u0010\u0005R\u0011\u0010P\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bO\u0010\u0005R\u0011\u0010R\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bQ\u0010\u0005R\u0011\u0010T\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bS\u0010\u0005R\u0011\u0010V\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bU\u0010\u0005R\u0011\u0010X\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bW\u0010\u0005R\u0011\u0010Z\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bY\u0010\u0005\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u0004\n\u0002\b!¨\u0006]"}, m122960d2 = {"Lkotlin/time/Duration;", "", "", "rawValue", "r", "(J)J", "", "L", "(J)Z", "K", "X", "other", "Q", "(JJ)J", "thisMillis", "otherNanos", "k", "(JJJ)J", "P", "", "scale", "S", "(JI)J", "", "R", "(JD)J", "N", "O", "M", "J", "q", "(JJ)I", "Lkotlin/time/DurationUnit;", "unit", "T", "(JLkotlin/time/DurationUnit;)D", "V", "(JLkotlin/time/DurationUnit;)J", "", "W", "(J)Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "whole", "fractional", "fractionalSize", "isoZeroes", "", "l", "(JLjava/lang/StringBuilder;IIILjava/lang/String;Z)V", "U", "I", "(J)I", "", "s", "(JLjava/lang/Object;)Z", "d", "H", "value", "G", "(J)Lkotlin/time/DurationUnit;", "storageUnit", "u", "absoluteValue", Defaults.ABLY_VERSION_PARAM, "getHoursComponent$annotations", "()V", "hoursComponent", "D", "getMinutesComponent$annotations", "minutesComponent", "F", "getSecondsComponent$annotations", "secondsComponent", "E", "getNanosecondsComponent$annotations", "nanosecondsComponent", "w", "inWholeDays", "x", "inWholeHours", "A", "inWholeMinutes", "C", "inWholeSeconds", "z", "inWholeMilliseconds", "y", "inWholeMicroseconds", "B", "inWholeNanoseconds", "e", "Companion", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@JvmInline
@WasExperimental
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class Duration implements Comparable<Duration> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final long f164525f = m130474r(0);

    /* renamed from: g */
    public static final long f164526g = DurationKt.m130499j(4611686018427387903L);

    /* renamed from: h */
    public static final long f164527h = DurationKt.m130499j(-4611686018427387903L);

    /* renamed from: d, reason: from kotlin metadata */
    public final long rawValue;

    /* compiled from: Duration.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00068\u0006ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u00068\u0006ø\u0001\u0000¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u001d\u0010\u000f\u001a\u00020\u00068\u0000X\u0080\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\f\u0082\u0002\u0004\n\u0002\b!¨\u0006\u0011"}, m122960d2 = {"Lkotlin/time/Duration$Companion;", "", "<init>", "()V", "", "value", "Lkotlin/time/Duration;", "d", "(Ljava/lang/String;)J", "ZERO", "J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()J", "INFINITE", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "NEG_INFINITE", "b", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final long m130485a() {
            return Duration.f164526g;
        }

        /* renamed from: b */
        public final long m130486b() {
            return Duration.f164527h;
        }

        /* renamed from: c */
        public final long m130487c() {
            return Duration.f164525f;
        }

        /* renamed from: d */
        public final long m130488d(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            try {
                return DurationKt.m130505p(value, true);
            } catch (IllegalArgumentException e14) {
                throw new IllegalArgumentException("Invalid ISO duration string format: '" + value + "'.", e14);
            }
        }

        private Companion() {
        }
    }

    public /* synthetic */ Duration(long j14) {
        this.rawValue = j14;
    }

    /* renamed from: A */
    public static final long m130443A(long j14) {
        return m130464V(j14, DurationUnit.f164535i);
    }

    /* renamed from: B */
    public static final long m130444B(long j14) {
        long jM130450H = m130450H(j14);
        if (m130454L(j14)) {
            return jM130450H;
        }
        if (jM130450H > 9223372036854L) {
            return Long.MAX_VALUE;
        }
        if (jM130450H < -9223372036854L) {
            return Long.MIN_VALUE;
        }
        return DurationKt.m130503n(jM130450H);
    }

    /* renamed from: C */
    public static final long m130445C(long j14) {
        return m130464V(j14, DurationUnit.f164534h);
    }

    /* renamed from: D */
    public static final int m130446D(long j14) {
        if (m130455M(j14)) {
            return 0;
        }
        return (int) (m130443A(j14) % 60);
    }

    /* renamed from: E */
    public static final int m130447E(long j14) {
        if (m130455M(j14)) {
            return 0;
        }
        return (int) (m130453K(j14) ? DurationKt.m130503n(m130450H(j14) % 1000) : m130450H(j14) % Http2Connection.DEGRADED_PONG_TIMEOUT_NS);
    }

    /* renamed from: F */
    public static final int m130448F(long j14) {
        if (m130455M(j14)) {
            return 0;
        }
        return (int) (m130445C(j14) % 60);
    }

    /* renamed from: G */
    public static final DurationUnit m130449G(long j14) {
        return m130454L(j14) ? DurationUnit.f164531e : DurationUnit.f164533g;
    }

    /* renamed from: H */
    public static final long m130450H(long j14) {
        return j14 >> 1;
    }

    /* renamed from: I */
    public static int m130451I(long j14) {
        return Long.hashCode(j14);
    }

    /* renamed from: J */
    public static final boolean m130452J(long j14) {
        return !m130455M(j14);
    }

    /* renamed from: K */
    public static final boolean m130453K(long j14) {
        return (((int) j14) & 1) == 1;
    }

    /* renamed from: L */
    public static final boolean m130454L(long j14) {
        return (((int) j14) & 1) == 0;
    }

    /* renamed from: M */
    public static final boolean m130455M(long j14) {
        return j14 == f164526g || j14 == f164527h;
    }

    /* renamed from: N */
    public static final boolean m130456N(long j14) {
        return j14 < 0;
    }

    /* renamed from: O */
    public static final boolean m130457O(long j14) {
        return j14 > 0;
    }

    /* renamed from: P */
    public static final long m130458P(long j14, long j15) {
        return m130459Q(j14, m130466X(j15));
    }

    /* renamed from: Q */
    public static final long m130459Q(long j14, long j15) {
        if (m130455M(j14)) {
            if (m130452J(j15) || (j15 ^ j14) >= 0) {
                return j14;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (m130455M(j15)) {
            return j15;
        }
        if ((((int) j14) & 1) != (((int) j15) & 1)) {
            return m130453K(j14) ? m130470k(j14, m130450H(j14), m130450H(j15)) : m130470k(j14, m130450H(j15), m130450H(j14));
        }
        long jM130450H = m130450H(j14) + m130450H(j15);
        return m130454L(j14) ? DurationKt.m130502m(jM130450H) : DurationKt.m130500k(jM130450H);
    }

    /* renamed from: R */
    public static final long m130460R(long j14, double d14) {
        int iM114354c = C38171b.m114354c(d14);
        if (iM114354c == d14) {
            return m130461S(j14, iM114354c);
        }
        DurationUnit durationUnitM130449G = m130449G(j14);
        return DurationKt.m130507r(m130462T(j14, durationUnitM130449G) * d14, durationUnitM130449G);
    }

    /* renamed from: S */
    public static final long m130461S(long j14, int i14) {
        if (m130455M(j14)) {
            if (i14 != 0) {
                return i14 > 0 ? j14 : m130466X(j14);
            }
            throw new IllegalArgumentException("Multiplying infinite duration by zero yields an undefined result.");
        }
        if (i14 == 0) {
            return f164525f;
        }
        long jM130450H = m130450H(j14);
        long j15 = i14;
        long j16 = jM130450H * j15;
        if (!m130454L(j14)) {
            return j16 / j15 == jM130450H ? DurationKt.m130499j(C41123b.m123982t(j16, new LongRange(-4611686018427387903L, 4611686018427387903L))) : C38171b.m114353b(jM130450H) * C38171b.m114352a(i14) > 0 ? f164526g : f164527h;
        }
        if (-2147483647L <= jM130450H && jM130450H < 2147483648L) {
            return DurationKt.m130501l(j16);
        }
        if (j16 / j15 == jM130450H) {
            return DurationKt.m130502m(j16);
        }
        long jM130504o = DurationKt.m130504o(jM130450H);
        long j17 = jM130504o * j15;
        long jM130504o2 = DurationKt.m130504o((jM130450H - DurationKt.m130503n(jM130504o)) * j15) + j17;
        return (j17 / j15 != jM130504o || (jM130504o2 ^ j17) < 0) ? C38171b.m114353b(jM130450H) * C38171b.m114352a(i14) > 0 ? f164526g : f164527h : DurationKt.m130499j(C41123b.m123982t(jM130504o2, new LongRange(-4611686018427387903L, 4611686018427387903L)));
    }

    /* renamed from: T */
    public static final double m130462T(long j14, @NotNull DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (j14 == f164526g) {
            return Double.POSITIVE_INFINITY;
        }
        if (j14 == f164527h) {
            return Double.NEGATIVE_INFINITY;
        }
        return DurationUnitKt__DurationUnitJvmKt.m130512a(m130450H(j14), m130449G(j14), unit);
    }

    @NotNull
    /* renamed from: U */
    public static final String m130463U(long j14) {
        StringBuilder sb4 = new StringBuilder();
        if (m130456N(j14)) {
            sb4.append('-');
        }
        sb4.append("PT");
        long jM130477u = m130477u(j14);
        long jM130480x = m130480x(jM130477u);
        int iM130446D = m130446D(jM130477u);
        int iM130448F = m130448F(jM130477u);
        int iM130447E = m130447E(jM130477u);
        long j15 = m130455M(j14) ? 9999999999999L : jM130480x;
        boolean z14 = false;
        boolean z15 = j15 != 0;
        boolean z16 = (iM130448F == 0 && iM130447E == 0) ? false : true;
        if (iM130446D != 0 || (z16 && z15)) {
            z14 = true;
        }
        if (z15) {
            sb4.append(j15);
            sb4.append('H');
        }
        if (z14) {
            sb4.append(iM130446D);
            sb4.append('M');
        }
        if (z16 || (!z15 && !z14)) {
            m130471l(j14, sb4, iM130448F, iM130447E, 9, "S", true);
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: V */
    public static final long m130464V(long j14, @NotNull DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (j14 == f164526g) {
            return Long.MAX_VALUE;
        }
        if (j14 == f164527h) {
            return Long.MIN_VALUE;
        }
        return DurationUnitKt__DurationUnitJvmKt.m130513b(m130450H(j14), m130449G(j14), unit);
    }

    @NotNull
    /* renamed from: W */
    public static String m130465W(long j14) {
        if (j14 == 0) {
            return "0s";
        }
        if (j14 == f164526g) {
            return "Infinity";
        }
        if (j14 == f164527h) {
            return "-Infinity";
        }
        boolean zM130456N = m130456N(j14);
        StringBuilder sb4 = new StringBuilder();
        if (zM130456N) {
            sb4.append('-');
        }
        long jM130477u = m130477u(j14);
        long jM130479w = m130479w(jM130477u);
        int iM130478v = m130478v(jM130477u);
        int iM130446D = m130446D(jM130477u);
        int iM130448F = m130448F(jM130477u);
        int iM130447E = m130447E(jM130477u);
        int i14 = 0;
        boolean z14 = jM130479w != 0;
        boolean z15 = iM130478v != 0;
        boolean z16 = iM130446D != 0;
        boolean z17 = (iM130448F == 0 && iM130447E == 0) ? false : true;
        if (z14) {
            sb4.append(jM130479w);
            sb4.append('d');
            i14 = 1;
        }
        if (z15 || (z14 && (z16 || z17))) {
            int i15 = i14 + 1;
            if (i14 > 0) {
                sb4.append(' ');
            }
            sb4.append(iM130478v);
            sb4.append('h');
            i14 = i15;
        }
        if (z16 || (z17 && (z15 || z14))) {
            int i16 = i14 + 1;
            if (i14 > 0) {
                sb4.append(' ');
            }
            sb4.append(iM130446D);
            sb4.append('m');
            i14 = i16;
        }
        if (z17) {
            int i17 = i14 + 1;
            if (i14 > 0) {
                sb4.append(' ');
            }
            if (iM130448F != 0 || z14 || z15 || z16) {
                m130471l(j14, sb4, iM130448F, iM130447E, 9, "s", false);
            } else if (iM130447E >= 1000000) {
                m130471l(j14, sb4, iM130447E / 1000000, iM130447E % 1000000, 6, "ms", false);
            } else if (iM130447E >= 1000) {
                m130471l(j14, sb4, iM130447E / 1000, iM130447E % 1000, 3, OTCCPAGeolocationConstants.f65053US, false);
            } else {
                sb4.append(iM130447E);
                sb4.append("ns");
            }
            i14 = i17;
        }
        if (zM130456N && i14 > 1) {
            sb4.insert(1, '(').append(')');
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: X */
    public static final long m130466X(long j14) {
        return DurationKt.m130498i(-m130450H(j14), ((int) j14) & 1);
    }

    /* renamed from: k */
    public static final long m130470k(long j14, long j15, long j16) {
        long jM130504o = DurationKt.m130504o(j16);
        long j17 = j15 + jM130504o;
        if (-4611686018426L > j17 || j17 >= 4611686018427L) {
            return DurationKt.m130499j(C41123b.m123981s(j17, -4611686018427387903L, 4611686018427387903L));
        }
        return DurationKt.m130501l(DurationKt.m130503n(j17) + (j16 - DurationKt.m130503n(jM130504o)));
    }

    /* renamed from: l */
    public static final void m130471l(long j14, StringBuilder sb4, int i14, int i15, int i16, String str, boolean z14) {
        sb4.append(i14);
        if (i15 != 0) {
            sb4.append('.');
            String strX0 = StringsKt.m130359x0(String.valueOf(i15), i16, '0');
            int i17 = -1;
            int length = strX0.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i18 = length - 1;
                    if (strX0.charAt(length) != '0') {
                        i17 = length;
                        break;
                    } else if (i18 < 0) {
                        break;
                    } else {
                        length = i18;
                    }
                }
            }
            int i19 = i17 + 1;
            if (z14 || i19 >= 3) {
                sb4.append((CharSequence) strX0, 0, ((i17 + 3) / 3) * 3);
                Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            } else {
                sb4.append((CharSequence) strX0, 0, i19);
                Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
            }
        }
        sb4.append(str);
    }

    /* renamed from: m */
    public static final /* synthetic */ Duration m130472m(long j14) {
        return new Duration(j14);
    }

    /* renamed from: q */
    public static int m130473q(long j14, long j15) {
        long j16 = j14 ^ j15;
        if (j16 < 0 || (((int) j16) & 1) == 0) {
            return Intrinsics.m123815j(j14, j15);
        }
        int i14 = (((int) j14) & 1) - (((int) j15) & 1);
        return m130456N(j14) ? -i14 : i14;
    }

    /* renamed from: r */
    public static long m130474r(long j14) {
        if (!DurationJvmKt.m130489a()) {
            return j14;
        }
        if (m130454L(j14)) {
            long jM130450H = m130450H(j14);
            if (-4611686018426999999L <= jM130450H && jM130450H < 4611686018427000000L) {
                return j14;
            }
            throw new AssertionError(m130450H(j14) + " ns is out of nanoseconds range");
        }
        long jM130450H2 = m130450H(j14);
        if (-4611686018427387903L > jM130450H2 || jM130450H2 >= 4611686018427387904L) {
            throw new AssertionError(m130450H(j14) + " ms is out of milliseconds range");
        }
        long jM130450H3 = m130450H(j14);
        if (-4611686018426L > jM130450H3 || jM130450H3 >= 4611686018427L) {
            return j14;
        }
        throw new AssertionError(m130450H(j14) + " ms is denormalized");
    }

    /* renamed from: s */
    public static boolean m130475s(long j14, Object obj) {
        return (obj instanceof Duration) && j14 == ((Duration) obj).getRawValue();
    }

    /* renamed from: t */
    public static final boolean m130476t(long j14, long j15) {
        return j14 == j15;
    }

    /* renamed from: u */
    public static final long m130477u(long j14) {
        return m130456N(j14) ? m130466X(j14) : j14;
    }

    /* renamed from: v */
    public static final int m130478v(long j14) {
        if (m130455M(j14)) {
            return 0;
        }
        return (int) (m130480x(j14) % 24);
    }

    /* renamed from: w */
    public static final long m130479w(long j14) {
        return m130464V(j14, DurationUnit.f164537k);
    }

    /* renamed from: x */
    public static final long m130480x(long j14) {
        return m130464V(j14, DurationUnit.f164536j);
    }

    /* renamed from: y */
    public static final long m130481y(long j14) {
        return m130464V(j14, DurationUnit.f164532f);
    }

    /* renamed from: z */
    public static final long m130482z(long j14) {
        return (m130453K(j14) && m130452J(j14)) ? m130450H(j14) : m130464V(j14, DurationUnit.f164533g);
    }

    /* renamed from: Y, reason: from getter */
    public final /* synthetic */ long getRawValue() {
        return this.rawValue;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Duration duration) {
        return m130484p(duration.getRawValue());
    }

    public boolean equals(Object obj) {
        return m130475s(this.rawValue, obj);
    }

    public int hashCode() {
        return m130451I(this.rawValue);
    }

    /* renamed from: p */
    public int m130484p(long j14) {
        return m130473q(this.rawValue, j14);
    }

    @NotNull
    public String toString() {
        return m130465W(this.rawValue);
    }
}
