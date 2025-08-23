package jl1;

import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import fc3.DayState;
import java.time.LocalDate;
import ke.Date;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ra3.C63920d;
import ra3.EnumC63917a;
import ra3.EnumC63918b;
import ra3.EnumC63919c;

/* compiled from: BookingLodgingCalendarDatesVM.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\f\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"", "isEnabled", "Lfc3/b;", "dayState", "", "b", "(ZLfc3/b;Landroidx/compose/runtime/a;I)V", "Ljava/time/LocalDate;", "date", "Lke/z;", "lowerBound", "upperBound", "e", "(Ljava/time/LocalDate;Lke/z;Lke/z;)Z", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jl1.h */
/* loaded from: classes18.dex */
public final class C37069h {
    /* renamed from: b */
    public static final void m110898b(final boolean z14, @NotNull final DayState dayState, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(dayState, "dayState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-289558409);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(dayState) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-289558409, i15, -1, "com.eg.shareduicomponents.bookingservicing.bookingchange.vm.CustomizeSelectedDay (BookingLodgingCalendarDatesVM.kt:237)");
            }
            C63920d.m198799b(String.valueOf(dayState.getDate().getDayOfMonth()), dayState.m80094f() ? EnumC63919c.f254870f : EnumC63919c.f254868d, (z14 && dayState.getIsFromCurrentMonth()) ? EnumC63918b.f254862d : EnumC63918b.f254863e, Modifier.INSTANCE, null, dayState.m80093e() ? (Intrinsics.m123810e(dayState.getDate(), CollectionsKt.firstOrNull(dayState.getSelectionState().getSelection().m72622b())) || Intrinsics.m123810e(dayState.getDate(), CollectionsKt.m123306I0(dayState.getSelectionState().getSelection().m72622b()))) ? EnumC63917a.f254859f : EnumC63917a.f254858e : EnumC63917a.f254857d, interfaceC3048aMo12172C, 3072, 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jl1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37069h.m110899c(z14, dayState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m110899c(boolean z14, DayState dayState, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m110898b(z14, dayState, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final boolean m110901e(LocalDate localDate, Date date, Date date2) {
        if (date == null || date2 == null) {
            return true;
        }
        return (localDate.isBefore(LocalDate.now()) || localDate.isBefore(LocalDate.of(date.getYear(), date.getMonth(), date.getDay())) || localDate.isAfter(LocalDate.of(date2.getYear(), date2.getMonth(), date2.getDay()))) ? false : true;
    }
}
