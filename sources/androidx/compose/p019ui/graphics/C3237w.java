package androidx.compose.p019ui.graphics;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: BlendMode.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087@\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/graphics/w;", "", "", "value", "D", "(I)I", "", "G", "(I)Ljava/lang/String;", "F", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
/* renamed from: androidx.compose.ui.graphics.w */
/* loaded from: classes.dex */
public final class C3237w {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b */
    public static final int f18321b = m13693D(0);

    /* renamed from: c */
    public static final int f18322c = m13693D(1);

    /* renamed from: d */
    public static final int f18323d = m13693D(2);

    /* renamed from: e */
    public static final int f18324e = m13693D(3);

    /* renamed from: f */
    public static final int f18325f = m13693D(4);

    /* renamed from: g */
    public static final int f18326g = m13693D(5);

    /* renamed from: h */
    public static final int f18327h = m13693D(6);

    /* renamed from: i */
    public static final int f18328i = m13693D(7);

    /* renamed from: j */
    public static final int f18329j = m13693D(8);

    /* renamed from: k */
    public static final int f18330k = m13693D(9);

    /* renamed from: l */
    public static final int f18331l = m13693D(10);

    /* renamed from: m */
    public static final int f18332m = m13693D(11);

    /* renamed from: n */
    public static final int f18333n = m13693D(12);

    /* renamed from: o */
    public static final int f18334o = m13693D(13);

    /* renamed from: p */
    public static final int f18335p = m13693D(14);

    /* renamed from: q */
    public static final int f18336q = m13693D(15);

    /* renamed from: r */
    public static final int f18337r = m13693D(16);

    /* renamed from: s */
    public static final int f18338s = m13693D(17);

    /* renamed from: t */
    public static final int f18339t = m13693D(18);

    /* renamed from: u */
    public static final int f18340u = m13693D(19);

    /* renamed from: v */
    public static final int f18341v = m13693D(20);

    /* renamed from: w */
    public static final int f18342w = m13693D(21);

    /* renamed from: x */
    public static final int f18343x = m13693D(22);

    /* renamed from: y */
    public static final int f18344y = m13693D(23);

    /* renamed from: z */
    public static final int f18345z = m13693D(24);

    /* renamed from: A */
    public static final int f18316A = m13693D(25);

    /* renamed from: B */
    public static final int f18317B = m13693D(26);

    /* renamed from: C */
    public static final int f18318C = m13693D(27);

    /* renamed from: D */
    public static final int f18319D = m13693D(28);

    /* compiled from: BlendMode.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b=\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001d\u0010\r\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001d\u0010\u000f\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001d\u0010\u0011\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u001d\u0010\u0013\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u001d\u0010\u0015\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u001d\u0010\u0017\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u001d\u0010\u0019\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u001d\u0010\u001b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u001d\u0010\u001d\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u001d\u0010\u001f\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b \u0010\bR\u001d\u0010!\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\"\u0010\bR\u001d\u0010#\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b#\u0010\u0006\u001a\u0004\b$\u0010\bR\u001d\u0010%\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b&\u0010\bR\u001d\u0010'\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b'\u0010\u0006\u001a\u0004\b(\u0010\bR\u001d\u0010)\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b)\u0010\u0006\u001a\u0004\b*\u0010\bR\u001d\u0010+\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b+\u0010\u0006\u001a\u0004\b,\u0010\bR\u001d\u0010-\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b-\u0010\u0006\u001a\u0004\b.\u0010\bR\u001d\u0010/\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b/\u0010\u0006\u001a\u0004\b0\u0010\bR\u001d\u00101\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b1\u0010\u0006\u001a\u0004\b2\u0010\bR\u001d\u00103\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b3\u0010\u0006\u001a\u0004\b4\u0010\bR\u001d\u00105\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b5\u0010\u0006\u001a\u0004\b6\u0010\bR\u001d\u00107\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b7\u0010\u0006\u001a\u0004\b8\u0010\bR\u001d\u00109\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b9\u0010\u0006\u001a\u0004\b:\u0010\bR\u001d\u0010;\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b;\u0010\u0006\u001a\u0004\b<\u0010\bR\u001d\u0010=\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b=\u0010\u0006\u001a\u0004\b>\u0010\bR\u001d\u0010?\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b?\u0010\u0006\u001a\u0004\b@\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006A"}, m122960d2 = {"Landroidx/compose/ui/graphics/w$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/w;", "Clear", "I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "Src", "x", "Dst", "g", "SrcOver", "B", "DstOver", "k", "SrcIn", "z", "DstIn", "i", "SrcOut", "A", "DstOut", "j", "SrcAtop", "y", "DstAtop", "h", "Xor", "C", "Plus", "t", "Modulate", "q", "Screen", Defaults.ABLY_VERSION_PARAM, "Overlay", "s", "Darken", "e", "Lighten", "o", "ColorDodge", "d", "ColorBurn", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Hardlight", "m", "Softlight", "w", "Difference", PhoneLaunchActivity.TAG, "Exclusion", "l", "Multiply", "r", "Hue", "n", "Saturation", "u", "Color", "b", "Luminosity", "p", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.graphics.w$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: A */
        public final int m13723A() {
            return C3237w.f18328i;
        }

