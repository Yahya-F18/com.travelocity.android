package wk1;

import al1.C1288a0;
import al1.C1300g0;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p061cj.BookingServicingAcceptConfirmLoadingQuery;
import p211ej.AcceptConfirmationLoadingFragment;
import p211ej.BookingServicingConfirmLoading;
import uz2.AbstractC76863d;

/* compiled from: AcceptConfirmLoadingQuery.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n*\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lcj/c$d;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "", "b", "(Ln0/d3;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lcj/c$b;", "Lej/g;", "d", "(Lcj/c$b;)Lej/g;", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wk1.b */
/* loaded from: classes18.dex */
public final class C79950b {
    /* renamed from: b */
    public static final void m252231b(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<BookingServicingAcceptConfirmLoadingQuery.Data>> state, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        BookingServicingAcceptConfirmLoadingQuery.BookingServicingAccept bookingServicingAccept;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-970709915);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-970709915, i16, -1, "com.eg.shareduicomponents.bookingservicing.bookingaccept.views.confirmation.AcceptConfirmLoadingQuery (AcceptConfirmLoadingQuery.kt:19)");
            }
            AbstractC76863d<BookingServicingAcceptConfirmLoadingQuery.Data> value = state.getValue();
            if ((value instanceof AbstractC76863d.Loading) || (value instanceof AbstractC76863d.Error)) {
                interfaceC3048aMo12172C.mo12271u(746004956);
                C1288a0.m4180b(modifier, interfaceC3048aMo12172C, (i16 >> 3) & 14, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Success)) {
                    interfaceC3048aMo12172C.mo12271u(-2054147208);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(746130320);
                BookingServicingAcceptConfirmLoadingQuery.Data dataMo240752a = state.getValue().mo240752a();
                BookingServicingConfirmLoading bookingServicingConfirmLoadingM252233d = (dataMo240752a == null || (bookingServicingAccept = dataMo240752a.getBookingServicingAccept()) == null) ? null : m252233d(bookingServicingAccept);
                if (bookingServicingConfirmLoadingM252233d != null) {
                    C1300g0.m4194f(bookingServicingConfirmLoadingM252233d, C2043r1.m7571f(modifier, 0.0f, 1, null), interfaceC3048aMo12172C, 0, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wk1.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79950b.m252232c(state, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m252232c(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m252231b(interfaceC53426d3, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: d */
    public static final BookingServicingConfirmLoading m252233d(BookingServicingAcceptConfirmLoadingQuery.BookingServicingAccept bookingServicingAccept) {
        BookingServicingAcceptConfirmLoadingQuery.AcceptConfirmationLoading acceptConfirmationLoading;
        AcceptConfirmationLoadingFragment acceptConfirmationLoadingFragment;
        AcceptConfirmationLoadingFragment.Response response;
        if (bookingServicingAccept == null || (acceptConfirmationLoading = bookingServicingAccept.getAcceptConfirmationLoading()) == null || (acceptConfirmationLoadingFragment = acceptConfirmationLoading.getAcceptConfirmationLoadingFragment()) == null || (response = acceptConfirmationLoadingFragment.getResponse()) == null) {
            return null;
        }
        return response.getBookingServicingConfirmLoading();
    }
}
