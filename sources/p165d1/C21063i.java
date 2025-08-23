package p165d1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: Rect.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0001-B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\n\u001a\u00020\tH\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0010\u0010%\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b%\u0010#J\u0010\u0010&\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b&\u0010#J8\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b'\u0010\u0019J\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010+\u001a\u00020\u001a2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u0010.\u0012\u0004\b0\u00101\u001a\u0004\b/\u0010#R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010.\u0012\u0004\b3\u00101\u001a\u0004\b2\u0010#R \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010.\u0012\u0004\b5\u00101\u001a\u0004\b4\u0010#R \u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010.\u0012\u0004\b7\u00101\u001a\u0004\b6\u0010#R\u001a\u0010:\u001a\u00020\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b9\u00101\u001a\u0004\b8\u0010#R\u001a\u0010=\u001a\u00020\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b<\u00101\u001a\u0004\b;\u0010#R \u0010B\u001a\u00020>8FX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\bA\u00101\u001a\u0004\b?\u0010@R\u001a\u0010F\u001a\u00020\u001a8FX\u0087\u0004¢\u0006\f\u0012\u0004\bE\u00101\u001a\u0004\bC\u0010DR\u0017\u0010H\u001a\u00020\t8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bG\u0010@R\u0017\u0010J\u001a\u00020\t8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bI\u0010@R\u0017\u0010L\u001a\u00020\t8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bK\u0010@R\u0017\u0010N\u001a\u00020\t8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bM\u0010@R\u0017\u0010P\u001a\u00020\t8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bO\u0010@R\u0017\u0010R\u001a\u00020\t8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bQ\u0010@R\u0017\u0010T\u001a\u00020\t8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bS\u0010@\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006U"}, m122960d2 = {"Ld1/i;", "", "", "left", "top", "right", "bottom", "<init>", "(FFFF)V", "Ld1/g;", "offset", "B", "(J)Ld1/i;", "translateX", "translateY", "A", "(FF)Ld1/i;", "other", "x", "(Ld1/i;)Ld1/i;", "otherLeft", "otherTop", "otherRight", "otherBottom", "w", "(FFFF)Ld1/i;", "", "z", "(Ld1/i;)Z", PhoneLaunchActivity.TAG, "(J)Z", "", "toString", "()Ljava/lang/String;", "b", "()F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "g", "", "hashCode", "()I", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "o", "getLeft$annotations", "()V", "r", "getTop$annotations", "p", "getRight$annotations", "i", "getBottom$annotations", Defaults.ABLY_VERSION_PARAM, "getWidth$annotations", OTUXParamsKeys.OT_UX_WIDTH, "n", "getHeight$annotations", OTUXParamsKeys.OT_UX_HEIGHT, "Ld1/m;", "q", "()J", "getSize-NH-jbRc$annotations", "size", "y", "()Z", "isEmpty$annotations", "isEmpty", "t", "topLeft", "s", "topCenter", "u", "topRight", "m", "center", "k", "bottomLeft", "j", "bottomCenter", "l", "bottomRight", "ui-geometry_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: d1.i */
/* loaded from: classes.dex */
public final /* data */ class C21063i {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    @NotNull
    public static final C21063i f72754f = new C21063i(0.0f, 0.0f, 0.0f, 0.0f);

    /* renamed from: a, reason: from kotlin metadata */
    public final float left;

    /* renamed from: b, reason: from kotlin metadata */
    public final float top;

    /* renamed from: c, reason: from kotlin metadata */
    public final float right;

    /* renamed from: d, reason: from kotlin metadata */
    public final float bottom;

    /* compiled from: Rect.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m122960d2 = {"Ld1/i$a;", "", "<init>", "()V", "Ld1/i;", "Zero", "Ld1/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ld1/i;", "getZero$annotations", "ui-geometry_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: d1.i$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C21063i m61942a() {
            return C21063i.f72754f;
        }

        public Companion() {
        }
    }

    public C21063i(float f14, float f15, float f16, float f17) {
        this.left = f14;
        this.top = f15;
        this.right = f16;
        this.bottom = f17;
    }

    /* renamed from: h */
    public static /* synthetic */ C21063i m61915h(C21063i c21063i, float f14, float f15, float f16, float f17, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = c21063i.left;
        }
        if ((i14 & 2) != 0) {
            f15 = c21063i.top;
        }
        if ((i14 & 4) != 0) {
            f16 = c21063i.right;
        }
        if ((i14 & 8) != 0) {
            f17 = c21063i.bottom;
        }
        return c21063i.m61923g(f14, f15, f16, f17);
    }

    @NotNull
    /* renamed from: A */
    public final C21063i m61916A(float translateX, float translateY) {
        return new C21063i(this.left + translateX, this.top + translateY, this.right + translateX, this.bottom + translateY);
    }

    @NotNull
    /* renamed from: B */
    public final C21063i m61917B(long offset) {
        return new C21063i(this.left + C21061g.m61896m(offset), this.top + C21061g.m61897n(offset), this.right + C21061g.m61896m(offset), this.bottom + C21061g.m61897n(offset));
    }

    /* renamed from: b, reason: from getter */
    public final float getLeft() {
        return this.left;
    }

    /* renamed from: c, reason: from getter */
    public final float getTop() {
        return this.top;
    }

    /* renamed from: d, reason: from getter */
    public final float getRight() {
        return this.right;
    }

    /* renamed from: e, reason: from getter */
    public final float getBottom() {
        return this.bottom;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C21063i)) {
            return false;
        }
        C21063i c21063i = (C21063i) other;
        return Float.compare(this.left, c21063i.left) == 0 && Float.compare(this.top, c21063i.top) == 0 && Float.compare(this.right, c21063i.right) == 0 && Float.compare(this.bottom, c21063i.bottom) == 0;
    }

    /* renamed from: f */
    public final boolean m61922f(long offset) {
        return C21061g.m61896m(offset) >= this.left && C21061g.m61896m(offset) < this.right && C21061g.m61897n(offset) >= this.top && C21061g.m61897n(offset) < this.bottom;
    }

    @NotNull
    /* renamed from: g */
    public final C21063i m61923g(float left, float top, float right, float bottom) {
        return new C21063i(left, top, right, bottom);
    }

    public int hashCode() {
        return (((((Float.hashCode(this.left) * 31) + Float.hashCode(this.top)) * 31) + Float.hashCode(this.right)) * 31) + Float.hashCode(this.bottom);
    }

    /* renamed from: i */
    public final float m61924i() {
        return this.bottom;
    }

    /* renamed from: j */
    public final long m61925j() {
        return C21062h.m61909a(this.left + (m61937v() / 2.0f), this.bottom);
    }

    /* renamed from: k */
    public final long m61926k() {
        return C21062h.m61909a(this.left, this.bottom);
    }

    /* renamed from: l */
    public final long m61927l() {
        return C21062h.m61909a(this.right, this.bottom);
    }

    /* renamed from: m */
    public final long m61928m() {
        return C21062h.m61909a(this.left + (m61937v() / 2.0f), this.top + (m61929n() / 2.0f));
    }

    /* renamed from: n */
    public final float m61929n() {
        return this.bottom - this.top;
    }

    /* renamed from: o */
    public final float m61930o() {
        return this.left;
    }

    /* renamed from: p */
    public final float m61931p() {
        return this.right;
    }

    /* renamed from: q */
    public final long m61932q() {
        return C21068n.m61976a(m61937v(), m61929n());
    }

    /* renamed from: r */
    public final float m61933r() {
        return this.top;
    }

    /* renamed from: s */
    public final long m61934s() {
        return C21062h.m61909a(this.left + (m61937v() / 2.0f), this.top);
    }

    /* renamed from: t */
    public final long m61935t() {
        return C21062h.m61909a(this.left, this.top);
    }

    @NotNull
    public String toString() {
        return "Rect.fromLTRB(" + C21057c.m61870a(this.left, 1) + ", " + C21057c.m61870a(this.top, 1) + ", " + C21057c.m61870a(this.right, 1) + ", " + C21057c.m61870a(this.bottom, 1) + ')';
    }

    /* renamed from: u */
    public final long m61936u() {
        return C21062h.m61909a(this.right, this.top);
    }

    /* renamed from: v */
    public final float m61937v() {
        return this.right - this.left;
    }

    @NotNull
    /* renamed from: w */
    public final C21063i m61938w(float otherLeft, float otherTop, float otherRight, float otherBottom) {
        return new C21063i(Math.max(this.left, otherLeft), Math.max(this.top, otherTop), Math.min(this.right, otherRight), Math.min(this.bottom, otherBottom));
    }

    @NotNull
    /* renamed from: x */
    public final C21063i m61939x(@NotNull C21063i other) {
        return new C21063i(Math.max(this.left, other.left), Math.max(this.top, other.top), Math.min(this.right, other.right), Math.min(this.bottom, other.bottom));
    }

    /* renamed from: y */
    public final boolean m61940y() {
        return this.left >= this.right || this.top >= this.bottom;
    }

    /* renamed from: z */
    public final boolean m61941z(@NotNull C21063i other) {
        return this.right > other.left && other.right > this.left && this.bottom > other.top && other.bottom > this.top;
    }
}