        /* renamed from: B */
        public final int m13724B() {
            return C3237w.f18324e;
        }

        /* renamed from: C */
        public final int m13725C() {
            return C3237w.f18332m;
        }

        /* renamed from: a */
        public final int m13726a() {
            return C3237w.f18321b;
        }

        /* renamed from: b */
        public final int m13727b() {
            return C3237w.f18318C;
        }

        /* renamed from: c */
        public final int m13728c() {
            return C3237w.f18340u;
        }

        /* renamed from: d */
        public final int m13729d() {
            return C3237w.f18339t;
        }

        /* renamed from: e */
        public final int m13730e() {
            return C3237w.f18337r;
        }

        /* renamed from: f */
        public final int m13731f() {
            return C3237w.f18343x;
        }

        /* renamed from: g */
        public final int m13732g() {
            return C3237w.f18323d;
        }

        /* renamed from: h */
        public final int m13733h() {
            return C3237w.f18331l;
        }

        /* renamed from: i */
        public final int m13734i() {
            return C3237w.f18327h;
        }

        /* renamed from: j */
        public final int m13735j() {
            return C3237w.f18329j;
        }

        /* renamed from: k */
        public final int m13736k() {
            return C3237w.f18325f;
        }

        /* renamed from: l */
        public final int m13737l() {
            return C3237w.f18344y;
        }

        /* renamed from: m */
        public final int m13738m() {
            return C3237w.f18341v;
        }

        /* renamed from: n */
        public final int m13739n() {
            return C3237w.f18316A;
        }

        /* renamed from: o */
        public final int m13740o() {
            return C3237w.f18338s;
        }

        /* renamed from: p */
        public final int m13741p() {
            return C3237w.f18319D;
        }

        /* renamed from: q */
        public final int m13742q() {
            return C3237w.f18334o;
        }

        /* renamed from: r */
        public final int m13743r() {
            return C3237w.f18345z;
        }

        /* renamed from: s */
        public final int m13744s() {
            return C3237w.f18336q;
        }

        /* renamed from: t */
        public final int m13745t() {
            return C3237w.f18333n;
        }

        /* renamed from: u */
        public final int m13746u() {
            return C3237w.f18317B;
        }

        /* renamed from: v */
        public final int m13747v() {
            return C3237w.f18335p;
        }

        /* renamed from: w */
        public final int m13748w() {
            return C3237w.f18342w;
        }

        /* renamed from: x */
        public final int m13749x() {
            return C3237w.f18322c;
        }

        /* renamed from: y */
        public final int m13750y() {
            return C3237w.f18330k;
        }

        /* renamed from: z */
        public final int m13751z() {
            return C3237w.f18326g;
        }

        public Companion() {
        }
    }

    /* renamed from: E */
    public static final boolean m13694E(int i14, int i15) {
        return i14 == i15;
    }

    /* renamed from: F */
    public static int m13695F(int i14) {
        return Integer.hashCode(i14);
    }

    @NotNull
    /* renamed from: G */
    public static String m13696G(int i14) {
        return m13694E(i14, f18321b) ? "Clear" : m13694E(i14, f18322c) ? "Src" : m13694E(i14, f18323d) ? "Dst" : m13694E(i14, f18324e) ? "SrcOver" : m13694E(i14, f18325f) ? "DstOver" : m13694E(i14, f18326g) ? "SrcIn" : m13694E(i14, f18327h) ? "DstIn" : m13694E(i14, f18328i) ? "SrcOut" : m13694E(i14, f18329j) ? "DstOut" : m13694E(i14, f18330k) ? "SrcAtop" : m13694E(i14, f18331l) ? "DstAtop" : m13694E(i14, f18332m) ? "Xor" : m13694E(i14, f18333n) ? "Plus" : m13694E(i14, f18334o) ? "Modulate" : m13694E(i14, f18335p) ? "Screen" : m13694E(i14, f18336q) ? "Overlay" : m13694E(i14, f18337r) ? "Darken" : m13694E(i14, f18338s) ? "Lighten" : m13694E(i14, f18339t) ? "ColorDodge" : m13694E(i14, f18340u) ? "ColorBurn" : m13694E(i14, f18341v) ? "HardLight" : m13694E(i14, f18342w) ? "Softlight" : m13694E(i14, f18343x) ? "Difference" : m13694E(i14, f18344y) ? "Exclusion" : m13694E(i14, f18345z) ? "Multiply" : m13694E(i14, f18316A) ? "Hue" : m13694E(i14, f18317B) ? "Saturation" : m13694E(i14, f18318C) ? "Color" : m13694E(i14, f18319D) ? "Luminosity" : "Unknown";
    }

    /* renamed from: D */
    public static int m13693D(int i14) {
        return i14;
    }
}
