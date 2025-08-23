package p226f1;

import androidx.compose.p019ui.graphics.InterfaceC3155b1;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.graphics.InterfaceC3187j1;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21063i;

/* compiled from: EmptyCanvas.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ:\u0010\"\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010!\u001a\u00020 H\u0016ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\"\u0010&\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020 H\u0016ø\u0001\u0000¢\u0006\u0004\b&\u0010'J*\u0010+\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(2\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b+\u0010,J7\u0010-\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b-\u0010.JG\u00101\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010/\u001a\u00020\r2\u0006\u00100\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b1\u00102J*\u00105\u001a\u00020\u00042\u0006\u00103\u001a\u00020(2\u0006\u00104\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b5\u00106JO\u0010;\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u00107\u001a\u00020\r2\u0006\u00108\u001a\u00020\r2\u0006\u0010:\u001a\u0002092\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b;\u0010<J\u001f\u0010=\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b=\u0010>J*\u0010B\u001a\u00020\u00042\u0006\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020(2\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\bB\u0010CJB\u0010J\u001a\u00020\u00042\u0006\u0010@\u001a\u00020?2\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020F2\u0006\u0010H\u001a\u00020D2\u0006\u0010I\u001a\u00020F2\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\bJ\u0010KJ0\u0010P\u001a\u00020\u00042\u0006\u0010M\u001a\u00020L2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020(0N2\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\u0004H\u0016¢\u0006\u0004\bR\u0010\u0003J\u000f\u0010S\u001a\u00020\u0004H\u0016¢\u0006\u0004\bS\u0010\u0003\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006T"}, m122960d2 = {"Lf1/i;", "Landroidx/compose/ui/graphics/d0;", "<init>", "()V", "", Defaults.ABLY_VERSION_PARAM, "n", "Ld1/i;", "bounds", "Landroidx/compose/ui/graphics/j1;", "paint", "h", "(Ld1/i;Landroidx/compose/ui/graphics/j1;)V", "", "dx", "dy", "b", "(FF)V", "sx", "sy", "k", "degrees", "u", "(F)V", "Landroidx/compose/ui/graphics/f1;", "matrix", "w", "([F)V", "left", "top", "right", "bottom", "Landroidx/compose/ui/graphics/i0;", "clipOp", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FFFFI)V", "Landroidx/compose/ui/graphics/l1;", "path", "d", "(Landroidx/compose/ui/graphics/l1;I)V", "Ld1/g;", "p1", "p2", "t", "(JJLandroidx/compose/ui/graphics/j1;)V", "l", "(FFFFLandroidx/compose/ui/graphics/j1;)V", "radiusX", "radiusY", "z", "(FFFFFFLandroidx/compose/ui/graphics/j1;)V", "center", "radius", "y", "(JFLandroidx/compose/ui/graphics/j1;)V", "startAngle", "sweepAngle", "", "useCenter", "g", "(FFFFFFZLandroidx/compose/ui/graphics/j1;)V", "x", "(Landroidx/compose/ui/graphics/l1;Landroidx/compose/ui/graphics/j1;)V", "Landroidx/compose/ui/graphics/b1;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "topLeftOffset", "m", "(Landroidx/compose/ui/graphics/b1;JLandroidx/compose/ui/graphics/j1;)V", "Ll2/n;", "srcOffset", "Ll2/r;", "srcSize", "dstOffset", "dstSize", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/graphics/b1;JJJJLandroidx/compose/ui/graphics/j1;)V", "Landroidx/compose/ui/graphics/q1;", "pointMode", "", "points", "e", "(ILjava/util/List;Landroidx/compose/ui/graphics/j1;)V", "q", "i", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: f1.i */
/* loaded from: classes.dex */
public final class C26247i implements InterfaceC3162d0 {
    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: a */
    public void mo13195a(float left, float top, float right, float bottom, int clipOp) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: b */
    public void mo13196b(float dx4, float dy3) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: d */
    public void mo13198d(@NotNull InterfaceC3195l1 path, int clipOp) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: e */
    public void mo13199e(int pointMode, @NotNull List<C21061g> points, @NotNull InterfaceC3187j1 paint) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: f */
    public void mo13200f(@NotNull InterfaceC3155b1 image, long srcOffset, long srcSize, long dstOffset, long dstSize, @NotNull InterfaceC3187j1 paint) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: g */
    public void mo13201g(float left, float top, float right, float bottom, float startAngle, float sweepAngle, boolean useCenter, @NotNull InterfaceC3187j1 paint) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: h */
    public void mo13202h(@NotNull C21063i bounds, @NotNull InterfaceC3187j1 paint) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: i */
    public void mo13203i() {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: k */
    public void mo13204k(float sx4, float sy3) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: l */
    public void mo13205l(float left, float top, float right, float bottom, @NotNull InterfaceC3187j1 paint) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: m */
    public void mo13206m(@NotNull InterfaceC3155b1 image, long topLeftOffset, @NotNull InterfaceC3187j1 paint) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: n */
    public void mo13207n() {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: q */
    public void mo13208q() {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: t */
    public void mo13209t(long p14, long p24, @NotNull InterfaceC3187j1 paint) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: u */
    public void mo13210u(float degrees) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: v */
    public void mo13211v() {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: w */
    public void mo13212w(@NotNull float[] matrix) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: x */
    public void mo13213x(@NotNull InterfaceC3195l1 path, @NotNull InterfaceC3187j1 paint) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: y */
    public void mo13214y(long center, float radius, @NotNull InterfaceC3187j1 paint) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3162d0
    /* renamed from: z */
    public void mo13215z(float left, float top, float right, float bottom, float radiusX, float radiusY, @NotNull InterfaceC3187j1 paint) {
        throw new UnsupportedOperationException();
    }
}
