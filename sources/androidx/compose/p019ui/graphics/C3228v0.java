package androidx.compose.p019ui.graphics;

import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Segment;

/* compiled from: Float16.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0005\b\u0081@\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u0088\u0001\u0007\u0092\u0001\u00020\u0006¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/graphics/v0;", "", "", "value", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)S", "", "halfValue", "b", "(S)S", "d", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
@SourceDebugExtension
/* renamed from: androidx.compose.ui.graphics.v0 */
/* loaded from: classes.dex */
public final class C3228v0 implements Comparable<C3228v0> {

    /* renamed from: e */
    public static final short f18236e = m13610b(5120);

    /* renamed from: f */
    public static final short f18237f = m13610b(-1025);

    /* renamed from: g */
    public static final short f18238g = m13610b(31743);

    /* renamed from: h */
    public static final short f18239h = m13610b(1024);

    /* renamed from: i */
    public static final short f18240i = m13610b(1);

    /* renamed from: j */
    public static final short f18241j = m13610b(32256);

    /* renamed from: k */
    public static final short f18242k = m13610b(-1024);

    /* renamed from: l */
    public static final short f18243l = m13610b(Short.MIN_VALUE);

    /* renamed from: m */
    public static final short f18244m = m13610b(31744);

    /* renamed from: n */
    public static final short f18245n = m13610b(0);

    /* renamed from: a */
    public static short m13609a(float f14) {
        int i14;
        int iFloatToRawIntBits = Float.floatToRawIntBits(f14);
        int i15 = iFloatToRawIntBits >>> 31;
        int i16 = (iFloatToRawIntBits >>> 23) & SuggestionResultType.REGION;
        int i17 = 8388607 & iFloatToRawIntBits;
        int i18 = 31;
        int i19 = 0;
        if (i16 != 255) {
            int i24 = i16 - 112;
            if (i24 >= 31) {
                i18 = 49;
            } else if (i24 > 0) {
                i19 = i17 >> 13;
                if ((iFloatToRawIntBits & 4096) != 0) {
                    i14 = (((i24 << 10) | i19) + 1) | (i15 << 15);
                    return m13610b((short) i14);
                }
                i18 = i24;
            } else if (i24 >= -10) {
                int i25 = (8388608 | i17) >> (1 - i24);
                if ((i25 & 4096) != 0) {
                    i25 += Segment.SIZE;
                }
                i18 = 0;
                i19 = i25 >> 13;
            } else {
                i18 = 0;
            }
        } else if (i17 != 0) {
            i19 = 512;
        }
        i14 = (i15 << 15) | (i18 << 10) | i19;
        return m13610b((short) i14);
    }

    /* renamed from: b */
    public static short m13610b(short s14) {
        return s14;
    }
}
