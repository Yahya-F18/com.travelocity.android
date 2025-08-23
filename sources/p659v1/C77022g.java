package p659v1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: SemanticsProperties.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0011"}, m122960d2 = {"Lv1/g;", "", "", "value", "d", "(I)I", "", "h", "(I)Ljava/lang/String;", "g", "other", "", "e", "(ILjava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
/* renamed from: v1.g */
/* loaded from: classes.dex */
public final class C77022g {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final int f312810c = m241418d(0);

    /* renamed from: d */
    public static final int f312811d = m241418d(1);

    /* renamed from: a, reason: from kotlin metadata */
    public final int value;

    /* compiled from: SemanticsProperties.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000b"}, m122960d2 = {"Lv1/g$a;", "", "<init>", "()V", "Lv1/g;", "Polite", "I", "b", "()I", "Assertive", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v1.g$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final int m241424a() {
            return C77022g.f312811d;
        }

        /* renamed from: b */
        public final int m241425b() {
            return C77022g.f312810c;
        }

        public Companion() {
        }
    }

    public /* synthetic */ C77022g(int i14) {
        this.value = i14;
    }

    /* renamed from: c */
    public static final /* synthetic */ C77022g m241417c(int i14) {
        return new C77022g(i14);
    }

    /* renamed from: e */
    public static boolean m241419e(int i14, Object obj) {
        return (obj instanceof C77022g) && i14 == ((C77022g) obj).getValue();
    }

    /* renamed from: f */
    public static final boolean m241420f(int i14, int i15) {
        return i14 == i15;
    }

    /* renamed from: g */
    public static int m241421g(int i14) {
        return Integer.hashCode(i14);
    }

    @NotNull
    /* renamed from: h */
    public static String m241422h(int i14) {
        return m241420f(i14, f312810c) ? "Polite" : m241420f(i14, f312811d) ? "Assertive" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m241419e(this.value, obj);
    }

    public int hashCode() {
        return m241421g(this.value);
    }

    /* renamed from: i, reason: from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    @NotNull
    public String toString() {
        return m241422h(this.value);
    }

    /* renamed from: d */
    public static int m241418d(int i14) {
        return i14;
    }
}
