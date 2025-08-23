package ml2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18450q;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import org.jetbrains.annotations.NotNull;
import p587rx.APICreatePriceInsightsTrackingAction;
import p587rx.APISystemNotificationPermissionsDisabledAction;

/* compiled from: PriceInsightsTimeSeriesToggleNotificationDialog.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a3\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lrx/q$d;", "data", "Lkotlin/Function0;", "", "onConfirmClick", "onDismiss", "b", "(Lrx/q$d;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ml2.z */
/* loaded from: classes2.dex */
public final class C52572z {
    /* renamed from: b */
    public static final void m165162b(@NotNull final APICreatePriceInsightsTrackingAction.SystemNotificationPermissionsDisabledAction data, @NotNull final Function0<Unit> onConfirmClick, @NotNull Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onConfirmClick, "onConfirmClick");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-775867964);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onConfirmClick) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function0 = onDismiss;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-775867964, i15, -1, "com.eg.shareduicomponents.priceinsights.toggle.PriceInsightsTimeSeriesNotificationDialog (PriceInsightsTimeSeriesToggleNotificationDialog.kt:13)");
            }
            APISystemNotificationPermissionsDisabledAction aPISystemNotificationPermissionsDisabledAction = data.getAPISystemNotificationPermissionsDisabledAction();
            function0 = onDismiss;
            C18450q.m46267d(aPISystemNotificationPermissionsDisabledAction.getDialogMessageHeading(), aPISystemNotificationPermissionsDisabledAction.getDialogMessageSubHeading(), EnumC46643c.f187444e, new EGDSDialogButtonAttributes[]{new EGDSDialogButtonAttributes(aPISystemNotificationPermissionsDisabledAction.getCancelButtonText(), false, onDismiss), new EGDSDialogButtonAttributes(aPISystemNotificationPermissionsDisabledAction.getConfirmationButtonText(), true, onConfirmClick)}, function0, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 9) | 384 | ((i15 << 6) & 57344));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ml2.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52572z.m165163c(data, onConfirmClick, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m165163c(APICreatePriceInsightsTrackingAction.SystemNotificationPermissionsDisabledAction systemNotificationPermissionsDisabledAction, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m165162b(systemNotificationPermissionsDisabledAction, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
