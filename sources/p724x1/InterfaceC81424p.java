package p724x1;

import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.p019ui.graphics.Shadow;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p226f1.AbstractC26245g;
import p226f1.InterfaceC26244f;
import p307i2.C33520k;
import p307i2.EnumC33518i;

/* compiled from: Paragraph.android.kt */
@Metadata(m122959d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\u001b\u0010\u0014J\u001f\u0010\u001d\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0015H&¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u001f2\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\"\u0010!J\u0017\u0010$\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\rH&¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&H&ø\u0001\u0000¢\u0006\u0004\b(\u0010)J*\u00100\u001a\u00020/2\u0006\u0010*\u001a\u00020\t2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-H&ø\u0001\u0000¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b2\u0010\u000bJ,\u00108\u001a\u0002072\u0006\u00103\u001a\u00020/2\u0006\u00105\u001a\u0002042\b\b\u0001\u00106\u001a\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b8\u00109J\u001d\u0010:\u001a\u00020/2\u0006\u0010\b\u001a\u00020\u0002H&ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b:\u0010;JR\u0010H\u001a\u0002072\u0006\u0010=\u001a\u00020<2\b\b\u0002\u0010?\u001a\u00020>2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010@2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010B2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010D2\b\b\u0002\u0010G\u001a\u00020FH&ø\u0001\u0000¢\u0006\u0004\bH\u0010IJZ\u0010M\u001a\u0002072\u0006\u0010=\u001a\u00020<2\u0006\u0010K\u001a\u00020J2\b\b\u0002\u0010L\u001a\u00020\r2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010@2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010B2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010D2\b\b\u0002\u0010G\u001a\u00020FH&ø\u0001\u0000¢\u0006\u0004\bM\u0010NR\u0014\u0010Q\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0014\u0010S\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bR\u0010PR\u0014\u0010U\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bT\u0010PR\u0014\u0010W\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bV\u0010PR\u0014\u0010Y\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bX\u0010PR\u0014\u0010[\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010PR\u0014\u0010^\u001a\u00020\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]R\u0014\u0010a\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b_\u0010`R\u001c\u0010e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0b8&X¦\u0004¢\u0006\u0006\u001a\u0004\bc\u0010d\u0082\u0001\u0001fø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006gÀ\u0006\u0003"}, m122960d2 = {"Lx1/p;", "", "", "start", "end", "Landroidx/compose/ui/graphics/l1;", "y", "(II)Landroidx/compose/ui/graphics/l1;", "offset", "Ld1/i;", "s", "(I)Ld1/i;", "lineIndex", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "q", "k", "(I)I", "", "visibleEnd", "l", "(IZ)I", "u", "(I)Z", "B", "usePrimaryDirection", "z", "(IZ)F", "Li2/i;", PhoneLaunchActivity.TAG, "(I)Li2/i;", "C", "vertical", "n", "(F)I", "Ld1/g;", "position", "j", "(J)I", "rect", "Lx1/h0;", "granularity", "Lx1/l0;", "inclusionStrategy", "Lx1/t0;", "x", "(Ld1/i;ILx1/l0;)J", "e", "range", "", "array", "arrayStart", "", "p", "(J[FI)V", "h", "(I)J", "Landroidx/compose/ui/graphics/d0;", "canvas", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/ui/graphics/d2;", IconElement.JSON_PROPERTY_SHADOW, "Li2/k;", "textDecoration", "Lf1/g;", "drawStyle", "Landroidx/compose/ui/graphics/w;", "blendMode", "t", "(Landroidx/compose/ui/graphics/d0;JLandroidx/compose/ui/graphics/d2;Li2/k;Lf1/g;I)V", "Landroidx/compose/ui/graphics/b0;", "brush", "alpha", "m", "(Landroidx/compose/ui/graphics/d0;Landroidx/compose/ui/graphics/b0;FLandroidx/compose/ui/graphics/d2;Li2/k;Lf1/g;I)V", "getWidth", "()F", OTUXParamsKeys.OT_UX_WIDTH, "getHeight", OTUXParamsKeys.OT_UX_HEIGHT, "b", "minIntrinsicWidth", "d", "maxIntrinsicWidth", "i", "firstBaseline", "A", "lastBaseline", "w", "()Z", "didExceedMaxLines", Defaults.ABLY_VERSION_PARAM, "()I", "lineCount", "", "D", "()Ljava/util/List;", "placeholderRects", "Lx1/a;", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: x1.p */
/* loaded from: classes.dex */
public interface InterfaceC81424p {
    /* renamed from: o */
    static /* synthetic */ void m257715o(InterfaceC81424p interfaceC81424p, InterfaceC3162d0 interfaceC3162d0, AbstractC3154b0 abstractC3154b0, float f14, Shadow shadow, C33520k c33520k, AbstractC26245g abstractC26245g, int i14, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: paint-hn5TExg");
        }
        if ((i15 & 4) != 0) {
            f14 = Float.NaN;
        }
        interfaceC81424p.mo257384m(interfaceC3162d0, abstractC3154b0, f14, (i15 & 8) != 0 ? null : shadow, (i15 & 16) != 0 ? null : c33520k, (i15 & 32) != 0 ? null : abstractC26245g, (i15 & 64) != 0 ? InterfaceC26244f.INSTANCE.m77896a() : i14);
    }

    /* renamed from: r */
    static /* synthetic */ void m257716r(InterfaceC81424p interfaceC81424p, InterfaceC3162d0 interfaceC3162d0, long j14, Shadow shadow, C33520k c33520k, AbstractC26245g abstractC26245g, int i14, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: paint-LG529CI");
        }
        interfaceC81424p.mo257389t(interfaceC3162d0, (i15 & 2) != 0 ? Color.INSTANCE.m13138h() : j14, (i15 & 4) != 0 ? null : shadow, (i15 & 8) != 0 ? null : c33520k, (i15 & 16) == 0 ? abstractC26245g : null, (i15 & 32) != 0 ? InterfaceC26244f.INSTANCE.m77896a() : i14);
    }

    /* renamed from: A */
    float mo257362A();

    /* renamed from: B */
    int mo257363B(int offset);

    @NotNull
    /* renamed from: C */
    EnumC33518i mo257364C(int offset);

    @NotNull
    /* renamed from: D */
    List<C21063i> mo257365D();

    /* renamed from: a */
    float mo257372a(int lineIndex);

    /* renamed from: b */
    float mo257373b();

    /* renamed from: c */
    float mo257374c(int lineIndex);

    /* renamed from: d */
    float mo257375d();

    @NotNull
    /* renamed from: e */
    C21063i mo257376e(int offset);

    @NotNull
    /* renamed from: f */
    EnumC33518i mo257377f(int offset);

    /* renamed from: g */
    float mo257378g(int lineIndex);

    float getHeight();

    float getWidth();

    /* renamed from: h */
    long mo257379h(int offset);

    /* renamed from: i */
    float mo257380i();

    /* renamed from: j */
    int mo257381j(long position);

    /* renamed from: k */
    int mo257382k(int lineIndex);

    /* renamed from: l */
    int mo257383l(int lineIndex, boolean visibleEnd);

    /* renamed from: m */
    void mo257384m(@NotNull InterfaceC3162d0 canvas, @NotNull AbstractC3154b0 brush, float alpha, Shadow shadow, C33520k textDecoration, AbstractC26245g drawStyle, int blendMode);

    /* renamed from: n */
    int mo257385n(float vertical);

    /* renamed from: p */
    void mo257386p(long range, @NotNull float[] array, int arrayStart);

    /* renamed from: q */
    float mo257387q(int lineIndex);

    @NotNull
    /* renamed from: s */
    C21063i mo257388s(int offset);

    /* renamed from: t */
    void mo257389t(@NotNull InterfaceC3162d0 canvas, long color, Shadow shadow, C33520k textDecoration, AbstractC26245g drawStyle, int blendMode);

    /* renamed from: u */
    boolean mo257390u(int lineIndex);

    /* renamed from: v */
    int mo257391v();

    /* renamed from: w */
    boolean mo257392w();

    /* renamed from: x */
    long mo257393x(@NotNull C21063i rect, int granularity, @NotNull InterfaceC81417l0 inclusionStrategy);

    @NotNull
    /* renamed from: y */
    InterfaceC3195l1 mo257394y(int start, int end);

    /* renamed from: z */
    float mo257395z(int offset, boolean usePrimaryDirection);
}
