package com.expedia.bookings.itin.confirmation.common;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.trips.C9867R;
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
import p607t1.C71330i;

/* compiled from: WalletErrorDialog.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lkotlin/Function0;", "", "onDismiss", "WalletErrorDialog", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class WalletErrorDialogKt {
    public static final void WalletErrorDialog(@NotNull Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(151956761);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function0 = onDismiss;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(151956761, i15, -1, "com.expedia.bookings.itin.confirmation.common.WalletErrorDialog (WalletErrorDialog.kt:10)");
            }
            function0 = onDismiss;
            C18450q.m46267d(C71330i.m223057b(C9867R.string.error_dialog_title, interfaceC3048aMo12172C, 0), C71330i.m223057b(C9867R.string.error_dialog_text, interfaceC3048aMo12172C, 0), EnumC46643c.f187443d, new EGDSDialogButtonAttributes[]{new EGDSDialogButtonAttributes(C71330i.m223057b(C9867R.string.error_dialog_confirmation, interfaceC3048aMo12172C, 0), false, onDismiss)}, function0, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 9) | 384 | ((i15 << 12) & 57344));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.itin.confirmation.common.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WalletErrorDialogKt.WalletErrorDialog$lambda$0(function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WalletErrorDialog$lambda$0(Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        WalletErrorDialog(function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
