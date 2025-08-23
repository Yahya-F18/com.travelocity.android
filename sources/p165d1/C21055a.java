package p165d1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: CornerRadius.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\t\b\u0087@\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0010B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\u00020\u00148FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001b\u001a\u00020\u00148FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u0019\u0010\u0016\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u001d"}, m122960d2 = {"Ld1/a;", "", "", "packedValue", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(J)J", "", "i", "(J)Ljava/lang/String;", "", "h", "(J)I", "other", "", "d", "(JLjava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "getPackedValue$annotations", "()V", "", PhoneLaunchActivity.TAG, "(J)F", "getX$annotations", "x", "g", "getY$annotations", "y", "b", "ui-geometry_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
@SourceDebugExtension
/* renamed from: d1.a */
/* loaded from: classes.dex */
public final class C21055a {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final long f72742c = C21056b.m61869b(0.0f, 0.0f, 2, null);

    /* renamed from: a, reason: from kotlin metadata */
    public final long packedValue;

    /* compiled from: CornerRadius.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\n"}, m122960d2 = {"Ld1/a$a;", "", "<init>", "()V", "Ld1/a;", "Zero", "J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()J", "getZero-kKHJgLs$annotations", "ui-geometry_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: d1.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final long m61867a() {
            return C21055a.f72742c;
        }

        public Companion() {
        }
    }

    public /* synthetic */ C21055a(long j14) {
        this.packedValue = j14;
    }

    /* renamed from: b */
    public static final /* synthetic */ C21055a m61858b(long j14) {
        return new C21055a(j14);
    }

    /* renamed from: d */
    public static boolean m61860d(long j14, Object obj) {
        return (obj instanceof C21055a) && j14 == ((C21055a) obj).getPackedValue();
    }

    /* renamed from: e */
    public static final boolean m61861e(long j14, long j15) {
        return j14 == j15;
    }

    /* renamed from: f */
    public static final float m61862f(long j14) {
        return Float.intBitsToFloat((int) (j14 >> 32));
    }

    /* renamed from: g */
    public static final float m61863g(long j14) {
        return Float.intBitsToFloat((int) (j14 & 4294967295L));
    }

    /* renamed from: h */
    public static int m61864h(long j14) {
        return Long.hashCode(j14);
    }

    @NotNull
    /* renamed from: i */
    public static String m61865i(long j14) {
        if (m61862f(j14) == m61863g(j14)) {
            return "CornerRadius.circular(" + C21057c.m61870a(m61862f(j14), 1) + ')';
        }
        return "CornerRadius.elliptical(" + C21057c.m61870a(m61862f(j14), 1) + ", " + C21057c.m61870a(m61863g(j14), 1) + ')';
    }

    public boolean equals(Object obj) {
        return m61860d(this.packedValue, obj);
    }

    public int hashCode() {
        return m61864h(this.packedValue);
    }

    /* renamed from: j, reason: from getter */
    public final /* synthetic */ long getPackedValue() {
        return this.packedValue;
    }

    @NotNull
    public String toString() {
        return m61865i(this.packedValue);
    }

    /* renamed from: c */
    public static long m61859c(long j14) {
        return j14;
    }
}
