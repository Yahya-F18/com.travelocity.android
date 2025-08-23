package androidx.compose.p019ui.graphics;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TransformOrigin.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0010B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0017\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0019\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u001b"}, m122960d2 = {"Landroidx/compose/ui/graphics/n2;", "", "", "packedValue", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(J)J", "", "i", "(J)Ljava/lang/String;", "", "h", "(J)I", "other", "", "d", "(JLjava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "getPackedValue$annotations", "()V", "", PhoneLaunchActivity.TAG, "(J)F", "pivotFractionX", "g", "pivotFractionY", "b", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
@SourceDebugExtension
/* renamed from: androidx.compose.ui.graphics.n2 */
/* loaded from: classes.dex */
public final class C3204n2 {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final long f18196c = C3208o2.m13518a(0.5f, 0.5f);

    /* renamed from: a, reason: from kotlin metadata */
    public final long packedValue;

    /* compiled from: TransformOrigin.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\t"}, m122960d2 = {"Landroidx/compose/ui/graphics/n2$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/n2;", "Center", "J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()J", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.graphics.n2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final long m13515a() {
            return C3204n2.f18196c;
        }

        public Companion() {
        }
    }

    public /* synthetic */ C3204n2(long j14) {
        this.packedValue = j14;
    }

    /* renamed from: b */
    public static final /* synthetic */ C3204n2 m13506b(long j14) {
        return new C3204n2(j14);
    }

    /* renamed from: d */
    public static boolean m13508d(long j14, Object obj) {
        return (obj instanceof C3204n2) && j14 == ((C3204n2) obj).getPackedValue();
    }

    /* renamed from: e */
    public static final boolean m13509e(long j14, long j15) {
        return j14 == j15;
    }

    /* renamed from: f */
    public static final float m13510f(long j14) {
        return Float.intBitsToFloat((int) (j14 >> 32));
    }

    /* renamed from: g */
    public static final float m13511g(long j14) {
        return Float.intBitsToFloat((int) (j14 & 4294967295L));
    }

    /* renamed from: h */
    public static int m13512h(long j14) {
        return Long.hashCode(j14);
    }

    /* renamed from: i */
    public static String m13513i(long j14) {
        return "TransformOrigin(packedValue=" + j14 + ')';
    }

    public boolean equals(Object obj) {
        return m13508d(this.packedValue, obj);
    }

    public int hashCode() {
        return m13512h(this.packedValue);
    }

    /* renamed from: j, reason: from getter */
    public final /* synthetic */ long getPackedValue() {
        return this.packedValue;
    }

    public String toString() {
        return m13513i(this.packedValue);
    }

    /* renamed from: c */
    public static long m13507c(long j14) {
        return j14;
    }
}
