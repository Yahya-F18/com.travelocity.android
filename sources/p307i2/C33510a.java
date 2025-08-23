package p307i2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaselineShift.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087@\u0018\u0000 \u00142\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0015"}, m122960d2 = {"Li2/a;", "", "", "multiplier", "d", "(F)F", "", "h", "(F)Ljava/lang/String;", "", "g", "(F)I", "other", "", "e", "(FLjava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "getMultiplier", "()F", "b", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
/* renamed from: i2.a */
/* loaded from: classes.dex */
public final class C33510a {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final float f126563c = m99413d(0.5f);

    /* renamed from: d */
    public static final float f126564d = m99413d(-0.5f);

    /* renamed from: e */
    public static final float f126565e = m99413d(0.0f);

    /* renamed from: a, reason: from kotlin metadata */
    public final float multiplier;

    /* compiled from: BaselineShift.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR&\u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\n\u0010\u0006\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\u000b\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\r"}, m122960d2 = {"Li2/a$a;", "", "<init>", "()V", "Li2/a;", "Superscript", "F", "b", "()F", "getSuperscript-y9eOQZs$annotations", "None", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "getNone-y9eOQZs$annotations", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: i2.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final float m99419a() {
            return C33510a.f126565e;
        }

        /* renamed from: b */
        public final float m99420b() {
            return C33510a.f126563c;
        }

        public Companion() {
        }
    }

    public /* synthetic */ C33510a(float f14) {
        this.multiplier = f14;
    }

    /* renamed from: c */
    public static final /* synthetic */ C33510a m99412c(float f14) {
        return new C33510a(f14);
    }

    /* renamed from: e */
    public static boolean m99414e(float f14, Object obj) {
        return (obj instanceof C33510a) && Float.compare(f14, ((C33510a) obj).getMultiplier()) == 0;
    }

    /* renamed from: f */
    public static final boolean m99415f(float f14, float f15) {
        return Float.compare(f14, f15) == 0;
    }

    /* renamed from: g */
    public static int m99416g(float f14) {
        return Float.hashCode(f14);
    }

    /* renamed from: h */
    public static String m99417h(float f14) {
        return "BaselineShift(multiplier=" + f14 + ')';
    }

    public boolean equals(Object obj) {
        return m99414e(this.multiplier, obj);
    }

    public int hashCode() {
        return m99416g(this.multiplier);
    }

    /* renamed from: i, reason: from getter */
    public final /* synthetic */ float getMultiplier() {
        return this.multiplier;
    }

    public String toString() {
        return m99417h(this.multiplier);
    }

    /* renamed from: d */
    public static float m99413d(float f14) {
        return f14;
    }
}
