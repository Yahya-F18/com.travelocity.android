package com.expedia.creditcard.application.presentation.form;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.creditcard.application.presentation.CreditCardApplicationActivity;
import cu1.InterfaceC20688b;
import hz2.C33416e;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.CreditCardApplicationFormScreenQueryInput;
import md0.GraphQLPairInput;
import md0.la0;
import md0.pa0;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import qt1.InterfaceC63068a;
import qu1.C63154v0;

/* compiled from: CreditCardApplicationFormScreen.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a[\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "Lmd0/df1;", "prefillData", "", "acquisitionId", "Lmd0/pa0;", "cardType", "Lmd0/la0;", CreditCardApplicationActivity.SOURCE_PAGE, "Lkotlin/Function1;", "Lcu1/b;", "", "onNavigationEvent", "Lqt1/a;", "sessionTimeoutHandler", "CreditCardApplicationFormScreen", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Ljava/lang/String;Lmd0/pa0;Lmd0/la0;Lkotlin/jvm/functions/Function1;Lqt1/a;Landroidx/compose/runtime/a;II)V", "credit-card_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CreditCardApplicationFormScreenKt {
    public static final void CreditCardApplicationFormScreen(Modifier modifier, @NotNull final List<GraphQLPairInput> prefillData, @NotNull final String acquisitionId, @NotNull final pa0 cardType, @NotNull final la0 sourcePage, @NotNull final Function1<? super InterfaceC20688b, Unit> onNavigationEvent, @NotNull final InterfaceC63068a sessionTimeoutHandler, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(prefillData, "prefillData");
        Intrinsics.checkNotNullParameter(acquisitionId, "acquisitionId");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
        Intrinsics.checkNotNullParameter(onNavigationEvent, "onNavigationEvent");
        Intrinsics.checkNotNullParameter(sessionTimeoutHandler, "sessionTimeoutHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1497765617);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(prefillData) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(acquisitionId) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(cardType) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(sourcePage) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
        } else if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onNavigationEvent) ? 131072 : 65536;
        }
        if ((i15 & 64) != 0) {
            i16 |= 1572864;
        } else if ((i14 & 1572864) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(sessionTimeoutHandler) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i16) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1497765617, i16, -1, "com.expedia.creditcard.application.presentation.form.CreditCardApplicationFormScreen (CreditCardApplicationFormScreen.kt:24)");
            }
            final Modifier modifier3 = modifier;
            C33416e.f126056a.m99020b(C76975c.m241308e(-1317492071, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.creditcard.application.presentation.form.CreditCardApplicationFormScreenKt.CreditCardApplicationFormScreen.1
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
                        C3049b.m12472S(-1317492071, i18, -1, "com.expedia.creditcard.application.presentation.form.CreditCardApplicationFormScreen.<anonymous> (CreditCardApplicationFormScreen.kt:26)");
                    }
                    C63154v0.m196502b(null, new CreditCardApplicationFormScreenQueryInput(acquisitionId, AbstractC46506w0.INSTANCE.m146518b(prefillData), cardType, sourcePage), null, null, null, false, null, null, null, modifier3, onNavigationEvent, acquisitionId, sessionTimeoutHandler, interfaceC3048a2, 0, 0, 509);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.creditcard.application.presentation.form.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CreditCardApplicationFormScreenKt.CreditCardApplicationFormScreen$lambda$0(modifier2, prefillData, acquisitionId, cardType, sourcePage, onNavigationEvent, sessionTimeoutHandler, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreditCardApplicationFormScreen$lambda$0(Modifier modifier, List list, String str, pa0 pa0Var, la0 la0Var, Function1 function1, InterfaceC63068a interfaceC63068a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        CreditCardApplicationFormScreen(modifier, list, str, pa0Var, la0Var, function1, interfaceC63068a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
