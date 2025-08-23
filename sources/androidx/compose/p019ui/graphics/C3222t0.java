package androidx.compose.p019ui.graphics;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: GraphicsLayerModifier.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u000eB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0011"}, m122960d2 = {"Landroidx/compose/ui/graphics/t0;", "", "", "value", "e", "(I)I", "", "i", "(I)Ljava/lang/String;", "h", "other", "", PhoneLaunchActivity.TAG, "(ILjava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
/* renamed from: androidx.compose.ui.graphics.t0 */
/* loaded from: classes.dex */
public final class C3222t0 {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final int f18224c = m13581e(0);

    /* renamed from: d */
    public static final int f18225d = m13581e(1);

    /* renamed from: e */
    public static final int f18226e = m13581e(2);

    /* renamed from: a, reason: from kotlin metadata */
    public final int value;

    /* compiled from: GraphicsLayerModifier.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/graphics/t0$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/t0;", "Auto", "I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "Offscreen", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "ModulateAlpha", "b", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.graphics.t0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final int m13587a() {
            return C3222t0.f18224c;
        }

        /* renamed from: b */
        public final int m13588b() {
            return C3222t0.f18226e;
        }

        /* renamed from: c */
        public final int m13589c() {
            return C3222t0.f18225d;
        }

        public Companion() {
        }
    }

    public /* synthetic */ C3222t0(int i14) {
        this.value = i14;
    }

    /* renamed from: d */
    public static final /* synthetic */ C3222t0 m13580d(int i14) {
        return new C3222t0(i14);
    }

    /* renamed from: f */
    public static boolean m13582f(int i14, Object obj) {
        return (obj instanceof C3222t0) && i14 == ((C3222t0) obj).getValue();
    }

    /* renamed from: g */
    public static final boolean m13583g(int i14, int i15) {
        return i14 == i15;
    }

    /* renamed from: h */
    public static int m13584h(int i14) {
        return Integer.hashCode(i14);
    }

    /* renamed from: i */
    public static String m13585i(int i14) {
        return "CompositingStrategy(value=" + i14 + ')';
    }

    public boolean equals(Object obj) {
        return m13582f(this.value, obj);
    }

    public int hashCode() {
        return m13584h(this.value);
    }

    /* renamed from: j, reason: from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    public String toString() {
        return m13585i(this.value);
    }

    /* renamed from: e */
    public static int m13581e(int i14) {
        return i14;
    }
}
