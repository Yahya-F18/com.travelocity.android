package wk1;

import al1.C1300g0;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ml1.C52517s;
import org.jetbrains.annotations.NotNull;
import p211ej.BookingServicingConfirmLoading;
import re.BookingServicingAcceptConfirmationResponseFragment;
import re.BookingServicingAcceptConfirmationSuccessFragment;
import re.BookingServicingClientActionFragment;
import re.BookingServicingErrorFragment;

/* compiled from: BookingServicingAcceptConfirmationResponse.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a5\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lre/c0;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lre/g3;", "", "onAction", "b", "(Lre/c0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wk1.m */
/* loaded from: classes18.dex */
public final class C79961m {
    /* renamed from: b */
    public static final void m252251b(@NotNull final BookingServicingAcceptConfirmationResponseFragment data, Modifier modifier, @NotNull final Function1<? super BookingServicingClientActionFragment, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1286269904);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1286269904, i16, -1, "com.eg.shareduicomponents.bookingservicing.bookingaccept.views.confirmation.BookingServicingAcceptConfirmationResponse (BookingServicingAcceptConfirmationResponse.kt:15)");
            }
            BookingServicingConfirmLoading bookingServicingConfirmLoading = data.getBookingServicingConfirmLoading();
            interfaceC3048aMo12172C.mo12271u(515607926);
            if (bookingServicingConfirmLoading != null) {
                C1300g0.m4194f(bookingServicingConfirmLoading, C2043r1.m7571f(modifier, 0.0f, 1, null), interfaceC3048aMo12172C, 0, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            BookingServicingAcceptConfirmationSuccessFragment bookingServicingAcceptConfirmationSuccessFragment = data.getBookingServicingAcceptConfirmationSuccessFragment();
            interfaceC3048aMo12172C.mo12271u(515614267);
            if (bookingServicingAcceptConfirmationSuccessFragment != null) {
                C79963o.m252254b(bookingServicingAcceptConfirmationSuccessFragment, C2043r1.m7571f(modifier, 0.0f, 1, null), onAction, interfaceC3048aMo12172C, i16 & 896, 0);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            BookingServicingErrorFragment bookingServicingErrorFragment = data.getBookingServicingErrorFragment();
            if (bookingServicingErrorFragment != null) {
                C52517s.m165028c(bookingServicingErrorFragment, onAction, C2043r1.m7571f(modifier, 0.0f, 1, null), interfaceC3048aMo12172C, (i16 >> 3) & 112, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wk1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79961m.m252252c(data, modifier2, onAction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m252252c(BookingServicingAcceptConfirmationResponseFragment bookingServicingAcceptConfirmationResponseFragment, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m252251b(bookingServicingAcceptConfirmationResponseFragment, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
