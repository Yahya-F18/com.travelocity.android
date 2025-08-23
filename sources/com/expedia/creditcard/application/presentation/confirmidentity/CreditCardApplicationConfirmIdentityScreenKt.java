package com.expedia.creditcard.application.presentation.confirmidentity;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cu1.InterfaceC20688b;
import ev1.C25774z;
import hz2.C33416e;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.CreditCardApplicationConfirmIdentityScreenInput;
import md0.pa0;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: CreditCardApplicationConfirmIdentityScreen.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aE\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "acquisitionId", "Lmd0/pa0;", "cardType", "phoneNumber", "Lkotlin/Function1;", "Lcu1/b;", "", "onNavigationEvent", "CreditCardApplicationConfirmIdentityScreen", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lmd0/pa0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "credit-card_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CreditCardApplicationConfirmIdentityScreenKt {
    public static final void CreditCardApplicationConfirmIdentityScreen(Modifier modifier, @NotNull final String acquisitionId, @NotNull final pa0 cardType, @NotNull final String phoneNumber, @NotNull final Function1<? super InterfaceC20688b, Unit> onNavigationEvent, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(acquisitionId, "acquisitionId");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(onNavigationEvent, "onNavigationEvent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1148200935);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(acquisitionId) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(cardType) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(phoneNumber) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onNavigationEvent) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            final Modifier modifier3 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1148200935, i16, -1, "com.expedia.creditcard.application.presentation.confirmidentity.CreditCardApplicationConfirmIdentityScreen (CreditCardApplicationConfirmIdentityScreen.kt:17)");
            }
            C33416e.f126056a.m99020b(C76975c.m241308e(1990428097, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.creditcard.application.presentation.confirmidentity.CreditCardApplicationConfirmIdentityScreenKt.CreditCardApplicationConfirmIdentityScreen.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i18) {
                    if ((i18 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1990428097, i18, -1, "com.expedia.creditcard.application.presentation.confirmidentity.CreditCardApplicationConfirmIdentityScreen.<anonymous> (CreditCardApplicationConfirmIdentityScreen.kt:19)");
                    }
                    C25774z.m76513b(null, new CreditCardApplicationConfirmIdentityScreenInput(cardType, phoneNumber), null, null, null, false, null, null, null, modifier3, acquisitionId, onNavigationEvent, interfaceC3048a2, 0, 0, 509);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (C33416e.f126058c << 3) | 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.creditcard.application.presentation.confirmidentity.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CreditCardApplicationConfirmIdentityScreenKt.CreditCardApplicationConfirmIdentityScreen$lambda$0(modifier2, acquisitionId, cardType, phoneNumber, onNavigationEvent, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreditCardApplicationConfirmIdentityScreen$lambda$0(Modifier modifier, String str, pa0 pa0Var, String str2, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        CreditCardApplicationConfirmIdentityScreen(modifier, str, pa0Var, str2, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
