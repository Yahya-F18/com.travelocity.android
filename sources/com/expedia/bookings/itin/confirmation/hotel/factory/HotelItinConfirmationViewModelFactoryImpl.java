package com.expedia.bookings.itin.confirmation.hotel.factory;

import com.expedia.bookings.itin.confirmation.pricingRewards.ItinConfirmationPricingRewardsLinkViewModel;
import com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoHeaderViewModel;
import com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinHotel;
import com.expedia.hotels.constants.HotelErrorTrackingConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmSuppressWildcards;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelItinConfirmationViewModelFactoryImpl.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BM\b\u0007\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u0003¢\u0006\u0004\b\r\u0010\u000eJ$\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010H\u0016R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/hotel/factory/HotelItinConfirmationViewModelFactoryImpl;", "Lcom/expedia/bookings/itin/confirmation/hotel/factory/HotelItinConfirmationViewModelFactory;", "timingInfoViewModelFactory", "Lkotlin/Function1;", "Lcom/expedia/bookings/itin/tripstore/data/ItinHotel;", "Lcom/expedia/bookings/itin/confirmation/timingInfo/ItinConfirmationTimingInfoViewModel;", "pricingRewardsLinkViewModelFactory", "Lkotlin/Function2;", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "", "Lcom/expedia/bookings/itin/confirmation/pricingRewards/ItinConfirmationPricingRewardsLinkViewModel;", "timingInfoHeaderViewModelFactory", "Lcom/expedia/bookings/itin/confirmation/timingInfo/ItinConfirmationTimingInfoHeaderViewModel;", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "getHotelProductInfoViewModels", "", "", "itin", HotelErrorTrackingConstantsKt.HOTELV2_LOB, "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmSuppressWildcards
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class HotelItinConfirmationViewModelFactoryImpl implements HotelItinConfirmationViewModelFactory {
    public static final int $stable = 0;

    @NotNull
    private final Function2<Itin, String, ItinConfirmationPricingRewardsLinkViewModel> pricingRewardsLinkViewModelFactory;

    @NotNull
    private final Function1<ItinHotel, ItinConfirmationTimingInfoHeaderViewModel> timingInfoHeaderViewModelFactory;

    @NotNull
    private final Function1<ItinHotel, ItinConfirmationTimingInfoViewModel> timingInfoViewModelFactory;

    public HotelItinConfirmationViewModelFactoryImpl(@NotNull Function1<ItinHotel, ItinConfirmationTimingInfoViewModel> timingInfoViewModelFactory, @NotNull Function2<Itin, String, ItinConfirmationPricingRewardsLinkViewModel> pricingRewardsLinkViewModelFactory, @NotNull Function1<ItinHotel, ItinConfirmationTimingInfoHeaderViewModel> timingInfoHeaderViewModelFactory) {
        Intrinsics.checkNotNullParameter(timingInfoViewModelFactory, "timingInfoViewModelFactory");
        Intrinsics.checkNotNullParameter(pricingRewardsLinkViewModelFactory, "pricingRewardsLinkViewModelFactory");
        Intrinsics.checkNotNullParameter(timingInfoHeaderViewModelFactory, "timingInfoHeaderViewModelFactory");
        this.timingInfoViewModelFactory = timingInfoViewModelFactory;
        this.pricingRewardsLinkViewModelFactory = pricingRewardsLinkViewModelFactory;
        this.timingInfoHeaderViewModelFactory = timingInfoHeaderViewModelFactory;
    }

    @Override // com.expedia.bookings.itin.confirmation.hotel.factory.HotelItinConfirmationViewModelFactory
    @NotNull
    public List<Object> getHotelProductInfoViewModels(@NotNull Itin itin, @NotNull List<ItinHotel> hotels) {
        Intrinsics.checkNotNullParameter(itin, "itin");
        Intrinsics.checkNotNullParameter(hotels, "hotels");
        ArrayList arrayList = new ArrayList();
        for (ItinHotel itinHotel : hotels) {
            arrayList.add(this.timingInfoHeaderViewModelFactory.invoke(itinHotel));
            arrayList.add(this.timingInfoViewModelFactory.invoke(itinHotel));
            arrayList.add(this.pricingRewardsLinkViewModelFactory.invoke(itin, itinHotel.getUniqueID()));
        }
        return arrayList;
    }
}
