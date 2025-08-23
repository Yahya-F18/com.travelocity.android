package androidx.compose.p019ui.platform;

import androidx.compose.p019ui.graphics.AbstractC3179h1;
import androidx.compose.p019ui.graphics.C3211p1;
import androidx.compose.p019ui.graphics.C3213q;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import p165d1.C21055a;
import p165d1.C21063i;
import p165d1.C21065k;

/* compiled from: ShapeContainingUtil.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a?\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a;\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0015\u001a\u00020\b*\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a:\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a;\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006 "}, m122960d2 = {"Landroidx/compose/ui/graphics/h1;", "outline", "", "x", "y", "Landroidx/compose/ui/graphics/l1;", "tmpTouchPointPath", "tmpOpPath", "", "b", "(Landroidx/compose/ui/graphics/h1;FFLandroidx/compose/ui/graphics/l1;Landroidx/compose/ui/graphics/l1;)Z", "Ld1/i;", "rect", "e", "(Ld1/i;FF)Z", "Landroidx/compose/ui/graphics/h1$c;", "touchPointPath", "opPath", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/graphics/h1$c;FFLandroidx/compose/ui/graphics/l1;Landroidx/compose/ui/graphics/l1;)Z", "Ld1/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ld1/k;)Z", "Ld1/a;", "cornerRadius", "centerX", "centerY", "g", "(FFJFF)Z", "path", "d", "(Landroidx/compose/ui/graphics/l1;FFLandroidx/compose/ui/graphics/l1;Landroidx/compose/ui/graphics/l1;)Z", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.o2 */
/* loaded from: classes.dex */
public final class C3509o2 {
    /* renamed from: a */
    public static final boolean m15184a(C21065k c21065k) {
        return C21055a.m61862f(c21065k.getTopLeftCornerRadius()) + C21055a.m61862f(c21065k.getTopRightCornerRadius()) <= c21065k.m61954j() && C21055a.m61862f(c21065k.getBottomLeftCornerRadius()) + C21055a.m61862f(c21065k.getBottomRightCornerRadius()) <= c21065k.m61954j() && C21055a.m61863g(c21065k.getTopLeftCornerRadius()) + C21055a.m61863g(c21065k.getBottomLeftCornerRadius()) <= c21065k.m61948d() && C21055a.m61863g(c21065k.getTopRightCornerRadius()) + C21055a.m61863g(c21065k.getBottomRightCornerRadius()) <= c21065k.m61948d();
    }

