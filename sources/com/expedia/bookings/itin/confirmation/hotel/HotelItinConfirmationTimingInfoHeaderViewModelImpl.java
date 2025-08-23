package com.expedia.bookings.itin.confirmation.hotel;

import com.expedia.bookings.itin.confirmation.hotel.HotelItinConfirmationTimingInfoHeaderViewModelImpl;
import com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoHeaderViewModel;
import com.expedia.bookings.itin.tripstore.data.HotelPropertyInfo;
import com.expedia.bookings.itin.tripstore.data.ItinHotel;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelItinConfirmationTimingInfoHeaderViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000e\u001a\u00020\tH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/hotel/HotelItinConfirmationTimingInfoHeaderViewModelImpl;", "Lcom/expedia/bookings/itin/confirmation/timingInfo/ItinConfirmationTimingInfoHeaderViewModel;", Constants.PRODUCT_HOTEL, "Lcom/expedia/bookings/itin/tripstore/data/ItinHotel;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/ItinHotel;)V", "setHeaderText", "Lkotlin/Function1;", "", "", "getSetHeaderText", "()Lkotlin/jvm/functions/Function1;", "setSetHeaderText", "(Lkotlin/jvm/functions/Function1;)V", "bindView", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HotelItinConfirmationTimingInfoHeaderViewModelImpl implements ItinConfirmationTimingInfoHeaderViewModel {
    public static final int $stable = 8;
    private final ItinHotel hotel;

    @NotNull
    private Function1<? super String, Unit> setHeaderText = new Function1() { // from class: q63.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return HotelItinConfirmationTimingInfoHeaderViewModelImpl.setHeaderText$lambda$0((String) obj);
        }
    };

    public HotelItinConfirmationTimingInfoHeaderViewModelImpl(ItinHotel itinHotel) {
        this.hotel = itinHotel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setHeaderText$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoHeaderViewModel
    public void bindView() {
        HotelPropertyInfo hotelPropertyInfo;
        String name;
        ItinHotel itinHotel = this.hotel;
        if (itinHotel == null || (hotelPropertyInfo = itinHotel.getHotelPropertyInfo()) == null || (name = hotelPropertyInfo.getName()) == null) {
            return;
        }
        getSetHeaderText().invoke(name);
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoHeaderViewModel
    @NotNull
    public Function1<String, Unit> getSetHeaderText() {
        return this.setHeaderText;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoHeaderViewModel
    public void setSetHeaderText(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setHeaderText = function1;
    }
}
