package p196e1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ColorModel.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\t8GX\u0087\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\f\u0010\u000b\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0011"}, m122960d2 = {"Le1/b;", "", "", "packedValue", "d", "(J)J", "", "h", "(J)Ljava/lang/String;", "", "g", "(J)I", PhoneLaunchActivity.TAG, "getComponentCount$annotations", "()V", "componentCount", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
@SourceDebugExtension
/* renamed from: e1.b */
/* loaded from: classes.dex */
public final class C23810b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b */
    public static final long f83470b;

    /* renamed from: c */
    public static final long f83471c;

    /* renamed from: d */
    public static final long f83472d;

    /* renamed from: e */
    public static final long f83473e;

    /* compiled from: ColorModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\r"}, m122960d2 = {"Le1/b$a;", "", "<init>", "()V", "Le1/b;", "Rgb", "J", "b", "()J", "Xyz", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lab", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: e1.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final long m69961a() {
            return C23810b.f83472d;
        }

        /* renamed from: b */
        public final long m69962b() {
            return C23810b.f83470b;
        }

        /* renamed from: c */
        public final long m69963c() {
            return C23810b.f83471c;
        }

        public Companion() {
        }
    }

    static {
        long j14 = 3;
        long j15 = j14 << 32;
        f83470b = m69956d((0 & 4294967295L) | j15);
        f83471c = m69956d((1 & 4294967295L) | j15);
        f83472d = m69956d(j15 | (2 & 4294967295L));
        f83473e = m69956d((j14 & 4294967295L) | (4 << 32));
    }

    /* renamed from: e */
    public static final boolean m69957e(long j14, long j15) {
        return j14 == j15;
    }

    /* renamed from: f */
    public static final int m69958f(long j14) {
        return (int) (j14 >> 32);
    }

    /* renamed from: g */
    public static int m69959g(long j14) {
        return Long.hashCode(j14);
    }

    @NotNull
    /* renamed from: h */
    public static String m69960h(long j14) {
        return m69957e(j14, f83470b) ? "Rgb" : m69957e(j14, f83471c) ? "Xyz" : m69957e(j14, f83472d) ? "Lab" : m69957e(j14, f83473e) ? "Cmyk" : "Unknown";
    }

    /* renamed from: d */
    public static long m69956d(long j14) {
        return j14;
    }
}
