package yk0;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3303e0;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.InterfaceC42755d;

/* compiled from: BottomSpacingModifier.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a'\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Ll2/h;", "extraSpaceTop", "extraSpaceBottom", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;FFLandroidx/compose/runtime/a;II)Landroidx/compose/ui/Modifier;", "checkout_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yk0.c */
/* loaded from: classes17.dex */
public final class C85663c {
    @NotNull
    /* renamed from: c */
    public static final Modifier m269086c(@NotNull Modifier verticalSpacing, float f14, float f15, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(verticalSpacing, "$this$verticalSpacing");
        interfaceC3048a.mo12271u(-357899507);
        if ((i15 & 1) != 0) {
            f14 = C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b);
        }
        if ((i15 & 2) != 0) {
            f15 = C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-357899507, i14, -1, "com.eg.checkout.util.verticalSpacing (BottomSpacingModifier.kt:13)");
        }
        final int iMo6757S0 = ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6757S0(f15);
        final int iMo6757S02 = ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6757S0(f14);
        interfaceC3048a.mo12271u(751643140);
        boolean zMo12283y = interfaceC3048a.mo12283y(iMo6757S0) | interfaceC3048a.mo12283y(iMo6757S02);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12283y || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function3() { // from class: yk0.a
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return C85663c.m269087d(iMo6757S0, iMo6757S02, (InterfaceC3327m0) obj, (InterfaceC3318j0) obj2, (C42753b) obj3);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        Modifier modifierM14041a = C3303e0.m14041a(verticalSpacing, (Function3) objMo12199O);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM14041a;
    }

    /* renamed from: d */
    public static final InterfaceC3324l0 m269087d(int i14, final int i15, InterfaceC3327m0 layout, InterfaceC3318j0 measurable, C42753b c42753b) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        final AbstractC3298c1 abstractC3298c1Mo14089Y0 = measurable.mo14089Y0(c42753b.getValue());
        int i16 = abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
        if (i16 > 0) {
            i16 += i14 + i15;
        }
        return InterfaceC3327m0.m14130T0(layout, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), i16, null, new Function1() { // from class: yk0.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C85663c.m269088e(abstractC3298c1Mo14089Y0, i15, (AbstractC3298c1.a) obj);
            }
        }, 4, null);
    }

    /* renamed from: e */
    public static final Unit m269088e(AbstractC3298c1 abstractC3298c1, int i14, AbstractC3298c1.a layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        AbstractC3298c1.a.m14006m(layout, abstractC3298c1, 0, i14, 0.0f, 4, null);
        return Unit.f159932a;
    }
}
