package p396l2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: IntSize.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087@\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0010B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\u00020\t8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u001a\u0010\u0019\u001a\u00020\t8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0017\u0010\u000b\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u001b"}, m122960d2 = {"Ll2/r;", "", "", "packedValue", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(J)J", "", "i", "(J)Ljava/lang/String;", "", "h", "(J)I", "other", "", "d", "(JLjava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "getPackedValue$annotations", "()V", "g", "getWidth$annotations", OTUXParamsKeys.OT_UX_WIDTH, PhoneLaunchActivity.TAG, "getHeight$annotations", OTUXParamsKeys.OT_UX_HEIGHT, "b", "ui-unit_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
@SourceDebugExtension
/* renamed from: l2.r */
/* loaded from: classes.dex */
public final class C42769r {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final long f170455c = m134842c(0);

    /* renamed from: a, reason: from kotlin metadata */
    public final long packedValue;

    /* compiled from: IntSize.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\t"}, m122960d2 = {"Ll2/r$a;", "", "<init>", "()V", "Ll2/r;", "Zero", "J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()J", "ui-unit_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l2.r$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final long m134850a() {
            return C42769r.f170455c;
        }

        public Companion() {
        }
    }

    public /* synthetic */ C42769r(long j14) {
        this.packedValue = j14;
    }

    /* renamed from: b */
    public static final /* synthetic */ C42769r m134841b(long j14) {
        return new C42769r(j14);
    }

    /* renamed from: d */
    public static boolean m134843d(long j14, Object obj) {
        return (obj instanceof C42769r) && j14 == ((C42769r) obj).getPackedValue();
    }

    /* renamed from: e */
    public static final boolean m134844e(long j14, long j15) {
        return j14 == j15;
    }

    /* renamed from: f */
    public static final int m134845f(long j14) {
        return (int) (j14 & 4294967295L);
    }

    /* renamed from: g */
    public static final int m134846g(long j14) {
        return (int) (j14 >> 32);
    }

    /* renamed from: h */
    public static int m134847h(long j14) {
        return Long.hashCode(j14);
    }

    @NotNull
    /* renamed from: i */
    public static String m134848i(long j14) {
        return m134846g(j14) + " x " + m134845f(j14);
    }

    public boolean equals(Object obj) {
        return m134843d(this.packedValue, obj);
    }

    public int hashCode() {
        return m134847h(this.packedValue);
    }

    /* renamed from: j, reason: from getter */
    public final /* synthetic */ long getPackedValue() {
        return this.packedValue;
    }

    @NotNull
    public String toString() {
        return m134848i(this.packedValue);
    }

    /* renamed from: c */
    public static long m134842c(long j14) {
        return j14;
    }
}
