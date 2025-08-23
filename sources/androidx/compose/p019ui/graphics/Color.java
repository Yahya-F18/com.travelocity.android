package androidx.compose.p019ui.graphics;

import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.UnsignedKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p196e1.AbstractC23811c;
import p196e1.C23812d;
import p196e1.C23815g;

/* compiled from: Color.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087@\u0018\u0000 +2\u00020\u0001:\u0001+B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\b\u0010\tJ=\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\nH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0007\u001a\u00020\u00068FX\u0087\u0004¢\u0006\f\u0012\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\f\u001a\u00020\n8FX\u0087\u0004¢\u0006\f\u0012\u0004\b$\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\r\u001a\u00020\n8FX\u0087\u0004¢\u0006\f\u0012\u0004\b&\u0010!\u001a\u0004\b%\u0010#R\u001a\u0010\u000e\u001a\u00020\n8FX\u0087\u0004¢\u0006\f\u0012\u0004\b(\u0010!\u001a\u0004\b'\u0010#R\u001a\u0010\u000b\u001a\u00020\n8FX\u0087\u0004¢\u0006\f\u0012\u0004\b*\u0010!\u001a\u0004\b)\u0010#\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006,"}, m122960d2 = {"Landroidx/compose/ui/graphics/Color;", "", "Lkotlin/ULong;", "value", "k", "(J)J", "Le1/c;", "colorSpace", "l", "(JLe1/c;)J", "", "alpha", "red", "green", "blue", "m", "(JFFFF)J", "", "w", "(J)Ljava/lang/String;", "", Defaults.ABLY_VERSION_PARAM, "(J)I", "other", "", "o", "(JLjava/lang/Object;)Z", "J", "getValue-s-VKNKU", "()J", "s", "(J)Le1/c;", "getColorSpace$annotations", "()V", "u", "(J)F", "getRed$annotations", "t", "getGreen$annotations", "r", "getBlue$annotations", "q", "getAlpha$annotations", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
@SourceDebugExtension
/* loaded from: classes.dex */
public final class Color {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b */
    public static final long f18039b = ColorKt.Color(4278190080L);

    /* renamed from: c */
    public static final long f18040c = ColorKt.Color(4282664004L);

    /* renamed from: d */
    public static final long f18041d = ColorKt.Color(4287137928L);

    /* renamed from: e */
    public static final long f18042e = ColorKt.Color(4291611852L);

    /* renamed from: f */
    public static final long f18043f = ColorKt.Color(4294967295L);

    /* renamed from: g */
    public static final long f18044g = ColorKt.Color(4294901760L);

    /* renamed from: h */
    public static final long f18045h = ColorKt.Color(4278255360L);

    /* renamed from: i */
    public static final long f18046i = ColorKt.Color(4278190335L);

    /* renamed from: j */
    public static final long f18047j = ColorKt.Color(4294967040L);

    /* renamed from: k */
    public static final long f18048k = ColorKt.Color(4278255615L);

    /* renamed from: l */
    public static final long f18049l = ColorKt.Color(4294902015L);

    /* renamed from: m */
    public static final long f18050m = ColorKt.Color(0);

    /* renamed from: n */
    public static final long f18051n = ColorKt.Color(0.0f, 0.0f, 0.0f, 0.0f, C23815g.f83478a.m70013y());
    private final long value;

    /* compiled from: Color.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR&\u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\n\u0010\u0006\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\u000b\u0010\bR&\u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\r\u0010\u0006\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u000e\u0010\bR&\u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0010\u0010\u0006\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0011\u0010\bR&\u0010\u0013\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0013\u0010\u0006\u0012\u0004\b\u0015\u0010\u0003\u001a\u0004\b\u0014\u0010\bR&\u0010\u0016\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0016\u0010\u0006\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0017\u0010\bR&\u0010\u0019\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0019\u0010\u0006\u0012\u0004\b\u001b\u0010\u0003\u001a\u0004\b\u001a\u0010\bR&\u0010\u001c\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001c\u0010\u0006\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001d\u0010\bR&\u0010\u001f\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001f\u0010\u0006\u0012\u0004\b!\u0010\u0003\u001a\u0004\b \u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\""}, m122960d2 = {"Landroidx/compose/ui/graphics/Color$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "Black", "J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()J", "getBlack-0d7_KjU$annotations", "DarkGray", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getDarkGray-0d7_KjU$annotations", "Gray", "d", "getGray-0d7_KjU$annotations", "LightGray", "e", "getLightGray-0d7_KjU$annotations", "White", "i", "getWhite-0d7_KjU$annotations", "Red", PhoneLaunchActivity.TAG, "getRed-0d7_KjU$annotations", "Blue", "b", "getBlue-0d7_KjU$annotations", "Transparent", "g", "getTransparent-0d7_KjU$annotations", "Unspecified", "h", "getUnspecified-0d7_KjU$annotations", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.graphics.Color$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final long m13131a() {
            return Color.f18039b;
        }

        /* renamed from: b */
        public final long m13132b() {
            return Color.f18046i;
        }

