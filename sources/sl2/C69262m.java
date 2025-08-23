package sl2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3303e0;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;

/* compiled from: LayoutModifiers.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Ll2/h;", "horizontal", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sl2.m */
/* loaded from: classes2.dex */
public final class C69262m {
    @NotNull
    /* renamed from: c */
    public static final Modifier m216366c(@NotNull Modifier ignoreHorizontalParentPadding, final float f14) {
        Intrinsics.checkNotNullParameter(ignoreHorizontalParentPadding, "$this$ignoreHorizontalParentPadding");
        return C3303e0.m14041a(ignoreHorizontalParentPadding, new Function3() { // from class: sl2.k
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C69262m.m216367d(f14, (InterfaceC3327m0) obj, (InterfaceC3318j0) obj2, (C42753b) obj3);
            }
        });
    }

    /* renamed from: d */
    public static final InterfaceC3324l0 m216367d(float f14, InterfaceC3327m0 layout, InterfaceC3318j0 measurable, C42753b c42753b) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        final AbstractC3298c1 abstractC3298c1Mo14089Y0 = measurable.mo14089Y0(C42753b.m134719d(c42753b.getValue(), 0, C42753b.m134727l(c42753b.getValue()) + (layout.mo6757S0(f14) * 2), 0, 0, 13, null));
        return InterfaceC3327m0.m14130T0(layout, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new Function1() { // from class: sl2.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C69262m.m216368e(abstractC3298c1Mo14089Y0, (AbstractC3298c1.a) obj);
            }
        }, 4, null);
    }

    /* renamed from: e */
    public static final Unit m216368e(AbstractC3298c1 abstractC3298c1, AbstractC3298c1.a layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        AbstractC3298c1.a.m14004i(layout, abstractC3298c1, 0, 0, 0.0f, 4, null);
        return Unit.f159932a;
    }
}
