package androidx.compose.foundation.layout;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WindowInsets.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0005\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/foundation/layout/d2;", "", "", "value", "g", "(I)I", "sides", "k", "(II)I", "", "i", "(II)Z", "", "l", "(I)Ljava/lang/String;", "m", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
/* renamed from: androidx.compose.foundation.layout.d2 */
/* loaded from: classes.dex */
public final class C1999d2 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b */
    public static final int f10055b;

    /* renamed from: c */
    public static final int f10056c;

    /* renamed from: d */
    public static final int f10057d;

    /* renamed from: e */
    public static final int f10058e;

    /* renamed from: f */
    public static final int f10059f;

    /* renamed from: g */
    public static final int f10060g;

    /* renamed from: h */
    public static final int f10061h;

    /* renamed from: i */
    public static final int f10062i;

    /* renamed from: j */
    public static final int f10063j;

    /* renamed from: k */
    public static final int f10064k;

    /* renamed from: l */
    public static final int f10065l;

    /* renamed from: m */
    public static final int f10066m;

    /* compiled from: WindowInsets.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR \u0010\t\u001a\u00020\u00048\u0000X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR \u0010\u000b\u001a\u00020\u00048\u0000X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR \u0010\r\u001a\u00020\u00048\u0000X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001d\u0010\u000f\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001d\u0010\u0011\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0013"}, m122960d2 = {"Landroidx/compose/foundation/layout/d2$a;", "", "<init>", "()V", "Landroidx/compose/foundation/layout/d2;", "AllowLeftInLtr", "I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "AllowRightInLtr", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "AllowLeftInRtl", "b", "AllowRightInRtl", "d", "Top", PhoneLaunchActivity.TAG, "Bottom", "e", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.layout.d2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final int m7367a() {
            return C1999d2.f10055b;
        }

        /* renamed from: b */
        public final int m7368b() {
            return C1999d2.f10057d;
        }

        /* renamed from: c */
        public final int m7369c() {
            return C1999d2.f10056c;
        }

        /* renamed from: d */
        public final int m7370d() {
            return C1999d2.f10058e;
        }

        /* renamed from: e */
        public final int m7371e() {
            return C1999d2.f10062i;
        }

        /* renamed from: f */
        public final int m7372f() {
            return C1999d2.f10061h;
        }

        public Companion() {
        }
    }

    static {
        int iM7359g = m7359g(8);
        f10055b = iM7359g;
        int iM7359g2 = m7359g(4);
        f10056c = iM7359g2;
        int iM7359g3 = m7359g(2);
        f10057d = iM7359g3;
        int iM7359g4 = m7359g(1);
        f10058e = iM7359g4;
        f10059f = m7363k(iM7359g, iM7359g4);
        f10060g = m7363k(iM7359g2, iM7359g3);
        int iM7359g5 = m7359g(16);
        f10061h = iM7359g5;
        int iM7359g6 = m7359g(32);
        f10062i = iM7359g6;
        int iM7363k = m7363k(iM7359g, iM7359g3);
        f10063j = iM7363k;
        int iM7363k2 = m7363k(iM7359g2, iM7359g4);
        f10064k = iM7363k2;
        f10065l = m7363k(iM7363k, iM7363k2);
        f10066m = m7363k(iM7359g5, iM7359g6);
    }

    /* renamed from: h */
    public static final boolean m7360h(int i14, int i15) {
        return i14 == i15;
    }

    /* renamed from: i */
    public static final boolean m7361i(int i14, int i15) {
        return (i14 & i15) != 0;
    }

    /* renamed from: j */
    public static int m7362j(int i14) {
        return Integer.hashCode(i14);
    }

    /* renamed from: k */
    public static final int m7363k(int i14, int i15) {
        return m7359g(i14 | i15);
    }

    @NotNull
    /* renamed from: l */
    public static String m7364l(int i14) {
        return "WindowInsetsSides(" + m7365m(i14) + ')';
    }

    /* renamed from: m */
    public static final String m7365m(int i14) {
        StringBuilder sb4 = new StringBuilder();
        int i15 = f10059f;
        if ((i14 & i15) == i15) {
            m7366n(sb4, "Start");
        }
        int i16 = f10063j;
        if ((i14 & i16) == i16) {
            m7366n(sb4, "Left");
        }
        int i17 = f10061h;
        if ((i14 & i17) == i17) {
            m7366n(sb4, "Top");
        }
        int i18 = f10060g;
        if ((i14 & i18) == i18) {
            m7366n(sb4, "End");
        }
        int i19 = f10064k;
        if ((i14 & i19) == i19) {
            m7366n(sb4, "Right");
        }
        int i24 = f10062i;
        if ((i14 & i24) == i24) {
            m7366n(sb4, "Bottom");
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* renamed from: n */
    public static final void m7366n(StringBuilder sb4, String str) {
        if (sb4.length() > 0) {
            sb4.append('+');
        }
        sb4.append(str);
    }

    /* renamed from: g */
    public static int m7359g(int i14) {
        return i14;
    }
}
