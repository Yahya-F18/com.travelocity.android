package com.expedia.bookings.vac;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.bookings.vac.VacUiState;
import gz2.C31121c;
import hy2.C33351p2;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.g50;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import px2.C61539b;
import px2.InterfaceC61538a;
import vx2.ChatOptions;

/* compiled from: VacScreen.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a3\u0010\u0007\u001a\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/vac/VacUiState;", "state", "Lkotlin/Function2;", "", "", "", "onDismiss", "VacScreen", "(Lcom/expedia/bookings/vac/VacUiState;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "vac_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class VacScreenKt {
    public static final void VacScreen(final VacUiState vacUiState, @NotNull Function2<? super String, ? super Boolean, Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function2<? super String, ? super Boolean, Unit> function2;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-629239448);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(vacUiState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function2 = onDismiss;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-629239448, i15, -1, "com.expedia.bookings.vac.VacScreen (VacScreen.kt:14)");
            }
            if (vacUiState instanceof VacUiState.Chat) {
                C61539b c61539b = new C61539b(C31121c.m92800a(interfaceC3048aMo12172C, 0));
                int i16 = C61539b.f244679c;
                interfaceC3048aMo12172C.mo12197N(1729797275);
                InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
                if (interfaceC4101i1M258235a == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                Object objM258242e = C81552c.m258242e(Reflection.m123839c(Object.class), interfaceC4101i1M258235a, null, c61539b, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, (i16 << 9) & 65520, 0);
                interfaceC3048aMo12172C.mo12221Z();
                InterfaceC61538a interfaceC61538a = (InterfaceC61538a) objM258242e;
                VacUiState.Chat chat = (VacUiState.Chat) vacUiState;
                if (chat.getOptions().getConversationContext().m162107f().m146515a() == g50.f191500l || chat.getOptions().getConversationContext().m162107f().m146515a() == g50.f191501m) {
                    function2 = onDismiss;
                    C33351p2.m98708e(chat.getConfig(), chat.getOptions(), interfaceC61538a, new VacActionRouterImpl(), function2, interfaceC3048aMo12172C, (ChatOptions.f321670h << 3) | ((i15 << 9) & 57344), 0);
                } else {
                    function2 = onDismiss;
                }
            } else {
                function2 = onDismiss;
                if (Intrinsics.m123810e(vacUiState, VacUiState.Error.INSTANCE)) {
                    function2.invoke("", Boolean.FALSE);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.vac.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VacScreenKt.VacScreen$lambda$0(vacUiState, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VacScreen$lambda$0(VacUiState vacUiState, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        VacScreen(vacUiState, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
