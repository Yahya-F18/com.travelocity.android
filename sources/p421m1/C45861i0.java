package p421m1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: PointerEvent.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087@\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u000b"}, m122960d2 = {"Lm1/i0;", "", "", "value", PhoneLaunchActivity.TAG, "(I)I", "", "i", "(I)Ljava/lang/String;", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
/* renamed from: m1.i0 */
/* loaded from: classes.dex */
public final class C45861i0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b */
    public static final int f184188b = m144446f(0);

    /* renamed from: c */
    public static final int f184189c = m144446f(1);

    /* renamed from: d */
    public static final int f184190d = m144446f(2);

    /* renamed from: e */
    public static final int f184191e = m144446f(3);

    /* renamed from: f */
    public static final int f184192f = m144446f(4);

    /* compiled from: PointerEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001d\u0010\r\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001d\u0010\u000f\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0011"}, m122960d2 = {"Lm1/i0$a;", "", "<init>", "()V", "Lm1/i0;", "Unknown", "I", "e", "()I", "Touch", "d", "Mouse", "b", "Stylus", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Eraser", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: m1.i0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final int m144450a() {
            return C45861i0.f184192f;
        }

        /* renamed from: b */
        public final int m144451b() {
            return C45861i0.f184190d;
        }

        /* renamed from: c */
        public final int m144452c() {
            return C45861i0.f184191e;
        }

        /* renamed from: d */
        public final int m144453d() {
            return C45861i0.f184189c;
        }

        /* renamed from: e */
        public final int m144454e() {
            return C45861i0.f184188b;
        }

        public Companion() {
        }
    }

    /* renamed from: g */
    public static final boolean m144447g(int i14, int i15) {
        return i14 == i15;
    }

    /* renamed from: h */
    public static int m144448h(int i14) {
        return Integer.hashCode(i14);
    }

    @NotNull
    /* renamed from: i */
    public static String m144449i(int i14) {
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? "Unknown" : "Eraser" : "Stylus" : "Mouse" : "Touch";
    }

    /* renamed from: f */
    public static int m144446f(int i14) {
        return i14;
    }
}
