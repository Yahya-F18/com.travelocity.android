package com.expedia.cars.components;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.cars.data.CarSearchParamsData;
import com.expedia.cars.utils.Navigation;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nq2.C55905j;
import nq2.Data;
import nq2.EnumC55896a;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: SearchPlaybackComponent.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a-\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/cars/data/CarSearchParamsData;", Navigation.CAR_SEARCH_PARAMS, "Lnq2/a;", "searchEditClickType", "Lkotlin/Function0;", "", "onClick", "SearchPlaybackComponent", "(Lcom/expedia/cars/data/CarSearchParamsData;Lnq2/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SearchPlaybackComponentKt {
    public static final void SearchPlaybackComponent(@NotNull final CarSearchParamsData params, @NotNull final EnumC55896a searchEditClickType, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(searchEditClickType, "searchEditClickType");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1724773848);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(params) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(searchEditClickType) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1724773848, i15, -1, "com.expedia.cars.components.SearchPlaybackComponent (SearchPlaybackComponent.kt:14)");
            }
            interfaceC3048aMo12172C.mo12271u(-99511469);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(new AbstractC76863d.Loading(new Data(null, null, null, 7, null), null, 2, null), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            String pickUpLocation = params.getPickUpLocation();
            if (params.isDropOffLocationSame()) {
                str = "";
            } else {
                str = " - " + params.getDropOffLocation();
            }
            Data data = new Data(pickUpLocation + str, LocaleBasedDateFormatUtils.formatLocalDateToMMMd(params.getPickUpDate()) + ", " + params.getPickUpTime() + " - " + LocaleBasedDateFormatUtils.formatLocalDateToMMMd(params.getDropOffDate()) + ", " + params.getDropOffTime(), null, 4, null);
            interfaceC53449i1.setValue(params.getPickUpLocation() != null ? new AbstractC76863d.Success(data, false, null, null, C41077t.m123590j(), 14, null) : new AbstractC76863d.Loading(data, null, 2, null));
            C55905j.m174440g(interfaceC53449i1, searchEditClickType, onClick, true, interfaceC3048aMo12172C, (i15 & 112) | 3078 | (i15 & 896), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.he
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SearchPlaybackComponentKt.SearchPlaybackComponent$lambda$2(params, searchEditClickType, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchPlaybackComponent$lambda$2(CarSearchParamsData carSearchParamsData, EnumC55896a enumC55896a, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        SearchPlaybackComponent(carSearchParamsData, enumC55896a, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