    /* renamed from: b */
    public static final boolean m15185b(@NotNull AbstractC3179h1 abstractC3179h1, float f14, float f15, InterfaceC3195l1 interfaceC3195l1, InterfaceC3195l1 interfaceC3195l12) {
        if (abstractC3179h1 instanceof AbstractC3179h1.b) {
            return m15188e(((AbstractC3179h1.b) abstractC3179h1).m13349b(), f14, f15);
        }
        if (abstractC3179h1 instanceof AbstractC3179h1.c) {
            return m15189f((AbstractC3179h1.c) abstractC3179h1, f14, f15, interfaceC3195l1, interfaceC3195l12);
        }
        if (abstractC3179h1 instanceof AbstractC3179h1.a) {
            return m15187d(((AbstractC3179h1.a) abstractC3179h1).getPath(), f14, f15, interfaceC3195l1, interfaceC3195l12);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: c */
    public static /* synthetic */ boolean m15186c(AbstractC3179h1 abstractC3179h1, float f14, float f15, InterfaceC3195l1 interfaceC3195l1, InterfaceC3195l1 interfaceC3195l12, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            interfaceC3195l1 = null;
        }
        if ((i14 & 16) != 0) {
            interfaceC3195l12 = null;
        }
        return m15185b(abstractC3179h1, f14, f15, interfaceC3195l1, interfaceC3195l12);
    }

    /* renamed from: d */
    public static final boolean m15187d(InterfaceC3195l1 interfaceC3195l1, float f14, float f15, InterfaceC3195l1 interfaceC3195l12, InterfaceC3195l1 interfaceC3195l13) {
        C21063i c21063i = new C21063i(f14 - 0.005f, f15 - 0.005f, f14 + 0.005f, f15 + 0.005f);
        if (interfaceC3195l12 == null) {
            interfaceC3195l12 = C3213q.m13537a();
        }
        InterfaceC3195l1.m13485h(interfaceC3195l12, c21063i, null, 2, null);
        if (interfaceC3195l13 == null) {
            interfaceC3195l13 = C3213q.m13537a();
        }
        interfaceC3195l13.mo13480t(interfaceC3195l1, interfaceC3195l12, C3211p1.INSTANCE.m13527b());
        boolean zIsEmpty = interfaceC3195l13.isEmpty();
        interfaceC3195l13.reset();
        interfaceC3195l12.reset();
        return !zIsEmpty;
    }

    /* renamed from: e */
    public static final boolean m15188e(C21063i c21063i, float f14, float f15) {
        return c21063i.m61930o() <= f14 && f14 < c21063i.m61931p() && c21063i.m61933r() <= f15 && f15 < c21063i.m61924i();
    }

    /* renamed from: f */
    public static final boolean m15189f(AbstractC3179h1.c cVar, float f14, float f15, InterfaceC3195l1 interfaceC3195l1, InterfaceC3195l1 interfaceC3195l12) {
        C21065k roundRect = cVar.getRoundRect();
        if (f14 < roundRect.getLeft() || f14 >= roundRect.getRight() || f15 < roundRect.getTop() || f15 >= roundRect.getBottom()) {
            return false;
        }
        if (!m15184a(roundRect)) {
            InterfaceC3195l1 interfaceC3195l1M13537a = interfaceC3195l12 == null ? C3213q.m13537a() : interfaceC3195l12;
            InterfaceC3195l1.m13487r(interfaceC3195l1M13537a, roundRect, null, 2, null);
            return m15187d(interfaceC3195l1M13537a, f14, f15, interfaceC3195l1, interfaceC3195l12);
        }
        float fM61862f = C21055a.m61862f(roundRect.getTopLeftCornerRadius()) + roundRect.getLeft();
        float fM61863g = C21055a.m61863g(roundRect.getTopLeftCornerRadius()) + roundRect.getTop();
        float right = roundRect.getRight() - C21055a.m61862f(roundRect.getTopRightCornerRadius());
        float top = roundRect.getTop() + C21055a.m61863g(roundRect.getTopRightCornerRadius());
        float right2 = roundRect.getRight() - C21055a.m61862f(roundRect.getBottomRightCornerRadius());
        float bottom = roundRect.getBottom() - C21055a.m61863g(roundRect.getBottomRightCornerRadius());
        float bottom2 = roundRect.getBottom() - C21055a.m61863g(roundRect.getBottomLeftCornerRadius());
        float left = roundRect.getLeft() + C21055a.m61862f(roundRect.getBottomLeftCornerRadius());
        if (f14 < fM61862f && f15 < fM61863g) {
            return m15190g(f14, f15, roundRect.getTopLeftCornerRadius(), fM61862f, fM61863g);
        }
        if (f14 < left && f15 > bottom2) {
            return m15190g(f14, f15, roundRect.getBottomLeftCornerRadius(), left, bottom2);
        }
        if (f14 > right && f15 < top) {
            return m15190g(f14, f15, roundRect.getTopRightCornerRadius(), right, top);
        }
        if (f14 <= right2 || f15 <= bottom) {
            return true;
        }
        return m15190g(f14, f15, roundRect.getBottomRightCornerRadius(), right2, bottom);
    }

    /* renamed from: g */
    public static final boolean m15190g(float f14, float f15, long j14, float f16, float f17) {
        float f18 = f14 - f16;
        float f19 = f15 - f17;
        float fM61862f = C21055a.m61862f(j14);
        float fM61863g = C21055a.m61863g(j14);
        return ((f18 * f18) / (fM61862f * fM61862f)) + ((f19 * f19) / (fM61863g * fM61863g)) <= 1.0f;
    }
}
