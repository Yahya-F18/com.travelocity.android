package p396l2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: TextUnit.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00122\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0013"}, m122960d2 = {"Ll2/x;", "", "", "type", "e", "(J)J", "", "i", "(J)Ljava/lang/String;", "", "h", "(J)I", "other", "", PhoneLaunchActivity.TAG, "(JLjava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "b", "ui-unit_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
/* renamed from: l2.x */
/* loaded from: classes.dex */
public final class C42775x {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final long f170466c = m134884e(0);

    /* renamed from: d */
    public static final long f170467d = m134884e(4294967296L);

    /* renamed from: e */
    public static final long f170468e = m134884e(8589934592L);

    /* renamed from: a, reason: from kotlin metadata */
    public final long type;

    /* compiled from: TextUnit.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\r"}, m122960d2 = {"Ll2/x$a;", "", "<init>", "()V", "Ll2/x;", "Unspecified", "J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()J", "Sp", "b", "Em", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ui-unit_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l2.x$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final long m134890a() {
            return C42775x.f170468e;
        }

        /* renamed from: b */
        public final long m134891b() {
            return C42775x.f170467d;
        }

        /* renamed from: c */
        public final long m134892c() {
            return C42775x.f170466c;
        }

        public Companion() {
        }
    }

    public /* synthetic */ C42775x(long j14) {
        this.type = j14;
    }

    /* renamed from: d */
    public static final /* synthetic */ C42775x m134883d(long j14) {
        return new C42775x(j14);
    }

    /* renamed from: f */
    public static boolean m134885f(long j14, Object obj) {
        return (obj instanceof C42775x) && j14 == ((C42775x) obj).getType();
    }

    /* renamed from: g */
    public static final boolean m134886g(long j14, long j15) {
        return j14 == j15;
    }

    /* renamed from: h */
    public static int m134887h(long j14) {
        return Long.hashCode(j14);
    }

    @NotNull
    /* renamed from: i */
    public static String m134888i(long j14) {
        return m134886g(j14, f170466c) ? "Unspecified" : m134886g(j14, f170467d) ? "Sp" : m134886g(j14, f170468e) ? "Em" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m134885f(this.type, obj);
    }

    public int hashCode() {
        return m134887h(this.type);
    }

    /* renamed from: j, reason: from getter */
    public final /* synthetic */ long getType() {
        return this.type;
    }

    @NotNull
    public String toString() {
        return m134888i(this.type);
    }

    /* renamed from: e */
    public static long m134884e(long j14) {
        return j14;
    }
}
