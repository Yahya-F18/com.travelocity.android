package androidx.compose.p019ui.graphics;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: TileMode.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087@\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/graphics/k2;", "", "", "value", "e", "(I)I", "", "h", "(I)Ljava/lang/String;", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
/* renamed from: androidx.compose.ui.graphics.k2 */
/* loaded from: classes.dex */
public final class C3192k2 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b */
    public static final int f18173b = m13456e(0);

    /* renamed from: c */
    public static final int f18174c = m13456e(1);

    /* renamed from: d */
    public static final int f18175d = m13456e(2);

    /* renamed from: e */
    public static final int f18176e = m13456e(3);

    /* compiled from: TileMode.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001d\u0010\r\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/ui/graphics/k2$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/k2;", "Clamp", "I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "Repeated", "d", "Mirror", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Decal", "b", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.graphics.k2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final int m13460a() {
            return C3192k2.f18173b;
        }

        /* renamed from: b */
        public final int m13461b() {
            return C3192k2.f18176e;
        }

        /* renamed from: c */
        public final int m13462c() {
            return C3192k2.f18175d;
        }

        /* renamed from: d */
        public final int m13463d() {
            return C3192k2.f18174c;
        }

        public Companion() {
        }
    }

    /* renamed from: f */
    public static final boolean m13457f(int i14, int i15) {
        return i14 == i15;
    }

    /* renamed from: g */
    public static int m13458g(int i14) {
        return Integer.hashCode(i14);
    }

    @NotNull
    /* renamed from: h */
    public static String m13459h(int i14) {
        return m13457f(i14, f18173b) ? "Clamp" : m13457f(i14, f18174c) ? "Repeated" : m13457f(i14, f18175d) ? "Mirror" : m13457f(i14, f18176e) ? "Decal" : "Unknown";
    }

    /* renamed from: e */
    public static int m13456e(int i14) {
        return i14;
    }
}
