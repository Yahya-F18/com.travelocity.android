package androidx.compose.p019ui.graphics;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21063i;

/* compiled from: Canvas.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u001f\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\fH&¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\fH&¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H&ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ$\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ<\u0010$\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH&ø\u0001\u0000¢\u0006\u0004\b$\u0010%J$\u0010(\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH&ø\u0001\u0000¢\u0006\u0004\b(\u0010)J*\u0010-\u001a\u00020\u00022\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*2\u0006\u0010\t\u001a\u00020\bH&ø\u0001\u0000¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b/\u0010\u000bJ7\u00100\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b0\u00101JG\u00104\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b4\u00105J*\u00108\u001a\u00020\u00022\u0006\u00106\u001a\u00020*2\u0006\u00107\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH&ø\u0001\u0000¢\u0006\u0004\b8\u00109JO\u0010>\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\u0006\u0010:\u001a\u00020\f2\u0006\u0010;\u001a\u00020\f2\u0006\u0010=\u001a\u00020<2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b>\u0010?J\u001f\u0010@\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b@\u0010AJ*\u0010E\u001a\u00020\u00022\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020*2\u0006\u0010\t\u001a\u00020\bH&ø\u0001\u0000¢\u0006\u0004\bE\u0010FJJ\u0010M\u001a\u00020\u00022\u0006\u0010C\u001a\u00020B2\b\b\u0002\u0010H\u001a\u00020G2\b\b\u0002\u0010J\u001a\u00020I2\b\b\u0002\u0010K\u001a\u00020G2\b\b\u0002\u0010L\u001a\u00020I2\u0006\u0010\t\u001a\u00020\bH&ø\u0001\u0000¢\u0006\u0004\bM\u0010NJ0\u0010S\u001a\u00020\u00022\u0006\u0010P\u001a\u00020O2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020*0Q2\u0006\u0010\t\u001a\u00020\bH&ø\u0001\u0000¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u0002H&¢\u0006\u0004\bU\u0010\u0004J\u000f\u0010V\u001a\u00020\u0002H&¢\u0006\u0004\bV\u0010\u0004ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006WÀ\u0006\u0003"}, m122960d2 = {"Landroidx/compose/ui/graphics/d0;", "", "", Defaults.ABLY_VERSION_PARAM, "()V", "n", "Ld1/i;", "bounds", "Landroidx/compose/ui/graphics/j1;", "paint", "h", "(Ld1/i;Landroidx/compose/ui/graphics/j1;)V", "", "dx", "dy", "b", "(FF)V", "sx", "sy", "k", "degrees", "u", "(F)V", "Landroidx/compose/ui/graphics/f1;", "matrix", "w", "([F)V", "rect", "Landroidx/compose/ui/graphics/i0;", "clipOp", "r", "(Ld1/i;I)V", "left", "top", "right", "bottom", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FFFFI)V", "Landroidx/compose/ui/graphics/l1;", "path", "d", "(Landroidx/compose/ui/graphics/l1;I)V", "Ld1/g;", "p1", "p2", "t", "(JJLandroidx/compose/ui/graphics/j1;)V", "j", "l", "(FFFFLandroidx/compose/ui/graphics/j1;)V", "radiusX", "radiusY", "z", "(FFFFFFLandroidx/compose/ui/graphics/j1;)V", "center", "radius", "y", "(JFLandroidx/compose/ui/graphics/j1;)V", "startAngle", "sweepAngle", "", "useCenter", "g", "(FFFFFFZLandroidx/compose/ui/graphics/j1;)V", "x", "(Landroidx/compose/ui/graphics/l1;Landroidx/compose/ui/graphics/j1;)V", "Landroidx/compose/ui/graphics/b1;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "topLeftOffset", "m", "(Landroidx/compose/ui/graphics/b1;JLandroidx/compose/ui/graphics/j1;)V", "Ll2/n;", "srcOffset", "Ll2/r;", "srcSize", "dstOffset", "dstSize", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/graphics/b1;JJJJLandroidx/compose/ui/graphics/j1;)V", "Landroidx/compose/ui/graphics/q1;", "pointMode", "", "points", "e", "(ILjava/util/List;Landroidx/compose/ui/graphics/j1;)V", "q", "i", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.graphics.d0 */
/* loaded from: classes.dex */
public interface InterfaceC3162d0 {
    /* renamed from: o */
    static /* synthetic */ void m13260o(InterfaceC3162d0 interfaceC3162d0, InterfaceC3195l1 interfaceC3195l1, int i14, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipPath-mtrdD-E");
        }
        if ((i15 & 2) != 0) {
            i14 = C3182i0.INSTANCE.m13369b();
        }
        interfaceC3162d0.mo13198d(interfaceC3195l1, i14);
    }

    /* renamed from: p */
    static /* synthetic */ void m13261p(InterfaceC3162d0 interfaceC3162d0, C21063i c21063i, int i14, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipRect-mtrdD-E");
        }
        if ((i15 & 2) != 0) {
            i14 = C3182i0.INSTANCE.m13369b();
        }
        interfaceC3162d0.m13264r(c21063i, i14);
    }

    /* renamed from: s */
    static /* synthetic */ void m13262s(InterfaceC3162d0 interfaceC3162d0, float f14, float f15, float f16, float f17, int i14, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipRect-N_I0leg");
        }
        if ((i15 & 16) != 0) {
            i14 = C3182i0.INSTANCE.m13369b();
        }
        interfaceC3162d0.mo13195a(f14, f15, f16, f17, i14);
    }

    /* renamed from: a */
    void mo13195a(float left, float top, float right, float bottom, int clipOp);

    /* renamed from: b */
    void mo13196b(float dx4, float dy3);

    /* renamed from: d */
    void mo13198d(@NotNull InterfaceC3195l1 path, int clipOp);

    /* renamed from: e */
    void mo13199e(int pointMode, @NotNull List<C21061g> points, @NotNull InterfaceC3187j1 paint);

    /* renamed from: f */
    void mo13200f(@NotNull InterfaceC3155b1 image, long srcOffset, long srcSize, long dstOffset, long dstSize, @NotNull InterfaceC3187j1 paint);

    /* renamed from: g */
    void mo13201g(float left, float top, float right, float bottom, float startAngle, float sweepAngle, boolean useCenter, @NotNull InterfaceC3187j1 paint);

    /* renamed from: h */
    void mo13202h(@NotNull C21063i bounds, @NotNull InterfaceC3187j1 paint);

    /* renamed from: i */
    void mo13203i();

    /* renamed from: j */
    default void m13263j(@NotNull C21063i rect, @NotNull InterfaceC3187j1 paint) {
        mo13205l(rect.m61930o(), rect.m61933r(), rect.m61931p(), rect.m61924i(), paint);
    }

    /* renamed from: k */
    void mo13204k(float sx4, float sy3);

    /* renamed from: l */
    void mo13205l(float left, float top, float right, float bottom, @NotNull InterfaceC3187j1 paint);

    /* renamed from: m */
    void mo13206m(@NotNull InterfaceC3155b1 image, long topLeftOffset, @NotNull InterfaceC3187j1 paint);

    /* renamed from: n */
    void mo13207n();

    /* renamed from: q */
    void mo13208q();

    /* renamed from: r */
    default void m13264r(@NotNull C21063i rect, int clipOp) {
        mo13195a(rect.m61930o(), rect.m61933r(), rect.m61931p(), rect.m61924i(), clipOp);
    }

    /* renamed from: t */
    void mo13209t(long p14, long p24, @NotNull InterfaceC3187j1 paint);

    /* renamed from: u */
    void mo13210u(float degrees);

    /* renamed from: v */
    void mo13211v();

    /* renamed from: w */
    void mo13212w(@NotNull float[] matrix);

    /* renamed from: x */
    void mo13213x(@NotNull InterfaceC3195l1 path, @NotNull InterfaceC3187j1 paint);

    /* renamed from: y */
    void mo13214y(long center, float radius, @NotNull InterfaceC3187j1 paint);

    /* renamed from: z */
    void mo13215z(float left, float top, float right, float bottom, float radiusX, float radiusY, @NotNull InterfaceC3187j1 paint);
}
