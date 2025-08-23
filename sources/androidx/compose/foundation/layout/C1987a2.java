package androidx.compose.foundation.layout;

import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;

/* compiled from: WindowInsets.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0019\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u001c\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\u0000H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u000f\u001a\u00020\n*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0011\u001a\u00020\u0000*\u00020\nH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a5\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0019\u001a8\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u001a2\b\b\u0002\u0010\u0015\u001a\u00020\u001a2\b\b\u0002\u0010\u0016\u001a\u00020\u001a2\b\b\u0002\u0010\u0017\u001a\u00020\u001aø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/foundation/layout/y1;", "insets", "j", "(Landroidx/compose/foundation/layout/y1;Landroidx/compose/foundation/layout/y1;)Landroidx/compose/foundation/layout/y1;", "h", "d", "Landroidx/compose/foundation/layout/d2;", "sides", "i", "(Landroidx/compose/foundation/layout/y1;I)Landroidx/compose/foundation/layout/y1;", "Landroidx/compose/foundation/layout/f1;", PhoneLaunchActivity.TAG, "(Landroidx/compose/foundation/layout/y1;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/layout/f1;", "Ll2/d;", "density", "g", "(Landroidx/compose/foundation/layout/y1;Ll2/d;)Landroidx/compose/foundation/layout/f1;", "e", "(Landroidx/compose/foundation/layout/f1;)Landroidx/compose/foundation/layout/y1;", "", "left", "top", "right", "bottom", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IIII)Landroidx/compose/foundation/layout/y1;", "Ll2/h;", "b", "(FFFF)Landroidx/compose/foundation/layout/y1;", "foundation-layout_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.layout.a2 */
/* loaded from: classes.dex */
public final class C1987a2 {
    @NotNull
    /* renamed from: a */
    public static final InterfaceC2064y1 m7252a(int i14, int i15, int i16, int i17) {
        return new Insets(i14, i15, i16, i17);
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC2064y1 m7253b(float f14, float f15, float f16, float f17) {
        return new Insets(f14, f15, f16, f17, null);
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC2064y1 m7254c(float f14, float f15, float f16, float f17, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = C42759h.m134762p(0);
        }
        if ((i14 & 2) != 0) {
            f15 = C42759h.m134762p(0);
        }
        if ((i14 & 4) != 0) {
            f16 = C42759h.m134762p(0);
        }
        if ((i14 & 8) != 0) {
            f17 = C42759h.m134762p(0);
        }
        return m7253b(f14, f15, f16, f17);
    }

    @NotNull
    /* renamed from: d */
    public static final InterfaceC2064y1 m7255d(@NotNull InterfaceC2064y1 interfaceC2064y1, @NotNull InterfaceC2064y1 interfaceC2064y12) {
        return new C1984a(interfaceC2064y1, interfaceC2064y12);
    }

    @NotNull
    /* renamed from: e */
    public static final InterfaceC2064y1 m7256e(@NotNull InterfaceC2006f1 interfaceC2006f1) {
        return new PaddingValues(interfaceC2006f1);
    }

    @NotNull
    /* renamed from: f */
    public static final InterfaceC2006f1 m7257f(@NotNull InterfaceC2064y1 interfaceC2064y1, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1485016250, i14, -1, "androidx.compose.foundation.layout.asPaddingValues (WindowInsets.kt:244)");
        }
        InsetsPaddingValues insetsPaddingValues = new InsetsPaddingValues(interfaceC2064y1, (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g()));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return insetsPaddingValues;
    }

    @NotNull
    /* renamed from: g */
    public static final InterfaceC2006f1 m7258g(@NotNull InterfaceC2064y1 interfaceC2064y1, @NotNull InterfaceC42755d interfaceC42755d) {
        return new InsetsPaddingValues(interfaceC2064y1, interfaceC42755d);
    }

    @NotNull
    /* renamed from: h */
    public static final InterfaceC2064y1 m7259h(@NotNull InterfaceC2064y1 interfaceC2064y1, @NotNull InterfaceC2064y1 interfaceC2064y12) {
        return new C2056w(interfaceC2064y1, interfaceC2064y12);
    }

    @NotNull
    /* renamed from: i */
    public static final InterfaceC2064y1 m7260i(@NotNull InterfaceC2064y1 interfaceC2064y1, int i14) {
        return new C2063y0(interfaceC2064y1, i14, null);
    }

    @NotNull
    /* renamed from: j */
    public static final InterfaceC2064y1 m7261j(@NotNull InterfaceC2064y1 interfaceC2064y1, @NotNull InterfaceC2064y1 interfaceC2064y12) {
        return new C2052u1(interfaceC2064y1, interfaceC2064y12);
    }
}
