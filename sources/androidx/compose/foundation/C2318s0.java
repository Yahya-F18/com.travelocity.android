package androidx.compose.foundation;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: BasicMarquee.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0011"}, m122960d2 = {"Landroidx/compose/foundation/s0;", "", "", "value", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)I", "", "g", "(I)Ljava/lang/String;", PhoneLaunchActivity.TAG, "other", "", "d", "(ILjava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
/* renamed from: androidx.compose.foundation.s0 */
/* loaded from: classes.dex */
public final class C2318s0 {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final int f11690c = m8678c(0);

    /* renamed from: d */
    public static final int f11691d = m8678c(1);

    /* renamed from: a, reason: from kotlin metadata */
    public final int value;

    /* compiled from: BasicMarquee.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\t"}, m122960d2 = {"Landroidx/compose/foundation/s0$a;", "", "<init>", "()V", "Landroidx/compose/foundation/s0;", "WhileFocused", "I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.s0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final int m8684a() {
            return C2318s0.f11691d;
        }

        public Companion() {
        }
    }

    public /* synthetic */ C2318s0(int i14) {
        this.value = i14;
    }

    /* renamed from: b */
    public static final /* synthetic */ C2318s0 m8677b(int i14) {
        return new C2318s0(i14);
    }

    /* renamed from: d */
    public static boolean m8679d(int i14, Object obj) {
        return (obj instanceof C2318s0) && i14 == ((C2318s0) obj).getValue();
    }

    /* renamed from: e */
    public static final boolean m8680e(int i14, int i15) {
        return i14 == i15;
    }

    /* renamed from: f */
    public static int m8681f(int i14) {
        return Integer.hashCode(i14);
    }

    @NotNull
    /* renamed from: g */
    public static String m8682g(int i14) {
        if (m8680e(i14, f11690c)) {
            return "Immediately";
        }
        if (m8680e(i14, f11691d)) {
            return "WhileFocused";
        }
        throw new IllegalStateException(("invalid value: " + i14).toString());
    }

    public boolean equals(Object obj) {
        return m8679d(this.value, obj);
    }

    /* renamed from: h, reason: from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    public int hashCode() {
        return m8681f(this.value);
    }

    @NotNull
    public String toString() {
        return m8682g(this.value);
    }

    /* renamed from: c */
    public static int m8678c(int i14) {
        return i14;
    }
}
