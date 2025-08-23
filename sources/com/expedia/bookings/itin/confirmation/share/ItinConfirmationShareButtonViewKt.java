package com.expedia.bookings.itin.confirmation.share;

import android.content.Context;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.window.C3632f;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.itin.confirmation.share.ItinConfirmationShareButtonViewKt;
import com.expedia.bookings.itin.confirmation.share.UIStateUIDialog;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18450q;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C20482l0;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: ItinConfirmationShareButtonView.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a3\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\f\u0010\r\u001a+\u0010\u000f\u001a\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012²\u0006\u000e\u0010\u0011\u001a\u0004\u0018\u00010\u00058\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/share/ItinConfirmationShareButtonViewModel;", "vm", "", "ItinConfirmationShareButtonView", "(Lcom/expedia/bookings/itin/confirmation/share/ItinConfirmationShareButtonViewModel;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/itin/confirmation/share/UIStateUIDialog;", "uiStateUIDialog", "Lkotlin/Function0;", "dismissError", "trackInviteToYourTripError", "ShareItineraryDialog", "(Lcom/expedia/bookings/itin/confirmation/share/UIStateUIDialog;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "ShowLoading", "(Landroidx/compose/runtime/a;I)V", "onDismiss", "ErrorDialog", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "uiState", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ItinConfirmationShareButtonViewKt {

    /* compiled from: ItinConfirmationShareButtonView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.itin.confirmation.share.ItinConfirmationShareButtonViewKt$ItinConfirmationShareButtonView$1 */
    public static final class C114751 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ InterfaceC53426d3<UIStateUIDialog> $uiState$delegate;
        final /* synthetic */ ItinConfirmationShareButtonViewModel $vm;

        /* JADX WARN: Multi-variable type inference failed */
        public C114751(ItinConfirmationShareButtonViewModel itinConfirmationShareButtonViewModel, Context context, InterfaceC53426d3<? extends UIStateUIDialog> interfaceC53426d3) {
            this.$vm = itinConfirmationShareButtonViewModel;
            this.$context = context;
            this.$uiState$delegate = interfaceC53426d3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ItinConfirmationShareButtonViewModel itinConfirmationShareButtonViewModel, Context context) {
            itinConfirmationShareButtonViewModel.onClickShareItineraryButton(context);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1180258294, i14, -1, "com.expedia.bookings.itin.confirmation.share.ItinConfirmationShareButtonView.<anonymous> (ItinConfirmationShareButtonView.kt:30)");
            }
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Secondary(EnumC82438h.f340254h), new AbstractC82436f.Leading(this.$vm.getShareItineraryButtonIcon(), C71330i.m223057b(this.$vm.getShareItineraryButtonText(), interfaceC3048a, 0)), C71330i.m223057b(this.$vm.getShareItineraryButtonText(), interfaceC3048a, 0), false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
            interfaceC3048a.mo12271u(1009230208);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$vm) | interfaceC3048a.mo12203Q(this.$context);
            final ItinConfirmationShareButtonViewModel itinConfirmationShareButtonViewModel = this.$vm;
            final Context context = this.$context;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.itin.confirmation.share.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ItinConfirmationShareButtonViewKt.C114751.invoke$lambda$1$lambda$0(itinConfirmationShareButtonViewModel, context);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null), null, interfaceC3048a, 0, 8);
            UIStateUIDialog uIStateUIDialogItinConfirmationShareButtonView$lambda$0 = ItinConfirmationShareButtonViewKt.ItinConfirmationShareButtonView$lambda$0(this.$uiState$delegate);
            if (uIStateUIDialogItinConfirmationShareButtonView$lambda$0 != null) {
                ItinConfirmationShareButtonViewModel itinConfirmationShareButtonViewModel2 = this.$vm;
                interfaceC3048a.mo12271u(-1435208088);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(itinConfirmationShareButtonViewModel2);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new C11476x4ab882bc(itinConfirmationShareButtonViewModel2);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                Function0 function0 = (Function0) ((KFunction) objMo12199O2);
                interfaceC3048a.mo12271u(-1435207498);
                boolean zMo12203Q3 = interfaceC3048a.mo12203Q(itinConfirmationShareButtonViewModel2);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new C11477x4ab8867d(itinConfirmationShareButtonViewModel2);
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                ItinConfirmationShareButtonViewKt.ShareItineraryDialog(uIStateUIDialogItinConfirmationShareButtonView$lambda$0, function0, (Function0) ((KFunction) objMo12199O3), interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    private static final void ErrorDialog(final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1053880864);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1053880864, i16, -1, "com.expedia.bookings.itin.confirmation.share.ErrorDialog (ItinConfirmationShareButtonView.kt:76)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18450q.m46268e(C71330i.m223057b(C10001R.string.growth_share_dialog_error_message, interfaceC3048aMo12172C, 0), EnumC46643c.f187444e, new EGDSDialogButtonAttributes[]{new EGDSDialogButtonAttributes(C71330i.m223057b(C10001R.string.button_text_ok, interfaceC3048aMo12172C, 0), false, function0, 2, null)}, function0, interfaceC3048a2, (EGDSDialogButtonAttributes.f187439d << 6) | 48 | ((i16 << 9) & 7168));
            Unit unit = Unit.f159932a;
            interfaceC3048a2.mo12271u(2089686860);
            boolean z14 = (i16 & 112) == 32;
            Object objMo12199O = interfaceC3048a2.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new ItinConfirmationShareButtonViewKt$ErrorDialog$1$1(function02, null);
                interfaceC3048a2.mo12187I(objMo12199O);
            }
            interfaceC3048a2.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048a2, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.itin.confirmation.share.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ItinConfirmationShareButtonViewKt.ErrorDialog$lambda$5(function0, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorDialog$lambda$5(Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ErrorDialog(function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void ItinConfirmationShareButtonView(@NotNull final ItinConfirmationShareButtonViewModel vm4, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(vm4, "vm");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(225551711);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(vm4) : interfaceC3048aMo12172C.mo12203Q(vm4) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(225551711, i15, -1, "com.expedia.bookings.itin.confirmation.share.ItinConfirmationShareButtonView (ItinConfirmationShareButtonView.kt:26)");
            }
            kotlin.Function0.m31514c(C76975c.m241308e(-1180258294, true, new C114751(vm4, (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), C53493s2.m167615b(vm4.getUiStateUIDialog(), null, interfaceC3048aMo12172C, 0, 1)), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.itin.confirmation.share.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ItinConfirmationShareButtonViewKt.ItinConfirmationShareButtonView$lambda$1(vm4, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UIStateUIDialog ItinConfirmationShareButtonView$lambda$0(InterfaceC53426d3<? extends UIStateUIDialog> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ItinConfirmationShareButtonView$lambda$1(ItinConfirmationShareButtonViewModel itinConfirmationShareButtonViewModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ItinConfirmationShareButtonView(itinConfirmationShareButtonViewModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void ShareItineraryDialog(@NotNull final UIStateUIDialog uiStateUIDialog, @NotNull final Function0<Unit> dismissError, @NotNull final Function0<Unit> trackInviteToYourTripError, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(uiStateUIDialog, "uiStateUIDialog");
        Intrinsics.checkNotNullParameter(dismissError, "dismissError");
        Intrinsics.checkNotNullParameter(trackInviteToYourTripError, "trackInviteToYourTripError");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1176695923);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(uiStateUIDialog) : interfaceC3048aMo12172C.mo12203Q(uiStateUIDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dismissError) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(trackInviteToYourTripError) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1176695923, i15, -1, "com.expedia.bookings.itin.confirmation.share.ShareItineraryDialog (ItinConfirmationShareButtonView.kt:54)");
            }
            if (Intrinsics.m123810e(uiStateUIDialog, UIStateUIDialog.Loading.INSTANCE)) {
                interfaceC3048aMo12172C.mo12271u(407434456);
                ShowLoading(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!Intrinsics.m123810e(uiStateUIDialog, UIStateUIDialog.Error.INSTANCE)) {
                    interfaceC3048aMo12172C.mo12271u(407432689);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(407436000);
                ErrorDialog(dismissError, trackInviteToYourTripError, interfaceC3048aMo12172C, (i15 >> 3) & WebSocketProtocol.PAYLOAD_SHORT);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.itin.confirmation.share.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ItinConfirmationShareButtonViewKt.ShareItineraryDialog$lambda$2(uiStateUIDialog, dismissError, trackInviteToYourTripError, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShareItineraryDialog$lambda$2(UIStateUIDialog uIStateUIDialog, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ShareItineraryDialog(uIStateUIDialog, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final void ShowLoading(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-341833479);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-341833479, i14, -1, "com.expedia.bookings.itin.confirmation.share.ShowLoading (ItinConfirmationShareButtonView.kt:63)");
            }
            C20482l0.m59713d(null, null, new C3632f(false, false, false, 4, (DefaultConstructorMarker) null), interfaceC3048aMo12172C, 384, 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.itin.confirmation.share.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ItinConfirmationShareButtonViewKt.ShowLoading$lambda$3(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowLoading$lambda$3(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ShowLoading(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
