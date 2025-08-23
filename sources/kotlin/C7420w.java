package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: FontLoadingStrategy.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087@\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u000b"}, m122960d2 = {"Lc2/w;", "", "", "value", "d", "(I)I", "", "g", "(I)Ljava/lang/String;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
/* renamed from: c2.w */
/* loaded from: classes.dex */
public final class C7420w {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b */
    public static final int f38355b = m31175d(0);

    /* renamed from: c */
    public static final int f38356c = m31175d(1);

    /* renamed from: d */
    public static final int f38357d = m31175d(2);

    /* compiled from: FontLoadingStrategy.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\r"}, m122960d2 = {"Lc2/w$a;", "", "<init>", "()V", "Lc2/w;", "Blocking", "I", "b", "()I", "OptionalLocal", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Async", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: c2.w$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final int m31179a() {
            return C7420w.f38357d;
        }

        /* renamed from: b */
        public final int m31180b() {
            return C7420w.f38355b;
        }

        /* renamed from: c */
        public final int m31181c() {
            return C7420w.f38356c;
        }

        public Companion() {
        }
    }

    /* renamed from: e */
    public static final boolean m31176e(int i14, int i15) {
        return i14 == i15;
    }

    /* renamed from: f */
    public static int m31177f(int i14) {
        return Integer.hashCode(i14);
    }

    @NotNull
    /* renamed from: g */
    public static String m31178g(int i14) {
        if (m31176e(i14, f38355b)) {
            return "Blocking";
        }
        if (m31176e(i14, f38356c)) {
            return "Optional";
        }
        if (m31176e(i14, f38357d)) {
            return "Async";
        }
        return "Invalid(value=" + i14 + ')';
    }

    /* renamed from: d */
    public static int m31175d(int i14) {
        return i14;
    }
}
