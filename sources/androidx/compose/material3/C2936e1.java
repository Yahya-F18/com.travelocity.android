package androidx.compose.material3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Slider.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\n\b\u0081@\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0019\u001a\u00020\u00148FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001c\u001a\u00020\u00148FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001a\u0010\u0016\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u001e"}, m122960d2 = {"Landroidx/compose/material3/e1;", "", "", "packedValue", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(J)J", "", "i", "(J)Ljava/lang/String;", "", "h", "(J)I", "other", "", "d", "(JLjava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "getPackedValue", "()J", "", "g", "(J)F", "getStart$annotations", "()V", "start", PhoneLaunchActivity.TAG, "getEndInclusive$annotations", "endInclusive", "b", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
@SourceDebugExtension
/* renamed from: androidx.compose.material3.e1 */
/* loaded from: classes.dex */
public final class C2936e1 {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final long f16811c = SliderKt.m11446g(Float.NaN, Float.NaN);

    /* renamed from: a, reason: from kotlin metadata */
    public final long packedValue;

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\n"}, m122960d2 = {"Landroidx/compose/material3/e1$a;", "", "<init>", "()V", "Landroidx/compose/material3/e1;", "Unspecified", "J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()J", "getUnspecified-FYbKRX4$annotations", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.e1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final long m11702a() {
            return C2936e1.f16811c;
        }

        public Companion() {
        }
    }

    public /* synthetic */ C2936e1(long j14) {
        this.packedValue = j14;
    }

    /* renamed from: b */
    public static final /* synthetic */ C2936e1 m11693b(long j14) {
        return new C2936e1(j14);
    }

    /* renamed from: d */
    public static boolean m11695d(long j14, Object obj) {
        return (obj instanceof C2936e1) && j14 == ((C2936e1) obj).getPackedValue();
    }

    /* renamed from: e */
    public static final boolean m11696e(long j14, long j15) {
        return j14 == j15;
    }

    /* renamed from: f */
    public static final float m11697f(long j14) {
        if (j14 != f16811c) {
            return Float.intBitsToFloat((int) (j14 & 4294967295L));
        }
        throw new IllegalStateException("SliderRange is unspecified");
    }

    /* renamed from: g */
    public static final float m11698g(long j14) {
        if (j14 != f16811c) {
            return Float.intBitsToFloat((int) (j14 >> 32));
        }
        throw new IllegalStateException("SliderRange is unspecified");
    }

    /* renamed from: h */
    public static int m11699h(long j14) {
        return Long.hashCode(j14);
    }

    @NotNull
    /* renamed from: i */
    public static String m11700i(long j14) {
        if (!SliderKt.m11461v(j14)) {
            return "FloatRange.Unspecified";
        }
        return m11698g(j14) + TypeaheadConstants.TWO_DOT_VALUE + m11697f(j14);
    }

    public boolean equals(Object obj) {
        return m11695d(this.packedValue, obj);
    }

    public int hashCode() {
        return m11699h(this.packedValue);
    }

    /* renamed from: j, reason: from getter */
    public final /* synthetic */ long getPackedValue() {
        return this.packedValue;
    }

    @NotNull
    public String toString() {
        return m11700i(this.packedValue);
    }

    /* renamed from: c */
    public static long m11694c(long j14) {
        return j14;
    }
}
