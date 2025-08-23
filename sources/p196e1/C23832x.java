package p196e1;

import androidx.compose.p019ui.graphics.ColorKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import io.ably.lib.transport.Defaults;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: Rgb.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 c2\u00020\u0001:\u0001.B]\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014B1\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0015\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0016BA\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0019B!\b\u0010\u0012\u0006\u0010\u001a\u001a\u00020\u0000\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\"J'\u0010'\u001a\u00020&2\u0006\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\fH\u0010¢\u0006\u0004\b'\u0010(J'\u0010)\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\fH\u0010¢\u0006\u0004\b)\u0010*J=\u00100\u001a\u00020/2\u0006\u0010+\u001a\u00020\f2\u0006\u0010,\u001a\u00020\f2\u0006\u0010-\u001a\u00020\f2\u0006\u0010.\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0001H\u0010ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b2\u0010\"J\u001a\u00106\u001a\u0002052\b\u00104\u001a\u0004\u0018\u000103H\u0096\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0011H\u0016¢\u0006\u0004\b8\u00109R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010:\u001a\u0004\b;\u0010<R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010=R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010=R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001a\u0010\b\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010D\u001a\u0004\bG\u0010FR\u001a\u0010J\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bH\u0010D\u001a\u0004\bI\u0010FR\u001a\u0010N\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010K\u001a\u0004\bL\u0010MR#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170O8\u0006¢\u0006\f\n\u0004\b)\u0010P\u001a\u0004\bQ\u0010RR\u001a\u0010T\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u0010K\u001a\u0004\bS\u0010MR\u001a\u0010W\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bU\u0010K\u001a\u0004\bV\u0010MR#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170O8\u0006¢\u0006\f\n\u0004\bX\u0010P\u001a\u0004\bY\u0010RR\u001a\u0010\\\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bZ\u0010K\u001a\u0004\b[\u0010MR\u001a\u0010_\u001a\u0002058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u001a\u0010b\u001a\u0002058\u0016X\u0096\u0004¢\u0006\f\n\u0004\ba\u0010^\u001a\u0004\bC\u0010`\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006d"}, m122960d2 = {"Le1/x;", "Le1/c;", "", "name", "", "primaries", "Le1/z;", "whitePoint", "transform", "Le1/j;", "oetf", "eotf", "", "min", "max", "Le1/y;", "transferParameters", "", "id", "<init>", "(Ljava/lang/String;[FLe1/z;[FLe1/j;Le1/j;FFLe1/y;I)V", "function", "(Ljava/lang/String;[FLe1/z;Le1/y;I)V", "", "gamma", "(Ljava/lang/String;[FLe1/z;DFFI)V", "colorSpace", "(Le1/x;[FLe1/z;)V", CarsTestingTags.CHECKBOX_COMPONENT, PhoneLaunchActivity.TAG, "(I)F", "e", Defaults.ABLY_VERSION_PARAM, "l", "([F)[F", "v0", "v1", "v2", "", "j", "(FFF)J", "m", "(FFF)F", "x", "y", "z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/graphics/Color;", "n", "(FFFFLe1/c;)J", "b", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Le1/z;", "R", "()Le1/z;", "F", "g", "h", "Le1/y;", "P", "()Le1/y;", "i", "[F", "O", "()[F", "Q", "k", "K", "inverseTransform", "Le1/j;", "N", "()Le1/j;", "oetfOrig", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "L", "()Lkotlin/jvm/functions/Function1;", "M", "oetfFunc", "o", "J", "eotfOrig", "p", "H", "q", "I", "eotfFunc", "r", "Z", "isWideGamut", "()Z", "s", "isSrgb", "t", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e1.x */
/* loaded from: classes.dex */
public final class C23832x extends AbstractC23811c {

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: u */
    @NotNull
    public static final InterfaceC23818j f83544u = new InterfaceC23818j() { // from class: e1.q
        @Override // p196e1.InterfaceC23818j
        /* renamed from: a */
        public final double mo13542a(double d14) {
            return C23832x.m70050x(d14);
        }
    };

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final WhitePoint whitePoint;

    /* renamed from: f, reason: from kotlin metadata */
    public final float min;

    /* renamed from: g, reason: from kotlin metadata */
    public final float max;

    /* renamed from: h, reason: from kotlin metadata */
    public final TransferParameters transferParameters;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final float[] primaries;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final float[] transform;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final float[] inverseTransform;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC23818j oetfOrig;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Function1<Double, Double> oetf;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC23818j oetfFunc;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC23818j eotfOrig;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Function1<Double, Double> eotf;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC23818j eotfFunc;

    /* renamed from: r, reason: from kotlin metadata */
    public final boolean isWideGamut;

    /* renamed from: s, reason: from kotlin metadata */
    public final boolean isSrgb;

    /* compiled from: Rgb.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u001a\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010!\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"Le1/x$a;", "", "<init>", "()V", "", "primaries", "Le1/z;", "whitePoint", "Le1/j;", "OETF", "EOTF", "", "min", "max", "", "id", "", "j", "([FLe1/z;Le1/j;Le1/j;FFI)Z", "", "point", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", PhoneLaunchActivity.TAG, "(DLe1/j;Le1/j;)Z", "k", "([FFF)Z", "e", "([F)F", "ax", "ay", "bx", "by", "i", "(FFFF)F", "p1", "p2", "h", "([F[F)Z", "l", "([F)[F", "g", "([FLe1/z;)[F", "DoubleIdentity", "Le1/j;", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: e1.x$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: e */
        public final float m70068e(float[] primaries) {
            float f14 = primaries[0];
            float f15 = primaries[1];
            float f16 = primaries[2];
            float f17 = primaries[3];
            float f18 = primaries[4];
            float f19 = primaries[5];
            float f24 = ((((((f14 * f17) + (f15 * f18)) + (f16 * f19)) - (f17 * f18)) - (f15 * f16)) - (f14 * f19)) * 0.5f;
            return f24 < 0.0f ? -f24 : f24;
        }

        /* renamed from: f */
        public final boolean m70069f(double point, InterfaceC23818j a14, InterfaceC23818j b14) {
            return Math.abs(a14.mo13542a(point) - b14.mo13542a(point)) <= 0.001d;
        }

        /* renamed from: g */
        public final float[] m70070g(float[] primaries, WhitePoint whitePoint) {
            float f14 = primaries[0];
            float f15 = primaries[1];
            float f16 = primaries[2];
            float f17 = primaries[3];
            float f18 = primaries[4];
            float f19 = primaries[5];
            float x14 = whitePoint.getX();
            float y14 = whitePoint.getY();
            float f24 = 1;
            float f25 = (f24 - f14) / f15;
            float f26 = (f24 - f16) / f17;
            float f27 = (f24 - f18) / f19;
            float f28 = (f24 - x14) / y14;
            float f29 = f14 / f15;
            float f34 = (f16 / f17) - f29;
            float f35 = (x14 / y14) - f29;
            float f36 = f26 - f25;
            float f37 = (f18 / f19) - f29;
            float f38 = (((f28 - f25) * f34) - (f35 * f36)) / (((f27 - f25) * f34) - (f36 * f37));
            float f39 = (f35 - (f37 * f38)) / f34;
            float f44 = (1.0f - f39) - f38;
            float f45 = f44 / f15;
            float f46 = f39 / f17;
            float f47 = f38 / f19;
            return new float[]{f45 * f14, f44, f45 * ((1.0f - f14) - f15), f46 * f16, f39, f46 * ((1.0f - f16) - f17), f47 * f18, f38, f47 * ((1.0f - f18) - f19)};
        }

        /* renamed from: h */
        public final boolean m70071h(float[] p14, float[] p24) {
            float f14 = p14[0];
            float f15 = p24[0];
            float f16 = p14[1];
            float f17 = p24[1];
            float f18 = p14[2] - p24[2];
            float f19 = p14[3] - p24[3];
            float f24 = p14[4];
            float f25 = p24[4];
            float f26 = p14[5];
            float f27 = p24[5];
            float[] fArr = {f14 - f15, f16 - f17, f18, f19, f24 - f25, f26 - f27};
            return m70072i(fArr[0], fArr[1], f15 - f25, f17 - f27) >= 0.0f && m70072i(p24[0] - p24[2], p24[1] - p24[3], fArr[0], fArr[1]) >= 0.0f && m70072i(fArr[2], fArr[3], p24[2] - p24[0], p24[3] - p24[1]) >= 0.0f && m70072i(p24[2] - p24[4], p24[3] - p24[5], fArr[2], fArr[3]) >= 0.0f && m70072i(fArr[4], fArr[5], p24[4] - p24[2], p24[5] - p24[3]) >= 0.0f && m70072i(p24[4] - p24[0], p24[5] - p24[1], fArr[4], fArr[5]) >= 0.0f;
        }

        /* renamed from: i */
        public final float m70072i(float ax4, float ay3, float bx4, float by) {
            return (ax4 * by) - (ay3 * bx4);
        }

        /* renamed from: j */
        public final boolean m70073j(float[] primaries, WhitePoint whitePoint, InterfaceC23818j OETF, InterfaceC23818j EOTF, float min, float max, int id4) {
            if (id4 == 0) {
                return true;
            }
            C23815g c23815g = C23815g.f83478a;
            if (!C23812d.m69977g(primaries, c23815g.m70012x()) || !C23812d.m69976f(whitePoint, C23819k.f83513a.m70024e()) || min != 0.0f || max != 1.0f) {
                return false;
            }
            C23832x c23832xM70011w = c23815g.m70011w();
            for (double d14 = MapConstants.DEFAULT_COORDINATE; d14 <= 1.0d; d14 += 0.00392156862745098d) {
                if (!m70069f(d14, OETF, c23832xM70011w.getOetfOrig()) || !m70069f(d14, EOTF, c23832xM70011w.getEotfOrig())) {
                    return false;
                }
            }
            return true;
        }

        /* renamed from: k */
        public final boolean m70074k(float[] primaries, float min, float max) {
            float fM70068e = m70068e(primaries);
            C23815g c23815g = C23815g.f83478a;
            if (fM70068e / m70068e(c23815g.m70007s()) <= 0.9f || !m70071h(primaries, c23815g.m70012x())) {
                return min < 0.0f && max > 1.0f;
            }
            return true;
        }

        /* renamed from: l */
        public final float[] m70075l(float[] primaries) {
            float[] fArr = new float[6];
            if (primaries.length != 9) {
                ArraysKt___ArraysJvmKt.m123156n(primaries, fArr, 0, 0, 6, 6, null);
                return fArr;
            }
            float f14 = primaries[0];
            float f15 = primaries[1];
            float f16 = f14 + f15 + primaries[2];
            fArr[0] = f14 / f16;
            fArr[1] = f15 / f16;
            float f17 = primaries[3];
            float f18 = primaries[4];
            float f19 = f17 + f18 + primaries[5];
            fArr[2] = f17 / f19;
            fArr[3] = f18 / f19;
            float f24 = primaries[6];
            float f25 = primaries[7];
            float f26 = f24 + f25 + primaries[8];
            fArr[4] = f24 / f26;
            fArr[5] = f25 / f26;
            return fArr;
        }

        public Companion() {
        }
    }

    /* compiled from: Rgb.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0006\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "x", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(D)Ljava/lang/Double;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: e1.x$b */
    public static final class b extends Lambda implements Function1<Double, Double> {
        public b() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Double m70076a(double d14) {
            return Double.valueOf(C23832x.this.getEotfOrig().mo13542a(C41123b.m123977o(d14, C23832x.this.min, C23832x.this.max)));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Double invoke(Double d14) {
            return m70076a(d14.doubleValue());
        }
    }

    /* compiled from: Rgb.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0006\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "x", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(D)Ljava/lang/Double;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: e1.x$c */
    public static final class c extends Lambda implements Function1<Double, Double> {
        public c() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Double m70077a(double d14) {
            return Double.valueOf(C41123b.m123977o(C23832x.this.getOetfOrig().mo13542a(d14), C23832x.this.min, C23832x.this.max));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Double invoke(Double d14) {
            return m70077a(d14.doubleValue());
        }
    }

    public C23832x(@NotNull String str, @NotNull float[] fArr, @NotNull WhitePoint whitePoint, float[] fArr2, @NotNull InterfaceC23818j interfaceC23818j, @NotNull InterfaceC23818j interfaceC23818j2, float f14, float f15, TransferParameters transferParameters, int i14) {
        super(str, C23810b.INSTANCE.m69962b(), i14, null);
        this.whitePoint = whitePoint;
        this.min = f14;
        this.max = f15;
        this.transferParameters = transferParameters;
        this.oetfOrig = interfaceC23818j;
        this.oetf = new c();
        this.oetfFunc = new InterfaceC23818j() { // from class: e1.o
            @Override // p196e1.InterfaceC23818j
            /* renamed from: a */
            public final double mo13542a(double d14) {
                return C23832x.m70040S(this.f83535a, d14);
            }
        };
        this.eotfOrig = interfaceC23818j2;
        this.eotf = new b();
        this.eotfFunc = new InterfaceC23818j() { // from class: e1.p
            @Override // p196e1.InterfaceC23818j
            /* renamed from: a */
            public final double mo13542a(double d14) {
                return C23832x.m70039G(this.f83536a, d14);
            }
        };
        if (fArr.length != 6 && fArr.length != 9) {
            throw new IllegalArgumentException("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
        }
        if (f14 >= f15) {
            throw new IllegalArgumentException("Invalid range: min=" + f14 + ", max=" + f15 + "; min must be strictly < max");
        }
        Companion companion = INSTANCE;
        float[] fArrM70075l = companion.m70075l(fArr);
        this.primaries = fArrM70075l;
        if (fArr2 == null) {
            this.transform = companion.m70070g(fArrM70075l, whitePoint);
        } else {
            if (fArr2.length != 9) {
                throw new IllegalArgumentException("Transform must have 9 entries! Has " + fArr2.length);
            }
            this.transform = fArr2;
        }
        this.inverseTransform = C23812d.m69981k(this.transform);
        this.isWideGamut = companion.m70074k(fArrM70075l, f14, f15);
        this.isSrgb = companion.m70073j(fArrM70075l, whitePoint, interfaceC23818j, interfaceC23818j2, f14, f15, i14);
    }

    /* renamed from: A */
    public static final double m70033A(TransferParameters transferParameters, double d14) {
        return C23812d.m69985o(d14, transferParameters.getA(), transferParameters.getB(), transferParameters.getC(), transferParameters.getD(), transferParameters.getGamma());
    }

    /* renamed from: B */
    public static final double m70034B(TransferParameters transferParameters, double d14) {
        return C23812d.m69986p(d14, transferParameters.getA(), transferParameters.getB(), transferParameters.getC(), transferParameters.getD(), transferParameters.getE(), transferParameters.getF(), transferParameters.getGamma());
    }

    /* renamed from: C */
    public static final double m70035C(TransferParameters transferParameters, double d14) {
        return C23812d.m69987q(d14, transferParameters.getA(), transferParameters.getB(), transferParameters.getC(), transferParameters.getD(), transferParameters.getGamma());
    }

    /* renamed from: D */
    public static final double m70036D(TransferParameters transferParameters, double d14) {
        return C23812d.m69988r(d14, transferParameters.getA(), transferParameters.getB(), transferParameters.getC(), transferParameters.getD(), transferParameters.getE(), transferParameters.getF(), transferParameters.getGamma());
    }

    /* renamed from: G */
    public static final double m70039G(C23832x c23832x, double d14) {
        return c23832x.eotfOrig.mo13542a(C41123b.m123977o(d14, c23832x.min, c23832x.max));
    }

    /* renamed from: S */
    public static final double m70040S(C23832x c23832x, double d14) {
        return C41123b.m123977o(c23832x.oetfOrig.mo13542a(d14), c23832x.min, c23832x.max);
    }

    /* renamed from: y */
    public static final double m70051y(double d14, double d15) {
        if (d15 < MapConstants.DEFAULT_COORDINATE) {
            d15 = 0.0d;
        }
        return Math.pow(d15, 1.0d / d14);
    }

    /* renamed from: z */
    public static final double m70052z(double d14, double d15) {
        if (d15 < MapConstants.DEFAULT_COORDINATE) {
            d15 = 0.0d;
        }
        return Math.pow(d15, d14);
    }

    @NotNull
    /* renamed from: H */
    public final Function1<Double, Double> m70053H() {
        return this.eotf;
    }

    @NotNull
    /* renamed from: I, reason: from getter */
    public final InterfaceC23818j getEotfFunc() {
        return this.eotfFunc;
    }

    @NotNull
    /* renamed from: J, reason: from getter */
    public final InterfaceC23818j getEotfOrig() {
        return this.eotfOrig;
    }

    @NotNull
    /* renamed from: K, reason: from getter */
    public final float[] getInverseTransform() {
        return this.inverseTransform;
    }

    @NotNull
    /* renamed from: L */
    public final Function1<Double, Double> m70057L() {
        return this.oetf;
    }

    @NotNull
    /* renamed from: M, reason: from getter */
    public final InterfaceC23818j getOetfFunc() {
        return this.oetfFunc;
    }

    @NotNull
    /* renamed from: N, reason: from getter */
    public final InterfaceC23818j getOetfOrig() {
        return this.oetfOrig;
    }

    @NotNull
    /* renamed from: O, reason: from getter */
    public final float[] getPrimaries() {
        return this.primaries;
    }

    /* renamed from: P, reason: from getter */
    public final TransferParameters getTransferParameters() {
        return this.transferParameters;
    }

    @NotNull
    /* renamed from: Q, reason: from getter */
    public final float[] getTransform() {
        return this.transform;
    }

    @NotNull
    /* renamed from: R, reason: from getter */
    public final WhitePoint getWhitePoint() {
        return this.whitePoint;
    }

    @Override // p196e1.AbstractC23811c
    @NotNull
    /* renamed from: b */
    public float[] mo69946b(@NotNull float[] v14) {
        C23812d.m69984n(this.inverseTransform, v14);
        v14[0] = (float) this.oetfFunc.mo13542a(v14[0]);
        v14[1] = (float) this.oetfFunc.mo13542a(v14[1]);
        v14[2] = (float) this.oetfFunc.mo13542a(v14[2]);
        return v14;
    }

    @Override // p196e1.AbstractC23811c
    /* renamed from: e */
    public float mo69947e(int component) {
        return this.max;
    }

    @Override // p196e1.AbstractC23811c
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || C23832x.class != other.getClass() || !super.equals(other)) {
            return false;
        }
        C23832x c23832x = (C23832x) other;
        if (Float.compare(c23832x.min, this.min) != 0 || Float.compare(c23832x.max, this.max) != 0 || !Intrinsics.m123810e(this.whitePoint, c23832x.whitePoint) || !Arrays.equals(this.primaries, c23832x.primaries)) {
            return false;
        }
        TransferParameters transferParameters = this.transferParameters;
        if (transferParameters != null) {
            return Intrinsics.m123810e(transferParameters, c23832x.transferParameters);
        }
        if (c23832x.transferParameters == null) {
            return true;
        }
        if (Intrinsics.m123810e(this.oetfOrig, c23832x.oetfOrig)) {
            return Intrinsics.m123810e(this.eotfOrig, c23832x.eotfOrig);
        }
        return false;
    }

    @Override // p196e1.AbstractC23811c
    /* renamed from: f */
    public float mo69948f(int component) {
        return this.min;
    }

    @Override // p196e1.AbstractC23811c
    public int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + this.whitePoint.hashCode()) * 31) + Arrays.hashCode(this.primaries)) * 31;
        float f14 = this.min;
        int iFloatToIntBits = (iHashCode + (f14 == 0.0f ? 0 : Float.floatToIntBits(f14))) * 31;
        float f15 = this.max;
        int iFloatToIntBits2 = (iFloatToIntBits + (f15 == 0.0f ? 0 : Float.floatToIntBits(f15))) * 31;
        TransferParameters transferParameters = this.transferParameters;
        int iHashCode2 = iFloatToIntBits2 + (transferParameters != null ? transferParameters.hashCode() : 0);
        return this.transferParameters == null ? (((iHashCode2 * 31) + this.oetfOrig.hashCode()) * 31) + this.eotfOrig.hashCode() : iHashCode2;
    }

    @Override // p196e1.AbstractC23811c
    /* renamed from: i, reason: from getter */
    public boolean getIsSrgb() {
        return this.isSrgb;
    }

    @Override // p196e1.AbstractC23811c
    /* renamed from: j */
    public long mo69949j(float v04, float v14, float v24) {
        float fMo13542a = (float) this.eotfFunc.mo13542a(v04);
        float fMo13542a2 = (float) this.eotfFunc.mo13542a(v14);
        float fMo13542a3 = (float) this.eotfFunc.mo13542a(v24);
        float[] fArr = this.transform;
        float f14 = (fArr[0] * fMo13542a) + (fArr[3] * fMo13542a2) + (fArr[6] * fMo13542a3);
        float f15 = (fArr[1] * fMo13542a) + (fArr[4] * fMo13542a2) + (fArr[7] * fMo13542a3);
        return (Float.floatToRawIntBits(f14) << 32) | (Float.floatToRawIntBits(f15) & 4294967295L);
    }

    @Override // p196e1.AbstractC23811c
    @NotNull
    /* renamed from: l */
    public float[] mo69950l(@NotNull float[] v14) {
        v14[0] = (float) this.eotfFunc.mo13542a(v14[0]);
        v14[1] = (float) this.eotfFunc.mo13542a(v14[1]);
        v14[2] = (float) this.eotfFunc.mo13542a(v14[2]);
        return C23812d.m69984n(this.transform, v14);
    }

    @Override // p196e1.AbstractC23811c
    /* renamed from: m */
    public float mo69951m(float v04, float v14, float v24) {
        float fMo13542a = (float) this.eotfFunc.mo13542a(v04);
        float fMo13542a2 = (float) this.eotfFunc.mo13542a(v14);
        float fMo13542a3 = (float) this.eotfFunc.mo13542a(v24);
        float[] fArr = this.transform;
        return (fArr[2] * fMo13542a) + (fArr[5] * fMo13542a2) + (fArr[8] * fMo13542a3);
    }

    @Override // p196e1.AbstractC23811c
    /* renamed from: n */
    public long mo69952n(float x14, float y14, float z14, float a14, @NotNull AbstractC23811c colorSpace) {
        float[] fArr = this.inverseTransform;
        return ColorKt.Color((float) this.oetfFunc.mo13542a((fArr[0] * x14) + (fArr[3] * y14) + (fArr[6] * z14)), (float) this.oetfFunc.mo13542a((fArr[1] * x14) + (fArr[4] * y14) + (fArr[7] * z14)), (float) this.oetfFunc.mo13542a((fArr[2] * x14) + (fArr[5] * y14) + (fArr[8] * z14)), a14, colorSpace);
    }

    /* renamed from: x */
    public static final double m70050x(double d14) {
        return d14;
    }

    public C23832x(@NotNull String str, @NotNull float[] fArr, @NotNull WhitePoint whitePoint, @NotNull final TransferParameters transferParameters, int i14) {
        this(str, fArr, whitePoint, null, (transferParameters.getE() == MapConstants.DEFAULT_COORDINATE && transferParameters.getF() == MapConstants.DEFAULT_COORDINATE) ? new InterfaceC23818j() { // from class: e1.t
            @Override // p196e1.InterfaceC23818j
            /* renamed from: a */
            public final double mo13542a(double d14) {
                return C23832x.m70033A(transferParameters, d14);
            }
        } : new InterfaceC23818j() { // from class: e1.u
            @Override // p196e1.InterfaceC23818j
            /* renamed from: a */
            public final double mo13542a(double d14) {
                return C23832x.m70034B(transferParameters, d14);
            }
        }, (transferParameters.getE() == MapConstants.DEFAULT_COORDINATE && transferParameters.getF() == MapConstants.DEFAULT_COORDINATE) ? new InterfaceC23818j() { // from class: e1.v
            @Override // p196e1.InterfaceC23818j
            /* renamed from: a */
            public final double mo13542a(double d14) {
                return C23832x.m70035C(transferParameters, d14);
            }
        } : new InterfaceC23818j() { // from class: e1.w
            @Override // p196e1.InterfaceC23818j
            /* renamed from: a */
            public final double mo13542a(double d14) {
                return C23832x.m70036D(transferParameters, d14);
            }
        }, 0.0f, 1.0f, transferParameters, i14);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C23832x(@NotNull String str, @NotNull float[] fArr, @NotNull WhitePoint whitePoint, final double d14, float f14, float f15, int i14) {
        InterfaceC23818j interfaceC23818j;
        InterfaceC23818j interfaceC23818j2;
        if (d14 == 1.0d) {
            interfaceC23818j = f83544u;
        } else {
            interfaceC23818j = new InterfaceC23818j() { // from class: e1.r
                @Override // p196e1.InterfaceC23818j
                /* renamed from: a */
                public final double mo13542a(double d15) {
                    return C23832x.m70051y(d14, d15);
                }
            };
        }
        InterfaceC23818j interfaceC23818j3 = interfaceC23818j;
        if (d14 == 1.0d) {
            interfaceC23818j2 = f83544u;
        } else {
            interfaceC23818j2 = new InterfaceC23818j() { // from class: e1.s
                @Override // p196e1.InterfaceC23818j
                /* renamed from: a */
                public final double mo13542a(double d15) {
                    return C23832x.m70052z(d14, d15);
                }
            };
        }
        this(str, fArr, whitePoint, null, interfaceC23818j3, interfaceC23818j2, f14, f15, new TransferParameters(d14, 1.0d, MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE, 96, null), i14);
    }

    public C23832x(@NotNull C23832x c23832x, @NotNull float[] fArr, @NotNull WhitePoint whitePoint) {
        this(c23832x.getName(), c23832x.primaries, whitePoint, fArr, c23832x.oetfOrig, c23832x.eotfOrig, c23832x.min, c23832x.max, c23832x.transferParameters, -1);
    }
}