        /* renamed from: c */
        public final long m13133c() {
            return Color.f18040c;
        }

        /* renamed from: d */
        public final long m13134d() {
            return Color.f18041d;
        }

        /* renamed from: e */
        public final long m13135e() {
            return Color.f18042e;
        }

        /* renamed from: f */
        public final long m13136f() {
            return Color.f18044g;
        }

        /* renamed from: g */
        public final long m13137g() {
            return Color.f18050m;
        }

        /* renamed from: h */
        public final long m13138h() {
            return Color.f18051n;
        }

        /* renamed from: i */
        public final long m13139i() {
            return Color.f18043f;
        }

        public Companion() {
        }
    }

    public /* synthetic */ Color(long j14) {
        this.value = j14;
    }

    /* renamed from: j */
    public static final /* synthetic */ Color m13116j(long j14) {
        return new Color(j14);
    }

    /* renamed from: l */
    public static final long m13118l(long j14, @NotNull AbstractC23811c abstractC23811c) {
        return C23812d.m69979i(m13125s(j14), abstractC23811c, 0, 2, null).mo70014a(j14);
    }

    /* renamed from: m */
    public static final long m13119m(long j14, float f14, float f15, float f16, float f17) {
        return ColorKt.Color(f15, f16, f17, f14, m13125s(j14));
    }

    /* renamed from: n */
    public static /* synthetic */ long m13120n(long j14, float f14, float f15, float f16, float f17, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = m13123q(j14);
        }
        float f18 = f14;
        if ((i14 & 2) != 0) {
            f15 = m13127u(j14);
        }
        float f19 = f15;
        if ((i14 & 4) != 0) {
            f16 = m13126t(j14);
        }
        float f24 = f16;
        if ((i14 & 8) != 0) {
            f17 = m13124r(j14);
        }
        return m13119m(j14, f18, f19, f24, f17);
    }

    /* renamed from: o */
    public static boolean m13121o(long j14, Object obj) {
        return (obj instanceof Color) && j14 == ((Color) obj).getValue();
    }

    /* renamed from: p */
    public static final boolean m13122p(long j14, long j15) {
        return ULong.m123041k(j14, j15);
    }

    /* renamed from: q */
    public static final float m13123q(long j14) {
        float fM123088d;
        float f14;
        if (ULong.m123039b(63 & j14) == 0) {
            fM123088d = (float) UnsignedKt.m123088d(ULong.m123039b(ULong.m123039b(j14 >>> 56) & 255));
            f14 = 255.0f;
        } else {
            fM123088d = (float) UnsignedKt.m123088d(ULong.m123039b(ULong.m123039b(j14 >>> 6) & 1023));
            f14 = 1023.0f;
        }
        return fM123088d / f14;
    }

    /* renamed from: r */
    public static final float m13124r(long j14) {
        int i14;
        int i15;
        int i16;
        if (ULong.m123039b(63 & j14) == 0) {
            return ((float) UnsignedKt.m123088d(ULong.m123039b(ULong.m123039b(j14 >>> 32) & 255))) / 255.0f;
        }
        short sM123039b = (short) ULong.m123039b(ULong.m123039b(j14 >>> 16) & WebSocketProtocol.PAYLOAD_SHORT_MAX);
        int i17 = 32768 & sM123039b;
        int i18 = ((65535 & sM123039b) >>> 10) & 31;
        int i19 = sM123039b & 1023;
        if (i18 != 0) {
            int i24 = i19 << 13;
            if (i18 == 31) {
                i14 = SuggestionResultType.REGION;
                if (i24 != 0) {
                    i24 |= 4194304;
                }
            } else {
                i14 = i18 + 112;
            }
            int i25 = i14;
            i15 = i24;
            i16 = i25;
        } else {
            if (i19 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i19 + 1056964608) - C3238w0.f18348c;
                return i17 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i16 = 0;
            i15 = 0;
        }
        return Float.intBitsToFloat((i16 << 23) | (i17 << 16) | i15);
    }

    @NotNull
    /* renamed from: s */
    public static final AbstractC23811c m13125s(long j14) {
        C23815g c23815g = C23815g.f83478a;
        return c23815g.m70000l()[(int) ULong.m123039b(j14 & 63)];
    }

    /* renamed from: t */
    public static final float m13126t(long j14) {
        int i14;
        int i15;
        int i16;
        if (ULong.m123039b(63 & j14) == 0) {
            return ((float) UnsignedKt.m123088d(ULong.m123039b(ULong.m123039b(j14 >>> 40) & 255))) / 255.0f;
        }
        short sM123039b = (short) ULong.m123039b(ULong.m123039b(j14 >>> 32) & WebSocketProtocol.PAYLOAD_SHORT_MAX);
        int i17 = 32768 & sM123039b;
        int i18 = ((65535 & sM123039b) >>> 10) & 31;
        int i19 = sM123039b & 1023;
        if (i18 != 0) {
            int i24 = i19 << 13;
            if (i18 == 31) {
                i14 = SuggestionResultType.REGION;
                if (i24 != 0) {
                    i24 |= 4194304;
                }
            } else {
                i14 = i18 + 112;
            }
            int i25 = i14;
            i15 = i24;
            i16 = i25;
        } else {
            if (i19 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i19 + 1056964608) - C3238w0.f18348c;
                return i17 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i16 = 0;
            i15 = 0;
        }
        return Float.intBitsToFloat((i16 << 23) | (i17 << 16) | i15);
    }

    /* renamed from: u */
    public static final float m13127u(long j14) {
        int i14;
        int i15;
        int i16;
        if (ULong.m123039b(63 & j14) == 0) {
            return ((float) UnsignedKt.m123088d(ULong.m123039b(ULong.m123039b(j14 >>> 48) & 255))) / 255.0f;
        }
        short sM123039b = (short) ULong.m123039b(ULong.m123039b(j14 >>> 48) & WebSocketProtocol.PAYLOAD_SHORT_MAX);
        int i17 = 32768 & sM123039b;
        int i18 = ((65535 & sM123039b) >>> 10) & 31;
        int i19 = sM123039b & 1023;
        if (i18 != 0) {
            int i24 = i19 << 13;
            if (i18 == 31) {
                i14 = SuggestionResultType.REGION;
                if (i24 != 0) {
                    i24 |= 4194304;
                }
            } else {
                i14 = i18 + 112;
            }
            int i25 = i14;
            i15 = i24;
            i16 = i25;
        } else {
            if (i19 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i19 + 1056964608) - C3238w0.f18348c;
                return i17 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i16 = 0;
            i15 = 0;
        }
        return Float.intBitsToFloat((i16 << 23) | (i17 << 16) | i15);
    }

    /* renamed from: v */
    public static int m13128v(long j14) {
        return ULong.m123042l(j14);
    }

    @NotNull
    /* renamed from: w */
    public static String m13129w(long j14) {
        return "Color(" + m13127u(j14) + ", " + m13126t(j14) + ", " + m13124r(j14) + ", " + m13123q(j14) + ", " + m13125s(j14).getName() + ')';
    }

    public boolean equals(Object obj) {
        return m13121o(this.value, obj);
    }

    public int hashCode() {
        return m13128v(this.value);
    }

    @NotNull
    public String toString() {
        return m13129w(this.value);
    }

    /* renamed from: x, reason: from getter */
    public final /* synthetic */ long getValue() {
        return this.value;
    }

    /* renamed from: k */
    public static long m13117k(long j14) {
        return j14;
    }
}
