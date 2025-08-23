package p420m0;

import com.expedia.bookings.androidcommon.util.ScreenDimensionProvider;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: WindowSizeClass.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0000H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, m122960d2 = {"Lm0/d;", "", "", "value", "r", "(I)I", "other", "q", "(II)I", "", Defaults.ABLY_VERSION_PARAM, "(I)Ljava/lang/String;", "u", "", "", "s", "(ILjava/lang/Object;)Z", "d", "I", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "material3-window-size-class_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
/* renamed from: m0.d */
/* loaded from: classes.dex */
public final class C45725d implements Comparable<C45725d> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f183604f;

    /* renamed from: g */
    public static final int f183605g;

    /* renamed from: h */
    public static final int f183606h;

    /* renamed from: i */
    @NotNull
    public static final Set<C45725d> f183607i;

    /* renamed from: j */
    @NotNull
    public static final List<C45725d> f183608j;

    /* renamed from: k */
    @NotNull
    public static final Set<C45725d> f183609k;

    /* renamed from: d, reason: from kotlin metadata */
    public final int value;

    /* compiled from: WindowSizeClass.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\u00020\u0004*\u00020\u0007H\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\r\u001a\u00020\u00078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0011\u001a\u00020\u00078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001d\u0010\u0013\u001a\u00020\u00078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R#\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u0019\u0010\u0003\u001a\u0004\b\u0017\u0010\u0018\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001a"}, m122960d2 = {"Lm0/d$a;", "", "<init>", "()V", "Ll2/h;", OTUXParamsKeys.OT_UX_WIDTH, "", "Lm0/d;", "supportedSizeClasses", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(FLjava/util/Set;)I", "b", "(I)F", "Compact", "I", "d", "()I", "Medium", "g", "Expanded", PhoneLaunchActivity.TAG, "DefaultSizeClasses", "Ljava/util/Set;", "e", "()Ljava/util/Set;", "getDefaultSizeClasses$annotations", "material3-window-size-class_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: m0.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final float m144067b(int i14) {
            return C45725d.m144061t(i14, m144071f()) ? C42759h.m134762p(ScreenDimensionProvider.APP_SHELL_EXPANDED_WIDTH_BREAKPOINT) : C45725d.m144061t(i14, m144072g()) ? C42759h.m134762p(600) : C42759h.m134762p(0);
        }

        /* renamed from: c */
        public final int m144068c(float width, @NotNull Set<C45725d> supportedSizeClasses) {
            if (C42759h.m134761m(width, C42759h.m134762p(0)) < 0) {
                throw new IllegalArgumentException("Width must not be negative");
            }
            if (supportedSizeClasses.isEmpty()) {
                throw new IllegalArgumentException("Must support at least one size class");
            }
            int iM144069d = m144069d();
            List list = C45725d.f183608j;
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                int value = ((C45725d) list.get(i14)).getValue();
                if (supportedSizeClasses.contains(C45725d.m144057m(value))) {
                    if (C42759h.m134761m(width, C45725d.INSTANCE.m144067b(value)) >= 0) {
                        return value;
                    }
                    iM144069d = value;
                }
            }
            return iM144069d;
        }

        /* renamed from: d */
        public final int m144069d() {
            return C45725d.f183604f;
        }

        @NotNull
        /* renamed from: e */
        public final Set<C45725d> m144070e() {
            return C45725d.f183607i;
        }

        /* renamed from: f */
        public final int m144071f() {
            return C45725d.f183606h;
        }

        /* renamed from: g */
        public final int m144072g() {
            return C45725d.f183605g;
        }

        public Companion() {
        }
    }

    static {
        int iM144059r = m144059r(0);
        f183604f = iM144059r;
        int iM144059r2 = m144059r(1);
        f183605g = iM144059r2;
        int iM144059r3 = m144059r(2);
        f183606h = iM144059r3;
        f183607i = C41081x.m123634j(m144057m(iM144059r), m144057m(iM144059r2), m144057m(iM144059r3));
        List<C45725d> listM123530q = C41063f.m123530q(m144057m(iM144059r3), m144057m(iM144059r2), m144057m(iM144059r));
        f183608j = listM123530q;
        f183609k = CollectionsKt.m123362v1(listM123530q);
    }

    public /* synthetic */ C45725d(int i14) {
        this.value = i14;
    }

    /* renamed from: m */
    public static final /* synthetic */ C45725d m144057m(int i14) {
        return new C45725d(i14);
    }

    /* renamed from: q */
    public static int m144058q(int i14, int i15) {
        Companion companion = INSTANCE;
        return C42759h.m134761m(companion.m144067b(i14), companion.m144067b(i15));
    }

    /* renamed from: s */
    public static boolean m144060s(int i14, Object obj) {
        return (obj instanceof C45725d) && i14 == ((C45725d) obj).getValue();
    }

    /* renamed from: t */
    public static final boolean m144061t(int i14, int i15) {
        return i14 == i15;
    }

    /* renamed from: u */
    public static int m144062u(int i14) {
        return Integer.hashCode(i14);
    }

    @NotNull
    /* renamed from: v */
    public static String m144063v(int i14) {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("WindowWidthSizeClass.");
        sb4.append(m144061t(i14, f183604f) ? "Compact" : m144061t(i14, f183605g) ? "Medium" : m144061t(i14, f183606h) ? "Expanded" : "");
        return sb4.toString();
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(C45725d c45725d) {
        return m144064p(c45725d.getValue());
    }

    public boolean equals(Object obj) {
        return m144060s(this.value, obj);
    }

    public int hashCode() {
        return m144062u(this.value);
    }

    /* renamed from: p */
    public int m144064p(int i14) {
        return m144058q(this.value, i14);
    }

    @NotNull
    public String toString() {
        return m144063v(this.value);
    }

    /* renamed from: w, reason: from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    /* renamed from: r */
    public static int m144059r(int i14) {
        return i14;
    }
}
