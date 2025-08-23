package ml2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18450q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import nl2.C55409b;
import org.jetbrains.annotations.NotNull;
import p587rx.APICreatePriceInsightsTrackingAction;
import p587rx.APIExistingTrackingDialog;
import p587rx.APIPriceInsightsDialogFooter;

/* compiled from: PriceInsightsTimeSeriesToggleExistingDialog.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001aa\u0010\n\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00022#\u0010\t\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lrx/q$c;", "data", "Lkotlin/Function1;", "Lrx/t2$a;", "Lkotlin/ParameterName;", "name", "action", "", "onConfirmClick", "onDismiss", "d", "(Lrx/q$c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ml2.h */
/* loaded from: classes2.dex */
public final class C52554h {
    /* renamed from: d */
    public static final void m165120d(final APICreatePriceInsightsTrackingAction.ExistingTrackingDialog existingTrackingDialog, @NotNull final Function1<? super APIPriceInsightsDialogFooter.Action, Unit> onConfirmClick, @NotNull final Function1<? super APIPriceInsightsDialogFooter.Action, Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(onConfirmClick, "onConfirmClick");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-214712554);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(existingTrackingDialog) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onConfirmClick) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-214712554, i15, -1, "com.eg.shareduicomponents.priceinsights.toggle.PriceInsightsTimeSeriesToggleExistingDialog (PriceInsightsTimeSeriesToggleExistingDialog.kt:15)");
            }
            APIExistingTrackingDialog aPIExistingTrackingDialog = existingTrackingDialog != null ? existingTrackingDialog.getAPIExistingTrackingDialog() : null;
            if (aPIExistingTrackingDialog != null) {
                interfaceC3048aMo12172C.mo12271u(1268437185);
                List<APIPriceInsightsDialogFooter.Button> listM208990a = aPIExistingTrackingDialog.getDialogFooter().getAPIPriceInsightsDialogFooter().m208990a();
                ArrayList arrayList = new ArrayList(C41064g.m123540y(listM208990a, 10));
                for (final APIPriceInsightsDialogFooter.Button button : listM208990a) {
                    String primary = button.getPrimary();
                    if (primary == null) {
                        primary = "";
                    }
                    boolean zM172538E = C55409b.m172538E(button);
                    interfaceC3048aMo12172C.mo12271u(-145901858);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(button) | ((i15 & 112) == 32) | ((i15 & 896) == 256);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: ml2.e
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C52554h.m165121e(button, onDismiss, onConfirmClick);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    arrayList.add(new EGDSDialogButtonAttributes(primary, zM172538E, (Function0) objMo12199O));
                }
                interfaceC3048aMo12172C.mo12262r();
                String title = aPIExistingTrackingDialog.getTitle();
                String description = aPIExistingTrackingDialog.getDescription();
                EnumC46643c enumC46643c = EnumC46643c.f187444e;
                EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = (EGDSDialogButtonAttributes[]) arrayList.toArray(new EGDSDialogButtonAttributes[0]);
                EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr2 = (EGDSDialogButtonAttributes[]) Arrays.copyOf(eGDSDialogButtonAttributesArr, eGDSDialogButtonAttributesArr.length);
                interfaceC3048aMo12172C.mo12271u(1903213133);
                boolean z14 = (i15 & 896) == 256;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: ml2.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C52554h.m165122f(onDismiss);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18450q.m46267d(title, description, enumC46643c, eGDSDialogButtonAttributesArr2, (Function0) objMo12199O2, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 9) | 384);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ml2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52554h.m165123g(existingTrackingDialog, onConfirmClick, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m165121e(APIPriceInsightsDialogFooter.Button button, Function1 function1, Function1 function12) {
        if (C55409b.m172538E(button)) {
            APIPriceInsightsDialogFooter.Action action = button.getAction();
            if (action != null) {
                function12.invoke(action);
            }
        } else {
            function1.invoke(button.getAction());
        }
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m165122f(Function1 function1) {
        function1.invoke(null);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m165123g(APICreatePriceInsightsTrackingAction.ExistingTrackingDialog existingTrackingDialog, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m165120d(existingTrackingDialog, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
