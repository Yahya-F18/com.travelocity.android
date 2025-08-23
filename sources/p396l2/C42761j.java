package p396l2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Dp.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087@\u0018\u0000 \u00042\u00020\u0001:\u0001\u0010B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0012\u0010\u0013R \u0010\u0018\u001a\u00020\u00148FX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0015\u0010\u0016R \u0010\u001b\u001a\u00020\u00148FX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u0019\u0010\u0016\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001c"}, m122960d2 = {"Ll2/j;", "", "", "packedValue", "b", "(J)J", "", "h", "(J)Ljava/lang/String;", "", "g", "(J)I", "other", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JLjava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "getPackedValue$annotations", "()V", "Ll2/h;", "e", "(J)F", "getX-D9Ej5fM$annotations", "x", PhoneLaunchActivity.TAG, "getY-D9Ej5fM$annotations", "y", "ui-unit_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
@SourceDebugExtension
/* renamed from: l2.j */
/* loaded from: classes.dex */
public final class C42761j {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final long f170438c = m134776b(0);

    /* renamed from: d */
    public static final long f170439d = m134776b(9205357640488583168L);

    /* renamed from: a, reason: from kotlin metadata */
    public final long packedValue;

    /* compiled from: Dp.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Ll2/j$a;", "", "<init>", "()V", "ui-unit_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l2.j$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    public /* synthetic */ C42761j(long j14) {
        this.packedValue = j14;
    }

    /* renamed from: a */
    public static final /* synthetic */ C42761j m134775a(long j14) {
        return new C42761j(j14);
    }

    /* renamed from: c */
    public static boolean m134777c(long j14, Object obj) {
        return (obj instanceof C42761j) && j14 == ((C42761j) obj).getPackedValue();
    }

    /* renamed from: d */
    public static final boolean m134778d(long j14, long j15) {
        return j14 == j15;
    }

    /* renamed from: e */
    public static final float m134779e(long j14) {
        return C42759h.m134762p(Float.intBitsToFloat((int) (j14 >> 32)));
    }

    /* renamed from: f */
    public static final float m134780f(long j14) {
        return C42759h.m134762p(Float.intBitsToFloat((int) (j14 & 4294967295L)));
    }

    /* renamed from: g */
    public static int m134781g(long j14) {
        return Long.hashCode(j14);
    }

    @NotNull
    /* renamed from: h */
    public static String m134782h(long j14) {
        if (j14 == 9205357640488583168L) {
            return "DpOffset.Unspecified";
        }
        return '(' + ((Object) C42759h.m134766u(m134779e(j14))) + ", " + ((Object) C42759h.m134766u(m134780f(j14))) + ')';
    }

    public boolean equals(Object obj) {
        return m134777c(this.packedValue, obj);
    }

    public int hashCode() {
        return m134781g(this.packedValue);
    }

    /* renamed from: i, reason: from getter */
    public final /* synthetic */ long getPackedValue() {
        return this.packedValue;
    }

    @NotNull
    public String toString() {
        return m134782h(this.packedValue);
    }

    /* renamed from: b */
    public static long m134776b(long j14) {
        return j14;
    }
}
