package p226f1;

import androidx.compose.p019ui.graphics.C3182i0;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: DrawTransform.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J/\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJD\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\nH&ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ$\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u000b\u001a\u00020\nH&ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0013J$\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u0015H&ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J,\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u0015H&ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dH&ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006!À\u0006\u0003"}, m122960d2 = {"Lf1/h;", "", "", "left", "top", "right", "bottom", "", "g", "(FFFF)V", "Landroidx/compose/ui/graphics/i0;", "clipOp", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FFFFI)V", "Landroidx/compose/ui/graphics/l1;", "path", "d", "(Landroidx/compose/ui/graphics/l1;I)V", "b", "(FF)V", "degrees", "Ld1/g;", "pivot", PhoneLaunchActivity.TAG, "(FJ)V", "scaleX", "scaleY", "e", "(FFJ)V", "Landroidx/compose/ui/graphics/f1;", "matrix", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "([F)V", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: f1.h */
/* loaded from: classes.dex */
public interface InterfaceC26246h {
    /* renamed from: h */
    static /* synthetic */ void m77899h(InterfaceC26246h interfaceC26246h, float f14, float f15, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: translate");
        }
        if ((i14 & 1) != 0) {
            f14 = 0.0f;
        }
        if ((i14 & 2) != 0) {
            f15 = 0.0f;
        }
        interfaceC26246h.mo77868b(f14, f15);
    }

    /* renamed from: i */
    static /* synthetic */ void m77900i(InterfaceC26246h interfaceC26246h, InterfaceC3195l1 interfaceC3195l1, int i14, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipPath-mtrdD-E");
        }
        if ((i15 & 2) != 0) {
            i14 = C3182i0.INSTANCE.m13369b();
        }
        interfaceC26246h.mo77870d(interfaceC3195l1, i14);
    }

    /* renamed from: a */
    void mo77867a(float left, float top, float right, float bottom, int clipOp);

    /* renamed from: b */
    void mo77868b(float left, float top);

    /* renamed from: c */
    void mo77869c(@NotNull float[] matrix);

    /* renamed from: d */
    void mo77870d(@NotNull InterfaceC3195l1 path, int clipOp);

    /* renamed from: e */
    void mo77871e(float scaleX, float scaleY, long pivot);

    /* renamed from: f */
    void mo77872f(float degrees, long pivot);

    /* renamed from: g */
    void mo77873g(float left, float top, float right, float bottom);
}
