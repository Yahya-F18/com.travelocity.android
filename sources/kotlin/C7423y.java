package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: FontStyle.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087@\u0018\u0000 \u00122\u00020\u0001:\u0001\u000eB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0013"}, m122960d2 = {"Lc2/y;", "", "", "value", "d", "(I)I", "", "h", "(I)Ljava/lang/String;", "g", "other", "", "e", "(ILjava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getValue", "()I", "b", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
/* renamed from: c2.y */
/* loaded from: classes.dex */
public final class C7423y {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final int f38362c = m31187d(0);

    /* renamed from: d */
    public static final int f38363d = m31187d(1);

    /* renamed from: a, reason: from kotlin metadata */
    public final int value;

    /* compiled from: FontStyle.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR#\u0010\n\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\n\u0010\u0006\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\u000b\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\r"}, m122960d2 = {"Lc2/y$a;", "", "<init>", "()V", "Lc2/y;", "Normal", "I", "b", "()I", "getNormal-_-LCdwA$annotations", "Italic", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "getItalic-_-LCdwA$annotations", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: c2.y$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final int m31193a() {
            return C7423y.f38363d;
        }

        /* renamed from: b */
        public final int m31194b() {
            return C7423y.f38362c;
        }

        public Companion() {
        }
    }

    @Deprecated
    public /* synthetic */ C7423y(int i14) {
        this.value = i14;
    }

    /* renamed from: c */
    public static final /* synthetic */ C7423y m31186c(int i14) {
        return new C7423y(i14);
    }

    /* renamed from: e */
    public static boolean m31188e(int i14, Object obj) {
        return (obj instanceof C7423y) && i14 == ((C7423y) obj).getValue();
    }

    /* renamed from: f */
    public static final boolean m31189f(int i14, int i15) {
        return i14 == i15;
    }

    /* renamed from: g */
    public static int m31190g(int i14) {
        return Integer.hashCode(i14);
    }

    @NotNull
    /* renamed from: h */
    public static String m31191h(int i14) {
        return m31189f(i14, f38362c) ? "Normal" : m31189f(i14, f38363d) ? "Italic" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m31188e(this.value, obj);
    }

    public int hashCode() {
        return m31190g(this.value);
    }

    /* renamed from: i, reason: from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    @NotNull
    public String toString() {
        return m31191h(this.value);
    }

    @Deprecated
    /* renamed from: d */
    public static int m31187d(int i14) {
        return i14;
    }
}
