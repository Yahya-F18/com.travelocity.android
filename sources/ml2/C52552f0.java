package ml2;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18461t0;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p587rx.APIPriceInsightsTrackingToggle;

/* compiled from: PriceInsightsTimeSeriesToggleSwitch.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aC\u0010\n\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lrx/r5;", "toggleContent", "Ln0/d3;", "", "uiStateEnabled", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "", "onCheckChanged", "b", "(Lrx/r5;Ln0/d3;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ml2.f0 */
/* loaded from: classes2.dex */
public final class C52552f0 {
    /* renamed from: b */
    public static final void m165115b(@NotNull final APIPriceInsightsTrackingToggle toggleContent, @NotNull final InterfaceC53426d3<Boolean> uiStateEnabled, Modifier modifier, @NotNull final Function1<? super Boolean, Unit> onCheckChanged, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(toggleContent, "toggleContent");
        Intrinsics.checkNotNullParameter(uiStateEnabled, "uiStateEnabled");
        Intrinsics.checkNotNullParameter(onCheckChanged, "onCheckChanged");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(286601338);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(toggleContent) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(uiStateEnabled) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onCheckChanged) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(286601338, i16, -1, "com.eg.shareduicomponents.priceinsights.toggle.PriceInsightsTimeSeriesToggleSwitch (PriceInsightsTimeSeriesToggleSwitch.kt:18)");
            }
            boolean checked = toggleContent.getChecked();
            Modifier modifierM15206a = C3519q2.m15206a(FocusableKt.m6657c(C1998d1.m7348k(modifier3, C18518c.f60317a.m48183J4(interfaceC3048aMo12172C, C18518c.f60318b)), true, null, 2, null), "PriceInsightsToggleSwitch");
            C18461t0.m46410a(checked ? toggleContent.getCheckedLabel() : toggleContent.getUncheckedLabel(), onCheckChanged, modifierM15206a, checked, checked ? toggleContent.getCheckedDescription() : toggleContent.getUncheckedDescription(), toggleContent.getEnabled() && uiStateEnabled.getValue().booleanValue(), null, interfaceC3048aMo12172C, (i16 >> 6) & 112, 64);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ml2.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52552f0.m165116c(toggleContent, uiStateEnabled, modifier2, onCheckChanged, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m165116c(APIPriceInsightsTrackingToggle aPIPriceInsightsTrackingToggle, InterfaceC53426d3 interfaceC53426d3, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m165115b(aPIPriceInsightsTrackingToggle, interfaceC53426d3, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
